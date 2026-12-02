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
public final class kd5 extends FrameLayout implements qe5 {
    public kd7 A0;
    public int B0;
    public int C0;
    public int D0;
    public final Paint E;
    public ValueAnimator E0;
    public boolean F;
    public int F0;
    public final yd2 G;
    public int G0;
    public final jc5 H;
    public ValueAnimator H0;
    public boolean I;
    public boolean I0;
    public float J;
    public final FrameLayout K;
    public final int L;
    public final era M;
    public int N;
    public final qx0 O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public float S;
    public final Paint T;
    public final w69 U;
    public final ImageView V;
    public boolean W;
    public final gd5 a;
    public float a0;
    public boolean b;
    public final jd5 b0;
    public qc5 c;
    public ValueAnimator c0;
    public oc5 d;
    public boolean d0;
    public qc5 e;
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
    public re5 n0;
    public boolean o0;
    public float p0;
    public Bitmap q0;
    public boolean r;
    public Paint r0;
    public boolean s;
    public boolean s0;
    public float t0;
    public final i53 u0;
    public final Drawable v0;
    public boolean w;
    public float w0;
    public zd2 x;
    public ImageView x0;
    public final me5 y;
    public boolean y0;
    public final Rect z0;

    public kd5(me5 me5Var, yd2 yd2Var, jc5 jc5Var) {
        super(me5Var.getContext());
        this.E = new Paint(1);
        Paint paint = new Paint(1);
        this.T = paint;
        this.a0 = 1.0f;
        this.l0 = new ImageReceiver(null);
        this.m0 = new ArrayList();
        this.z0 = new Rect();
        this.G = yd2Var;
        int i = jc5Var.a;
        this.L = i;
        i53 i53Var = new i53(me5Var.getContext(), 2131230929, -1);
        this.u0 = i53Var;
        i53Var.a(true, false);
        i53Var.i = -gl.M(4.0f);
        i53Var.j = gl.M(6.0f);
        i53Var.k = gl.M(6.0f);
        i53Var.invalidateSelf();
        float O = gl.O(3.4f);
        i53Var.c.setStrokeWidth(O);
        i53Var.d.setStrokeWidth(O * 1.47f);
        this.v0 = me5Var.getContext().getResources().getDrawable(2131232699).mutate();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(gl.o());
        textPaint.setTextSize(gl.M(13.0f));
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setTypeface(gl.o());
        textPaint2.setTextSize(gl.M(15.0f));
        textPaint2.setColor(-1);
        String M0 = ue6.M0(2131742863, null);
        String M02 = ue6.M0(2131742860, null);
        int M = gl.M(400.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayout = new StaticLayout(M02, textPaint, M, alignment, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(ue6.a0("VoipVideoNotAvailable", null, 2131742865, ue6.G(fg7.s1(i).l4.V0.f(), "Participants", new Object[0])), textPaint, gl.M(400.0f), alignment, 1.0f, 0.0f, false);
        String M03 = ue6.M0(2131742861, null);
        gd5 gd5Var = new gd5(this, me5Var.getContext(), yd2Var, me5Var, textPaint, staticLayout2, textPaint2, M03, textPaint2.measureText(M03), staticLayout, jc5Var, M0, textPaint.measureText(M0));
        this.a = gd5Var;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        orc orcVar = gd5Var.d;
        orcVar.setScalingType(scalingType);
        this.y = me5Var;
        this.H = jc5Var;
        orcVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new hd5(this));
        TextureView textureView = gd5Var.e;
        if (textureView != null) {
            orcVar.setBackgroundRenderer(textureView);
            if (!orcVar.c.P) {
                textureView.setAlpha(0.0f);
            }
        }
        setClipChildren(false);
        orcVar.setAlpha(0.0f);
        addView(gd5Var);
        jd5 jd5Var = new jd5(this, getContext());
        this.b0 = jd5Var;
        addView(jd5Var);
        era eraVar = new era(me5Var.getContext());
        this.M = eraVar;
        eraVar.setTextSize(13);
        eraVar.setTextColor(yn2.o(-1, 229));
        eraVar.setTypeface(gl.o());
        eraVar.setFullTextMaxLines(1);
        eraVar.setBuildFullLayout(true);
        FrameLayout frameLayout = new FrameLayout(me5Var.getContext());
        this.K = frameLayout;
        frameLayout.addView(eraVar, vxe.d(-1, -2.0f, 19, 32.0f, 0.0f, 8.0f, 0.0f));
        addView(frameLayout, vxe.c(32.0f, -1));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(gl.M(2.0f));
        paint.setColor(etb.w0(null, etb.hh, false));
        frameLayout.setClipChildren(false);
        ?? imageView = new ImageView(me5Var.getContext());
        this.U = imageView;
        addView((View) imageView, vxe.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        ImageView imageView2 = new ImageView(me5Var.getContext());
        this.V = imageView2;
        addView(imageView2, vxe.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        imageView2.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        imageView2.setImageDrawable(me5Var.getContext().getDrawable(2131232833));
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        int M2 = gl.M(19.0f);
        int o = yn2.o(-1, 100);
        rf0 i0 = etb.i0(M2, M2, M2, M2, 0, o, o);
        qx0 qx0Var = new qx0((byte) 4, me5Var.getContext(), this);
        this.O = qx0Var;
        qx0Var.setText(ue6.M0(2131742859, null));
        qx0Var.setTextSize(1, 15.0f);
        qx0Var.setTypeface(gl.o());
        qx0Var.setPadding(gl.M(21.0f), 0, gl.M(21.0f), 0);
        qx0Var.setTextColor(-1);
        qx0Var.setBackground(i0);
        qx0Var.setGravity(17);
        qx0Var.setOnClickListener(new ri3(this, (byte) 28));
        addView(qx0Var, vxe.e(-2, 38, 51));
    }

    public static kd5 c(ArrayList arrayList, ea5 ea5Var, qc5 qc5Var, oc5 oc5Var, qc5 qc5Var2, zd2 zd2Var, yd2 yd2Var, jc5 jc5Var) {
        kd5 kd5Var;
        int i = 0;
        while (true) {
            if (i < arrayList.size()) {
                if (zd2Var.equals(((kd5) arrayList.get(i)).x)) {
                    kd5Var = (kd5) arrayList.get(i);
                    break;
                }
                i++;
            } else {
                kd5Var = null;
                break;
            }
        }
        if (kd5Var == null) {
            kd5Var = new kd5(ea5Var, yd2Var, jc5Var);
        }
        if (qc5Var != null) {
            kd5Var.setPrimaryView(qc5Var);
        }
        if (oc5Var != null) {
            kd5Var.setSecondaryView(oc5Var);
        }
        if (qc5Var2 != null) {
            kd5Var.setTabletGridView(qc5Var2);
        }
        return kd5Var;
    }

    @Override
    public final void a() {
        invalidate();
        k(true);
        jd5 jd5Var = this.b0;
        if (jd5Var.getVisibility() == 0) {
            jd5Var.a(true);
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
                zd2 zd2Var = this.x;
                sharedInstance.removeRemoteSink(zd2Var.a, zd2Var.b);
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
            zd2 zd2Var = this.x;
            boolean z = zd2Var.b;
            TLRPC.GroupCallParticipant groupCallParticipant = zd2Var.a;
            if (z) {
                str = groupCallParticipant.presentationEndpoint;
            } else {
                str = groupCallParticipant.videoEndpoint;
            }
            Bitmap bitmap = (Bitmap) hashMap.get(str);
            this.q0 = bitmap;
            this.a.setThumb(bitmap);
            if (this.q0 == null) {
                long B1 = z77.B1(this.x.a.peer);
                zd2 zd2Var2 = this.x;
                boolean z2 = zd2Var2.a.self;
                ImageReceiver imageReceiver = this.l0;
                if (z2 && zd2Var2.b) {
                    imageReceiver.g0(new tk7(-14602694, -13935795, -14395293, -14203560, true, false));
                    return;
                }
                int i = (B1 > 0L ? 1 : (B1 == 0L ? 0 : -1));
                int i2 = this.L;
                if (i > 0) {
                    TLRPC.User X1 = fg7.s1(i2).X1(Long.valueOf(B1));
                    iq5 l = iq5.l(i2, 1, X1);
                    if (X1 != null) {
                        f2 = bc0.c(X1.id);
                    } else {
                        f2 = yn2.f(0.2f, -16777216, -1);
                    }
                    imageReceiver.d0(l, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{yn2.f(0.2f, f2, -16777216), yn2.f(0.4f, f2, -16777216)}), null, X1, 0);
                    return;
                }
                TLRPC.Chat M0 = fg7.s1(i2).M0(Long.valueOf(-B1));
                iq5 a = iq5.a(1, M0);
                if (M0 != null) {
                    f = bc0.c(M0.id);
                } else {
                    f = yn2.f(0.2f, -16777216, -1);
                }
                imageReceiver.d0(a, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{yn2.f(0.2f, f, -16777216), yn2.f(0.4f, f, -16777216)}), null, M0, 0);
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M;
        boolean z = this.w;
        me5 me5Var = this.y;
        gd5 gd5Var = this.a;
        if (z) {
            float y = (gd5Var.getY() + gd5Var.getMeasuredHeight()) - gd5Var.O;
            FrameLayout frameLayout = this.K;
            float measuredHeight = (y - frameLayout.getMeasuredHeight()) + this.p0;
            boolean z2 = this.h;
            w69 w69Var = this.U;
            if (!z2 && !this.f) {
                if (!this.b && !this.r) {
                    if (this.d != null) {
                        frameLayout.setAlpha(1.0f - me5Var.c);
                        w69Var.setAlpha(1.0f - me5Var.c);
                    } else {
                        frameLayout.setAlpha(1.0f);
                        w69Var.setAlpha(1.0f);
                    }
                } else {
                    if (!jc5.q5 && !jc5.r5) {
                        measuredHeight = rw6.B(1.0f, me5Var.a0, gl.M(90.0f) * me5Var.c, measuredHeight);
                    }
                    frameLayout.setAlpha(1.0f);
                    w69Var.setAlpha(1.0f);
                }
            } else {
                frameLayout.setAlpha(1.0f - me5Var.n);
                w69Var.setAlpha(1.0f - me5Var.n);
            }
            boolean z3 = this.b;
            era eraVar = this.M;
            if (!z3 && !this.r) {
                eraVar.setFullAlpha(0.0f);
            } else {
                eraVar.setFullAlpha(me5Var.c);
            }
            w69Var.setTranslationX(frameLayout.getX());
            w69Var.setTranslationY(measuredHeight - gl.M(2.0f));
            ImageView imageView = this.V;
            if (imageView.getVisibility() == 0) {
                imageView.setTranslationX((gd5Var.getMeasuredWidth() - (gd5Var.P * 2.0f)) - gl.M(32.0f));
                imageView.setTranslationY(measuredHeight - gl.M(2.0f));
                imageView.setAlpha(Math.min(1.0f - me5Var.c, 1.0f - me5Var.n));
            }
            frameLayout.setTranslationY(measuredHeight);
            if (this.y0) {
                M = 0.0f;
            } else {
                M = gl.M(6.0f) * me5Var.c;
            }
            frameLayout.setTranslationX(M);
        }
        super.dispatchDraw(canvas);
        if (this.w) {
            re5 re5Var = this.n0;
            if (re5Var != null) {
                boolean z4 = re5Var.e;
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
            float f5 = (1.0f - me5Var.n) * (1.0f - me5Var.c) * f4;
            if (f4 > 0.0f) {
                int i = (int) (f5 * 255.0f);
                Paint paint = this.T;
                paint.setAlpha(i);
                float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / gl.M(300.0f))) * 0.1f) + 0.9f;
                canvas.save();
                RectF rectF = gl.P;
                rectF.set(gd5Var.getX() + gd5Var.P, gd5Var.getY() + gd5Var.O, (gd5Var.getX() + gd5Var.getMeasuredWidth()) - gd5Var.P, (gd5Var.getY() + gd5Var.getMeasuredHeight()) - gd5Var.O);
                canvas.scale(max, max, rectF.centerX(), rectF.centerY());
                canvas.translate(0.0f, this.p0);
                float f6 = gd5Var.b;
                canvas.drawRoundRect(rectF, f6, f6, paint);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.o0 && (view == this.a || view == this.b0)) {
            float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / gl.M(300.0f))) * 0.1f) + 0.9f;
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
        re5 re5Var = this.n0;
        if (re5Var != null) {
            this.H.h4.add(re5Var);
            this.n0.b();
            re5 re5Var2 = this.n0;
            re5Var2.c = null;
            re5Var2.c(false);
        }
        this.n0 = null;
    }

    public final void f() {
        if (this.x != null && this.a.d.getMeasuredHeight() != 0 && this.a.d.getMeasuredWidth() != 0) {
            t25 t25Var = new t25(this, (byte) 7);
            fsb fsbVar = this.a.d.c;
            synchronized (fsbVar.c) {
                try {
                    d1 d1Var = fsbVar.d;
                    if (d1Var != null) {
                        d1Var.post(new olc(fsbVar, t25Var, (byte) 3));
                    }
                } catch (Exception e) {
                    zd4.g(e, true);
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
        long B1 = z77.B1(this.x.a.peer);
        boolean D = bh3.D(B1);
        int i = dgc.t0;
        if (D) {
            return rgc.r(fg7.s1(k5.a(i).a).X1(Long.valueOf(B1)));
        }
        return fg7.s1(k5.a(i).a).M0(Long.valueOf(-B1)).title;
    }

    public qc5 getPrimaryView() {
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
        qc5 qc5Var = this.c;
        if (qc5Var != null) {
            qc5Var.invalidate();
            jc5 jc5Var = this.H;
            if (jc5Var.I4 == this.c) {
                jc5Var.b.invalidate();
            }
        }
        oc5 oc5Var = this.d;
        if (oc5Var != null) {
            oc5Var.invalidate();
            if (this.d.getParent() != null) {
                ((View) this.d.getParent()).invalidate();
            }
        }
        if (getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    public final void j(boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kd5.j(boolean):void");
    }

    public final void k(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kd5.k(boolean):void");
    }

    public final void l(int i) {
        int measuredWidth = this.y.getMeasuredWidth() - gl.M(6.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kd5.onMeasure(int, int):void");
    }

    public void setAmplitude(double r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kd5.setAmplitude(double):void");
    }

    public void setPrimaryView(qc5 qc5Var) {
        if (this.c != qc5Var) {
            this.c = qc5Var;
            this.R = true;
            j(true);
        }
    }

    public void setSecondaryView(oc5 oc5Var) {
        if (this.d != oc5Var) {
            this.d = oc5Var;
            this.R = true;
            j(true);
        }
    }

    public void setTabletGridView(qc5 qc5Var) {
        if (this.e != qc5Var) {
            this.e = qc5Var;
            j(true);
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
    }
}
