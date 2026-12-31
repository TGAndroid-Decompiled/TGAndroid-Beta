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
import org.webrtc.RendererCommon;
public final class qe5 extends FrameLayout implements mf5 {
    public ImageView A0;
    public boolean B0;
    public final Rect C0;
    public kd7 D0;
    public int E0;
    public int F0;
    public int G0;
    public final Paint H;
    public ValueAnimator H0;
    public boolean I;
    public int I0;
    public final ed2 J;
    public int J0;
    public final rd5 K;
    public ValueAnimator K0;
    public boolean L;
    public boolean L0;
    public float M;
    public final FrameLayout N;
    public final int O;
    public final kpa P;
    public int Q;
    public final ky0 R;
    public boolean S;
    public boolean T;
    public boolean U;
    public float V;
    public final Paint W;
    public final me5 a;
    public final d79 a0;
    public boolean b;
    public final ImageView b0;
    public xd5 c;
    public boolean c0;
    public vd5 d;
    public float d0;
    public xd5 e;
    public final pe5 e0;
    public boolean f;
    public ValueAnimator f0;
    public boolean g0;
    public boolean h;
    public float h0;
    public float i0;
    public float j0;
    public float k0;
    public float l0;
    public boolean m0;
    public boolean n;
    public float n0;
    public final ImageReceiver o0;
    public final ArrayList p0;
    public nf5 q0;
    public boolean r;
    public boolean r0;
    public boolean s;
    public float s0;
    public Bitmap t0;
    public Paint u0;
    public boolean v0;
    public boolean w;
    public float w0;
    public fd2 x;
    public final l43 x0;
    public final jf5 y;
    public final Drawable y0;
    public float z0;

    public qe5(jf5 jf5Var, ed2 ed2Var, rd5 rd5Var) {
        super(jf5Var.getContext());
        this.H = new Paint(1);
        Paint paint = new Paint(1);
        this.W = paint;
        this.d0 = 1.0f;
        this.o0 = new ImageReceiver(null);
        this.p0 = new ArrayList();
        this.C0 = new Rect();
        this.J = ed2Var;
        int i = rd5Var.a;
        this.O = i;
        l43 l43Var = new l43(jf5Var.getContext(), 2131230930);
        this.x0 = l43Var;
        l43Var.a(true, false);
        l43Var.i = -pm.M(4.0f);
        l43Var.j = pm.M(6.0f);
        l43Var.k = pm.M(6.0f);
        l43Var.invalidateSelf();
        float O = pm.O(3.4f);
        l43Var.c.setStrokeWidth(O);
        l43Var.d.setStrokeWidth(O * 1.47f);
        this.y0 = jf5Var.getContext().getResources().getDrawable(2131232710).mutate();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(pm.o());
        textPaint.setTextSize(pm.M(13.0f));
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setTypeface(pm.o());
        textPaint2.setTextSize(pm.M(15.0f));
        textPaint2.setColor(-1);
        String M0 = rf6.M0(2131742632, null);
        String M02 = rf6.M0(2131742629, null);
        int M = pm.M(400.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayout = new StaticLayout(M02, textPaint, M, alignment, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(rf6.a0("VoipVideoNotAvailable", null, 2131742634, rf6.G(gg7.w1(i).r4.e1.f(), "Participants", new Object[0])), textPaint, pm.M(400.0f), alignment, 1.0f, 0.0f, false);
        String M03 = rf6.M0(2131742630, null);
        me5 me5Var = new me5(this, jf5Var.getContext(), ed2Var, jf5Var, textPaint, staticLayout2, textPaint2, M03, textPaint2.measureText(M03), staticLayout, rd5Var, M0, textPaint.measureText(M0));
        this.a = me5Var;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        gvf gvfVar = me5Var.d;
        gvfVar.setScalingType(scalingType);
        this.y = jf5Var;
        this.K = rd5Var;
        gvfVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new ne5(this));
        TextureView textureView = me5Var.e;
        if (textureView != null) {
            gvfVar.setBackgroundRenderer(textureView);
            if (!gvfVar.c.S) {
                textureView.setAlpha(0.0f);
            }
        }
        setClipChildren(false);
        gvfVar.setAlpha(0.0f);
        addView(me5Var);
        pe5 pe5Var = new pe5(this, getContext());
        this.e0 = pe5Var;
        addView(pe5Var);
        kpa kpaVar = new kpa(jf5Var.getContext());
        this.P = kpaVar;
        kpaVar.setTextSize(13);
        kpaVar.setTextColor(en2.p(-1, 229));
        kpaVar.setTypeface(pm.o());
        kpaVar.setFullTextMaxLines(1);
        kpaVar.setBuildFullLayout(true);
        FrameLayout frameLayout = new FrameLayout(jf5Var.getContext());
        this.N = frameLayout;
        frameLayout.addView(kpaVar, g2i.d(-1, -2.0f, 19, 32.0f, 0.0f, 8.0f, 0.0f));
        addView(frameLayout, g2i.c(32.0f, -1));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pm.M(2.0f));
        paint.setColor(ave.v0(null, ave.Zg, false));
        frameLayout.setClipChildren(false);
        ?? imageView = new ImageView(jf5Var.getContext());
        this.a0 = imageView;
        addView((View) imageView, g2i.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        ImageView imageView2 = new ImageView(jf5Var.getContext());
        this.b0 = imageView2;
        addView(imageView2, g2i.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        imageView2.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
        imageView2.setImageDrawable(jf5Var.getContext().getDrawable(2131232845));
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        int M2 = pm.M(19.0f);
        int p = en2.p(-1, 100);
        rq9 h0 = ave.h0(M2, M2, M2, M2, 0, p, p);
        ky0 ky0Var = new ky0((byte) 4, jf5Var.getContext(), this);
        this.R = ky0Var;
        ky0Var.setText(rf6.M0(2131742628, null));
        ky0Var.setTextSize(1, 15.0f);
        ky0Var.setTypeface(pm.o());
        ky0Var.setPadding(pm.M(21.0f), 0, pm.M(21.0f), 0);
        ky0Var.setTextColor(-1);
        ky0Var.setBackground(h0);
        ky0Var.setGravity(17);
        ky0Var.setOnClickListener(new c15(this, (byte) 3));
        addView(ky0Var, g2i.e(-2, 38, 51));
    }

    public static qe5 c(ArrayList arrayList, dc5 dc5Var, xd5 xd5Var, vd5 vd5Var, xd5 xd5Var2, fd2 fd2Var, ed2 ed2Var, rd5 rd5Var) {
        qe5 qe5Var;
        int i = 0;
        while (true) {
            if (i < arrayList.size()) {
                if (fd2Var.equals(((qe5) arrayList.get(i)).x)) {
                    qe5Var = (qe5) arrayList.get(i);
                    break;
                }
                i++;
            } else {
                qe5Var = null;
                break;
            }
        }
        if (qe5Var == null) {
            qe5Var = new qe5(dc5Var, ed2Var, rd5Var);
        }
        if (xd5Var != null) {
            qe5Var.setPrimaryView(xd5Var);
        }
        if (vd5Var != null) {
            qe5Var.setSecondaryView(vd5Var);
        }
        if (xd5Var2 != null) {
            qe5Var.setTabletGridView(xd5Var2);
        }
        return qe5Var;
    }

    @Override
    public final void a() {
        invalidate();
        k(true);
        pe5 pe5Var = this.e0;
        if (pe5Var.getVisibility() == 0) {
            pe5Var.a(true);
        }
    }

    public final void b(boolean z) {
        this.S = true;
        this.w = false;
        this.y.e(this);
        if (z) {
            if (this.x.a.self) {
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                }
            } else if (VoIPService.getSharedInstance() != null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                fd2 fd2Var = this.x;
                sharedInstance.removeRemoteSink(fd2Var.a, fd2Var.b);
            }
        }
        f();
        ValueAnimator valueAnimator = this.f0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f0.cancel();
        }
        this.a.d.e();
    }

    public final void d() {
        String str;
        int f;
        int f2;
        if (this.t0 == null) {
            HashMap hashMap = this.J.h;
            fd2 fd2Var = this.x;
            boolean z = fd2Var.b;
            xyb xybVar = fd2Var.a;
            if (z) {
                str = xybVar.presentationEndpoint;
            } else {
                str = xybVar.videoEndpoint;
            }
            Bitmap bitmap = (Bitmap) hashMap.get(str);
            this.t0 = bitmap;
            this.a.setThumb(bitmap);
            if (this.t0 == null) {
                long G1 = z77.G1(this.x.a.peer);
                fd2 fd2Var2 = this.x;
                boolean z2 = fd2Var2.a.self;
                ImageReceiver imageReceiver = this.o0;
                if (z2 && fd2Var2.b) {
                    imageReceiver.e0(new vk7(false, -14602694, -13935795, -14395293, -14203560));
                    return;
                }
                int i = (G1 > 0L ? 1 : (G1 == 0L ? 0 : -1));
                int i2 = this.O;
                if (i > 0) {
                    s8d b2 = gg7.w1(i2).b2(Long.valueOf(G1));
                    tq5 l = tq5.l(i2, 1, b2);
                    if (b2 != null) {
                        f2 = nd0.c(b2.id);
                    } else {
                        f2 = en2.f(0.2f, -16777216, -1);
                    }
                    imageReceiver.b0(l, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{en2.f(0.2f, f2, -16777216), en2.f(0.4f, f2, -16777216)}), null, b2, 0);
                    return;
                }
                iqb O0 = gg7.w1(i2).O0(Long.valueOf(-G1));
                tq5 a = tq5.a(1, O0);
                if (O0 != null) {
                    f = nd0.c(O0.id);
                } else {
                    f = en2.f(0.2f, -16777216, -1);
                }
                imageReceiver.b0(a, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{en2.f(0.2f, f, -16777216), en2.f(0.4f, f, -16777216)}), null, O0, 0);
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M;
        boolean z = this.w;
        jf5 jf5Var = this.y;
        me5 me5Var = this.a;
        if (z) {
            float y = (me5Var.getY() + me5Var.getMeasuredHeight()) - me5Var.R;
            FrameLayout frameLayout = this.N;
            float measuredHeight = (y - frameLayout.getMeasuredHeight()) + this.s0;
            boolean z2 = this.h;
            d79 d79Var = this.a0;
            if (!z2 && !this.f) {
                if (!this.b && !this.r) {
                    if (this.d != null) {
                        frameLayout.setAlpha(1.0f - jf5Var.c);
                        d79Var.setAlpha(1.0f - jf5Var.c);
                    } else {
                        frameLayout.setAlpha(1.0f);
                        d79Var.setAlpha(1.0f);
                    }
                } else {
                    if (!rd5.t5 && !rd5.u5) {
                        measuredHeight = dd8.u(1.0f, jf5Var.d0, pm.M(90.0f) * jf5Var.c, measuredHeight);
                    }
                    frameLayout.setAlpha(1.0f);
                    d79Var.setAlpha(1.0f);
                }
            } else {
                frameLayout.setAlpha(1.0f - jf5Var.n);
                d79Var.setAlpha(1.0f - jf5Var.n);
            }
            boolean z3 = this.b;
            kpa kpaVar = this.P;
            if (!z3 && !this.r) {
                kpaVar.setFullAlpha(0.0f);
            } else {
                kpaVar.setFullAlpha(jf5Var.c);
            }
            d79Var.setTranslationX(frameLayout.getX());
            d79Var.setTranslationY(measuredHeight - pm.M(2.0f));
            ImageView imageView = this.b0;
            if (imageView.getVisibility() == 0) {
                imageView.setTranslationX((me5Var.getMeasuredWidth() - (me5Var.S * 2.0f)) - pm.M(32.0f));
                imageView.setTranslationY(measuredHeight - pm.M(2.0f));
                imageView.setAlpha(Math.min(1.0f - jf5Var.c, 1.0f - jf5Var.n));
            }
            frameLayout.setTranslationY(measuredHeight);
            if (this.B0) {
                M = 0.0f;
            } else {
                M = pm.M(6.0f) * jf5Var.c;
            }
            frameLayout.setTranslationX(M);
        }
        super.dispatchDraw(canvas);
        if (this.w) {
            nf5 nf5Var = this.q0;
            if (nf5Var != null) {
                boolean z4 = nf5Var.e;
                float f = this.V;
                if (z4) {
                    if (f != 1.0f) {
                        float f2 = f + 0.053333335f;
                        this.V = f2;
                        if (f2 > 1.0f) {
                            this.V = 1.0f;
                        } else {
                            invalidate();
                        }
                    }
                } else if (f != 0.0f) {
                    float f3 = f - 0.053333335f;
                    this.V = f3;
                    if (f3 < 0.0f) {
                        this.V = 0.0f;
                    } else {
                        invalidate();
                    }
                }
            }
            float f4 = this.V;
            float f5 = (1.0f - jf5Var.n) * (1.0f - jf5Var.c) * f4;
            if (f4 > 0.0f) {
                int i = (int) (f5 * 255.0f);
                Paint paint = this.W;
                paint.setAlpha(i);
                float max = (Math.max(0.0f, 1.0f - (Math.abs(this.s0) / pm.M(300.0f))) * 0.1f) + 0.9f;
                canvas.save();
                RectF rectF = pm.P;
                rectF.set(me5Var.getX() + me5Var.S, me5Var.getY() + me5Var.R, (me5Var.getX() + me5Var.getMeasuredWidth()) - me5Var.S, (me5Var.getY() + me5Var.getMeasuredHeight()) - me5Var.R);
                canvas.scale(max, max, rectF.centerX(), rectF.centerY());
                canvas.translate(0.0f, this.s0);
                float f6 = me5Var.b;
                canvas.drawRoundRect(rectF, f6, f6, paint);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.r0 && (view == this.a || view == this.e0)) {
            float max = (Math.max(0.0f, 1.0f - (Math.abs(this.s0) / pm.M(300.0f))) * 0.1f) + 0.9f;
            canvas.save();
            canvas.scale(max, max, (view.getMeasuredWidth() / 2.0f) + view.getX(), (view.getMeasuredHeight() / 2.0f) + view.getY());
            canvas.translate(0.0f, this.s0);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e() {
        this.a.d.e();
        nf5 nf5Var = this.q0;
        if (nf5Var != null) {
            this.K.k4.add(nf5Var);
            this.q0.b();
            nf5 nf5Var2 = this.q0;
            nf5Var2.c = null;
            nf5Var2.c(false);
        }
        this.q0 = null;
    }

    public final void f() {
        if (this.x != null && this.a.d.getMeasuredHeight() != 0 && this.a.d.getMeasuredWidth() != 0) {
            dz4 dz4Var = new dz4(this, (byte) 11);
            cue cueVar = this.a.d.c;
            synchronized (cueVar.c) {
                try {
                    c1 c1Var = cueVar.d;
                    if (c1Var != null) {
                        c1Var.post(new psf(cueVar, dz4Var, (byte) 0));
                    }
                } catch (Exception e) {
                    qe4.g(e, true);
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
        long G1 = z77.G1(this.x.a.peer);
        boolean D = nth.D(G1);
        int i = zhf.w0;
        if (D) {
            return iif.r(gg7.w1(l5.a(i).a).b2(Long.valueOf(G1)));
        }
        return gg7.w1(l5.a(i).a).O0(Long.valueOf(-G1)).title;
    }

    public xd5 getPrimaryView() {
        return this.c;
    }

    public final void h(boolean z, boolean z2) {
        if (this.b != z) {
            this.b = z;
            this.U = true;
            j(z2);
        }
    }

    public final void i(float f, float f2, float f3, float f4, float f5, boolean z) {
        if (this.h0 == f && this.i0 == f2 && this.j0 == f3 && this.k0 == f4 && this.l0 == f5) {
            return;
        }
        this.m0 = z;
        this.h0 = f;
        this.i0 = f2;
        this.j0 = f3;
        this.k0 = f4;
        this.l0 = f5;
        this.a.invalidate();
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        if (!this.T) {
            this.a.invalidate();
        }
        xd5 xd5Var = this.c;
        if (xd5Var != null) {
            xd5Var.invalidate();
            rd5 rd5Var = this.K;
            if (rd5Var.L4 == this.c) {
                rd5Var.b.invalidate();
            }
        }
        vd5 vd5Var = this.d;
        if (vd5Var != null) {
            vd5Var.invalidate();
            if (this.d.getParent() != null) {
                ((View) this.d.getParent()).invalidate();
            }
        }
        if (getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    public final void j(boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qe5.j(boolean):void");
    }

    public final void k(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qe5.k(boolean):void");
    }

    public final void l(int i) {
        int measuredWidth = this.y.getMeasuredWidth() - pm.M(6.0f);
        if ((this.I0 != i && i > 0) || (this.J0 != measuredWidth && measuredWidth > 0)) {
            if (i != 0) {
                this.I0 = i;
            }
            if (measuredWidth != 0) {
                this.J0 = measuredWidth;
            }
            this.P.h(measuredWidth - i, 0);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.o0.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.o0.J();
    }

    @Override
    public final void onMeasure(int r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qe5.onMeasure(int, int):void");
    }

    public void setAmplitude(double r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qe5.setAmplitude(double):void");
    }

    public void setPrimaryView(xd5 xd5Var) {
        if (this.c != xd5Var) {
            this.c = xd5Var;
            this.U = true;
            j(true);
        }
    }

    public void setSecondaryView(vd5 vd5Var) {
        if (this.d != vd5Var) {
            this.d = vd5Var;
            this.U = true;
            j(true);
        }
    }

    public void setTabletGridView(xd5 xd5Var) {
        if (this.e != xd5Var) {
            this.e = xd5Var;
            j(true);
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
    }
}
