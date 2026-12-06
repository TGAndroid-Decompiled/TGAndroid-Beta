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
public final class te5 extends FrameLayout implements zf5 {
    public we7 A0;
    public int B0;
    public int C0;
    public int D0;
    public final Paint E;
    public ValueAnimator E0;
    public boolean F;
    public int F0;
    public final qe2 G;
    public int G0;
    public final td5 H;
    public ValueAnimator H0;
    public boolean I;
    public boolean I0;
    public float J;
    public final FrameLayout K;
    public final int L;
    public final tta M;
    public int N;
    public final iy0 O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public float S;
    public final Paint T;
    public final g99 U;
    public final ImageView V;
    public boolean W;
    public final pe5 a;
    public float a0;
    public boolean b;
    public final se5 b0;
    public ae5 c;
    public ValueAnimator c0;
    public yd5 d;
    public boolean d0;
    public ae5 e;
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
    public ag5 n0;
    public boolean o0;
    public float p0;
    public Bitmap q0;
    public boolean r;
    public Paint r0;
    public boolean s;
    public boolean s0;
    public float t0;
    public final f63 u0;
    public final Drawable v0;
    public boolean w;
    public float w0;
    public re2 x;
    public ImageView x0;
    public final vf5 y;
    public boolean y0;
    public final Rect z0;

    public te5(vf5 vf5Var, qe2 qe2Var, td5 td5Var) {
        super(vf5Var.getContext());
        this.E = new Paint(1);
        Paint paint = new Paint(1);
        this.T = paint;
        this.a0 = 1.0f;
        this.l0 = new ImageReceiver(null);
        this.m0 = new ArrayList();
        this.z0 = new Rect();
        this.G = qe2Var;
        int i = td5Var.a;
        this.L = i;
        f63 f63Var = new f63(vf5Var.getContext(), 2131230929, -1);
        this.u0 = f63Var;
        f63Var.a(true, false);
        f63Var.i = -ul.M(4.0f);
        f63Var.j = ul.M(6.0f);
        f63Var.k = ul.M(6.0f);
        f63Var.invalidateSelf();
        float O = ul.O(3.4f);
        f63Var.c.setStrokeWidth(O);
        f63Var.d.setStrokeWidth(O * 1.47f);
        this.v0 = vf5Var.getContext().getResources().getDrawable(2131232703).mutate();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(ul.o());
        textPaint.setTextSize(ul.M(13.0f));
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setTypeface(ul.o());
        textPaint2.setTextSize(ul.M(15.0f));
        textPaint2.setColor(-1);
        String M0 = fg6.M0(2131742818, null);
        String M02 = fg6.M0(2131742815, null);
        int M = ul.M(400.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayout = new StaticLayout(M02, textPaint, M, alignment, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(fg6.a0("VoipVideoNotAvailable", null, 2131742820, fg6.G(qh7.s1(i).n4.X0.f(), "Participants", new Object[0])), textPaint, ul.M(400.0f), alignment, 1.0f, 0.0f, false);
        String M03 = fg6.M0(2131742816, null);
        pe5 pe5Var = new pe5(this, vf5Var.getContext(), qe2Var, vf5Var, textPaint, staticLayout2, textPaint2, M03, textPaint2.measureText(M03), staticLayout, td5Var, M0, textPaint.measureText(M0));
        this.a = pe5Var;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        fuc fucVar = pe5Var.d;
        fucVar.setScalingType(scalingType);
        this.y = vf5Var;
        this.H = td5Var;
        fucVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new qe5(this));
        TextureView textureView = pe5Var.e;
        if (textureView != null) {
            fucVar.setBackgroundRenderer(textureView);
            if (!fucVar.c.P) {
                textureView.setAlpha(0.0f);
            }
        }
        setClipChildren(false);
        fucVar.setAlpha(0.0f);
        addView(pe5Var);
        se5 se5Var = new se5(this, getContext());
        this.b0 = se5Var;
        addView(se5Var);
        tta ttaVar = new tta(vf5Var.getContext());
        this.M = ttaVar;
        ttaVar.setTextSize(13);
        ttaVar.setTextColor(qo2.o(-1, 229));
        ttaVar.setTypeface(ul.o());
        ttaVar.setFullTextMaxLines(1);
        ttaVar.setBuildFullLayout(true);
        FrameLayout frameLayout = new FrameLayout(vf5Var.getContext());
        this.K = frameLayout;
        frameLayout.addView(ttaVar, n0f.d(-1, -2.0f, 19, 32.0f, 0.0f, 8.0f, 0.0f));
        addView(frameLayout, n0f.c(32.0f, -1));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(ul.M(2.0f));
        paint.setColor(svb.x0(null, svb.fh, false));
        frameLayout.setClipChildren(false);
        ?? imageView = new ImageView(vf5Var.getContext());
        this.U = imageView;
        addView((View) imageView, n0f.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        ImageView imageView2 = new ImageView(vf5Var.getContext());
        this.V = imageView2;
        addView(imageView2, n0f.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        imageView2.setPadding(ul.M(4.0f), ul.M(4.0f), ul.M(4.0f), ul.M(4.0f));
        imageView2.setImageDrawable(vf5Var.getContext().getDrawable(2131232837));
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        int M2 = ul.M(19.0f);
        int o = qo2.o(-1, 100);
        kg0 i0 = svb.i0(M2, M2, M2, M2, 0, o, o);
        iy0 iy0Var = new iy0((byte) 4, vf5Var.getContext(), this);
        this.O = iy0Var;
        iy0Var.setText(fg6.M0(2131742814, null));
        iy0Var.setTextSize(1, 15.0f);
        iy0Var.setTypeface(ul.o());
        iy0Var.setPadding(ul.M(21.0f), 0, ul.M(21.0f), 0);
        iy0Var.setTextColor(-1);
        iy0Var.setBackground(i0);
        iy0Var.setGravity(17);
        iy0Var.setOnClickListener(new qj3(this, (byte) 28));
        addView(iy0Var, n0f.e(-2, 38, 51));
    }

    public static te5 c(ArrayList arrayList, ob5 ob5Var, ae5 ae5Var, yd5 yd5Var, ae5 ae5Var2, re2 re2Var, qe2 qe2Var, td5 td5Var) {
        te5 te5Var;
        int i = 0;
        while (true) {
            if (i < arrayList.size()) {
                if (re2Var.equals(((te5) arrayList.get(i)).x)) {
                    te5Var = (te5) arrayList.get(i);
                    break;
                }
                i++;
            } else {
                te5Var = null;
                break;
            }
        }
        if (te5Var == null) {
            te5Var = new te5(ob5Var, qe2Var, td5Var);
        }
        if (ae5Var != null) {
            te5Var.setPrimaryView(ae5Var);
        }
        if (yd5Var != null) {
            te5Var.setSecondaryView(yd5Var);
        }
        if (ae5Var2 != null) {
            te5Var.setTabletGridView(ae5Var2);
        }
        return te5Var;
    }

    @Override
    public final void a() {
        invalidate();
        k(true);
        se5 se5Var = this.b0;
        if (se5Var.getVisibility() == 0) {
            se5Var.a(true);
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
                re2 re2Var = this.x;
                sharedInstance.removeRemoteSink(re2Var.a, re2Var.b);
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
            re2 re2Var = this.x;
            boolean z = re2Var.b;
            TLRPC.GroupCallParticipant groupCallParticipant = re2Var.a;
            if (z) {
                str = groupCallParticipant.presentationEndpoint;
            } else {
                str = groupCallParticipant.videoEndpoint;
            }
            Bitmap bitmap = (Bitmap) hashMap.get(str);
            this.q0 = bitmap;
            this.a.setThumb(bitmap);
            if (this.q0 == null) {
                long C1 = k97.C1(this.x.a.peer);
                re2 re2Var2 = this.x;
                boolean z2 = re2Var2.a.self;
                ImageReceiver imageReceiver = this.l0;
                if (z2 && re2Var2.b) {
                    imageReceiver.g0(new em7(false, -14602694, -13935795, -14395293, -14203560));
                    return;
                }
                int i = (C1 > 0L ? 1 : (C1 == 0L ? 0 : -1));
                int i2 = this.L;
                if (i > 0) {
                    TLRPC.User X1 = qh7.s1(i2).X1(Long.valueOf(C1));
                    sr5 l = sr5.l(i2, 1, X1);
                    if (X1 != null) {
                        f2 = uc0.c(X1.id);
                    } else {
                        f2 = qo2.f(0.2f, -16777216, -1);
                    }
                    imageReceiver.d0(l, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{qo2.f(0.2f, f2, -16777216), qo2.f(0.4f, f2, -16777216)}), null, X1, 0);
                    return;
                }
                TLRPC.Chat M0 = qh7.s1(i2).M0(Long.valueOf(-C1));
                sr5 a = sr5.a(1, M0);
                if (M0 != null) {
                    f = uc0.c(M0.id);
                } else {
                    f = qo2.f(0.2f, -16777216, -1);
                }
                imageReceiver.d0(a, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{qo2.f(0.2f, f, -16777216), qo2.f(0.4f, f, -16777216)}), null, M0, 0);
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M;
        boolean z = this.w;
        vf5 vf5Var = this.y;
        pe5 pe5Var = this.a;
        if (z) {
            float y = (pe5Var.getY() + pe5Var.getMeasuredHeight()) - pe5Var.O;
            FrameLayout frameLayout = this.K;
            float measuredHeight = (y - frameLayout.getMeasuredHeight()) + this.p0;
            boolean z2 = this.h;
            g99 g99Var = this.U;
            if (!z2 && !this.f) {
                if (!this.b && !this.r) {
                    if (this.d != null) {
                        frameLayout.setAlpha(1.0f - vf5Var.c);
                        g99Var.setAlpha(1.0f - vf5Var.c);
                    } else {
                        frameLayout.setAlpha(1.0f);
                        g99Var.setAlpha(1.0f);
                    }
                } else {
                    if (!td5.q5 && !td5.r5) {
                        measuredHeight = ez6.B(1.0f, vf5Var.a0, ul.M(90.0f) * vf5Var.c, measuredHeight);
                    }
                    frameLayout.setAlpha(1.0f);
                    g99Var.setAlpha(1.0f);
                }
            } else {
                frameLayout.setAlpha(1.0f - vf5Var.n);
                g99Var.setAlpha(1.0f - vf5Var.n);
            }
            boolean z3 = this.b;
            tta ttaVar = this.M;
            if (!z3 && !this.r) {
                ttaVar.setFullAlpha(0.0f);
            } else {
                ttaVar.setFullAlpha(vf5Var.c);
            }
            g99Var.setTranslationX(frameLayout.getX());
            g99Var.setTranslationY(measuredHeight - ul.M(2.0f));
            ImageView imageView = this.V;
            if (imageView.getVisibility() == 0) {
                imageView.setTranslationX((pe5Var.getMeasuredWidth() - (pe5Var.P * 2.0f)) - ul.M(32.0f));
                imageView.setTranslationY(measuredHeight - ul.M(2.0f));
                imageView.setAlpha(Math.min(1.0f - vf5Var.c, 1.0f - vf5Var.n));
            }
            frameLayout.setTranslationY(measuredHeight);
            if (this.y0) {
                M = 0.0f;
            } else {
                M = ul.M(6.0f) * vf5Var.c;
            }
            frameLayout.setTranslationX(M);
        }
        super.dispatchDraw(canvas);
        if (this.w) {
            ag5 ag5Var = this.n0;
            if (ag5Var != null) {
                boolean z4 = ag5Var.e;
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
            float f5 = (1.0f - vf5Var.n) * (1.0f - vf5Var.c) * f4;
            if (f4 > 0.0f) {
                int i = (int) (f5 * 255.0f);
                Paint paint = this.T;
                paint.setAlpha(i);
                float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / ul.M(300.0f))) * 0.1f) + 0.9f;
                canvas.save();
                RectF rectF = ul.P;
                rectF.set(pe5Var.getX() + pe5Var.P, pe5Var.getY() + pe5Var.O, (pe5Var.getX() + pe5Var.getMeasuredWidth()) - pe5Var.P, (pe5Var.getY() + pe5Var.getMeasuredHeight()) - pe5Var.O);
                canvas.scale(max, max, rectF.centerX(), rectF.centerY());
                canvas.translate(0.0f, this.p0);
                float f6 = pe5Var.b;
                canvas.drawRoundRect(rectF, f6, f6, paint);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.o0 && (view == this.a || view == this.b0)) {
            float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / ul.M(300.0f))) * 0.1f) + 0.9f;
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
        ag5 ag5Var = this.n0;
        if (ag5Var != null) {
            this.H.h4.add(ag5Var);
            this.n0.b();
            ag5 ag5Var2 = this.n0;
            ag5Var2.c = null;
            ag5Var2.c(false);
        }
        this.n0 = null;
    }

    public final void f() {
        if (this.x != null && this.a.d.getMeasuredHeight() != 0 && this.a.d.getMeasuredWidth() != 0) {
            d45 d45Var = new d45(this, (byte) 7);
            sub subVar = this.a.d.c;
            synchronized (subVar.c) {
                try {
                    d1 d1Var = subVar.d;
                    if (d1Var != null) {
                        d1Var.post(new bnc(subVar, d45Var, (byte) 14));
                    }
                } catch (Exception e) {
                    if4.g(e, true);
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
        long C1 = k97.C1(this.x.a.peer);
        boolean D = ai3.D(C1);
        int i = uic.t0;
        if (D) {
            return ijc.r(qh7.s1(k5.a(i).a).X1(Long.valueOf(C1)));
        }
        return qh7.s1(k5.a(i).a).M0(Long.valueOf(-C1)).title;
    }

    public ae5 getPrimaryView() {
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
        ae5 ae5Var = this.c;
        if (ae5Var != null) {
            ae5Var.invalidate();
            td5 td5Var = this.H;
            if (td5Var.I4 == this.c) {
                td5Var.b.invalidate();
            }
        }
        yd5 yd5Var = this.d;
        if (yd5Var != null) {
            yd5Var.invalidate();
            if (this.d.getParent() != null) {
                ((View) this.d.getParent()).invalidate();
            }
        }
        if (getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    public final void j(boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.te5.j(boolean):void");
    }

    public final void k(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.te5.k(boolean):void");
    }

    public final void l(int i) {
        int measuredWidth = this.y.getMeasuredWidth() - ul.M(6.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.te5.onMeasure(int, int):void");
    }

    public void setAmplitude(double r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.te5.setAmplitude(double):void");
    }

    public void setPrimaryView(ae5 ae5Var) {
        if (this.c != ae5Var) {
            this.c = ae5Var;
            this.R = true;
            j(true);
        }
    }

    public void setSecondaryView(yd5 yd5Var) {
        if (this.d != yd5Var) {
            this.d = yd5Var;
            this.R = true;
            j(true);
        }
    }

    public void setTabletGridView(ae5 ae5Var) {
        if (this.e != ae5Var) {
            this.e = ae5Var;
            j(true);
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
    }
}
