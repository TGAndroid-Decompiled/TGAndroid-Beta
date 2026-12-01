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
public final class mj9 extends FrameLayout {
    public final byte a = 1;
    public int b;
    public int c;
    public final Object d;
    public Object e;
    public final Object f;

    public mj9(Context context, bhb bhbVar) {
        super(context);
        this.b = -1;
        int i = 0;
        this.c = 0;
        this.f = new hoa(this, (byte) 27);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        addView(imageView, -1, -1);
        View view = new View(context);
        view.setBackgroundColor(1677721600);
        addView(view, -1, -1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, gl.M(48.0f), 0, gl.M(48.0f));
        linearLayout.setGravity(1);
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setTypeface(gl.o());
        textView.setText(ve6.M0(2131744412, null));
        textView.setTextSize(1, 20.0f);
        linearLayout.addView(textView, uxe.o(-2, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextColor(-1761607681);
        textView2.setText(ve6.M0(2131744409, null));
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        linearLayout.addView(textView2, uxe.k(68.0f, 8.0f, 68.0f, 36.0f, -2, -2));
        ArrayList arrayList = new ArrayList(4);
        this.d = arrayList;
        arrayList.add(new gbb(context, 2131624229, ve6.M0(2131744416, null), ve6.M0(2131744415, null)));
        arrayList.add(new gbb(context, 2131624231, ve6.M0(2131744411, null), ve6.M0(2131744410, null)));
        arrayList.add(new gbb(context, 2131624228, ve6.M0(2131744418, null), ve6.M0(2131744417, null)));
        arrayList.add(new gbb(context, 2131624230, ve6.M0(2131744414, null), ve6.M0(2131744413, null)));
        int measuredWidth = bhbVar.getMeasuredWidth() - gl.M(100.0f);
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            gbb gbbVar = (gbb) obj;
            TextPaint textPaint = gbbVar.e;
            String str = gbbVar.a;
            int length = str.length();
            Rect rect = gbbVar.r;
            textPaint.getTextBounds(str, 0, length, rect);
            int width = rect.width();
            TextPaint textPaint2 = gbbVar.f;
            String str2 = gbbVar.b;
            textPaint2.getTextBounds(str2, 0, str2.length(), rect);
            int max = Math.max(width, rect.width()) + gl.M(8.0f) + gl.M(88.0f);
            if (max > measuredWidth) {
                measuredWidth = max;
            }
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(gl.M(8.0f) + measuredWidth > bhbVar.getMeasuredWidth() ? bhbVar.getMeasuredWidth() - gl.M(8.0f) : measuredWidth, gl.M(64.0f));
        layoutParams.setMargins(0, gl.M(5.0f), 0, gl.M(5.0f));
        ArrayList arrayList2 = (ArrayList) this.d;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            linearLayout.addView((gbb) obj2, layoutParams);
        }
        TextView textView3 = new TextView(context);
        textView3.setTextColor(-1);
        textView3.setTypeface(gl.o());
        textView3.setText(ve6.M0(2131744419, null));
        textView3.setTextSize(1, 14.0f);
        linearLayout.addView(textView3, uxe.k(0.0f, 73.0f, 0.0f, 0.0f, -2, -2));
        addView(linearLayout, uxe.e(-1, -2, 17));
        BitmapDrawable bitmapDrawable = new BitmapDrawable(getContext().getResources(), gl.i2(12.0f, 10, bhbVar));
        bitmapDrawable.setColorFilter(new PorterDuffColorFilter(-587202560, PorterDuff.Mode.DST_OVER));
        imageView.setImageDrawable(bitmapDrawable);
        getViewTreeObserver().addOnGlobalLayoutListener(new fbb(this, textView3, bhbVar, textView2));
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
        ((ValueAnimator) this.e).addListener(new ya9(this, (byte) 27));
        ((ValueAnimator) this.e).addUpdateListener(new mia(this, (byte) 18));
        ((ValueAnimator) this.e).start();
        gl.e3((hoa) this.f, (((gbb) ((ArrayList) this.d).get(this.c)).c.m() << 1) + 100);
    }

    public final void b() {
        ArrayList arrayList = (ArrayList) this.d;
        gl.r((hoa) this.f);
        ValueAnimator valueAnimator = (ValueAnimator) this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.e = null;
        }
        int i = this.b;
        if (i != -1) {
            gbb gbbVar = (gbb) arrayList.get(i);
            r69 r69Var = gbbVar.c;
            r69Var.H(0);
            r69Var.stop();
            gbbVar.n = 0.0f;
            gbbVar.invalidate();
        }
        gbb gbbVar2 = (gbb) arrayList.get(this.c);
        r69 r69Var2 = gbbVar2.c;
        r69Var2.H(0);
        r69Var2.stop();
        gbbVar2.n = 0.0f;
        gbbVar2.invalidate();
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
                int v0 = ctb.v0(ctb.h5, (ysb) this.e);
                Paint paint = (Paint) this.d;
                if (paint.getShader() == null || this.b != v0 || this.c != getHeight()) {
                    this.b = v0;
                    this.c = getHeight();
                    int alpha = Color.alpha(v0);
                    paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, gl.M(24.0f), new int[]{yn2.o(v0, 0), yn2.o(v0, (alpha * 153) / 255), yn2.o(v0, (alpha * 230) / 255), v0}, new float[]{0.0f, 0.45f, 0.8f, 1.0f}, Shader.TileMode.CLAMP));
                }
                paint.setAlpha((int) (((float[]) this.f)[0] * 255.0f));
                canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    public mj9(Context context, ysb ysbVar, float[] fArr) {
        super(context);
        this.e = ysbVar;
        this.f = fArr;
        this.d = new Paint();
        setWillNotDraw(false);
    }
}
