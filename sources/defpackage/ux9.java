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
public final class ux9 extends View {
    public boolean E;
    public tx9 F;
    public efb G;
    public Object H;
    public o69 I;
    public String J;
    public final int[] K;
    public final int[] L;
    public boolean M;
    public final int a;
    public final zdb b;
    public aeb c;
    public final mm d;
    public final RectF e;
    public final RectF f;
    public final ImageReceiver h;
    public boolean n;
    public mob r;
    public mob s;
    private final Path w;
    public final Paint x;
    public final w41 y;

    public ux9(Activity activity, int i, zdb zdbVar) {
        super(activity);
        this.d = new mm(this, 0L, 320L, v43.h);
        this.e = new RectF();
        this.f = new RectF();
        this.h = new ImageReceiver(this);
        this.w = new Path();
        this.x = new Paint(1);
        this.y = new w41(this);
        this.K = new int[2];
        this.L = new int[2];
        this.a = i;
        this.b = zdbVar;
    }

    public final void a() {
        tx9 tx9Var = this.F;
        if (tx9Var == null) {
            return;
        }
        this.r = new mob(tx9Var.b(), 16.0f, hl.o());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.F.a());
        if (spannableStringBuilder.toString().contains(">")) {
            spannableStringBuilder.clear();
            spannableStringBuilder.append((CharSequence) hl.E2(this.F.a(), false));
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.append((CharSequence) ">");
            gn2 gn2Var = new gn2(2131232716, 0);
            gn2Var.I = 1.25f;
            gn2Var.J = 1.25f;
            spannableStringBuilder.setSpan(gn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        this.s = new mob(spannableStringBuilder, 14.0f, null);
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
        mob mobVar = this.r;
        if (mobVar != null && this.s != null && d > 0.0f) {
            mobVar.p = getWidth() * 0.7f;
            this.s.p = getWidth() * 0.7f;
            float M = hl.M(5.0f);
            float M2 = hl.M(10.0f);
            float M3 = hl.M(32.0f);
            float M4 = hl.M(2.0f);
            float M5 = hl.M(11.0f);
            float min = Math.min(hl.M(200.0f), getWidth() * 0.8f);
            if (this.n) {
                f = M5 + M3 + M5;
            } else {
                f = 0.0f;
            }
            float max = Math.max(min, Math.max(this.r.c, this.s.c) + f + M + hl.M(15.0f) + M);
            if (this.n) {
                f2 = M3;
            } else {
                f2 = 0.0f;
            }
            float max2 = Math.max(f2, this.s.h() + this.r.h() + M4) + M2 + M2;
            float S1 = hl.S1(0.6f, 1.0f, d) * this.y.a(0.05f);
            float M6 = (1.0f - d) * hl.M(15.0f);
            RectF rectF = this.e;
            rectF.set((getWidth() - max) / 2.0f, (getHeight() - max2) / 2.0f, (getWidth() + max) / 2.0f, (getHeight() + max2) / 2.0f);
            RectF rectF2 = this.f;
            rectF2.set(rectF);
            hl.f3(rectF2, S1, rectF2.centerX(), rectF2.centerY());
            rectF2.offset(0.0f, M6);
            int i = Build.VERSION.SDK_INT;
            Paint paint = this.x;
            if (i >= 29 && (obj = this.H) != null && this.G != null) {
                RenderNode g = rm0.g(obj);
                this.w.rewind();
                f4 = 2.0f;
                f3 = M;
                this.w.addRoundRect(rectF2, hl.M(12.0f), hl.M(12.0f), Path.Direction.CW);
                getLocationOnScreen(this.K);
                this.G.getLocationOnScreen(this.L);
                canvas.saveLayerAlpha(rectF2, (int) (255.0f * d), 31);
                canvas.clipPath(this.w);
                canvas.translate(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
                float max3 = Math.max(this.G.getWidth() / g.getWidth(), this.G.getHeight() / g.getHeight());
                canvas.scale(max3, max3);
                canvas.drawRenderNode(g);
                canvas.restore();
                paint.setColor(xrb.p1(d, 1879048192));
                canvas.drawRoundRect(rectF2, hl.M(12.0f), hl.M(12.0f), paint);
            } else {
                f3 = M;
                f4 = 2.0f;
                paint.setColor(xrb.p1(d, -587202560));
                canvas.drawRoundRect(rectF2, hl.M(12.0f), hl.M(12.0f), paint);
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
            mob mobVar2 = this.r;
            float f8 = rectF.left;
            if (this.n) {
                f5 = M5 + M3 + M5;
            } else {
                f5 = 0.0f;
            }
            mobVar2.c(f8 + f5 + f3, (mobVar2.h() / f4) + centerY, d, -1, canvas);
            mob mobVar3 = this.s;
            float f9 = rectF.left;
            if (this.n) {
                f6 = M3 + M5 + M5;
            }
            mobVar3.c(f9 + f6 + f3, (this.s.h() / f4) + this.r.h() + centerY + M4, d, xrb.v(-16777216, -1610612737), canvas);
            canvas.restore();
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        aeb aebVar;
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
                if (w41Var.i && (aebVar = this.c) != null && this.F != null) {
                    aebVar.a(new qx9(this, (byte) 1));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ux9.setLink(java.lang.String):void");
    }
}
