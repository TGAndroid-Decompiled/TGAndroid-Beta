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
public final class jh5 extends FrameLayout implements oi5 {
    public vh7 A0;
    public int B0;
    public int C0;
    public int D0;
    public final Paint E;
    public ValueAnimator E0;
    public boolean F;
    public int F0;
    public final ze2 G;
    public int G0;
    public final jg5 H;
    public ValueAnimator H0;
    public boolean I;
    public boolean I0;
    public float J;
    public final FrameLayout K;
    public final int L;
    public final xxa M;
    public int N;
    public final jy0 O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public float S;
    public final Paint T;
    public final fd9 U;
    public final ImageView V;
    public boolean W;
    public final fh5 a;
    public float a0;
    public boolean b;
    public final ih5 b0;
    public qg5 c;
    public ValueAnimator c0;
    public og5 d;
    public boolean d0;
    public qg5 e;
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
    public pi5 n0;
    public boolean o0;
    public float p0;
    public Bitmap q0;
    public boolean r;
    public Paint r0;
    public boolean s;
    public boolean s0;
    public float t0;
    public final s63 u0;
    public final Drawable v0;
    public boolean w;
    public float w0;
    public af2 x;
    public ImageView x0;
    public final ki5 y;
    public boolean y0;
    public final Rect z0;

    public jh5(ki5 ki5Var, ze2 ze2Var, jg5 jg5Var) {
        super(ki5Var.getContext());
        this.E = new Paint(1);
        Paint paint = new Paint(1);
        this.T = paint;
        this.a0 = 1.0f;
        this.l0 = new ImageReceiver(null);
        this.m0 = new ArrayList();
        this.z0 = new Rect();
        this.G = ze2Var;
        int i = jg5Var.a;
        this.L = i;
        s63 s63Var = new s63(ki5Var.getContext(), 2131230929);
        this.u0 = s63Var;
        s63Var.a(true, false);
        s63Var.i = -bm.M(4.0f);
        s63Var.j = bm.M(6.0f);
        s63Var.k = bm.M(6.0f);
        s63Var.invalidateSelf();
        float O = bm.O(3.4f);
        s63Var.c.setStrokeWidth(O);
        s63Var.d.setStrokeWidth(O * 1.47f);
        this.v0 = ki5Var.getContext().getResources().getDrawable(2131232709).mutate();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(bm.o());
        textPaint.setTextSize(bm.M(13.0f));
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setTypeface(bm.o());
        textPaint2.setTextSize(bm.M(15.0f));
        textPaint2.setColor(-1);
        String M0 = wi6.M0(2131742697, null);
        String M02 = wi6.M0(2131742694, null);
        int M = bm.M(400.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayout = new StaticLayout(M02, textPaint, M, alignment, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(wi6.a0("VoipVideoNotAvailable", null, 2131742699, wi6.G(pk7.u1(i).n4.b1.f(), "Participants", new Object[0])), textPaint, bm.M(400.0f), alignment, 1.0f, 0.0f, false);
        String M03 = wi6.M0(2131742695, null);
        fh5 fh5Var = new fh5(this, ki5Var.getContext(), ze2Var, ki5Var, textPaint, staticLayout2, textPaint2, M03, textPaint2.measureText(M03), staticLayout, jg5Var, M0, textPaint.measureText(M0));
        this.a = fh5Var;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        b0d b0dVar = fh5Var.d;
        b0dVar.setScalingType(scalingType);
        this.y = ki5Var;
        this.H = jg5Var;
        b0dVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new gh5(this));
        TextureView textureView = fh5Var.e;
        if (textureView != null) {
            b0dVar.setBackgroundRenderer(textureView);
            if (!b0dVar.c.P) {
                textureView.setAlpha(0.0f);
            }
        }
        setClipChildren(false);
        b0dVar.setAlpha(0.0f);
        addView(fh5Var);
        ih5 ih5Var = new ih5(this, getContext());
        this.b0 = ih5Var;
        addView(ih5Var);
        xxa xxaVar = new xxa(ki5Var.getContext());
        this.M = xxaVar;
        xxaVar.setTextSize(13);
        xxaVar.setTextColor(fp2.p(-1, 229));
        xxaVar.setTypeface(bm.o());
        xxaVar.setFullTextMaxLines(1);
        xxaVar.setBuildFullLayout(true);
        FrameLayout frameLayout = new FrameLayout(ki5Var.getContext());
        this.K = frameLayout;
        frameLayout.addView(xxaVar, o6f.d(-1, -2.0f, 19, 32.0f, 0.0f, 8.0f, 0.0f));
        addView(frameLayout, o6f.c(32.0f, -1));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.M(2.0f));
        paint.setColor(p0c.v0(null, p0c.Zg, false));
        frameLayout.setClipChildren(false);
        ?? imageView = new ImageView(ki5Var.getContext());
        this.U = imageView;
        addView((View) imageView, o6f.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        ImageView imageView2 = new ImageView(ki5Var.getContext());
        this.V = imageView2;
        addView(imageView2, o6f.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        imageView2.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        imageView2.setImageDrawable(ki5Var.getContext().getDrawable(2131232844));
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        int M2 = bm.M(19.0f);
        int p = fp2.p(-1, 100);
        tx9 h0 = p0c.h0(M2, M2, M2, M2, 0, p, p);
        jy0 jy0Var = new jy0((byte) 4, ki5Var.getContext(), this);
        this.O = jy0Var;
        jy0Var.setText(wi6.M0(2131742693, null));
        jy0Var.setTextSize(1, 15.0f);
        jy0Var.setTypeface(bm.o());
        jy0Var.setPadding(bm.M(21.0f), 0, bm.M(21.0f), 0);
        jy0Var.setTextColor(-1);
        jy0Var.setBackground(h0);
        jy0Var.setGravity(17);
        jy0Var.setOnClickListener(new uf5(this, (byte) 1));
        addView(jy0Var, o6f.e(-2, 38, 51));
    }

    public static jh5 c(ArrayList arrayList, de5 de5Var, qg5 qg5Var, og5 og5Var, qg5 qg5Var2, af2 af2Var, ze2 ze2Var, jg5 jg5Var) {
        jh5 jh5Var;
        int i = 0;
        while (true) {
            if (i < arrayList.size()) {
                if (af2Var.equals(((jh5) arrayList.get(i)).x)) {
                    jh5Var = (jh5) arrayList.get(i);
                    break;
                }
                i++;
            } else {
                jh5Var = null;
                break;
            }
        }
        if (jh5Var == null) {
            jh5Var = new jh5(de5Var, ze2Var, jg5Var);
        }
        if (qg5Var != null) {
            jh5Var.setPrimaryView(qg5Var);
        }
        if (og5Var != null) {
            jh5Var.setSecondaryView(og5Var);
        }
        if (qg5Var2 != null) {
            jh5Var.setTabletGridView(qg5Var2);
        }
        return jh5Var;
    }

    @Override
    public final void a() {
        invalidate();
        k(true);
        ih5 ih5Var = this.b0;
        if (ih5Var.getVisibility() == 0) {
            ih5Var.a(true);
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
                af2 af2Var = this.x;
                sharedInstance.removeRemoteSink(af2Var.a, af2Var.b);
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
            af2 af2Var = this.x;
            boolean z = af2Var.b;
            TLRPC.GroupCallParticipant groupCallParticipant = af2Var.a;
            if (z) {
                str = groupCallParticipant.presentationEndpoint;
            } else {
                str = groupCallParticipant.videoEndpoint;
            }
            Bitmap bitmap = (Bitmap) hashMap.get(str);
            this.q0 = bitmap;
            this.a.setThumb(bitmap);
            if (this.q0 == null) {
                long F1 = fc7.F1(this.x.a.peer);
                af2 af2Var2 = this.x;
                boolean z2 = af2Var2.a.self;
                ImageReceiver imageReceiver = this.l0;
                if (z2 && af2Var2.b) {
                    imageReceiver.e0(new cp7(false, -14602694, -13935795, -14395293, -14203560));
                    return;
                }
                int i = (F1 > 0L ? 1 : (F1 == 0L ? 0 : -1));
                int i2 = this.L;
                if (i > 0) {
                    TLRPC.User Z1 = pk7.u1(i2).Z1(Long.valueOf(F1));
                    gu5 l = gu5.l(i2, 1, Z1);
                    if (Z1 != null) {
                        f2 = ad0.c(Z1.id);
                    } else {
                        f2 = fp2.f(0.2f, -16777216, -1);
                    }
                    imageReceiver.b0(l, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{fp2.f(0.2f, f2, -16777216), fp2.f(0.4f, f2, -16777216)}), null, Z1, 0);
                    return;
                }
                TLRPC.Chat M0 = pk7.u1(i2).M0(Long.valueOf(-F1));
                gu5 a = gu5.a(1, M0);
                if (M0 != null) {
                    f = ad0.c(M0.id);
                } else {
                    f = fp2.f(0.2f, -16777216, -1);
                }
                imageReceiver.b0(a, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{fp2.f(0.2f, f, -16777216), fp2.f(0.4f, f, -16777216)}), null, M0, 0);
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M;
        boolean z = this.w;
        ki5 ki5Var = this.y;
        fh5 fh5Var = this.a;
        if (z) {
            float y = (fh5Var.getY() + fh5Var.getMeasuredHeight()) - fh5Var.O;
            FrameLayout frameLayout = this.K;
            float measuredHeight = (y - frameLayout.getMeasuredHeight()) + this.p0;
            boolean z2 = this.h;
            fd9 fd9Var = this.U;
            if (!z2 && !this.f) {
                if (!this.b && !this.r) {
                    if (this.d != null) {
                        frameLayout.setAlpha(1.0f - ki5Var.c);
                        fd9Var.setAlpha(1.0f - ki5Var.c);
                    } else {
                        frameLayout.setAlpha(1.0f);
                        fd9Var.setAlpha(1.0f);
                    }
                } else {
                    if (!jg5.q5 && !jg5.r5) {
                        measuredHeight = j47.z(1.0f, ki5Var.a0, bm.M(90.0f) * ki5Var.c, measuredHeight);
                    }
                    frameLayout.setAlpha(1.0f);
                    fd9Var.setAlpha(1.0f);
                }
            } else {
                frameLayout.setAlpha(1.0f - ki5Var.n);
                fd9Var.setAlpha(1.0f - ki5Var.n);
            }
            boolean z3 = this.b;
            xxa xxaVar = this.M;
            if (!z3 && !this.r) {
                xxaVar.setFullAlpha(0.0f);
            } else {
                xxaVar.setFullAlpha(ki5Var.c);
            }
            fd9Var.setTranslationX(frameLayout.getX());
            fd9Var.setTranslationY(measuredHeight - bm.M(2.0f));
            ImageView imageView = this.V;
            if (imageView.getVisibility() == 0) {
                imageView.setTranslationX((fh5Var.getMeasuredWidth() - (fh5Var.P * 2.0f)) - bm.M(32.0f));
                imageView.setTranslationY(measuredHeight - bm.M(2.0f));
                imageView.setAlpha(Math.min(1.0f - ki5Var.c, 1.0f - ki5Var.n));
            }
            frameLayout.setTranslationY(measuredHeight);
            if (this.y0) {
                M = 0.0f;
            } else {
                M = bm.M(6.0f) * ki5Var.c;
            }
            frameLayout.setTranslationX(M);
        }
        super.dispatchDraw(canvas);
        if (this.w) {
            pi5 pi5Var = this.n0;
            if (pi5Var != null) {
                boolean z4 = pi5Var.e;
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
            float f5 = (1.0f - ki5Var.n) * (1.0f - ki5Var.c) * f4;
            if (f4 > 0.0f) {
                int i = (int) (f5 * 255.0f);
                Paint paint = this.T;
                paint.setAlpha(i);
                float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / bm.M(300.0f))) * 0.1f) + 0.9f;
                canvas.save();
                RectF rectF = bm.P;
                rectF.set(fh5Var.getX() + fh5Var.P, fh5Var.getY() + fh5Var.O, (fh5Var.getX() + fh5Var.getMeasuredWidth()) - fh5Var.P, (fh5Var.getY() + fh5Var.getMeasuredHeight()) - fh5Var.O);
                canvas.scale(max, max, rectF.centerX(), rectF.centerY());
                canvas.translate(0.0f, this.p0);
                float f6 = fh5Var.b;
                canvas.drawRoundRect(rectF, f6, f6, paint);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.o0 && (view == this.a || view == this.b0)) {
            float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / bm.M(300.0f))) * 0.1f) + 0.9f;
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
        pi5 pi5Var = this.n0;
        if (pi5Var != null) {
            this.H.h4.add(pi5Var);
            this.n0.b();
            pi5 pi5Var2 = this.n0;
            pi5Var2.c = null;
            pi5Var2.c(false);
        }
        this.n0 = null;
    }

    public final void f() {
        if (this.x != null && this.a.d.getMeasuredHeight() != 0 && this.a.d.getMeasuredWidth() != 0) {
            c45 c45Var = new c45(this, (byte) 8);
            pzb pzbVar = this.a.d.c;
            synchronized (pzbVar.c) {
                try {
                    d1 d1Var = pzbVar.d;
                    if (d1Var != null) {
                        d1Var.post(new dtc(pzbVar, c45Var, (byte) 11));
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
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
        long F1 = fc7.F1(this.x.a.peer);
        boolean D = qi3.D(F1);
        int i = znc.t0;
        if (D) {
            return moc.r(pk7.u1(k5.a(i).a).Z1(Long.valueOf(F1)));
        }
        return pk7.u1(k5.a(i).a).M0(Long.valueOf(-F1)).title;
    }

    public qg5 getPrimaryView() {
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
        qg5 qg5Var = this.c;
        if (qg5Var != null) {
            qg5Var.invalidate();
            jg5 jg5Var = this.H;
            if (jg5Var.I4 == this.c) {
                jg5Var.b.invalidate();
            }
        }
        og5 og5Var = this.d;
        if (og5Var != null) {
            og5Var.invalidate();
            if (this.d.getParent() != null) {
                ((View) this.d.getParent()).invalidate();
            }
        }
        if (getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    public final void j(boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jh5.j(boolean):void");
    }

    public final void k(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jh5.k(boolean):void");
    }

    public final void l(int i) {
        int measuredWidth = this.y.getMeasuredWidth() - bm.M(6.0f);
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
        this.l0.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.l0.J();
    }

    @Override
    public final void onMeasure(int r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jh5.onMeasure(int, int):void");
    }

    public void setAmplitude(double r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jh5.setAmplitude(double):void");
    }

    public void setPrimaryView(qg5 qg5Var) {
        if (this.c != qg5Var) {
            this.c = qg5Var;
            this.R = true;
            j(true);
        }
    }

    public void setSecondaryView(og5 og5Var) {
        if (this.d != og5Var) {
            this.d = og5Var;
            this.R = true;
            j(true);
        }
    }

    public void setTabletGridView(qg5 qg5Var) {
        if (this.e != qg5Var) {
            this.e = qg5Var;
            j(true);
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
    }
}
