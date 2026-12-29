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
public final class c4a extends View {
    public boolean H;
    public b4a I;
    public glb J;
    public Object K;
    public mre L;
    public String M;
    public final int[] N;
    public final int[] O;
    public boolean P;
    public final int a;
    public final bkb b;
    public dkb c;
    public final sn d;
    public final RectF e;
    public final RectF f;
    public final ImageReceiver h;
    public boolean n;
    public mie r;
    public mie s;
    private final Path w;
    public final Paint x;
    public final m61 y;

    public c4a(Activity activity, int i, bkb bkbVar) {
        super(activity);
        this.d = new sn(this, 0L, 320L, i63.h);
        this.e = new RectF();
        this.f = new RectF();
        this.h = new ImageReceiver(this);
        this.w = new Path();
        this.x = new Paint(1);
        this.y = new m61(this);
        this.N = new int[2];
        this.O = new int[2];
        this.a = i;
        this.b = bkbVar;
    }

    public final void a() {
        String r;
        b4a b4aVar = this.I;
        if (b4aVar == null) {
            return;
        }
        switch (b4aVar.b) {
            case 0:
                r = faf.r((k2d) b4aVar.c);
                break;
            default:
                r = ((bxb) b4aVar.c).title;
                break;
        }
        this.r = new mie(r, 16.0f, nm.o());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.I.a());
        if (spannableStringBuilder.toString().contains(">")) {
            spannableStringBuilder.clear();
            spannableStringBuilder.append((CharSequence) nm.I2(this.I.a(), false));
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.append((CharSequence) ">");
            to2 to2Var = new to2(2131232728, 0);
            to2Var.L = 1.25f;
            to2Var.M = 1.25f;
            spannableStringBuilder.setSpan(to2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        this.s = new mie(spannableStringBuilder, 14.0f, null);
        b4a b4aVar2 = this.I;
        byte b = b4aVar2.b;
        ImageReceiver imageReceiver = this.h;
        switch (b) {
            case 0:
                sd0 sd0Var = new sd0((ule) null);
                k2d k2dVar = (k2d) b4aVar2.c;
                sd0Var.p(k2dVar);
                imageReceiver.S(k2dVar, sd0Var, null);
                break;
            default:
                sd0 sd0Var2 = new sd0((ule) null);
                bxb bxbVar = (bxb) b4aVar2.c;
                sd0Var2.o(bxbVar);
                imageReceiver.S(bxbVar, sd0Var2, null);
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
        mie mieVar = this.r;
        if (mieVar != null && this.s != null && e > 0.0f) {
            mieVar.p = getWidth() * 0.7f;
            this.s.p = getWidth() * 0.7f;
            float M = nm.M(5.0f);
            float M2 = nm.M(10.0f);
            float M3 = nm.M(32.0f);
            float M4 = nm.M(2.0f);
            float M5 = nm.M(11.0f);
            float min = Math.min(nm.M(200.0f), getWidth() * 0.8f);
            if (this.n) {
                f = M5 + M3 + M5;
            } else {
                f = 0.0f;
            }
            float max = Math.max(min, Math.max(this.r.c, this.s.c) + f + M + nm.M(15.0f) + M);
            if (this.n) {
                f2 = M3;
            } else {
                f2 = 0.0f;
            }
            float max2 = Math.max(f2, this.s.h() + this.r.h() + M4) + M2 + M2;
            float V1 = nm.V1(0.6f, 1.0f, e) * this.y.a(0.05f);
            float M6 = (1.0f - e) * nm.M(15.0f);
            RectF rectF = this.e;
            rectF.set((getWidth() - max) / 2.0f, (getHeight() - max2) / 2.0f, (getWidth() + max) / 2.0f, (getHeight() + max2) / 2.0f);
            RectF rectF2 = this.f;
            rectF2.set(rectF);
            nm.j3(rectF2, V1, rectF2.centerX(), rectF2.centerY());
            rectF2.offset(0.0f, M6);
            int i = Build.VERSION.SDK_INT;
            Paint paint = this.x;
            if (i >= 29 && (obj = this.K) != null && this.J != null) {
                RenderNode h = pn0.h(obj);
                this.w.rewind();
                f4 = 2.0f;
                f3 = M;
                this.w.addRoundRect(rectF2, nm.M(12.0f), nm.M(12.0f), Path.Direction.CW);
                getLocationOnScreen(this.N);
                this.J.getLocationOnScreen(this.O);
                canvas.saveLayerAlpha(rectF2, (int) (255.0f * e), 31);
                canvas.clipPath(this.w);
                canvas.translate(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
                float max3 = Math.max(this.J.getWidth() / h.getWidth(), this.J.getHeight() / h.getHeight());
                canvas.scale(max3, max3);
                canvas.drawRenderNode(h);
                canvas.restore();
                paint.setColor(yle.q1(e, 1879048192));
                canvas.drawRoundRect(rectF2, nm.M(12.0f), nm.M(12.0f), paint);
            } else {
                f3 = M;
                f4 = 2.0f;
                paint.setColor(yle.q1(e, -587202560));
                canvas.drawRoundRect(rectF2, nm.M(12.0f), nm.M(12.0f), paint);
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
            mie mieVar2 = this.r;
            float f8 = rectF.left;
            if (this.n) {
                f5 = M5 + M3 + M5;
            } else {
                f5 = 0.0f;
            }
            mieVar2.c(f8 + f5 + f3, (mieVar2.h() / f4) + centerY, e, -1, canvas);
            mie mieVar3 = this.s;
            float f9 = rectF.left;
            if (this.n) {
                f6 = M3 + M5 + M5;
            }
            mieVar3.c(f9 + f6 + f3, (this.s.h() / f4) + this.r.h() + centerY + M4, e, yle.s(-16777216, -1610612737), canvas);
            canvas.restore();
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        dkb dkbVar;
        boolean z = this.H;
        m61 m61Var = this.y;
        if (z && this.I != null) {
            int action = motionEvent.getAction();
            RectF rectF = this.e;
            if (action == 0) {
                if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.P = true;
                    m61Var.c(true);
                }
            } else if (motionEvent.getAction() == 2) {
                if (m61Var.i && !rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                    m61Var.c(false);
                }
            } else if (motionEvent.getAction() == 1) {
                if (m61Var.i && (dkbVar = this.c) != null && this.I != null) {
                    dkbVar.a(new a4a(this, (byte) 1));
                }
                m61Var.c(false);
                this.P = false;
            } else if (motionEvent.getAction() == 3) {
                m61Var.c(false);
                this.P = false;
            }
            if (!this.P && !m61Var.i) {
                return false;
            }
            return true;
        }
        this.P = false;
        m61Var.c(false);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c4a.setLink(java.lang.String):void");
    }
}
