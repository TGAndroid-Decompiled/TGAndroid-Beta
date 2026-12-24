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
public final class ew9 extends FrameLayout {
    public final byte a = 0;
    public int b;
    public int c;
    public final Object d;
    public Object e;
    public final Object f;

    public ew9(Context context, zvb zvbVar) {
        super(context);
        this.b = -1;
        int i = 0;
        this.c = 0;
        this.f = new adb(this, (byte) 19);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        addView(imageView, -1, -1);
        View view = new View(context);
        view.setBackgroundColor(1677721600);
        addView(view, -1, -1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, cn.M(48.0f), 0, cn.M(48.0f));
        linearLayout.setGravity(1);
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setTypeface(cn.o());
        textView.setText(xo6.M0(2131744213, null));
        textView.setTextSize(1, 20.0f);
        linearLayout.addView(textView, mgf.o(-2, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextColor(-1761607681);
        textView2.setText(xo6.M0(2131744210, null));
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        linearLayout.addView(textView2, mgf.k(68.0f, 8.0f, 68.0f, 36.0f, -2, -2));
        ArrayList arrayList = new ArrayList(4);
        this.d = arrayList;
        arrayList.add(new xpb(context, 2131624244, xo6.M0(2131744217, null), xo6.M0(2131744216, null)));
        arrayList.add(new xpb(context, 2131624246, xo6.M0(2131744212, null), xo6.M0(2131744211, null)));
        arrayList.add(new xpb(context, 2131624243, xo6.M0(2131744219, null), xo6.M0(2131744218, null)));
        arrayList.add(new xpb(context, 2131624245, xo6.M0(2131744215, null), xo6.M0(2131744214, null)));
        int measuredWidth = zvbVar.getMeasuredWidth() - cn.M(100.0f);
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            xpb xpbVar = (xpb) obj;
            TextPaint textPaint = xpbVar.e;
            String str = xpbVar.a;
            int length = str.length();
            Rect rect = xpbVar.r;
            textPaint.getTextBounds(str, 0, length, rect);
            int width = rect.width();
            TextPaint textPaint2 = xpbVar.f;
            String str2 = xpbVar.b;
            textPaint2.getTextBounds(str2, 0, str2.length(), rect);
            int max = Math.max(width, rect.width()) + cn.M(8.0f) + cn.M(88.0f);
            if (max > measuredWidth) {
                measuredWidth = max;
            }
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(cn.M(8.0f) + measuredWidth > zvbVar.getMeasuredWidth() ? zvbVar.getMeasuredWidth() - cn.M(8.0f) : measuredWidth, cn.M(64.0f));
        layoutParams.setMargins(0, cn.M(5.0f), 0, cn.M(5.0f));
        ArrayList arrayList2 = (ArrayList) this.d;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            linearLayout.addView((xpb) obj2, layoutParams);
        }
        TextView textView3 = new TextView(context);
        textView3.setTextColor(-1);
        textView3.setTypeface(cn.o());
        textView3.setText(xo6.M0(2131744220, null));
        textView3.setTextSize(1, 14.0f);
        linearLayout.addView(textView3, mgf.k(0.0f, 73.0f, 0.0f, 0.0f, -2, -2));
        addView(linearLayout, mgf.e(-1, -2, 17));
        BitmapDrawable bitmapDrawable = new BitmapDrawable(getContext().getResources(), cn.l2(12.0f, 10, zvbVar));
        bitmapDrawable.setColorFilter(new PorterDuffColorFilter(-587202560, PorterDuff.Mode.DST_OVER));
        imageView.setImageDrawable(bitmapDrawable);
        getViewTreeObserver().addOnGlobalLayoutListener(new wpb(this, textView3, zvbVar, textView2));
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
        ((ValueAnimator) this.e).addListener(new qib(this, (byte) 6));
        ((ValueAnimator) this.e).addUpdateListener(new mia(this, (byte) 27));
        ((ValueAnimator) this.e).start();
        cn.h3((adb) this.f, (((xpb) ((ArrayList) this.d).get(this.c)).c.n() << 1) + 100);
    }

    public final void b() {
        ArrayList arrayList = (ArrayList) this.d;
        cn.r((adb) this.f);
        ValueAnimator valueAnimator = (ValueAnimator) this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.e = null;
        }
        int i = this.b;
        if (i != -1) {
            xpb xpbVar = (xpb) arrayList.get(i);
            vj9 vj9Var = xpbVar.c;
            vj9Var.I(0);
            vj9Var.stop();
            xpbVar.n = 0.0f;
            xpbVar.invalidate();
        }
        xpb xpbVar2 = (xpb) arrayList.get(this.c);
        vj9 vj9Var2 = xpbVar2.c;
        vj9Var2.I(0);
        vj9Var2.stop();
        xpbVar2.n = 0.0f;
        xpbVar2.invalidate();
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
                int u0 = l8c.u0(l8c.b5, (h8c) this.e);
                Paint paint = (Paint) this.d;
                if (paint.getShader() == null || this.b != u0 || this.c != getHeight()) {
                    this.b = u0;
                    this.c = getHeight();
                    int alpha = Color.alpha(u0);
                    paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, cn.M(24.0f), new int[]{or2.p(u0, 0), or2.p(u0, (alpha * 153) / 255), or2.p(u0, (alpha * 230) / 255), u0}, new float[]{0.0f, 0.45f, 0.8f, 1.0f}, Shader.TileMode.CLAMP));
                }
                paint.setAlpha((int) (((float[]) this.f)[0] * 255.0f));
                canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    public ew9(Context context, h8c h8cVar, float[] fArr) {
        super(context);
        this.e = h8cVar;
        this.f = fArr;
        this.d = new Paint();
        setWillNotDraw(false);
    }
}
