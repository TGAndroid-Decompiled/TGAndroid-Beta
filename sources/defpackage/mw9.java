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
public final class mw9 extends View {
    public boolean E;
    public lw9 F;
    public xdb G;
    public Object H;
    public i59 I;
    public String J;
    public final int[] K;
    public final int[] L;
    public boolean M;
    public final int a;
    public final tcb b;
    public vcb c;
    public final lm d;
    public final RectF e;
    public final RectF f;
    public final ImageReceiver h;
    public boolean n;
    public enb r;
    public enb s;
    private final Path w;
    public final Paint x;
    public final w41 y;

    public mw9(Activity activity, int i, tcb tcbVar) {
        super(activity);
        this.d = new lm(this, 0L, 320L, t43.h);
        this.e = new RectF();
        this.f = new RectF();
        this.h = new ImageReceiver(this);
        this.w = new Path();
        this.x = new Paint(1);
        this.y = new w41(this);
        this.K = new int[2];
        this.L = new int[2];
        this.a = i;
        this.b = tcbVar;
    }

    public final void a() {
        lw9 lw9Var = this.F;
        if (lw9Var == null) {
            return;
        }
        this.r = new enb(lw9Var.b(), 16.0f, gl.o());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.F.a());
        if (spannableStringBuilder.toString().contains(">")) {
            spannableStringBuilder.clear();
            spannableStringBuilder.append((CharSequence) gl.E2(this.F.a(), false));
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.append((CharSequence) ">");
            fn2 fn2Var = new fn2(2131232716, 0);
            fn2Var.I = 1.25f;
            fn2Var.J = 1.25f;
            spannableStringBuilder.setSpan(fn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        this.s = new enb(spannableStringBuilder, 14.0f, null);
        this.F.d(this.h);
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
        float d = this.d.d(this.E);
        enb enbVar = this.r;
        if (enbVar != null && this.s != null && d > 0.0f) {
            enbVar.p = getWidth() * 0.7f;
            this.s.p = getWidth() * 0.7f;
            float M = gl.M(5.0f);
            float M2 = gl.M(10.0f);
            float M3 = gl.M(32.0f);
            float M4 = gl.M(2.0f);
            float M5 = gl.M(11.0f);
            float min = Math.min(gl.M(200.0f), getWidth() * 0.8f);
            if (this.n) {
                f = M5 + M3 + M5;
            } else {
                f = 0.0f;
            }
            float max = Math.max(min, Math.max(this.r.c, this.s.c) + f + M + gl.M(15.0f) + M);
            if (this.n) {
                f2 = M3;
            } else {
                f2 = 0.0f;
            }
            float max2 = Math.max(f2, this.s.h() + this.r.h() + M4) + M2 + M2;
            float S1 = gl.S1(0.6f, 1.0f, d) * this.y.a(0.05f);
            float M6 = (1.0f - d) * gl.M(15.0f);
            RectF rectF = this.e;
            rectF.set((getWidth() - max) / 2.0f, (getHeight() - max2) / 2.0f, (getWidth() + max) / 2.0f, (getHeight() + max2) / 2.0f);
            RectF rectF2 = this.f;
            rectF2.set(rectF);
            gl.f3(rectF2, S1, rectF2.centerX(), rectF2.centerY());
            rectF2.offset(0.0f, M6);
            int i = Build.VERSION.SDK_INT;
            Paint paint = this.x;
            if (i >= 29 && (obj = this.H) != null && this.G != null) {
                RenderNode f6 = rm0.f(obj);
                this.w.rewind();
                f4 = 2.0f;
                f3 = M;
                this.w.addRoundRect(rectF2, gl.M(12.0f), gl.M(12.0f), Path.Direction.CW);
                getLocationOnScreen(this.K);
                this.G.getLocationOnScreen(this.L);
                canvas.saveLayerAlpha(rectF2, (int) (255.0f * d), 31);
                canvas.clipPath(this.w);
                canvas.translate(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
                float max3 = Math.max(this.G.getWidth() / f6.getWidth(), this.G.getHeight() / f6.getHeight());
                canvas.scale(max3, max3);
                canvas.drawRenderNode(f6);
                canvas.restore();
                paint.setColor(pqb.p1(d, 1879048192));
                canvas.drawRoundRect(rectF2, gl.M(12.0f), gl.M(12.0f), paint);
            } else {
                f3 = M;
                f4 = 2.0f;
                paint.setColor(pqb.p1(d, -587202560));
                canvas.drawRoundRect(rectF2, gl.M(12.0f), gl.M(12.0f), paint);
            }
            canvas.save();
            float f7 = 0.0f;
            canvas.translate(0.0f, M6);
            canvas.scale(S1, S1, rectF.centerX(), rectF.centerY());
            if (this.n) {
                float f8 = M3 / f4;
                ImageReceiver imageReceiver = this.h;
                imageReceiver.q0((int) f8);
                imageReceiver.i0(rectF.left + f3 + M5, rectF.centerY() - f8, M3, M3);
                imageReceiver.setAlpha(d);
                imageReceiver.h(canvas, null);
            }
            float centerY = rectF.centerY() - ((this.s.h() + (this.r.h() + M4)) / f4);
            enb enbVar2 = this.r;
            float f9 = rectF.left;
            if (this.n) {
                f5 = M5 + M3 + M5;
            } else {
                f5 = 0.0f;
            }
            enbVar2.c(f9 + f5 + f3, (enbVar2.h() / f4) + centerY, d, -1, canvas);
            enb enbVar3 = this.s;
            float f10 = rectF.left;
            if (this.n) {
                f7 = M3 + M5 + M5;
            }
            enbVar3.c(f10 + f7 + f3, (this.s.h() / f4) + this.r.h() + centerY + M4, d, pqb.v(-16777216, -1610612737), canvas);
            canvas.restore();
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        vcb vcbVar;
        boolean z = this.E;
        w41 w41Var = this.y;
        if (z && this.F != null) {
            int action = motionEvent.getAction();
            RectF rectF = this.e;
            if (action == 0) {
                if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.M = true;
                    w41Var.c(true);
                }
            } else if (motionEvent.getAction() == 2) {
                if (w41Var.i && !rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                    w41Var.c(false);
                }
            } else if (motionEvent.getAction() == 1) {
                if (w41Var.i && (vcbVar = this.c) != null && this.F != null) {
                    vcbVar.a(new iw9(this, (byte) 1));
                }
                w41Var.c(false);
                this.M = false;
            } else if (motionEvent.getAction() == 3) {
                w41Var.c(false);
                this.M = false;
            }
            if (!this.M && !w41Var.i) {
                return false;
            }
            return true;
        }
        this.M = false;
        w41Var.c(false);
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.h.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h.K();
    }

    public void setLink(java.lang.String r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mw9.setLink(java.lang.String):void");
    }
}
