package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextPaint;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class nn9 extends FrameLayout {
    public final byte a = 0;
    public int b;
    public int c;
    public final Object d;
    public Object e;
    public final Object f;

    public nn9(Context context, emb embVar) {
        super(context);
        this.b = -1;
        int i = 0;
        this.c = 0;
        this.f = new y8b(this, (byte) 10);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        addView(imageView, -1, -1);
        View view = new View(context);
        view.setBackgroundColor(1677721600);
        addView(view, -1, -1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, bm.M(48.0f), 0, bm.M(48.0f));
        linearLayout.setGravity(1);
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setTypeface(bm.o());
        textView.setText(ii6.M0(2131744323, null));
        textView.setTextSize(1, 20.0f);
        linearLayout.addView(textView, j3f.o(-2, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextColor(-1761607681);
        textView2.setText(ii6.M0(2131744320, null));
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        linearLayout.addView(textView2, j3f.k(68.0f, 8.0f, 68.0f, 36.0f, -2, -2));
        ArrayList arrayList = new ArrayList(4);
        this.d = arrayList;
        arrayList.add(new fgb(context, 2131624230, ii6.M0(2131744327, null), ii6.M0(2131744326, null)));
        arrayList.add(new fgb(context, 2131624232, ii6.M0(2131744322, null), ii6.M0(2131744321, null)));
        arrayList.add(new fgb(context, 2131624229, ii6.M0(2131744329, null), ii6.M0(2131744328, null)));
        arrayList.add(new fgb(context, 2131624231, ii6.M0(2131744325, null), ii6.M0(2131744324, null)));
        int measuredWidth = embVar.getMeasuredWidth() - bm.M(100.0f);
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            fgb fgbVar = (fgb) obj;
            TextPaint textPaint = fgbVar.e;
            String str = fgbVar.a;
            int length = str.length();
            Rect rect = fgbVar.r;
            textPaint.getTextBounds(str, 0, length, rect);
            int width = rect.width();
            TextPaint textPaint2 = fgbVar.f;
            String str2 = fgbVar.b;
            textPaint2.getTextBounds(str2, 0, str2.length(), rect);
            int max = Math.max(width, rect.width()) + bm.M(8.0f) + bm.M(88.0f);
            if (max > measuredWidth) {
                measuredWidth = max;
            }
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(bm.M(8.0f) + measuredWidth > embVar.getMeasuredWidth() ? embVar.getMeasuredWidth() - bm.M(8.0f) : measuredWidth, bm.M(64.0f));
        layoutParams.setMargins(0, bm.M(5.0f), 0, bm.M(5.0f));
        ArrayList arrayList2 = (ArrayList) this.d;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            linearLayout.addView((fgb) obj2, layoutParams);
        }
        TextView textView3 = new TextView(context);
        textView3.setTextColor(-1);
        textView3.setTypeface(bm.o());
        textView3.setText(ii6.M0(2131744330, null));
        textView3.setTextSize(1, 14.0f);
        linearLayout.addView(textView3, j3f.k(0.0f, 73.0f, 0.0f, 0.0f, -2, -2));
        addView(linearLayout, j3f.e(-1, -2, 17));
        BitmapDrawable bitmapDrawable = new BitmapDrawable(getContext().getResources(), bm.k2(12.0f, 10, embVar));
        bitmapDrawable.setColorFilter(new PorterDuffColorFilter(-587202560, PorterDuff.Mode.DST_OVER));
        imageView.setImageDrawable(bitmapDrawable);
        getViewTreeObserver().addOnGlobalLayoutListener(new egb(this, textView3, embVar, textView2));
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimator = (ValueAnimator) this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.e = ofFloat;
        if (z) {
            ofFloat.setStartDelay(50L);
        }
        ((ValueAnimator) this.e).setDuration(350L);
        ((ValueAnimator) this.e).setInterpolator(new AccelerateDecelerateInterpolator());
        ((ValueAnimator) this.e).getCurrentPlayTime();
        ((ValueAnimator) this.e).addListener(new icb(this, (byte) 4));
        ((ValueAnimator) this.e).addUpdateListener(new eaa(this, (byte) 25));
        ((ValueAnimator) this.e).start();
        bm.g3((y8b) this.f, (((fgb) ((ArrayList) this.d).get(this.c)).c.n() << 1) + 100);
    }

    public final void b() {
        ArrayList arrayList = (ArrayList) this.d;
        bm.r((y8b) this.f);
        ValueAnimator valueAnimator = (ValueAnimator) this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.e = null;
        }
        int i = this.b;
        if (i != -1) {
            fgb fgbVar = (fgb) arrayList.get(i);
            eb9 eb9Var = fgbVar.c;
            eb9Var.I(0);
            eb9Var.stop();
            fgbVar.n = 0.0f;
            fgbVar.invalidate();
        }
        fgb fgbVar2 = (fgb) arrayList.get(this.c);
        eb9 eb9Var2 = fgbVar2.c;
        eb9Var2.I(0);
        eb9Var2.stop();
        fgbVar2.n = 0.0f;
        fgbVar2.invalidate();
        c();
    }

    public final void c() {
        int i = this.c + 1;
        this.c = i;
        ArrayList arrayList = (ArrayList) this.d;
        if (i >= arrayList.size()) {
            this.c = 0;
        }
        int i2 = this.b + 1;
        this.b = i2;
        if (i2 >= arrayList.size()) {
            this.b = 0;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                int u0 = eyb.u0(eyb.b5, (ayb) this.e);
                Paint paint = (Paint) this.d;
                if (paint.getShader() == null || this.b != u0 || this.c != getHeight()) {
                    this.b = u0;
                    this.c = getHeight();
                    int alpha = Color.alpha(u0);
                    paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(24.0f), new int[]{hp2.o(u0, 0), hp2.o(u0, (alpha * 153) / 255), hp2.o(u0, (alpha * 230) / 255), u0}, new float[]{0.0f, 0.45f, 0.8f, 1.0f}, Shader.TileMode.CLAMP));
                }
                paint.setAlpha((int) (((float[]) this.f)[0] * 255.0f));
                canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    public nn9(Context context, ayb aybVar, float[] fArr) {
        super(context);
        this.e = aybVar;
        this.f = fArr;
        this.d = new Paint();
        setWillNotDraw(false);
    }
}
