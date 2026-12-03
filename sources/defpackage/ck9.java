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
public final class ck9 extends FrameLayout {
    public final byte a = 0;
    public int b;
    public int c;
    public final Object d;
    public Object e;
    public final Object f;

    public ck9(Context context, vhb vhbVar) {
        super(context);
        this.b = -1;
        int i = 0;
        this.c = 0;
        this.f = new doa(this, (byte) 28);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        addView(imageView, -1, -1);
        View view = new View(context);
        view.setBackgroundColor(1677721600);
        addView(view, -1, -1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, pl.M(48.0f), 0, pl.M(48.0f));
        linearLayout.setGravity(1);
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setTypeface(pl.o());
        textView.setText(qf6.M0(2131744404, null));
        textView.setTextSize(1, 20.0f);
        linearLayout.addView(textView, sye.o(-2, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextColor(-1761607681);
        textView2.setText(qf6.M0(2131744401, null));
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        linearLayout.addView(textView2, sye.k(68.0f, 8.0f, 68.0f, 36.0f, -2, -2));
        ArrayList arrayList = new ArrayList(4);
        this.d = arrayList;
        arrayList.add(new acb(context, 2131624229, qf6.M0(2131744408, null), qf6.M0(2131744407, null)));
        arrayList.add(new acb(context, 2131624231, qf6.M0(2131744403, null), qf6.M0(2131744402, null)));
        arrayList.add(new acb(context, 2131624228, qf6.M0(2131744410, null), qf6.M0(2131744409, null)));
        arrayList.add(new acb(context, 2131624230, qf6.M0(2131744406, null), qf6.M0(2131744405, null)));
        int measuredWidth = vhbVar.getMeasuredWidth() - pl.M(100.0f);
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            acb acbVar = (acb) obj;
            TextPaint textPaint = acbVar.e;
            String str = acbVar.a;
            int length = str.length();
            Rect rect = acbVar.r;
            textPaint.getTextBounds(str, 0, length, rect);
            int width = rect.width();
            TextPaint textPaint2 = acbVar.f;
            String str2 = acbVar.b;
            textPaint2.getTextBounds(str2, 0, str2.length(), rect);
            int max = Math.max(width, rect.width()) + pl.M(8.0f) + pl.M(88.0f);
            if (max > measuredWidth) {
                measuredWidth = max;
            }
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(pl.M(8.0f) + measuredWidth > vhbVar.getMeasuredWidth() ? vhbVar.getMeasuredWidth() - pl.M(8.0f) : measuredWidth, pl.M(64.0f));
        layoutParams.setMargins(0, pl.M(5.0f), 0, pl.M(5.0f));
        ArrayList arrayList2 = (ArrayList) this.d;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            linearLayout.addView((acb) obj2, layoutParams);
        }
        TextView textView3 = new TextView(context);
        textView3.setTextColor(-1);
        textView3.setTypeface(pl.o());
        textView3.setText(qf6.M0(2131744411, null));
        textView3.setTextSize(1, 14.0f);
        linearLayout.addView(textView3, sye.k(0.0f, 73.0f, 0.0f, 0.0f, -2, -2));
        addView(linearLayout, sye.e(-1, -2, 17));
        BitmapDrawable bitmapDrawable = new BitmapDrawable(getContext().getResources(), pl.j2(12.0f, 10, vhbVar));
        bitmapDrawable.setColorFilter(new PorterDuffColorFilter(-587202560, PorterDuff.Mode.DST_OVER));
        imageView.setImageDrawable(bitmapDrawable);
        getViewTreeObserver().addOnGlobalLayoutListener(new zbb(this, textView3, vhbVar, textView2));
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
        ((ValueAnimator) this.e).addListener(new rb9(this, (byte) 27));
        ((ValueAnimator) this.e).addUpdateListener(new dja(this, (byte) 18));
        ((ValueAnimator) this.e).start();
        pl.f3((doa) this.f, (((acb) ((ArrayList) this.d).get(this.c)).c.n() << 1) + 100);
    }

    public final void b() {
        ArrayList arrayList = (ArrayList) this.d;
        pl.r((doa) this.f);
        ValueAnimator valueAnimator = (ValueAnimator) this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.e = null;
        }
        int i = this.b;
        if (i != -1) {
            acb acbVar = (acb) arrayList.get(i);
            l79 l79Var = acbVar.c;
            l79Var.I(0);
            l79Var.stop();
            acbVar.n = 0.0f;
            acbVar.invalidate();
        }
        acb acbVar2 = (acb) arrayList.get(this.c);
        l79 l79Var2 = acbVar2.c;
        l79Var2.I(0);
        l79Var2.stop();
        acbVar2.n = 0.0f;
        acbVar2.invalidate();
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
                int v0 = wtb.v0(wtb.h5, (stb) this.e);
                Paint paint = (Paint) this.d;
                if (paint.getShader() == null || this.b != v0 || this.c != getHeight()) {
                    this.b = v0;
                    this.c = getHeight();
                    int alpha = Color.alpha(v0);
                    paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, pl.M(24.0f), new int[]{mo2.o(v0, 0), mo2.o(v0, (alpha * 153) / 255), mo2.o(v0, (alpha * 230) / 255), v0}, new float[]{0.0f, 0.45f, 0.8f, 1.0f}, Shader.TileMode.CLAMP));
                }
                paint.setAlpha((int) (((float[]) this.f)[0] * 255.0f));
                canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    public ck9(Context context, stb stbVar, float[] fArr) {
        super(context);
        this.e = stbVar;
        this.f = fArr;
        this.d = new Paint();
        setWillNotDraw(false);
    }
}
