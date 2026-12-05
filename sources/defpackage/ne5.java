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
public final class ne5 extends FrameLayout implements tf5 {
    public re7 A0;
    public int B0;
    public int C0;
    public int D0;
    public final Paint E;
    public ValueAnimator E0;
    public boolean F;
    public int F0;
    public final le2 G;
    public int G0;
    public final nd5 H;
    public ValueAnimator H0;
    public boolean I;
    public boolean I0;
    public float J;
    public final FrameLayout K;
    public final int L;
    public final gta M;
    public int N;
    public final dy0 O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public float S;
    public final Paint T;
    public final x89 U;
    public final ImageView V;
    public boolean W;
    public final je5 a;
    public float a0;
    public boolean b;
    public final me5 b0;
    public ud5 c;
    public ValueAnimator c0;
    public sd5 d;
    public boolean d0;
    public ud5 e;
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
    public uf5 n0;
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
    public final pf5 y;
    public boolean y0;
    public final Rect z0;

    public ne5(pf5 pf5Var, le2 le2Var, nd5 nd5Var) {
        super(pf5Var.getContext());
        this.E = new Paint(1);
        Paint paint = new Paint(1);
        this.T = paint;
        this.a0 = 1.0f;
        this.l0 = new ImageReceiver(null);
        this.m0 = new ArrayList();
        this.z0 = new Rect();
        this.G = le2Var;
        int i = nd5Var.a;
        this.L = i;
        b63 b63Var = new b63(pf5Var.getContext(), 2131230929, -1);
        this.u0 = b63Var;
        b63Var.a(true, false);
        b63Var.i = -pl.M(4.0f);
        b63Var.j = pl.M(6.0f);
        b63Var.k = pl.M(6.0f);
        b63Var.invalidateSelf();
        float O = pl.O(3.4f);
        b63Var.c.setStrokeWidth(O);
        b63Var.d.setStrokeWidth(O * 1.47f);
        this.v0 = pf5Var.getContext().getResources().getDrawable(2131232703).mutate();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(pl.o());
        textPaint.setTextSize(pl.M(13.0f));
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setTypeface(pl.o());
        textPaint2.setTextSize(pl.M(15.0f));
        textPaint2.setColor(-1);
        String M0 = ag6.M0(2131742817, null);
        String M02 = ag6.M0(2131742814, null);
        int M = pl.M(400.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayout = new StaticLayout(M02, textPaint, M, alignment, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(ag6.a0("VoipVideoNotAvailable", null, 2131742819, ag6.G(kh7.s1(i).n4.X0.f(), "Participants", new Object[0])), textPaint, pl.M(400.0f), alignment, 1.0f, 0.0f, false);
        String M03 = ag6.M0(2131742815, null);
        je5 je5Var = new je5(this, pf5Var.getContext(), le2Var, pf5Var, textPaint, staticLayout2, textPaint2, M03, textPaint2.measureText(M03), staticLayout, nd5Var, M0, textPaint.measureText(M0));
        this.a = je5Var;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        ytc ytcVar = je5Var.d;
        ytcVar.setScalingType(scalingType);
        this.y = pf5Var;
        this.H = nd5Var;
        ytcVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new ke5(this));
        TextureView textureView = je5Var.e;
        if (textureView != null) {
            ytcVar.setBackgroundRenderer(textureView);
            if (!ytcVar.c.P) {
                textureView.setAlpha(0.0f);
            }
        }
        setClipChildren(false);
        ytcVar.setAlpha(0.0f);
        addView(je5Var);
        me5 me5Var = new me5(this, getContext());
        this.b0 = me5Var;
        addView(me5Var);
        gta gtaVar = new gta(pf5Var.getContext());
        this.M = gtaVar;
        gtaVar.setTextSize(13);
        gtaVar.setTextColor(mo2.o(-1, 229));
        gtaVar.setTypeface(pl.o());
        gtaVar.setFullTextMaxLines(1);
        gtaVar.setBuildFullLayout(true);
        FrameLayout frameLayout = new FrameLayout(pf5Var.getContext());
        this.K = frameLayout;
        frameLayout.addView(gtaVar, j0f.d(-1, -2.0f, 19, 32.0f, 0.0f, 8.0f, 0.0f));
        addView(frameLayout, j0f.c(32.0f, -1));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pl.M(2.0f));
        paint.setColor(lvb.w0(null, lvb.hh, false));
        frameLayout.setClipChildren(false);
        ?? imageView = new ImageView(pf5Var.getContext());
        this.U = imageView;
        addView((View) imageView, j0f.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        ImageView imageView2 = new ImageView(pf5Var.getContext());
        this.V = imageView2;
        addView(imageView2, j0f.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        imageView2.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
        imageView2.setImageDrawable(pf5Var.getContext().getDrawable(2131232837));
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        int M2 = pl.M(19.0f);
        int o = mo2.o(-1, 100);
        fg0 i0 = lvb.i0(M2, M2, M2, M2, 0, o, o);
        dy0 dy0Var = new dy0((byte) 4, pf5Var.getContext(), this);
        this.O = dy0Var;
        dy0Var.setText(ag6.M0(2131742813, null));
        dy0Var.setTextSize(1, 15.0f);
        dy0Var.setTypeface(pl.o());
        dy0Var.setPadding(pl.M(21.0f), 0, pl.M(21.0f), 0);
        dy0Var.setTextColor(-1);
        dy0Var.setBackground(i0);
        dy0Var.setGravity(17);
        dy0Var.setOnClickListener(new kj3(this, (byte) 28));
        addView(dy0Var, j0f.e(-2, 38, 51));
    }

    public static ne5 c(ArrayList arrayList, ib5 ib5Var, ud5 ud5Var, sd5 sd5Var, ud5 ud5Var2, me2 me2Var, le2 le2Var, nd5 nd5Var) {
        ne5 ne5Var;
        int i = 0;
        while (true) {
            if (i < arrayList.size()) {
                if (me2Var.equals(((ne5) arrayList.get(i)).x)) {
                    ne5Var = (ne5) arrayList.get(i);
                    break;
                }
                i++;
            } else {
                ne5Var = null;
                break;
            }
        }
        if (ne5Var == null) {
            ne5Var = new ne5(ib5Var, le2Var, nd5Var);
        }
        if (ud5Var != null) {
            ne5Var.setPrimaryView(ud5Var);
        }
        if (sd5Var != null) {
            ne5Var.setSecondaryView(sd5Var);
        }
        if (ud5Var2 != null) {
            ne5Var.setTabletGridView(ud5Var2);
        }
        return ne5Var;
    }

    @Override
    public final void a() {
        invalidate();
        k(true);
        me5 me5Var = this.b0;
        if (me5Var.getVisibility() == 0) {
            me5Var.a(true);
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
                long C1 = e97.C1(this.x.a.peer);
                me2 me2Var2 = this.x;
                boolean z2 = me2Var2.a.self;
                ImageReceiver imageReceiver = this.l0;
                if (z2 && me2Var2.b) {
                    imageReceiver.g0(new yl7(false, -14602694, -13935795, -14395293, -14203560));
                    return;
                }
                int i = (C1 > 0L ? 1 : (C1 == 0L ? 0 : -1));
                int i2 = this.L;
                if (i > 0) {
                    TLRPC.User X1 = kh7.s1(i2).X1(Long.valueOf(C1));
                    lr5 l = lr5.l(i2, 1, X1);
                    if (X1 != null) {
                        f2 = pc0.c(X1.id);
                    } else {
                        f2 = mo2.f(0.2f, -16777216, -1);
                    }
                    imageReceiver.d0(l, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{mo2.f(0.2f, f2, -16777216), mo2.f(0.4f, f2, -16777216)}), null, X1, 0);
                    return;
                }
                TLRPC.Chat M0 = kh7.s1(i2).M0(Long.valueOf(-C1));
                lr5 a = lr5.a(1, M0);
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
        pf5 pf5Var = this.y;
        je5 je5Var = this.a;
        if (z) {
            float y = (je5Var.getY() + je5Var.getMeasuredHeight()) - je5Var.O;
            FrameLayout frameLayout = this.K;
            float measuredHeight = (y - frameLayout.getMeasuredHeight()) + this.p0;
            boolean z2 = this.h;
            x89 x89Var = this.U;
            if (!z2 && !this.f) {
                if (!this.b && !this.r) {
                    if (this.d != null) {
                        frameLayout.setAlpha(1.0f - pf5Var.c);
                        x89Var.setAlpha(1.0f - pf5Var.c);
                    } else {
                        frameLayout.setAlpha(1.0f);
                        x89Var.setAlpha(1.0f);
                    }
                } else {
                    if (!nd5.q5 && !nd5.r5) {
                        measuredHeight = wx6.B(1.0f, pf5Var.a0, pl.M(90.0f) * pf5Var.c, measuredHeight);
                    }
                    frameLayout.setAlpha(1.0f);
                    x89Var.setAlpha(1.0f);
                }
            } else {
                frameLayout.setAlpha(1.0f - pf5Var.n);
                x89Var.setAlpha(1.0f - pf5Var.n);
            }
            boolean z3 = this.b;
            gta gtaVar = this.M;
            if (!z3 && !this.r) {
                gtaVar.setFullAlpha(0.0f);
            } else {
                gtaVar.setFullAlpha(pf5Var.c);
            }
            x89Var.setTranslationX(frameLayout.getX());
            x89Var.setTranslationY(measuredHeight - pl.M(2.0f));
            ImageView imageView = this.V;
            if (imageView.getVisibility() == 0) {
                imageView.setTranslationX((je5Var.getMeasuredWidth() - (je5Var.P * 2.0f)) - pl.M(32.0f));
                imageView.setTranslationY(measuredHeight - pl.M(2.0f));
                imageView.setAlpha(Math.min(1.0f - pf5Var.c, 1.0f - pf5Var.n));
            }
            frameLayout.setTranslationY(measuredHeight);
            if (this.y0) {
                M = 0.0f;
            } else {
                M = pl.M(6.0f) * pf5Var.c;
            }
            frameLayout.setTranslationX(M);
        }
        super.dispatchDraw(canvas);
        if (this.w) {
            uf5 uf5Var = this.n0;
            if (uf5Var != null) {
                boolean z4 = uf5Var.e;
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
            float f5 = (1.0f - pf5Var.n) * (1.0f - pf5Var.c) * f4;
            if (f4 > 0.0f) {
                int i = (int) (f5 * 255.0f);
                Paint paint = this.T;
                paint.setAlpha(i);
                float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / pl.M(300.0f))) * 0.1f) + 0.9f;
                canvas.save();
                RectF rectF = pl.P;
                rectF.set(je5Var.getX() + je5Var.P, je5Var.getY() + je5Var.O, (je5Var.getX() + je5Var.getMeasuredWidth()) - je5Var.P, (je5Var.getY() + je5Var.getMeasuredHeight()) - je5Var.O);
                canvas.scale(max, max, rectF.centerX(), rectF.centerY());
                canvas.translate(0.0f, this.p0);
                float f6 = je5Var.b;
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
        uf5 uf5Var = this.n0;
        if (uf5Var != null) {
            this.H.h4.add(uf5Var);
            this.n0.b();
            uf5 uf5Var2 = this.n0;
            uf5Var2.c = null;
            uf5Var2.c(false);
        }
        this.n0 = null;
    }

    public final void f() {
        if (this.x != null && this.a.d.getMeasuredHeight() != 0 && this.a.d.getMeasuredWidth() != 0) {
            x35 x35Var = new x35(this, (byte) 7);
            lub lubVar = this.a.d.c;
            synchronized (lubVar.c) {
                try {
                    d1 d1Var = lubVar.d;
                    if (d1Var != null) {
                        d1Var.post(new umc(lubVar, x35Var, (byte) 14));
                    }
                } catch (Exception e) {
                    ef4.g(e, true);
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
        long C1 = e97.C1(this.x.a.peer);
        boolean D = uh3.D(C1);
        int i = nic.t0;
        if (D) {
            return bjc.r(kh7.s1(k5.a(i).a).X1(Long.valueOf(C1)));
        }
        return kh7.s1(k5.a(i).a).M0(Long.valueOf(-C1)).title;
    }

    public ud5 getPrimaryView() {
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
        ud5 ud5Var = this.c;
        if (ud5Var != null) {
            ud5Var.invalidate();
            nd5 nd5Var = this.H;
            if (nd5Var.I4 == this.c) {
                nd5Var.b.invalidate();
            }
        }
        sd5 sd5Var = this.d;
        if (sd5Var != null) {
            sd5Var.invalidate();
            if (this.d.getParent() != null) {
                ((View) this.d.getParent()).invalidate();
            }
        }
        if (getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    public final void j(boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ne5.j(boolean):void");
    }

    public final void k(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ne5.k(boolean):void");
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ne5.onMeasure(int, int):void");
    }

    public void setAmplitude(double r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ne5.setAmplitude(double):void");
    }

    public void setPrimaryView(ud5 ud5Var) {
        if (this.c != ud5Var) {
            this.c = ud5Var;
            this.R = true;
            j(true);
        }
    }

    public void setSecondaryView(sd5 sd5Var) {
        if (this.d != sd5Var) {
            this.d = sd5Var;
            this.R = true;
            j(true);
        }
    }

    public void setTabletGridView(ud5 ud5Var) {
        if (this.e != ud5Var) {
            this.e = ud5Var;
            j(true);
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
    }
}
