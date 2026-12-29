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
public final class nh5 extends FrameLayout implements li5 {
    public ImageView A0;
    public boolean B0;
    public final Rect C0;
    public lh7 D0;
    public int E0;
    public int F0;
    public int G0;
    public final Paint H;
    public ValueAnimator H0;
    public boolean I;
    public int I0;
    public final oe2 J;
    public int J0;
    public final og5 K;
    public ValueAnimator K0;
    public boolean L;
    public boolean L0;
    public float M;
    public final FrameLayout N;
    public final int O;
    public final bwa P;
    public int Q;
    public final vy0 R;
    public boolean S;
    public boolean T;
    public boolean U;
    public float V;
    public final Paint W;
    public final jh5 a;
    public final lc9 a0;
    public boolean b;
    public final ImageView b0;
    public ug5 c;
    public boolean c0;
    public sg5 d;
    public float d0;
    public ug5 e;
    public final mh5 e0;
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
    public mi5 q0;
    public boolean r;
    public boolean r0;
    public boolean s;
    public float s0;
    public Bitmap t0;
    public Paint u0;
    public boolean v0;
    public boolean w;
    public float w0;
    public pe2 x;
    public final a63 x0;
    public final hi5 y;
    public final Drawable y0;
    public float z0;

    public nh5(hi5 hi5Var, oe2 oe2Var, og5 og5Var) {
        super(hi5Var.getContext());
        this.H = new Paint(1);
        Paint paint = new Paint(1);
        this.W = paint;
        this.d0 = 1.0f;
        this.o0 = new ImageReceiver(null);
        this.p0 = new ArrayList();
        this.C0 = new Rect();
        this.J = oe2Var;
        int i = og5Var.a;
        this.O = i;
        a63 a63Var = new a63(hi5Var.getContext(), 2131230930);
        this.x0 = a63Var;
        a63Var.a(true, false);
        a63Var.i = -nm.M(4.0f);
        a63Var.j = nm.M(6.0f);
        a63Var.k = nm.M(6.0f);
        a63Var.invalidateSelf();
        float O = nm.O(3.4f);
        a63Var.c.setStrokeWidth(O);
        a63Var.d.setStrokeWidth(O * 1.47f);
        this.y0 = hi5Var.getContext().getResources().getDrawable(2131232710).mutate();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(nm.o());
        textPaint.setTextSize(nm.M(13.0f));
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setTypeface(nm.o());
        textPaint2.setTextSize(nm.M(15.0f));
        textPaint2.setColor(-1);
        String M0 = fj6.M0(2131742634, null);
        String M02 = fj6.M0(2131742631, null);
        int M = nm.M(400.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayout = new StaticLayout(M02, textPaint, M, alignment, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(fj6.a0("VoipVideoNotAvailable", null, 2131742636, fj6.G(mk7.w1(i).r4.e1.f(), "Participants", new Object[0])), textPaint, nm.M(400.0f), alignment, 1.0f, 0.0f, false);
        String M03 = fj6.M0(2131742632, null);
        jh5 jh5Var = new jh5(this, hi5Var.getContext(), oe2Var, hi5Var, textPaint, staticLayout2, textPaint2, M03, textPaint2.measureText(M03), staticLayout, og5Var, M0, textPaint.measureText(M0));
        this.a = jh5Var;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        dnf dnfVar = jh5Var.d;
        dnfVar.setScalingType(scalingType);
        this.y = hi5Var;
        this.K = og5Var;
        dnfVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new kh5(this));
        TextureView textureView = jh5Var.e;
        if (textureView != null) {
            dnfVar.setBackgroundRenderer(textureView);
            if (!dnfVar.c.S) {
                textureView.setAlpha(0.0f);
            }
        }
        setClipChildren(false);
        dnfVar.setAlpha(0.0f);
        addView(jh5Var);
        mh5 mh5Var = new mh5(this, getContext());
        this.e0 = mh5Var;
        addView(mh5Var);
        bwa bwaVar = new bwa(hi5Var.getContext());
        this.P = bwaVar;
        bwaVar.setTextSize(13);
        bwaVar.setTextColor(so2.p(-1, 229));
        bwaVar.setTypeface(nm.o());
        bwaVar.setFullTextMaxLines(1);
        bwaVar.setBuildFullLayout(true);
        FrameLayout frameLayout = new FrameLayout(hi5Var.getContext());
        this.N = frameLayout;
        frameLayout.addView(bwaVar, euh.d(-1, -2.0f, 19, 32.0f, 0.0f, 8.0f, 0.0f));
        addView(frameLayout, euh.c(32.0f, -1));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(nm.M(2.0f));
        paint.setColor(yle.v0(null, yle.Zg, false));
        frameLayout.setClipChildren(false);
        ?? imageView = new ImageView(hi5Var.getContext());
        this.a0 = imageView;
        addView((View) imageView, euh.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        ImageView imageView2 = new ImageView(hi5Var.getContext());
        this.b0 = imageView2;
        addView(imageView2, euh.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        imageView2.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        imageView2.setImageDrawable(hi5Var.getContext().getDrawable(2131232845));
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        int M2 = nm.M(19.0f);
        int p = so2.p(-1, 100);
        qw9 h0 = yle.h0(M2, M2, M2, M2, 0, p, p);
        vy0 vy0Var = new vy0((byte) 4, hi5Var.getContext(), this);
        this.R = vy0Var;
        vy0Var.setText(fj6.M0(2131742630, null));
        vy0Var.setTextSize(1, 15.0f);
        vy0Var.setTypeface(nm.o());
        vy0Var.setPadding(nm.M(21.0f), 0, nm.M(21.0f), 0);
        vy0Var.setTextColor(-1);
        vy0Var.setBackground(h0);
        vy0Var.setGravity(17);
        vy0Var.setOnClickListener(new t35(this, (byte) 3));
        addView(vy0Var, euh.e(-2, 38, 51));
    }

    public static nh5 c(ArrayList arrayList, ye5 ye5Var, ug5 ug5Var, sg5 sg5Var, ug5 ug5Var2, pe2 pe2Var, oe2 oe2Var, og5 og5Var) {
        nh5 nh5Var;
        int i = 0;
        while (true) {
            if (i < arrayList.size()) {
                if (pe2Var.equals(((nh5) arrayList.get(i)).x)) {
                    nh5Var = (nh5) arrayList.get(i);
                    break;
                }
                i++;
            } else {
                nh5Var = null;
                break;
            }
        }
        if (nh5Var == null) {
            nh5Var = new nh5(ye5Var, oe2Var, og5Var);
        }
        if (ug5Var != null) {
            nh5Var.setPrimaryView(ug5Var);
        }
        if (sg5Var != null) {
            nh5Var.setSecondaryView(sg5Var);
        }
        if (ug5Var2 != null) {
            nh5Var.setTabletGridView(ug5Var2);
        }
        return nh5Var;
    }

    @Override
    public final void a() {
        invalidate();
        k(true);
        mh5 mh5Var = this.e0;
        if (mh5Var.getVisibility() == 0) {
            mh5Var.a(true);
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
                pe2 pe2Var = this.x;
                sharedInstance.removeRemoteSink(pe2Var.a, pe2Var.b);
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
            pe2 pe2Var = this.x;
            boolean z = pe2Var.b;
            u3c u3cVar = pe2Var.a;
            if (z) {
                str = u3cVar.presentationEndpoint;
            } else {
                str = u3cVar.videoEndpoint;
            }
            Bitmap bitmap = (Bitmap) hashMap.get(str);
            this.t0 = bitmap;
            this.a.setThumb(bitmap);
            if (this.t0 == null) {
                long G1 = dc7.G1(this.x.a.peer);
                pe2 pe2Var2 = this.x;
                boolean z2 = pe2Var2.a.self;
                ImageReceiver imageReceiver = this.o0;
                if (z2 && pe2Var2.b) {
                    imageReceiver.e0(new bp7(false, -14602694, -13935795, -14395293, -14203560));
                    return;
                }
                int i = (G1 > 0L ? 1 : (G1 == 0L ? 0 : -1));
                int i2 = this.O;
                if (i > 0) {
                    k2d b2 = mk7.w1(i2).b2(Long.valueOf(G1));
                    au5 l = au5.l(i2, 1, b2);
                    if (b2 != null) {
                        f2 = sd0.c(b2.id);
                    } else {
                        f2 = so2.f(0.2f, -16777216, -1);
                    }
                    imageReceiver.b0(l, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{so2.f(0.2f, f2, -16777216), so2.f(0.4f, f2, -16777216)}), null, b2, 0);
                    return;
                }
                bxb O0 = mk7.w1(i2).O0(Long.valueOf(-G1));
                au5 a = au5.a(1, O0);
                if (O0 != null) {
                    f = sd0.c(O0.id);
                } else {
                    f = so2.f(0.2f, -16777216, -1);
                }
                imageReceiver.b0(a, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{so2.f(0.2f, f, -16777216), so2.f(0.4f, f, -16777216)}), null, O0, 0);
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M;
        boolean z = this.w;
        hi5 hi5Var = this.y;
        jh5 jh5Var = this.a;
        if (z) {
            float y = (jh5Var.getY() + jh5Var.getMeasuredHeight()) - jh5Var.R;
            FrameLayout frameLayout = this.N;
            float measuredHeight = (y - frameLayout.getMeasuredHeight()) + this.s0;
            boolean z2 = this.h;
            lc9 lc9Var = this.a0;
            if (!z2 && !this.f) {
                if (!this.b && !this.r) {
                    if (this.d != null) {
                        frameLayout.setAlpha(1.0f - hi5Var.c);
                        lc9Var.setAlpha(1.0f - hi5Var.c);
                    } else {
                        frameLayout.setAlpha(1.0f);
                        lc9Var.setAlpha(1.0f);
                    }
                } else {
                    if (!og5.t5 && !og5.u5) {
                        measuredHeight = y69.d(1.0f, hi5Var.d0, nm.M(90.0f) * hi5Var.c, measuredHeight);
                    }
                    frameLayout.setAlpha(1.0f);
                    lc9Var.setAlpha(1.0f);
                }
            } else {
                frameLayout.setAlpha(1.0f - hi5Var.n);
                lc9Var.setAlpha(1.0f - hi5Var.n);
            }
            boolean z3 = this.b;
            bwa bwaVar = this.P;
            if (!z3 && !this.r) {
                bwaVar.setFullAlpha(0.0f);
            } else {
                bwaVar.setFullAlpha(hi5Var.c);
            }
            lc9Var.setTranslationX(frameLayout.getX());
            lc9Var.setTranslationY(measuredHeight - nm.M(2.0f));
            ImageView imageView = this.b0;
            if (imageView.getVisibility() == 0) {
                imageView.setTranslationX((jh5Var.getMeasuredWidth() - (jh5Var.S * 2.0f)) - nm.M(32.0f));
                imageView.setTranslationY(measuredHeight - nm.M(2.0f));
                imageView.setAlpha(Math.min(1.0f - hi5Var.c, 1.0f - hi5Var.n));
            }
            frameLayout.setTranslationY(measuredHeight);
            if (this.B0) {
                M = 0.0f;
            } else {
                M = nm.M(6.0f) * hi5Var.c;
            }
            frameLayout.setTranslationX(M);
        }
        super.dispatchDraw(canvas);
        if (this.w) {
            mi5 mi5Var = this.q0;
            if (mi5Var != null) {
                boolean z4 = mi5Var.e;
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
            float f5 = (1.0f - hi5Var.n) * (1.0f - hi5Var.c) * f4;
            if (f4 > 0.0f) {
                int i = (int) (f5 * 255.0f);
                Paint paint = this.W;
                paint.setAlpha(i);
                float max = (Math.max(0.0f, 1.0f - (Math.abs(this.s0) / nm.M(300.0f))) * 0.1f) + 0.9f;
                canvas.save();
                RectF rectF = nm.P;
                rectF.set(jh5Var.getX() + jh5Var.S, jh5Var.getY() + jh5Var.R, (jh5Var.getX() + jh5Var.getMeasuredWidth()) - jh5Var.S, (jh5Var.getY() + jh5Var.getMeasuredHeight()) - jh5Var.R);
                canvas.scale(max, max, rectF.centerX(), rectF.centerY());
                canvas.translate(0.0f, this.s0);
                float f6 = jh5Var.b;
                canvas.drawRoundRect(rectF, f6, f6, paint);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.r0 && (view == this.a || view == this.e0)) {
            float max = (Math.max(0.0f, 1.0f - (Math.abs(this.s0) / nm.M(300.0f))) * 0.1f) + 0.9f;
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
        mi5 mi5Var = this.q0;
        if (mi5Var != null) {
            this.K.k4.add(mi5Var);
            this.q0.b();
            mi5 mi5Var2 = this.q0;
            mi5Var2.c = null;
            mi5Var2.c(false);
        }
        this.q0 = null;
    }

    public final void f() {
        if (this.x != null && this.a.d.getMeasuredHeight() != 0 && this.a.d.getMeasuredWidth() != 0) {
            t15 t15Var = new t15(this, (byte) 11);
            ale aleVar = this.a.d.c;
            synchronized (aleVar.c) {
                try {
                    c1 c1Var = aleVar.d;
                    if (c1Var != null) {
                        c1Var.post(new lkf(aleVar, t15Var, (byte) 0));
                    }
                } catch (Exception e) {
                    ug4.g(e, true);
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
        long G1 = dc7.G1(this.x.a.peer);
        boolean D = gj3.D(G1);
        int i = t9f.w0;
        if (D) {
            return faf.r(mk7.w1(j5.a(i).a).b2(Long.valueOf(G1)));
        }
        return mk7.w1(j5.a(i).a).O0(Long.valueOf(-G1)).title;
    }

    public ug5 getPrimaryView() {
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
        ug5 ug5Var = this.c;
        if (ug5Var != null) {
            ug5Var.invalidate();
            og5 og5Var = this.K;
            if (og5Var.L4 == this.c) {
                og5Var.b.invalidate();
            }
        }
        sg5 sg5Var = this.d;
        if (sg5Var != null) {
            sg5Var.invalidate();
            if (this.d.getParent() != null) {
                ((View) this.d.getParent()).invalidate();
            }
        }
        if (getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    public final void j(boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nh5.j(boolean):void");
    }

    public final void k(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nh5.k(boolean):void");
    }

    public final void l(int i) {
        int measuredWidth = this.y.getMeasuredWidth() - nm.M(6.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nh5.onMeasure(int, int):void");
    }

    public void setAmplitude(double r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nh5.setAmplitude(double):void");
    }

    public void setPrimaryView(ug5 ug5Var) {
        if (this.c != ug5Var) {
            this.c = ug5Var;
            this.U = true;
            j(true);
        }
    }

    public void setSecondaryView(sg5 sg5Var) {
        if (this.d != sg5Var) {
            this.d = sg5Var;
            this.U = true;
            j(true);
        }
    }

    public void setTabletGridView(ug5 ug5Var) {
        if (this.e != ug5Var) {
            this.e = ug5Var;
            j(true);
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
    }
}
