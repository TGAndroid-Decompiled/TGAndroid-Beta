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
public final class fm9 extends FrameLayout {
    public final byte a = 0;
    public int b;
    public int c;
    public final Object d;
    public Object e;
    public final Object f;

    public fm9(Context context, ikb ikbVar) {
        super(context);
        this.b = -1;
        int i = 0;
        this.c = 0;
        this.f = new lab(this, (byte) 7);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        addView(imageView, -1, -1);
        View view = new View(context);
        view.setBackgroundColor(1677721600);
        addView(view, -1, -1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, am.M(48.0f), 0, am.M(48.0f));
        linearLayout.setGravity(1);
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setTypeface(am.o());
        textView.setText(jh6.M0(2131744339, null));
        textView.setTextSize(1, 20.0f);
        linearLayout.addView(textView, b1f.o(-2, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextColor(-1761607681);
        textView2.setText(jh6.M0(2131744336, null));
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        linearLayout.addView(textView2, b1f.k(68.0f, 8.0f, 68.0f, 36.0f, -2, -2));
        ArrayList arrayList = new ArrayList(4);
        this.d = arrayList;
        arrayList.add(new peb(context, 2131624230, jh6.M0(2131744343, null), jh6.M0(2131744342, null)));
        arrayList.add(new peb(context, 2131624232, jh6.M0(2131744338, null), jh6.M0(2131744337, null)));
        arrayList.add(new peb(context, 2131624229, jh6.M0(2131744345, null), jh6.M0(2131744344, null)));
        arrayList.add(new peb(context, 2131624231, jh6.M0(2131744341, null), jh6.M0(2131744340, null)));
        int measuredWidth = ikbVar.getMeasuredWidth() - am.M(100.0f);
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            peb pebVar = (peb) obj;
            TextPaint textPaint = pebVar.e;
            String str = pebVar.a;
            int length = str.length();
            Rect rect = pebVar.r;
            textPaint.getTextBounds(str, 0, length, rect);
            int width = rect.width();
            TextPaint textPaint2 = pebVar.f;
            String str2 = pebVar.b;
            textPaint2.getTextBounds(str2, 0, str2.length(), rect);
            int max = Math.max(width, rect.width()) + am.M(8.0f) + am.M(88.0f);
            if (max > measuredWidth) {
                measuredWidth = max;
            }
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(am.M(8.0f) + measuredWidth > ikbVar.getMeasuredWidth() ? ikbVar.getMeasuredWidth() - am.M(8.0f) : measuredWidth, am.M(64.0f));
        layoutParams.setMargins(0, am.M(5.0f), 0, am.M(5.0f));
        ArrayList arrayList2 = (ArrayList) this.d;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            linearLayout.addView((peb) obj2, layoutParams);
        }
        TextView textView3 = new TextView(context);
        textView3.setTextColor(-1);
        textView3.setTypeface(am.o());
        textView3.setText(jh6.M0(2131744346, null));
        textView3.setTextSize(1, 14.0f);
        linearLayout.addView(textView3, b1f.k(0.0f, 73.0f, 0.0f, 0.0f, -2, -2));
        addView(linearLayout, b1f.e(-1, -2, 17));
        BitmapDrawable bitmapDrawable = new BitmapDrawable(getContext().getResources(), am.k2(12.0f, 10, ikbVar));
        bitmapDrawable.setColorFilter(new PorterDuffColorFilter(-587202560, PorterDuff.Mode.DST_OVER));
        imageView.setImageDrawable(bitmapDrawable);
        getViewTreeObserver().addOnGlobalLayoutListener(new oeb(this, textView3, ikbVar, textView2));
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
        ((ValueAnimator) this.e).addListener(new ocb(this, (byte) 3));
        ((ValueAnimator) this.e).addUpdateListener(new oaa(this, (byte) 24));
        ((ValueAnimator) this.e).start();
        am.g3((lab) this.f, (((peb) ((ArrayList) this.d).get(this.c)).c.n() << 1) + 100);
    }

    public final void b() {
        ArrayList arrayList = (ArrayList) this.d;
        am.r((lab) this.f);
        ValueAnimator valueAnimator = (ValueAnimator) this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.e = null;
        }
        int i = this.b;
        if (i != -1) {
            peb pebVar = (peb) arrayList.get(i);
            z99 z99Var = pebVar.c;
            z99Var.I(0);
            z99Var.stop();
            pebVar.n = 0.0f;
            pebVar.invalidate();
        }
        peb pebVar2 = (peb) arrayList.get(this.c);
        z99 z99Var2 = pebVar2.c;
        z99Var2.I(0);
        z99Var2.stop();
        pebVar2.n = 0.0f;
        pebVar2.invalidate();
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
                int w0 = jwb.w0(jwb.h5, (ewb) this.e);
                Paint paint = (Paint) this.d;
                if (paint.getShader() == null || this.b != w0 || this.c != getHeight()) {
                    this.b = w0;
                    this.c = getHeight();
                    int alpha = Color.alpha(w0);
                    paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, am.M(24.0f), new int[]{vo2.o(w0, 0), vo2.o(w0, (alpha * 153) / 255), vo2.o(w0, (alpha * 230) / 255), w0}, new float[]{0.0f, 0.45f, 0.8f, 1.0f}, Shader.TileMode.CLAMP));
                }
                paint.setAlpha((int) (((float[]) this.f)[0] * 255.0f));
                canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    public fm9(Context context, ewb ewbVar, float[] fArr) {
        super(context);
        this.e = ewbVar;
        this.f = fArr;
        this.d = new Paint();
        setWillNotDraw(false);
    }
}
