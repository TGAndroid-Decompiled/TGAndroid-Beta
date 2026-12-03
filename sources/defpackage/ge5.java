package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.webrtc.RendererCommon;
public final class ge5 extends FrameLayout implements mf5 {
    public ie7 A0;
    public int B0;
    public int C0;
    public int D0;
    public final Paint E;
    public ValueAnimator E0;
    public boolean F;
    public int F0;
    public final me2 G;
    public int G0;
    public final fd5 H;
    public ValueAnimator H0;
    public boolean I;
    public boolean I0;
    public float J;
    public final FrameLayout K;
    public final int L;
    public final ura M;
    public int N;
    public final dy0 O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public float S;
    public final Paint T;
    public final o79 U;
    public final ImageView V;
    public boolean W;
    public final ce5 a;
    public float a0;
    public boolean b;
    public final fe5 b0;
    public md5 c;
    public ValueAnimator c0;
    public kd5 d;
    public boolean d0;
    public md5 e;
    public float e0;
    public boolean f;
    public float f0;
    public float g0;
    public boolean h;
    public float h0;
    public float i0;
    public boolean j0;
    public float k0;
    public final ImageReceiver l0;
    public final ArrayList m0;
    public boolean n;
    public nf5 n0;
    public boolean o0;
    public float p0;
    public Bitmap q0;
    public boolean r;
    public Paint r0;
    public boolean s;
    public boolean s0;
    public float t0;
    public final c63 u0;
    public final Drawable v0;
    public boolean w;
    public float w0;
    public ne2 x;
    public ImageView x0;
    public final if5 y;
    public boolean y0;
    public final Rect z0;

    public ge5(if5 if5Var, me2 me2Var, fd5 fd5Var) {
        super(if5Var.getContext());
        this.E = new Paint(1);
        Paint paint = new Paint(1);
        this.T = paint;
        this.a0 = 1.0f;
        this.l0 = new ImageReceiver(null);
        this.m0 = new ArrayList();
        this.z0 = new Rect();
        this.G = me2Var;
        int i = fd5Var.a;
        this.L = i;
        c63 c63Var = new c63(if5Var.getContext(), 2131230929, -1);
        this.u0 = c63Var;
        c63Var.a(true, false);
        c63Var.i = -pl.M(4.0f);
        c63Var.j = pl.M(6.0f);
        c63Var.k = pl.M(6.0f);
        c63Var.invalidateSelf();
        float O = pl.O(3.4f);
        c63Var.c.setStrokeWidth(O);
        c63Var.d.setStrokeWidth(O * 1.47f);
        this.v0 = if5Var.getContext().getResources().getDrawable(2131232699).mutate();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(pl.o());
        textPaint.setTextSize(pl.M(13.0f));
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setTypeface(pl.o());
        textPaint2.setTextSize(pl.M(15.0f));
        textPaint2.setColor(-1);
        String M0 = qf6.M0(2131742860, null);
        String M02 = qf6.M0(2131742857, null);
        int M = pl.M(400.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayout = new StaticLayout(M02, textPaint, M, alignment, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(qf6.a0("VoipVideoNotAvailable", null, 2131742862, qf6.G(ah7.s1(i).n4.W0.f(), "Participants", new Object[0])), textPaint, pl.M(400.0f), alignment, 1.0f, 0.0f, false);
        String M03 = qf6.M0(2131742858, null);
        ce5 ce5Var = new ce5(this, if5Var.getContext(), me2Var, if5Var, textPaint, staticLayout2, textPaint2, M03, textPaint2.measureText(M03), staticLayout, fd5Var, M0, textPaint.measureText(M0));
        this.a = ce5Var;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        jsc jscVar = ce5Var.d;
        jscVar.setScalingType(scalingType);
        this.y = if5Var;
        this.H = fd5Var;
        jscVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new de5(this));
        TextureView textureView = ce5Var.e;
        if (textureView != null) {
            jscVar.setBackgroundRenderer(textureView);
            if (!jscVar.c.P) {
                textureView.setAlpha(0.0f);
            }
        }
        setClipChildren(false);
        jscVar.setAlpha(0.0f);
        addView(ce5Var);
        fe5 fe5Var = new fe5(this, getContext());
        this.b0 = fe5Var;
        addView(fe5Var);
        ura uraVar = new ura(if5Var.getContext());
        this.M = uraVar;
        uraVar.setTextSize(13);
        uraVar.setTextColor(mo2.o(-1, 229));
        uraVar.setTypeface(pl.o());
        uraVar.setFullTextMaxLines(1);
        uraVar.setBuildFullLayout(true);
        FrameLayout frameLayout = new FrameLayout(if5Var.getContext());
        this.K = frameLayout;
        frameLayout.addView(uraVar, sye.d(-1, -2.0f, 19, 32.0f, 0.0f, 8.0f, 0.0f));
        addView(frameLayout, sye.c(32.0f, -1));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pl.M(2.0f));
        paint.setColor(wtb.w0(null, wtb.hh, false));
        frameLayout.setClipChildren(false);
        ?? imageView = new ImageView(if5Var.getContext());
        this.U = imageView;
        addView((View) imageView, sye.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        ImageView imageView2 = new ImageView(if5Var.getContext());
        this.V = imageView2;
        addView(imageView2, sye.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        imageView2.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
        imageView2.setImageDrawable(if5Var.getContext().getDrawable(2131232833));
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        int M2 = pl.M(19.0f);
        int o = mo2.o(-1, 100);
        fg0 i0 = wtb.i0(M2, M2, M2, M2, 0, o, o);
        dy0 dy0Var = new dy0((byte) 4, if5Var.getContext(), this);
        this.O = dy0Var;
        dy0Var.setText(qf6.M0(2131742856, null));
        dy0Var.setTextSize(1, 15.0f);
        dy0Var.setTypeface(pl.o());
        dy0Var.setPadding(pl.M(21.0f), 0, pl.M(21.0f), 0);
        dy0Var.setTextColor(-1);
        dy0Var.setBackground(i0);
        dy0Var.setGravity(17);
        dy0Var.setOnClickListener(new lj3(this, (byte) 28));
        addView(dy0Var, sye.e(-2, 38, 51));
    }

    public static ge5 c(ArrayList arrayList, ab5 ab5Var, md5 md5Var, kd5 kd5Var, md5 md5Var2, ne2 ne2Var, me2 me2Var, fd5 fd5Var) {
        ge5 ge5Var;
        int i = 0;
        while (true) {
            if (i < arrayList.size()) {
                if (ne2Var.equals(((ge5) arrayList.get(i)).x)) {
                    ge5Var = (ge5) arrayList.get(i);
                    break;
                }
                i++;
            } else {
                ge5Var = null;
                break;
            }
        }
        if (ge5Var == null) {
            ge5Var = new ge5(ab5Var, me2Var, fd5Var);
        }
        if (md5Var != null) {
            ge5Var.setPrimaryView(md5Var);
        }
        if (kd5Var != null) {
            ge5Var.setSecondaryView(kd5Var);
        }
        if (md5Var2 != null) {
            ge5Var.setTabletGridView(md5Var2);
        }
        return ge5Var;
    }

    @Override
    public final void a() {
        invalidate();
        k(true);
        fe5 fe5Var = this.b0;
        if (fe5Var.getVisibility() == 0) {
            fe5Var.a(true);
        }
    }

    public final void b(boolean z) {
        this.P = true;
        this.w = false;
        this.y.e(this);
        if (z) {
            if (this.x.a.self) {
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                }
            } else if (VoIPService.getSharedInstance() != null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                ne2 ne2Var = this.x;
                sharedInstance.removeRemoteSink(ne2Var.a, ne2Var.b);
            }
        }
        f();
        ValueAnimator valueAnimator = this.c0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.c0.cancel();
        }
        this.a.d.e();
    }

    public final void d() {
        String str;
        int f;
        int f2;
        if (this.q0 == null) {
            HashMap hashMap = this.G.h;
            ne2 ne2Var = this.x;
            boolean z = ne2Var.b;
            TLRPC.GroupCallParticipant groupCallParticipant = ne2Var.a;
            if (z) {
                str = groupCallParticipant.presentationEndpoint;
            } else {
                str = groupCallParticipant.videoEndpoint;
            }
            Bitmap bitmap = (Bitmap) hashMap.get(str);
            this.q0 = bitmap;
            this.a.setThumb(bitmap);
            if (this.q0 == null) {
                long C1 = u87.C1(this.x.a.peer);
                ne2 ne2Var2 = this.x;
                boolean z2 = ne2Var2.a.self;
                ImageReceiver imageReceiver = this.l0;
                if (z2 && ne2Var2.b) {
                    imageReceiver.g0(new nl7(false, -14602694, -13935795, -14395293, -14203560));
                    return;
                }
                int i = (C1 > 0L ? 1 : (C1 == 0L ? 0 : -1));
                int i2 = this.L;
                if (i > 0) {
                    TLRPC.User X1 = ah7.s1(i2).X1(Long.valueOf(C1));
                    er5 l = er5.l(i2, 1, X1);
                    if (X1 != null) {
                        f2 = pc0.c(X1.id);
                    } else {
                        f2 = mo2.f(0.2f, -16777216, -1);
                    }
                    imageReceiver.d0(l, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{mo2.f(0.2f, f2, -16777216), mo2.f(0.4f, f2, -16777216)}), null, X1, 0);
                    return;
                }
                TLRPC.Chat M0 = ah7.s1(i2).M0(Long.valueOf(-C1));
                er5 a = er5.a(1, M0);
                if (M0 != null) {
                    f = pc0.c(M0.id);
                } else {
                    f = mo2.f(0.2f, -16777216, -1);
                }
                imageReceiver.d0(a, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{mo2.f(0.2f, f, -16777216), mo2.f(0.4f, f, -16777216)}), null, M0, 0);
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M;
        boolean z = this.w;
        if5 if5Var = this.y;
        ce5 ce5Var = this.a;
        if (z) {
            float y = (ce5Var.getY() + ce5Var.getMeasuredHeight()) - ce5Var.O;
            FrameLayout frameLayout = this.K;
            float measuredHeight = (y - frameLayout.getMeasuredHeight()) + this.p0;
            boolean z2 = this.h;
            o79 o79Var = this.U;
            if (!z2 && !this.f) {
                if (!this.b && !this.r) {
                    if (this.d != null) {
                        frameLayout.setAlpha(1.0f - if5Var.c);
                        o79Var.setAlpha(1.0f - if5Var.c);
                    } else {
                        frameLayout.setAlpha(1.0f);
                        o79Var.setAlpha(1.0f);
                    }
                } else {
                    if (!fd5.q5 && !fd5.r5) {
                        measuredHeight = x07.z(1.0f, if5Var.a0, pl.M(90.0f) * if5Var.c, measuredHeight);
                    }
                    frameLayout.setAlpha(1.0f);
                    o79Var.setAlpha(1.0f);
                }
            } else {
                frameLayout.setAlpha(1.0f - if5Var.n);
                o79Var.setAlpha(1.0f - if5Var.n);
            }
            boolean z3 = this.b;
            ura uraVar = this.M;
            if (!z3 && !this.r) {
                uraVar.setFullAlpha(0.0f);
            } else {
                uraVar.setFullAlpha(if5Var.c);
            }
            o79Var.setTranslationX(frameLayout.getX());
            o79Var.setTranslationY(measuredHeight - pl.M(2.0f));
            ImageView imageView = this.V;
            if (imageView.getVisibility() == 0) {
                imageView.setTranslationX((ce5Var.getMeasuredWidth() - (ce5Var.P * 2.0f)) - pl.M(32.0f));
                imageView.setTranslationY(measuredHeight - pl.M(2.0f));
                imageView.setAlpha(Math.min(1.0f - if5Var.c, 1.0f - if5Var.n));
            }
            frameLayout.setTranslationY(measuredHeight);
            if (this.y0) {
                M = 0.0f;
            } else {
                M = pl.M(6.0f) * if5Var.c;
            }
            frameLayout.setTranslationX(M);
        }
        super.dispatchDraw(canvas);
        if (this.w) {
            nf5 nf5Var = this.n0;
            if (nf5Var != null) {
                boolean z4 = nf5Var.e;
                float f = this.S;
                if (z4) {
                    if (f != 1.0f) {
                        float f2 = f + 0.053333335f;
                        this.S = f2;
                        if (f2 > 1.0f) {
                            this.S = 1.0f;
                        } else {
                            invalidate();
                        }
                    }
                } else if (f != 0.0f) {
                    float f3 = f - 0.053333335f;
                    this.S = f3;
                    if (f3 < 0.0f) {
                        this.S = 0.0f;
                    } else {
                        invalidate();
                    }
                }
            }
            float f4 = this.S;
            float f5 = (1.0f - if5Var.n) * (1.0f - if5Var.c) * f4;
            if (f4 > 0.0f) {
                int i = (int) (f5 * 255.0f);
                Paint paint = this.T;
                paint.setAlpha(i);
                float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / pl.M(300.0f))) * 0.1f) + 0.9f;
                canvas.save();
                RectF rectF = pl.P;
                rectF.set(ce5Var.getX() + ce5Var.P, ce5Var.getY() + ce5Var.O, (ce5Var.getX() + ce5Var.getMeasuredWidth()) - ce5Var.P, (ce5Var.getY() + ce5Var.getMeasuredHeight()) - ce5Var.O);
                canvas.scale(max, max, rectF.centerX(), rectF.centerY());
                canvas.translate(0.0f, this.p0);
                float f6 = ce5Var.b;
                canvas.drawRoundRect(rectF, f6, f6, paint);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.o0 && (view == this.a || view == this.b0)) {
            float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / pl.M(300.0f))) * 0.1f) + 0.9f;
            canvas.save();
            canvas.scale(max, max, (view.getMeasuredWidth() / 2.0f) + view.getX(), (view.getMeasuredHeight() / 2.0f) + view.getY());
            canvas.translate(0.0f, this.p0);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e() {
        this.a.d.e();
        nf5 nf5Var = this.n0;
        if (nf5Var != null) {
            this.H.h4.add(nf5Var);
            this.n0.b();
            nf5 nf5Var2 = this.n0;
            nf5Var2.c = null;
            nf5Var2.c(false);
        }
        this.n0 = null;
    }

    public final void f() {
        if (this.x != null && this.a.d.getMeasuredHeight() != 0 && this.a.d.getMeasuredWidth() != 0) {
            p35 p35Var = new p35(this, (byte) 7);
            ysb ysbVar = this.a.d.c;
            synchronized (ysbVar.c) {
                try {
                    d1 d1Var = ysbVar.d;
                    if (d1Var != null) {
                        d1Var.post(new jmc(ysbVar, p35Var, (byte) 3));
                    }
                } catch (Exception e) {
                    ve4.g(e, true);
                }
            }
        }
    }

    public final void g(boolean z, boolean z2) {
        boolean z3;
        if (this.n != z) {
            this.n = z;
            if ((this.c != null || this.e != null) && z2) {
                z3 = true;
            } else {
                z3 = false;
            }
            j(z3);
        }
    }

    public String getName() {
        long C1 = u87.C1(this.x.a.peer);
        boolean D = vh3.D(C1);
        int i = ygc.t0;
        if (D) {
            return mhc.r(ah7.s1(k5.a(i).a).X1(Long.valueOf(C1)));
        }
        return ah7.s1(k5.a(i).a).M0(Long.valueOf(-C1)).title;
    }

    public md5 getPrimaryView() {
        return this.c;
    }

    public final void h(boolean z, boolean z2) {
        if (this.b != z) {
            this.b = z;
            this.R = true;
            j(z2);
        }
    }

    public final void i(float f, float f2, float f3, float f4, float f5, boolean z) {
        if (this.e0 == f && this.f0 == f2 && this.g0 == f3 && this.h0 == f4 && this.i0 == f5) {
            return;
        }
        this.j0 = z;
        this.e0 = f;
        this.f0 = f2;
        this.g0 = f3;
        this.h0 = f4;
        this.i0 = f5;
        this.a.invalidate();
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        if (!this.Q) {
            this.a.invalidate();
        }
        md5 md5Var = this.c;
        if (md5Var != null) {
            md5Var.invalidate();
            fd5 fd5Var = this.H;
            if (fd5Var.I4 == this.c) {
                fd5Var.b.invalidate();
            }
        }
        kd5 kd5Var = this.d;
        if (kd5Var != null) {
            kd5Var.invalidate();
            if (this.d.getParent() != null) {
                ((View) this.d.getParent()).invalidate();
            }
        }
        if (getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    public final void j(boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ge5.j(boolean):void");
    }

    public final void k(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ge5.k(boolean):void");
    }

    public final void l(int i) {
        int measuredWidth = this.y.getMeasuredWidth() - pl.M(6.0f);
        if ((this.F0 != i && i > 0) || (this.G0 != measuredWidth && measuredWidth > 0)) {
            if (i != 0) {
                this.F0 = i;
            }
            if (measuredWidth != 0) {
                this.G0 = measuredWidth;
            }
            this.M.h(measuredWidth - i, 0);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.l0.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.l0.K();
    }

    @Override
    public final void onMeasure(int r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ge5.onMeasure(int, int):void");
    }

    public void setAmplitude(double r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ge5.setAmplitude(double):void");
    }

    public void setPrimaryView(md5 md5Var) {
        if (this.c != md5Var) {
            this.c = md5Var;
            this.R = true;
            j(true);
        }
    }

    public void setSecondaryView(kd5 kd5Var) {
        if (this.d != kd5Var) {
            this.d = kd5Var;
            this.R = true;
            j(true);
        }
    }

    public void setTabletGridView(md5 md5Var) {
        if (this.e != md5Var) {
            this.e = md5Var;
            j(true);
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
    }
}
