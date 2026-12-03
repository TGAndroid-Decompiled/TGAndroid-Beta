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
public final class ee5 extends FrameLayout implements kf5 {
    public ce7 A0;
    public int B0;
    public int C0;
    public int D0;
    public final Paint E;
    public ValueAnimator E0;
    public boolean F;
    public int F0;
    public final le2 G;
    public int G0;
    public final dd5 H;
    public ValueAnimator H0;
    public boolean I;
    public boolean I0;
    public float J;
    public final FrameLayout K;
    public final int L;
    public final tra M;
    public int N;
    public final cy0 O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public float S;
    public final Paint T;
    public final n79 U;
    public final ImageView V;
    public boolean W;
    public final ae5 a;
    public float a0;
    public boolean b;
    public final de5 b0;
    public kd5 c;
    public ValueAnimator c0;
    public id5 d;
    public boolean d0;
    public kd5 e;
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
    public lf5 n0;
    public boolean o0;
    public float p0;
    public Bitmap q0;
    public boolean r;
    public Paint r0;
    public boolean s;
    public boolean s0;
    public float t0;
    public final b63 u0;
    public final Drawable v0;
    public boolean w;
    public float w0;
    public me2 x;
    public ImageView x0;
    public final gf5 y;
    public boolean y0;
    public final Rect z0;

    public ee5(gf5 gf5Var, le2 le2Var, dd5 dd5Var) {
        super(gf5Var.getContext());
        this.E = new Paint(1);
        Paint paint = new Paint(1);
        this.T = paint;
        this.a0 = 1.0f;
        this.l0 = new ImageReceiver(null);
        this.m0 = new ArrayList();
        this.z0 = new Rect();
        this.G = le2Var;
        int i = dd5Var.a;
        this.L = i;
        b63 b63Var = new b63(gf5Var.getContext(), 2131230929, -1);
        this.u0 = b63Var;
        b63Var.a(true, false);
        b63Var.i = -ol.M(4.0f);
        b63Var.j = ol.M(6.0f);
        b63Var.k = ol.M(6.0f);
        b63Var.invalidateSelf();
        float O = ol.O(3.4f);
        b63Var.c.setStrokeWidth(O);
        b63Var.d.setStrokeWidth(O * 1.47f);
        this.v0 = gf5Var.getContext().getResources().getDrawable(2131232699).mutate();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(ol.o());
        textPaint.setTextSize(ol.M(13.0f));
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setTypeface(ol.o());
        textPaint2.setTextSize(ol.M(15.0f));
        textPaint2.setColor(-1);
        String M0 = of6.M0(2131742862, null);
        String M02 = of6.M0(2131742859, null);
        int M = ol.M(400.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayout = new StaticLayout(M02, textPaint, M, alignment, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(of6.a0("VoipVideoNotAvailable", null, 2131742864, of6.G(yg7.s1(i).l4.W0.f(), "Participants", new Object[0])), textPaint, ol.M(400.0f), alignment, 1.0f, 0.0f, false);
        String M03 = of6.M0(2131742860, null);
        ae5 ae5Var = new ae5(this, gf5Var.getContext(), le2Var, gf5Var, textPaint, staticLayout2, textPaint2, M03, textPaint2.measureText(M03), staticLayout, dd5Var, M0, textPaint.measureText(M0));
        this.a = ae5Var;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        isc iscVar = ae5Var.d;
        iscVar.setScalingType(scalingType);
        this.y = gf5Var;
        this.H = dd5Var;
        iscVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new be5(this));
        TextureView textureView = ae5Var.e;
        if (textureView != null) {
            iscVar.setBackgroundRenderer(textureView);
            if (!iscVar.c.P) {
                textureView.setAlpha(0.0f);
            }
        }
        setClipChildren(false);
        iscVar.setAlpha(0.0f);
        addView(ae5Var);
        de5 de5Var = new de5(this, getContext());
        this.b0 = de5Var;
        addView(de5Var);
        tra traVar = new tra(gf5Var.getContext());
        this.M = traVar;
        traVar.setTextSize(13);
        traVar.setTextColor(lo2.o(-1, 229));
        traVar.setTypeface(ol.o());
        traVar.setFullTextMaxLines(1);
        traVar.setBuildFullLayout(true);
        FrameLayout frameLayout = new FrameLayout(gf5Var.getContext());
        this.K = frameLayout;
        frameLayout.addView(traVar, sye.d(-1, -2.0f, 19, 32.0f, 0.0f, 8.0f, 0.0f));
        addView(frameLayout, sye.c(32.0f, -1));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(ol.M(2.0f));
        paint.setColor(wtb.w0(null, wtb.hh, false));
        frameLayout.setClipChildren(false);
        ?? imageView = new ImageView(gf5Var.getContext());
        this.U = imageView;
        addView((View) imageView, sye.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        ImageView imageView2 = new ImageView(gf5Var.getContext());
        this.V = imageView2;
        addView(imageView2, sye.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        imageView2.setPadding(ol.M(4.0f), ol.M(4.0f), ol.M(4.0f), ol.M(4.0f));
        imageView2.setImageDrawable(gf5Var.getContext().getDrawable(2131232833));
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        int M2 = ol.M(19.0f);
        int o = lo2.o(-1, 100);
        eg0 i0 = wtb.i0(M2, M2, M2, M2, 0, o, o);
        cy0 cy0Var = new cy0((byte) 4, gf5Var.getContext(), this);
        this.O = cy0Var;
        cy0Var.setText(of6.M0(2131742858, null));
        cy0Var.setTextSize(1, 15.0f);
        cy0Var.setTypeface(ol.o());
        cy0Var.setPadding(ol.M(21.0f), 0, ol.M(21.0f), 0);
        cy0Var.setTextColor(-1);
        cy0Var.setBackground(i0);
        cy0Var.setGravity(17);
        cy0Var.setOnClickListener(new kj3(this, (byte) 28));
        addView(cy0Var, sye.e(-2, 38, 51));
    }

    public static ee5 c(ArrayList arrayList, ya5 ya5Var, kd5 kd5Var, id5 id5Var, kd5 kd5Var2, me2 me2Var, le2 le2Var, dd5 dd5Var) {
        ee5 ee5Var;
        int i = 0;
        while (true) {
            if (i < arrayList.size()) {
                if (me2Var.equals(((ee5) arrayList.get(i)).x)) {
                    ee5Var = (ee5) arrayList.get(i);
                    break;
                }
                i++;
            } else {
                ee5Var = null;
                break;
            }
        }
        if (ee5Var == null) {
            ee5Var = new ee5(ya5Var, le2Var, dd5Var);
        }
        if (kd5Var != null) {
            ee5Var.setPrimaryView(kd5Var);
        }
        if (id5Var != null) {
            ee5Var.setSecondaryView(id5Var);
        }
        if (kd5Var2 != null) {
            ee5Var.setTabletGridView(kd5Var2);
        }
        return ee5Var;
    }

    @Override
    public final void a() {
        invalidate();
        k(true);
        de5 de5Var = this.b0;
        if (de5Var.getVisibility() == 0) {
            de5Var.a(true);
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
                me2 me2Var = this.x;
                sharedInstance.removeRemoteSink(me2Var.a, me2Var.b);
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
            me2 me2Var = this.x;
            boolean z = me2Var.b;
            TLRPC.GroupCallParticipant groupCallParticipant = me2Var.a;
            if (z) {
                str = groupCallParticipant.presentationEndpoint;
            } else {
                str = groupCallParticipant.videoEndpoint;
            }
            Bitmap bitmap = (Bitmap) hashMap.get(str);
            this.q0 = bitmap;
            this.a.setThumb(bitmap);
            if (this.q0 == null) {
                long B1 = s87.B1(this.x.a.peer);
                me2 me2Var2 = this.x;
                boolean z2 = me2Var2.a.self;
                ImageReceiver imageReceiver = this.l0;
                if (z2 && me2Var2.b) {
                    imageReceiver.g0(new ml7(false, -14602694, -13935795, -14395293, -14203560));
                    return;
                }
                int i = (B1 > 0L ? 1 : (B1 == 0L ? 0 : -1));
                int i2 = this.L;
                if (i > 0) {
                    TLRPC.User X1 = yg7.s1(i2).X1(Long.valueOf(B1));
                    cr5 l = cr5.l(i2, 1, X1);
                    if (X1 != null) {
                        f2 = oc0.c(X1.id);
                    } else {
                        f2 = lo2.f(0.2f, -16777216, -1);
                    }
                    imageReceiver.d0(l, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{lo2.f(0.2f, f2, -16777216), lo2.f(0.4f, f2, -16777216)}), null, X1, 0);
                    return;
                }
                TLRPC.Chat M0 = yg7.s1(i2).M0(Long.valueOf(-B1));
                cr5 a = cr5.a(1, M0);
                if (M0 != null) {
                    f = oc0.c(M0.id);
                } else {
                    f = lo2.f(0.2f, -16777216, -1);
                }
                imageReceiver.d0(a, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{lo2.f(0.2f, f, -16777216), lo2.f(0.4f, f, -16777216)}), null, M0, 0);
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M;
        boolean z = this.w;
        gf5 gf5Var = this.y;
        ae5 ae5Var = this.a;
        if (z) {
            float y = (ae5Var.getY() + ae5Var.getMeasuredHeight()) - ae5Var.O;
            FrameLayout frameLayout = this.K;
            float measuredHeight = (y - frameLayout.getMeasuredHeight()) + this.p0;
            boolean z2 = this.h;
            n79 n79Var = this.U;
            if (!z2 && !this.f) {
                if (!this.b && !this.r) {
                    if (this.d != null) {
                        frameLayout.setAlpha(1.0f - gf5Var.c);
                        n79Var.setAlpha(1.0f - gf5Var.c);
                    } else {
                        frameLayout.setAlpha(1.0f);
                        n79Var.setAlpha(1.0f);
                    }
                } else {
                    if (!dd5.q5 && !dd5.r5) {
                        measuredHeight = my6.B(1.0f, gf5Var.a0, ol.M(90.0f) * gf5Var.c, measuredHeight);
                    }
                    frameLayout.setAlpha(1.0f);
                    n79Var.setAlpha(1.0f);
                }
            } else {
                frameLayout.setAlpha(1.0f - gf5Var.n);
                n79Var.setAlpha(1.0f - gf5Var.n);
            }
            boolean z3 = this.b;
            tra traVar = this.M;
            if (!z3 && !this.r) {
                traVar.setFullAlpha(0.0f);
            } else {
                traVar.setFullAlpha(gf5Var.c);
            }
            n79Var.setTranslationX(frameLayout.getX());
            n79Var.setTranslationY(measuredHeight - ol.M(2.0f));
            ImageView imageView = this.V;
            if (imageView.getVisibility() == 0) {
                imageView.setTranslationX((ae5Var.getMeasuredWidth() - (ae5Var.P * 2.0f)) - ol.M(32.0f));
                imageView.setTranslationY(measuredHeight - ol.M(2.0f));
                imageView.setAlpha(Math.min(1.0f - gf5Var.c, 1.0f - gf5Var.n));
            }
            frameLayout.setTranslationY(measuredHeight);
            if (this.y0) {
                M = 0.0f;
            } else {
                M = ol.M(6.0f) * gf5Var.c;
            }
            frameLayout.setTranslationX(M);
        }
        super.dispatchDraw(canvas);
        if (this.w) {
            lf5 lf5Var = this.n0;
            if (lf5Var != null) {
                boolean z4 = lf5Var.e;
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
            float f5 = (1.0f - gf5Var.n) * (1.0f - gf5Var.c) * f4;
            if (f4 > 0.0f) {
                int i = (int) (f5 * 255.0f);
                Paint paint = this.T;
                paint.setAlpha(i);
                float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / ol.M(300.0f))) * 0.1f) + 0.9f;
                canvas.save();
                RectF rectF = ol.P;
                rectF.set(ae5Var.getX() + ae5Var.P, ae5Var.getY() + ae5Var.O, (ae5Var.getX() + ae5Var.getMeasuredWidth()) - ae5Var.P, (ae5Var.getY() + ae5Var.getMeasuredHeight()) - ae5Var.O);
                canvas.scale(max, max, rectF.centerX(), rectF.centerY());
                canvas.translate(0.0f, this.p0);
                float f6 = ae5Var.b;
                canvas.drawRoundRect(rectF, f6, f6, paint);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.o0 && (view == this.a || view == this.b0)) {
            float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / ol.M(300.0f))) * 0.1f) + 0.9f;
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
        lf5 lf5Var = this.n0;
        if (lf5Var != null) {
            this.H.h4.add(lf5Var);
            this.n0.b();
            lf5 lf5Var2 = this.n0;
            lf5Var2.c = null;
            lf5Var2.c(false);
        }
        this.n0 = null;
    }

    public final void f() {
        if (this.x != null && this.a.d.getMeasuredHeight() != 0 && this.a.d.getMeasuredWidth() != 0) {
            n35 n35Var = new n35(this, (byte) 7);
            xsb xsbVar = this.a.d.c;
            synchronized (xsbVar.c) {
                try {
                    d1 d1Var = xsbVar.d;
                    if (d1Var != null) {
                        d1Var.post(new imc(xsbVar, n35Var, (byte) 3));
                    }
                } catch (Exception e) {
                    ue4.g(e, true);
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
        long B1 = s87.B1(this.x.a.peer);
        boolean D = uh3.D(B1);
        int i = xgc.t0;
        if (D) {
            return lhc.r(yg7.s1(k5.a(i).a).X1(Long.valueOf(B1)));
        }
        return yg7.s1(k5.a(i).a).M0(Long.valueOf(-B1)).title;
    }

    public kd5 getPrimaryView() {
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
        kd5 kd5Var = this.c;
        if (kd5Var != null) {
            kd5Var.invalidate();
            dd5 dd5Var = this.H;
            if (dd5Var.I4 == this.c) {
                dd5Var.b.invalidate();
            }
        }
        id5 id5Var = this.d;
        if (id5Var != null) {
            id5Var.invalidate();
            if (this.d.getParent() != null) {
                ((View) this.d.getParent()).invalidate();
            }
        }
        if (getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    public final void j(boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ee5.j(boolean):void");
    }

    public final void k(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ee5.k(boolean):void");
    }

    public final void l(int i) {
        int measuredWidth = this.y.getMeasuredWidth() - ol.M(6.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ee5.onMeasure(int, int):void");
    }

    public void setAmplitude(double r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ee5.setAmplitude(double):void");
    }

    public void setPrimaryView(kd5 kd5Var) {
        if (this.c != kd5Var) {
            this.c = kd5Var;
            this.R = true;
            j(true);
        }
    }

    public void setSecondaryView(id5 id5Var) {
        if (this.d != id5Var) {
            this.d = id5Var;
            this.R = true;
            j(true);
        }
    }

    public void setTabletGridView(kd5 kd5Var) {
        if (this.e != kd5Var) {
            this.e = kd5Var;
            j(true);
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
    }
}
