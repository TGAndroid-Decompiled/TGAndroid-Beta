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
public final class ev9 extends FrameLayout {
    public final byte a = 1;
    public int b;
    public int c;
    public final Object d;
    public Object e;
    public final Object f;

    public ev9(Context context, bvb bvbVar) {
        super(context);
        this.b = -1;
        int i = 0;
        this.c = 0;
        this.f = new gab(this, (byte) 21);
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
        textView.setText(uo6.M0(2131744216, null));
        textView.setTextSize(1, 20.0f);
        linearLayout.addView(textView, eff.o(-2, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextColor(-1761607681);
        textView2.setText(uo6.M0(2131744213, null));
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        linearLayout.addView(textView2, eff.k(68.0f, 8.0f, 68.0f, 36.0f, -2, -2));
        ArrayList arrayList = new ArrayList(4);
        this.d = arrayList;
        arrayList.add(new xob(context, 2131624244, uo6.M0(2131744220, null), uo6.M0(2131744219, null)));
        arrayList.add(new xob(context, 2131624246, uo6.M0(2131744215, null), uo6.M0(2131744214, null)));
        arrayList.add(new xob(context, 2131624243, uo6.M0(2131744222, null), uo6.M0(2131744221, null)));
        arrayList.add(new xob(context, 2131624245, uo6.M0(2131744218, null), uo6.M0(2131744217, null)));
        int measuredWidth = bvbVar.getMeasuredWidth() - cn.M(100.0f);
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            xob xobVar = (xob) obj;
            TextPaint textPaint = xobVar.e;
            String str = xobVar.a;
            int length = str.length();
            Rect rect = xobVar.r;
            textPaint.getTextBounds(str, 0, length, rect);
            int width = rect.width();
            TextPaint textPaint2 = xobVar.f;
            String str2 = xobVar.b;
            textPaint2.getTextBounds(str2, 0, str2.length(), rect);
            int max = Math.max(width, rect.width()) + cn.M(8.0f) + cn.M(88.0f);
            if (max > measuredWidth) {
                measuredWidth = max;
            }
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(cn.M(8.0f) + measuredWidth > bvbVar.getMeasuredWidth() ? bvbVar.getMeasuredWidth() - cn.M(8.0f) : measuredWidth, cn.M(64.0f));
        layoutParams.setMargins(0, cn.M(5.0f), 0, cn.M(5.0f));
        ArrayList arrayList2 = (ArrayList) this.d;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            linearLayout.addView((xob) obj2, layoutParams);
        }
        TextView textView3 = new TextView(context);
        textView3.setTextColor(-1);
        textView3.setTypeface(cn.o());
        textView3.setText(uo6.M0(2131744223, null));
        textView3.setTextSize(1, 14.0f);
        linearLayout.addView(textView3, eff.k(0.0f, 73.0f, 0.0f, 0.0f, -2, -2));
        addView(linearLayout, eff.e(-1, -2, 17));
        BitmapDrawable bitmapDrawable = new BitmapDrawable(getContext().getResources(), cn.l2(12.0f, 10, bvbVar));
        bitmapDrawable.setColorFilter(new PorterDuffColorFilter(-587202560, PorterDuff.Mode.DST_OVER));
        imageView.setImageDrawable(bitmapDrawable);
        getViewTreeObserver().addOnGlobalLayoutListener(new wob(this, textView3, bvbVar, textView2));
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
        ((ValueAnimator) this.e).addListener(new rhb(this, (byte) 6));
        ((ValueAnimator) this.e).addUpdateListener(new nfa(this, (byte) 28));
        ((ValueAnimator) this.e).start();
        cn.h3((gab) this.f, (((xob) ((ArrayList) this.d).get(this.c)).c.n() << 1) + 100);
    }

    public final void b() {
        ArrayList arrayList = (ArrayList) this.d;
        cn.r((gab) this.f);
        ValueAnimator valueAnimator = (ValueAnimator) this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.e = null;
        }
        int i = this.b;
        if (i != -1) {
            xob xobVar = (xob) arrayList.get(i);
            vi9 vi9Var = xobVar.c;
            vi9Var.I(0);
            vi9Var.stop();
            xobVar.n = 0.0f;
            xobVar.invalidate();
        }
        xob xobVar2 = (xob) arrayList.get(this.c);
        vi9 vi9Var2 = xobVar2.c;
        vi9Var2.I(0);
        vi9Var2.stop();
        xobVar2.n = 0.0f;
        xobVar2.invalidate();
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
                int u0 = d7c.u0(d7c.b5, (z6c) this.e);
                Paint paint = (Paint) this.d;
                if (paint.getShader() == null || this.b != u0 || this.c != getHeight()) {
                    this.b = u0;
                    this.c = getHeight();
                    int alpha = Color.alpha(u0);
                    paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, cn.M(24.0f), new int[]{mr2.p(u0, 0), mr2.p(u0, (alpha * 153) / 255), mr2.p(u0, (alpha * 230) / 255), u0}, new float[]{0.0f, 0.45f, 0.8f, 1.0f}, Shader.TileMode.CLAMP));
                }
                paint.setAlpha((int) (((float[]) this.f)[0] * 255.0f));
                canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    public ev9(Context context, z6c z6cVar, float[] fArr) {
        super(context);
        this.e = z6cVar;
        this.f = fArr;
        this.d = new Paint();
        setWillNotDraw(false);
    }
}
