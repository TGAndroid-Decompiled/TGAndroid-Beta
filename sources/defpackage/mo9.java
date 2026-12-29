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
public final class mo9 extends FrameLayout {
    public final byte a = 0;
    public int b;
    public int c;
    public final Object d;
    public Object e;
    public final Object f;

    public mo9(Context context, zlb zlbVar) {
        super(context);
        this.b = -1;
        int i = 0;
        this.c = 0;
        this.f = new qwa(this, (byte) 24);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        addView(imageView, -1, -1);
        View view = new View(context);
        view.setBackgroundColor(1677721600);
        addView(view, -1, -1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, nm.M(48.0f), 0, nm.M(48.0f));
        linearLayout.setGravity(1);
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setTypeface(nm.o());
        textView.setText(fj6.M0(2131744183, null));
        textView.setTextSize(1, 20.0f);
        linearLayout.addView(textView, euh.o(-2, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextColor(-1761607681);
        textView2.setText(fj6.M0(2131744180, null));
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        linearLayout.addView(textView2, euh.k(68.0f, 8.0f, 68.0f, 36.0f, -2, -2));
        ArrayList arrayList = new ArrayList(4);
        this.d = arrayList;
        arrayList.add(new agb(context, 2131624244, fj6.M0(2131744187, null), fj6.M0(2131744186, null)));
        arrayList.add(new agb(context, 2131624246, fj6.M0(2131744182, null), fj6.M0(2131744181, null)));
        arrayList.add(new agb(context, 2131624243, fj6.M0(2131744189, null), fj6.M0(2131744188, null)));
        arrayList.add(new agb(context, 2131624245, fj6.M0(2131744185, null), fj6.M0(2131744184, null)));
        int measuredWidth = zlbVar.getMeasuredWidth() - nm.M(100.0f);
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            agb agbVar = (agb) obj;
            TextPaint textPaint = agbVar.e;
            String str = agbVar.a;
            int length = str.length();
            Rect rect = agbVar.r;
            textPaint.getTextBounds(str, 0, length, rect);
            int width = rect.width();
            TextPaint textPaint2 = agbVar.f;
            String str2 = agbVar.b;
            textPaint2.getTextBounds(str2, 0, str2.length(), rect);
            int max = Math.max(width, rect.width()) + nm.M(8.0f) + nm.M(88.0f);
            if (max > measuredWidth) {
                measuredWidth = max;
            }
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(nm.M(8.0f) + measuredWidth > zlbVar.getMeasuredWidth() ? zlbVar.getMeasuredWidth() - nm.M(8.0f) : measuredWidth, nm.M(64.0f));
        layoutParams.setMargins(0, nm.M(5.0f), 0, nm.M(5.0f));
        ArrayList arrayList2 = (ArrayList) this.d;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            linearLayout.addView((agb) obj2, layoutParams);
        }
        TextView textView3 = new TextView(context);
        textView3.setTextColor(-1);
        textView3.setTypeface(nm.o());
        textView3.setText(fj6.M0(2131744190, null));
        textView3.setTextSize(1, 14.0f);
        linearLayout.addView(textView3, euh.k(0.0f, 73.0f, 0.0f, 0.0f, -2, -2));
        addView(linearLayout, euh.e(-1, -2, 17));
        BitmapDrawable bitmapDrawable = new BitmapDrawable(getContext().getResources(), nm.l2(12.0f, 10, zlbVar));
        bitmapDrawable.setColorFilter(new PorterDuffColorFilter(-587202560, PorterDuff.Mode.DST_OVER));
        imageView.setImageDrawable(bitmapDrawable);
        getViewTreeObserver().addOnGlobalLayoutListener(new zfb(this, textView3, zlbVar, textView2));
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
        ((ValueAnimator) this.e).addListener(new eza(this, (byte) 8));
        ((ValueAnimator) this.e).addUpdateListener(new f8a(this, (byte) 28));
        ((ValueAnimator) this.e).start();
        nm.i3((qwa) this.f, (((agb) ((ArrayList) this.d).get(this.c)).c.n() << 1) + 100);
    }

    public final void b() {
        ArrayList arrayList = (ArrayList) this.d;
        nm.r((qwa) this.f);
        ValueAnimator valueAnimator = (ValueAnimator) this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.e = null;
        }
        int i = this.b;
        if (i != -1) {
            agb agbVar = (agb) arrayList.get(i);
            ic9 ic9Var = agbVar.c;
            ic9Var.I(0);
            ic9Var.stop();
            agbVar.n = 0.0f;
            agbVar.invalidate();
        }
        agb agbVar2 = (agb) arrayList.get(this.c);
        ic9 ic9Var2 = agbVar2.c;
        ic9Var2.I(0);
        ic9Var2.stop();
        agbVar2.n = 0.0f;
        agbVar2.invalidate();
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
                int u0 = yle.u0(yle.b5, (ule) this.e);
                Paint paint = (Paint) this.d;
                if (paint.getShader() == null || this.b != u0 || this.c != getHeight()) {
                    this.b = u0;
                    this.c = getHeight();
                    int alpha = Color.alpha(u0);
                    paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, nm.M(24.0f), new int[]{so2.p(u0, 0), so2.p(u0, (alpha * 153) / 255), so2.p(u0, (alpha * 230) / 255), u0}, new float[]{0.0f, 0.45f, 0.8f, 1.0f}, Shader.TileMode.CLAMP));
                }
                paint.setAlpha((int) (((float[]) this.f)[0] * 255.0f));
                canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    public mo9(Context context, ule uleVar, float[] fArr) {
        super(context);
        this.e = uleVar;
        this.f = fArr;
        this.d = new Paint();
        setWillNotDraw(false);
    }
}
