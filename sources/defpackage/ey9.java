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
public final class ey9 extends View {
    public boolean H;
    public dy9 I;
    public ceb J;
    public Object K;
    public i0f L;
    public String M;
    public final int[] N;
    public final int[] O;
    public boolean P;
    public final int a;
    public final xcb b;
    public ycb c;
    public final un d;
    public final RectF e;
    public final RectF f;
    public final ImageReceiver h;
    public boolean n;
    public ore r;
    public ore s;
    private final Path w;
    public final Paint x;
    public final a61 y;

    public ey9(Activity activity, int i, xcb xcbVar) {
        super(activity);
        this.d = new un(this, 0L, 320L, t43.h);
        this.e = new RectF();
        this.f = new RectF();
        this.h = new ImageReceiver(this);
        this.w = new Path();
        this.x = new Paint(1);
        this.y = new a61(this);
        this.N = new int[2];
        this.O = new int[2];
        this.a = i;
        this.b = xcbVar;
    }

    public final void a() {
        String r;
        dy9 dy9Var = this.I;
        if (dy9Var == null) {
            return;
        }
        switch (dy9Var.b) {
            case 0:
                r = iif.r((s8d) dy9Var.c);
                break;
            default:
                r = ((iqb) dy9Var.c).title;
                break;
        }
        this.r = new ore(r, 16.0f, pm.o());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.I.a());
        if (spannableStringBuilder.toString().contains(">")) {
            spannableStringBuilder.clear();
            spannableStringBuilder.append((CharSequence) pm.I2(this.I.a(), false));
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.append((CharSequence) ">");
            fn2 fn2Var = new fn2(2131232728, 0);
            fn2Var.L = 1.25f;
            fn2Var.M = 1.25f;
            spannableStringBuilder.setSpan(fn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        this.s = new ore(spannableStringBuilder, 14.0f, null);
        dy9 dy9Var2 = this.I;
        byte b = dy9Var2.b;
        ImageReceiver imageReceiver = this.h;
        switch (b) {
            case 0:
                nd0 nd0Var = new nd0((wue) null);
                s8d s8dVar = (s8d) dy9Var2.c;
                nd0Var.p(s8dVar);
                imageReceiver.S(s8dVar, nd0Var, null);
                break;
            default:
                nd0 nd0Var2 = new nd0((wue) null);
                iqb iqbVar = (iqb) dy9Var2.c;
                nd0Var2.o(iqbVar);
                imageReceiver.S(iqbVar, nd0Var2, null);
                break;
        }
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
        float e = this.d.e(this.H);
        ore oreVar = this.r;
        if (oreVar != null && this.s != null && e > 0.0f) {
            oreVar.p = getWidth() * 0.7f;
            this.s.p = getWidth() * 0.7f;
            float M = pm.M(5.0f);
            float M2 = pm.M(10.0f);
            float M3 = pm.M(32.0f);
            float M4 = pm.M(2.0f);
            float M5 = pm.M(11.0f);
            float min = Math.min(pm.M(200.0f), getWidth() * 0.8f);
            if (this.n) {
                f = M5 + M3 + M5;
            } else {
                f = 0.0f;
            }
            float max = Math.max(min, Math.max(this.r.c, this.s.c) + f + M + pm.M(15.0f) + M);
            if (this.n) {
                f2 = M3;
            } else {
                f2 = 0.0f;
            }
            float max2 = Math.max(f2, this.s.h() + this.r.h() + M4) + M2 + M2;
            float V1 = pm.V1(0.6f, 1.0f, e) * this.y.a(0.05f);
            float M6 = (1.0f - e) * pm.M(15.0f);
            RectF rectF = this.e;
            rectF.set((getWidth() - max) / 2.0f, (getHeight() - max2) / 2.0f, (getWidth() + max) / 2.0f, (getHeight() + max2) / 2.0f);
            RectF rectF2 = this.f;
            rectF2.set(rectF);
            pm.j3(rectF2, V1, rectF2.centerX(), rectF2.centerY());
            rectF2.offset(0.0f, M6);
            int i = Build.VERSION.SDK_INT;
            Paint paint = this.x;
            if (i >= 29 && (obj = this.K) != null && this.J != null) {
                RenderNode h = jn0.h(obj);
                this.w.rewind();
                f4 = 2.0f;
                f3 = M;
                this.w.addRoundRect(rectF2, pm.M(12.0f), pm.M(12.0f), Path.Direction.CW);
                getLocationOnScreen(this.N);
                this.J.getLocationOnScreen(this.O);
                canvas.saveLayerAlpha(rectF2, (int) (255.0f * e), 31);
                canvas.clipPath(this.w);
                canvas.translate(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
                float max3 = Math.max(this.J.getWidth() / h.getWidth(), this.J.getHeight() / h.getHeight());
                canvas.scale(max3, max3);
                canvas.drawRenderNode(h);
                canvas.restore();
                paint.setColor(ave.q1(e, 1879048192));
                canvas.drawRoundRect(rectF2, pm.M(12.0f), pm.M(12.0f), paint);
            } else {
                f3 = M;
                f4 = 2.0f;
                paint.setColor(ave.q1(e, -587202560));
                canvas.drawRoundRect(rectF2, pm.M(12.0f), pm.M(12.0f), paint);
            }
            canvas.save();
            float f6 = 0.0f;
            canvas.translate(0.0f, M6);
            canvas.scale(V1, V1, rectF.centerX(), rectF.centerY());
            if (this.n) {
                float f7 = M3 / f4;
                ImageReceiver imageReceiver = this.h;
                imageReceiver.o0((int) f7);
                imageReceiver.g0(rectF.left + f3 + M5, rectF.centerY() - f7, M3, M3);
                imageReceiver.setAlpha(e);
                imageReceiver.g(canvas);
            }
            float centerY = rectF.centerY() - ((this.s.h() + (this.r.h() + M4)) / f4);
            ore oreVar2 = this.r;
            float f8 = rectF.left;
            if (this.n) {
                f5 = M5 + M3 + M5;
            } else {
                f5 = 0.0f;
            }
            oreVar2.c(f8 + f5 + f3, (oreVar2.h() / f4) + centerY, e, -1, canvas);
            ore oreVar3 = this.s;
            float f9 = rectF.left;
            if (this.n) {
                f6 = M3 + M5 + M5;
            }
            oreVar3.c(f9 + f6 + f3, (this.s.h() / f4) + this.r.h() + centerY + M4, e, ave.s(-16777216, -1610612737), canvas);
            canvas.restore();
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ycb ycbVar;
        boolean z = this.H;
        a61 a61Var = this.y;
        if (z && this.I != null) {
            int action = motionEvent.getAction();
            RectF rectF = this.e;
            if (action == 0) {
                if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.P = true;
                    a61Var.c(true);
                }
            } else if (motionEvent.getAction() == 2) {
                if (a61Var.i && !rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                    a61Var.c(false);
                }
            } else if (motionEvent.getAction() == 1) {
                if (a61Var.i && (ycbVar = this.c) != null && this.I != null) {
                    ycbVar.a(new cy9(this, (byte) 1));
                }
                a61Var.c(false);
                this.P = false;
            } else if (motionEvent.getAction() == 3) {
                a61Var.c(false);
                this.P = false;
            }
            if (!this.P && !a61Var.i) {
                return false;
            }
            return true;
        }
        this.P = false;
        a61Var.c(false);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ey9.setLink(java.lang.String):void");
    }
}
