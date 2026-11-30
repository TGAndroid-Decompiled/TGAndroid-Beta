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
public final class mc5 extends FrameLayout implements sd5 {
    public jc7 A0;
    public int B0;
    public int C0;
    public int D0;
    public final Paint E;
    public ValueAnimator E0;
    public boolean F;
    public int F0;
    public final ed2 G;
    public int G0;
    public final lb5 H;
    public ValueAnimator H0;
    public boolean I;
    public boolean I0;
    public float J;
    public final FrameLayout K;
    public final int L;
    public final xpa M;
    public int N;
    public final fx0 O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public float S;
    public final Paint T;
    public final s59 U;
    public final ImageView V;
    public boolean W;
    public final ic5 a;
    public float a0;
    public boolean b;
    public final lc5 b0;
    public sb5 c;
    public ValueAnimator c0;
    public qb5 d;
    public boolean d0;
    public sb5 e;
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
    public td5 n0;
    public boolean o0;
    public float p0;
    public Bitmap q0;
    public boolean r;
    public Paint r0;
    public boolean s;
    public boolean s0;
    public float t0;
    public final n43 u0;
    public final Drawable v0;
    public boolean w;
    public float w0;
    public fd2 x;
    public ImageView x0;
    public final od5 y;
    public boolean y0;
    public final Rect z0;

    public mc5(od5 od5Var, ed2 ed2Var, lb5 lb5Var) {
        super(od5Var.getContext());
        this.E = new Paint(1);
        Paint paint = new Paint(1);
        this.T = paint;
        this.a0 = 1.0f;
        this.l0 = new ImageReceiver(null);
        this.m0 = new ArrayList();
        this.z0 = new Rect();
        this.G = ed2Var;
        int i = lb5Var.a;
        this.L = i;
        n43 n43Var = new n43(od5Var.getContext(), 2131230929, -1);
        this.u0 = n43Var;
        n43Var.a(true, false);
        n43Var.i = -hl.M(4.0f);
        n43Var.j = hl.M(6.0f);
        n43Var.k = hl.M(6.0f);
        n43Var.invalidateSelf();
        float O = hl.O(3.4f);
        n43Var.c.setStrokeWidth(O);
        n43Var.d.setStrokeWidth(O * 1.47f);
        this.v0 = od5Var.getContext().getResources().getDrawable(2131232698).mutate();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(hl.o());
        textPaint.setTextSize(hl.M(13.0f));
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setTypeface(hl.o());
        textPaint2.setTextSize(hl.M(15.0f));
        textPaint2.setColor(-1);
        String M0 = xd6.M0(2131742868, null);
        String M02 = xd6.M0(2131742865, null);
        int M = hl.M(400.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayout = new StaticLayout(M02, textPaint, M, alignment, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(xd6.a0("VoipVideoNotAvailable", null, 2131742870, xd6.G(ef7.s1(i).l4.V0.f(), "Participants", new Object[0])), textPaint, hl.M(400.0f), alignment, 1.0f, 0.0f, false);
        String M03 = xd6.M0(2131742866, null);
        ic5 ic5Var = new ic5(this, od5Var.getContext(), ed2Var, od5Var, textPaint, staticLayout2, textPaint2, M03, textPaint2.measureText(M03), staticLayout, lb5Var, M0, textPaint.measureText(M0));
        this.a = ic5Var;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        jqc jqcVar = ic5Var.d;
        jqcVar.setScalingType(scalingType);
        this.y = od5Var;
        this.H = lb5Var;
        jqcVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new jc5(this));
        TextureView textureView = ic5Var.e;
        if (textureView != null) {
            jqcVar.setBackgroundRenderer(textureView);
            if (!jqcVar.c.P) {
                textureView.setAlpha(0.0f);
            }
        }
        setClipChildren(false);
        jqcVar.setAlpha(0.0f);
        addView(ic5Var);
        lc5 lc5Var = new lc5(this, getContext());
        this.b0 = lc5Var;
        addView(lc5Var);
        xpa xpaVar = new xpa(od5Var.getContext());
        this.M = xpaVar;
        xpaVar.setTextSize(13);
        xpaVar.setTextColor(fn2.o(-1, 229));
        xpaVar.setTypeface(hl.o());
        xpaVar.setFullTextMaxLines(1);
        xpaVar.setBuildFullLayout(true);
        FrameLayout frameLayout = new FrameLayout(od5Var.getContext());
        this.K = frameLayout;
        frameLayout.addView(xpaVar, rwe.d(-1, -2.0f, 19, 32.0f, 0.0f, 8.0f, 0.0f));
        addView(frameLayout, rwe.c(32.0f, -1));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(hl.M(2.0f));
        paint.setColor(xrb.w0(null, xrb.hh, false));
        frameLayout.setClipChildren(false);
        ?? imageView = new ImageView(od5Var.getContext());
        this.U = imageView;
        addView((View) imageView, rwe.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        ImageView imageView2 = new ImageView(od5Var.getContext());
        this.V = imageView2;
        addView(imageView2, rwe.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        imageView2.setPadding(hl.M(4.0f), hl.M(4.0f), hl.M(4.0f), hl.M(4.0f));
        imageView2.setImageDrawable(od5Var.getContext().getDrawable(2131232832));
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        int M2 = hl.M(19.0f);
        int o = fn2.o(-1, 100);
        hf0 i0 = xrb.i0(M2, M2, M2, M2, 0, o, o);
        fx0 fx0Var = new fx0((byte) 3, od5Var.getContext(), this);
        this.O = fx0Var;
        fx0Var.setText(xd6.M0(2131742864, null));
        fx0Var.setTextSize(1, 15.0f);
        fx0Var.setTypeface(hl.o());
        fx0Var.setPadding(hl.M(21.0f), 0, hl.M(21.0f), 0);
        fx0Var.setTextColor(-1);
        fx0Var.setBackground(i0);
        fx0Var.setGravity(17);
        fx0Var.setOnClickListener(new yh3(this, (byte) 28));
        addView(fx0Var, rwe.e(-2, 38, 51));
    }

    public static mc5 c(ArrayList arrayList, h95 h95Var, sb5 sb5Var, qb5 qb5Var, sb5 sb5Var2, fd2 fd2Var, ed2 ed2Var, lb5 lb5Var) {
        mc5 mc5Var;
        int i = 0;
        while (true) {
            if (i < arrayList.size()) {
                if (fd2Var.equals(((mc5) arrayList.get(i)).x)) {
                    mc5Var = (mc5) arrayList.get(i);
                    break;
                }
                i++;
            } else {
                mc5Var = null;
                break;
            }
        }
        if (mc5Var == null) {
            mc5Var = new mc5(h95Var, ed2Var, lb5Var);
        }
        if (sb5Var != null) {
            mc5Var.setPrimaryView(sb5Var);
        }
        if (qb5Var != null) {
            mc5Var.setSecondaryView(qb5Var);
        }
        if (sb5Var2 != null) {
            mc5Var.setTabletGridView(sb5Var2);
        }
        return mc5Var;
    }

    @Override
    public final void a() {
        invalidate();
        k(true);
        lc5 lc5Var = this.b0;
        if (lc5Var.getVisibility() == 0) {
            lc5Var.a(true);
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
                fd2 fd2Var = this.x;
                sharedInstance.removeRemoteSink(fd2Var.a, fd2Var.b);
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
            fd2 fd2Var = this.x;
            boolean z = fd2Var.b;
            TLRPC.GroupCallParticipant groupCallParticipant = fd2Var.a;
            if (z) {
                str = groupCallParticipant.presentationEndpoint;
            } else {
                str = groupCallParticipant.videoEndpoint;
            }
            Bitmap bitmap = (Bitmap) hashMap.get(str);
            this.q0 = bitmap;
            this.a.setThumb(bitmap);
            if (this.q0 == null) {
                long B1 = a77.B1(this.x.a.peer);
                fd2 fd2Var2 = this.x;
                boolean z2 = fd2Var2.a.self;
                ImageReceiver imageReceiver = this.l0;
                if (z2 && fd2Var2.b) {
                    imageReceiver.g0(new sj7(-14602694, -13935795, -14395293, -14203560, true, false));
                    return;
                }
                int i = (B1 > 0L ? 1 : (B1 == 0L ? 0 : -1));
                int i2 = this.L;
                if (i > 0) {
                    TLRPC.User X1 = ef7.s1(i2).X1(Long.valueOf(B1));
                    mp5 l = mp5.l(i2, 1, X1);
                    if (X1 != null) {
                        f2 = rb0.c(X1.id);
                    } else {
                        f2 = fn2.f(0.2f, -16777216, -1);
                    }
                    imageReceiver.d0(l, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{fn2.f(0.2f, f2, -16777216), fn2.f(0.4f, f2, -16777216)}), null, X1, 0);
                    return;
                }
                TLRPC.Chat M0 = ef7.s1(i2).M0(Long.valueOf(-B1));
                mp5 a = mp5.a(1, M0);
                if (M0 != null) {
                    f = rb0.c(M0.id);
                } else {
                    f = fn2.f(0.2f, -16777216, -1);
                }
                imageReceiver.d0(a, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{fn2.f(0.2f, f, -16777216), fn2.f(0.4f, f, -16777216)}), null, M0, 0);
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M;
        boolean z = this.w;
        od5 od5Var = this.y;
        ic5 ic5Var = this.a;
        if (z) {
            float y = (ic5Var.getY() + ic5Var.getMeasuredHeight()) - ic5Var.O;
            FrameLayout frameLayout = this.K;
            float measuredHeight = (y - frameLayout.getMeasuredHeight()) + this.p0;
            boolean z2 = this.h;
            s59 s59Var = this.U;
            if (!z2 && !this.f) {
                if (!this.b && !this.r) {
                    if (this.d != null) {
                        frameLayout.setAlpha(1.0f - od5Var.c);
                        s59Var.setAlpha(1.0f - od5Var.c);
                    } else {
                        frameLayout.setAlpha(1.0f);
                        s59Var.setAlpha(1.0f);
                    }
                } else {
                    if (!lb5.u5 && !lb5.v5) {
                        measuredHeight = uv6.B(1.0f, od5Var.a0, hl.M(90.0f) * od5Var.c, measuredHeight);
                    }
                    frameLayout.setAlpha(1.0f);
                    s59Var.setAlpha(1.0f);
                }
            } else {
                frameLayout.setAlpha(1.0f - od5Var.n);
                s59Var.setAlpha(1.0f - od5Var.n);
            }
            boolean z3 = this.b;
            xpa xpaVar = this.M;
            if (!z3 && !this.r) {
                xpaVar.setFullAlpha(0.0f);
            } else {
                xpaVar.setFullAlpha(od5Var.c);
            }
            s59Var.setTranslationX(frameLayout.getX());
            s59Var.setTranslationY(measuredHeight - hl.M(2.0f));
            ImageView imageView = this.V;
            if (imageView.getVisibility() == 0) {
                imageView.setTranslationX((ic5Var.getMeasuredWidth() - (ic5Var.P * 2.0f)) - hl.M(32.0f));
                imageView.setTranslationY(measuredHeight - hl.M(2.0f));
                imageView.setAlpha(Math.min(1.0f - od5Var.c, 1.0f - od5Var.n));
            }
            frameLayout.setTranslationY(measuredHeight);
            if (this.y0) {
                M = 0.0f;
            } else {
                M = hl.M(6.0f) * od5Var.c;
            }
            frameLayout.setTranslationX(M);
        }
        super.dispatchDraw(canvas);
        if (this.w) {
            td5 td5Var = this.n0;
            if (td5Var != null) {
                boolean z4 = td5Var.e;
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
            float f5 = (1.0f - od5Var.n) * (1.0f - od5Var.c) * f4;
            if (f4 > 0.0f) {
                int i = (int) (f5 * 255.0f);
                Paint paint = this.T;
                paint.setAlpha(i);
                float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / hl.M(300.0f))) * 0.1f) + 0.9f;
                canvas.save();
                RectF rectF = hl.P;
                rectF.set(ic5Var.getX() + ic5Var.P, ic5Var.getY() + ic5Var.O, (ic5Var.getX() + ic5Var.getMeasuredWidth()) - ic5Var.P, (ic5Var.getY() + ic5Var.getMeasuredHeight()) - ic5Var.O);
                canvas.scale(max, max, rectF.centerX(), rectF.centerY());
                canvas.translate(0.0f, this.p0);
                float f6 = ic5Var.b;
                canvas.drawRoundRect(rectF, f6, f6, paint);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.o0 && (view == this.a || view == this.b0)) {
            float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / hl.M(300.0f))) * 0.1f) + 0.9f;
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
        td5 td5Var = this.n0;
        if (td5Var != null) {
            this.H.l4.add(td5Var);
            this.n0.b();
            td5 td5Var2 = this.n0;
            td5Var2.c = null;
            td5Var2.c(false);
        }
        this.n0 = null;
    }

    public final void f() {
        if (this.x != null && this.a.d.getMeasuredHeight() != 0 && this.a.d.getMeasuredWidth() != 0) {
            n25 n25Var = new n25(this, (byte) 6);
            yqb yqbVar = this.a.d.c;
            synchronized (yqbVar.c) {
                try {
                    d1 d1Var = yqbVar.d;
                    if (d1Var != null) {
                        d1Var.post(new nnc(yqbVar, n25Var, (byte) 2));
                    }
                } catch (Exception e) {
                    ed4.g(e, true);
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
        long B1 = a77.B1(this.x.a.peer);
        boolean D = ig3.D(B1);
        int i = wec.t0;
        if (D) {
            return jfc.r(ef7.s1(k5.a(i).a).X1(Long.valueOf(B1)));
        }
        return ef7.s1(k5.a(i).a).M0(Long.valueOf(-B1)).title;
    }

    public sb5 getPrimaryView() {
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
        sb5 sb5Var = this.c;
        if (sb5Var != null) {
            sb5Var.invalidate();
            lb5 lb5Var = this.H;
            if (lb5Var.M4 == this.c) {
                lb5Var.b.invalidate();
            }
        }
        qb5 qb5Var = this.d;
        if (qb5Var != null) {
            qb5Var.invalidate();
            if (this.d.getParent() != null) {
                ((View) this.d.getParent()).invalidate();
            }
        }
        if (getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    public final void j(boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mc5.j(boolean):void");
    }

    public final void k(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mc5.k(boolean):void");
    }

    public final void l(int i) {
        int measuredWidth = this.y.getMeasuredWidth() - hl.M(6.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mc5.onMeasure(int, int):void");
    }

    public void setAmplitude(double r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mc5.setAmplitude(double):void");
    }

    public void setPrimaryView(sb5 sb5Var) {
        if (this.c != sb5Var) {
            this.c = sb5Var;
            this.R = true;
            j(true);
        }
    }

    public void setSecondaryView(qb5 qb5Var) {
        if (this.d != qb5Var) {
            this.d = qb5Var;
            this.R = true;
            j(true);
        }
    }

    public void setTabletGridView(sb5 sb5Var) {
        if (this.e != sb5Var) {
            this.e = sb5Var;
            j(true);
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
    }
}
