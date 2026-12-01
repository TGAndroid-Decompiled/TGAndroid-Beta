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
public final class ty9 extends View {
    public boolean E;
    public sy9 F;
    public fgb G;
    public Object H;
    public n79 I;
    public String J;
    public final int[] K;
    public final int[] L;
    public boolean M;
    public final int a;
    public final afb b;
    public cfb c;
    public final lm d;
    public final RectF e;
    public final RectF f;
    public final ImageReceiver h;
    public boolean n;
    public ppb r;
    public ppb s;
    private final Path w;
    public final Paint x;
    public final h51 y;

    public ty9(Activity activity, int i, afb afbVar) {
        super(activity);
        this.d = new lm(this, 0L, 320L, q53.h);
        this.e = new RectF();
        this.f = new RectF();
        this.h = new ImageReceiver(this);
        this.w = new Path();
        this.x = new Paint(1);
        this.y = new h51(this);
        this.K = new int[2];
        this.L = new int[2];
        this.a = i;
        this.b = afbVar;
    }

    public final void a() {
        sy9 sy9Var = this.F;
        if (sy9Var == null) {
            return;
        }
        this.r = new ppb(sy9Var.b(), 16.0f, gl.o());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.F.a());
        if (spannableStringBuilder.toString().contains(">")) {
            spannableStringBuilder.clear();
            spannableStringBuilder.append((CharSequence) gl.E2(this.F.a(), false));
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.append((CharSequence) ">");
            zn2 zn2Var = new zn2(2131232716, 0);
            zn2Var.I = 1.25f;
            zn2Var.J = 1.25f;
            spannableStringBuilder.setSpan(zn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        this.s = new ppb(spannableStringBuilder, 14.0f, null);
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
        ppb ppbVar = this.r;
        if (ppbVar != null && this.s != null && d > 0.0f) {
            ppbVar.p = getWidth() * 0.7f;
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
                RenderNode h = cn0.h(obj);
                this.w.rewind();
                f4 = 2.0f;
                f3 = M;
                this.w.addRoundRect(rectF2, gl.M(12.0f), gl.M(12.0f), Path.Direction.CW);
                getLocationOnScreen(this.K);
                this.G.getLocationOnScreen(this.L);
                canvas.saveLayerAlpha(rectF2, (int) (255.0f * d), 31);
                canvas.clipPath(this.w);
                canvas.translate(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
                float max3 = Math.max(this.G.getWidth() / h.getWidth(), this.G.getHeight() / h.getHeight());
                canvas.scale(max3, max3);
                canvas.drawRenderNode(h);
                canvas.restore();
                paint.setColor(zsb.p1(d, 1879048192));
                canvas.drawRoundRect(rectF2, gl.M(12.0f), gl.M(12.0f), paint);
            } else {
                f3 = M;
                f4 = 2.0f;
                paint.setColor(zsb.p1(d, -587202560));
                canvas.drawRoundRect(rectF2, gl.M(12.0f), gl.M(12.0f), paint);
            }
            canvas.save();
            float f6 = 0.0f;
            canvas.translate(0.0f, M6);
            canvas.scale(S1, S1, rectF.centerX(), rectF.centerY());
            if (this.n) {
                float f7 = M3 / f4;
                ImageReceiver imageReceiver = this.h;
                imageReceiver.q0((int) f7);
                imageReceiver.i0(rectF.left + f3 + M5, rectF.centerY() - f7, M3, M3);
                imageReceiver.setAlpha(d);
                imageReceiver.h(canvas, null);
            }
            float centerY = rectF.centerY() - ((this.s.h() + (this.r.h() + M4)) / f4);
            ppb ppbVar2 = this.r;
            float f8 = rectF.left;
            if (this.n) {
                f5 = M5 + M3 + M5;
            } else {
                f5 = 0.0f;
            }
            ppbVar2.c(f8 + f5 + f3, (ppbVar2.h() / f4) + centerY, d, -1, canvas);
            ppb ppbVar3 = this.s;
            float f9 = rectF.left;
            if (this.n) {
                f6 = M3 + M5 + M5;
            }
            ppbVar3.c(f9 + f6 + f3, (this.s.h() / f4) + this.r.h() + centerY + M4, d, zsb.v(-16777216, -1610612737), canvas);
            canvas.restore();
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        cfb cfbVar;
        boolean z = this.E;
        h51 h51Var = this.y;
        if (z && this.F != null) {
            int action = motionEvent.getAction();
            RectF rectF = this.e;
            if (action == 0) {
                if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.M = true;
                    h51Var.c(true);
                }
            } else if (motionEvent.getAction() == 2) {
                if (h51Var.i && !rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                    h51Var.c(false);
                }
            } else if (motionEvent.getAction() == 1) {
                if (h51Var.i && (cfbVar = this.c) != null && this.F != null) {
                    cfbVar.a(new py9(this, (byte) 1));
                }
                h51Var.c(false);
                this.M = false;
            } else if (motionEvent.getAction() == 3) {
                h51Var.c(false);
                this.M = false;
            }
            if (!this.M && !h51Var.i) {
                return false;
            }
            return true;
        }
        this.M = false;
        h51Var.c(false);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ty9.setLink(java.lang.String):void");
    }
}
