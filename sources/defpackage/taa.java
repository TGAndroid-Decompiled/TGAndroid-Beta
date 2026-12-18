package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class taa extends View {
    public boolean H;
    public saa I;
    public ftb J;
    public Object K;
    public xac L;
    public String M;
    public final int[] N;
    public final int[] O;
    public boolean P;
    public final int a;
    public final zrb b;
    public asb c;
    public final hn d;
    public final RectF e;
    public final RectF f;
    public final ImageReceiver h;
    public boolean n;
    public y2c r;
    public y2c s;
    private final Path w;
    public final Paint x;
    public final v61 y;

    public taa(Activity activity, int i, zrb zrbVar) {
        super(activity);
        this.d = new hn(this, 0L, 320L, i83.h);
        this.e = new RectF();
        this.f = new RectF();
        this.h = new ImageReceiver(this);
        this.w = new Path();
        this.x = new Paint(1);
        this.y = new v61(this);
        this.N = new int[2];
        this.O = new int[2];
        this.a = i;
        this.b = zrbVar;
    }

    public final void a() {
        saa saaVar = this.I;
        if (saaVar == null) {
            return;
        }
        this.r = new y2c(saaVar.b(), 16.0f, cm.o());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.I.a());
        if (spannableStringBuilder.toString().contains(">")) {
            spannableStringBuilder.clear();
            spannableStringBuilder.append((CharSequence) cm.G2(this.I.a(), false));
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.append((CharSequence) ">");
            mq2 mq2Var = new mq2(2131232727, 0);
            mq2Var.L = 1.25f;
            mq2Var.M = 1.25f;
            spannableStringBuilder.setSpan(mq2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        this.s = new y2c(spannableStringBuilder, 14.0f, null);
        this.I.d(this.h);
        this.n = true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        Object obj;
        int[] iArr;
        int[] iArr2;
        float d = this.d.d(this.H);
        y2c y2cVar = this.r;
        if (y2cVar != null && this.s != null && d > 0.0f) {
            y2cVar.p = getWidth() * 0.7f;
            this.s.p = getWidth() * 0.7f;
            float M = cm.M(5.0f);
            float M2 = cm.M(10.0f);
            float M3 = cm.M(32.0f);
            float M4 = cm.M(2.0f);
            float M5 = cm.M(11.0f);
            float min = Math.min(cm.M(200.0f), getWidth() * 0.8f);
            if (this.n) {
                f = M5 + M3 + M5;
            } else {
                f = 0.0f;
            }
            float max = Math.max(min, Math.max(this.r.c, this.s.c) + f + M + cm.M(15.0f) + M);
            if (this.n) {
                f2 = M3;
            } else {
                f2 = 0.0f;
            }
            float max2 = Math.max(f2, this.s.h() + this.r.h() + M4) + M2 + M2;
            float U1 = cm.U1(0.6f, 1.0f, d) * this.y.a(0.05f);
            float M6 = (1.0f - d) * cm.M(15.0f);
            RectF rectF = this.e;
            rectF.set((getWidth() - max) / 2.0f, (getHeight() - max2) / 2.0f, (getWidth() + max) / 2.0f, (getHeight() + max2) / 2.0f);
            RectF rectF2 = this.f;
            rectF2.set(rectF);
            cm.h3(rectF2, U1, rectF2.centerX(), rectF2.centerY());
            rectF2.offset(0.0f, M6);
            int i = Build.VERSION.SDK_INT;
            Paint paint = this.x;
            if (i >= 29 && (obj = this.K) != null && this.J != null) {
                RenderNode f6 = pn0.f(obj);
                this.w.rewind();
                f4 = 2.0f;
                f3 = M;
                this.w.addRoundRect(rectF2, cm.M(12.0f), cm.M(12.0f), Path.Direction.CW);
                getLocationOnScreen(this.N);
                this.J.getLocationOnScreen(this.O);
                canvas.saveLayerAlpha(rectF2, (int) (255.0f * d), 31);
                canvas.clipPath(this.w);
                canvas.translate(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
                float max3 = Math.max(this.J.getWidth() / f6.getWidth(), this.J.getHeight() / f6.getHeight());
                canvas.scale(max3, max3);
                canvas.drawRenderNode(f6);
                canvas.restore();
                paint.setColor(j6c.p1(d, 1879048192));
                canvas.drawRoundRect(rectF2, cm.M(12.0f), cm.M(12.0f), paint);
            } else {
                f3 = M;
                f4 = 2.0f;
                paint.setColor(j6c.p1(d, -587202560));
                canvas.drawRoundRect(rectF2, cm.M(12.0f), cm.M(12.0f), paint);
            }
            canvas.save();
            float f7 = 0.0f;
            canvas.translate(0.0f, M6);
            canvas.scale(U1, U1, rectF.centerX(), rectF.centerY());
            if (this.n) {
                float f8 = M3 / f4;
                ImageReceiver imageReceiver = this.h;
                imageReceiver.p0((int) f8);
                imageReceiver.h0(rectF.left + f3 + M5, rectF.centerY() - f8, M3, M3);
                imageReceiver.setAlpha(d);
                imageReceiver.g(canvas);
            }
            float centerY = rectF.centerY() - ((this.s.h() + (this.r.h() + M4)) / f4);
            y2c y2cVar2 = this.r;
            float f9 = rectF.left;
            if (this.n) {
                f5 = M5 + M3 + M5;
            } else {
                f5 = 0.0f;
            }
            y2cVar2.c(f9 + f5 + f3, (y2cVar2.h() / f4) + centerY, d, -1, canvas);
            y2c y2cVar3 = this.s;
            float f10 = rectF.left;
            if (this.n) {
                f7 = M3 + M5 + M5;
            }
            y2cVar3.c(f10 + f7 + f3, (this.s.h() / f4) + this.r.h() + centerY + M4, d, j6c.s(-16777216, -1610612737), canvas);
            canvas.restore();
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        asb asbVar;
        boolean z = this.H;
        v61 v61Var = this.y;
        if (z && this.I != null) {
            int action = motionEvent.getAction();
            RectF rectF = this.e;
            if (action == 0) {
                if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.P = true;
                    v61Var.c(true);
                }
            } else if (motionEvent.getAction() == 2) {
                if (v61Var.i && !rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                    v61Var.c(false);
                }
            } else if (motionEvent.getAction() == 1) {
                if (v61Var.i && (asbVar = this.c) != null && this.I != null) {
                    asbVar.a(new paa(this, (byte) 1));
                }
                v61Var.c(false);
                this.P = false;
            } else if (motionEvent.getAction() == 3) {
                v61Var.c(false);
                this.P = false;
            }
            if (!this.P && !v61Var.i) {
                return false;
            }
            return true;
        }
        this.P = false;
        v61Var.c(false);
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.h.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h.J();
    }

    public void setLink(java.lang.String r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.taa.setLink(java.lang.String):void");
    }
}
