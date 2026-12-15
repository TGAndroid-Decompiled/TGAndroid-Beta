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
public final class vg5 extends FrameLayout implements ai5 {
    public pg7 A0;
    public int B0;
    public int C0;
    public int D0;
    public final Paint E;
    public ValueAnimator E0;
    public boolean F;
    public int F0;
    public final ze2 G;
    public int G0;
    public final uf5 H;
    public ValueAnimator H0;
    public boolean I;
    public boolean I0;
    public float J;
    public final FrameLayout K;
    public final int L;
    public final vva M;
    public int N;
    public final ny0 O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public float S;
    public final Paint T;
    public final gb9 U;
    public final ImageView V;
    public boolean W;
    public final rg5 a;
    public float a0;
    public boolean b;
    public final ug5 b0;
    public bg5 c;
    public ValueAnimator c0;
    public zf5 d;
    public boolean d0;
    public bg5 e;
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
    public bi5 n0;
    public boolean o0;
    public float p0;
    public Bitmap q0;
    public boolean r;
    public Paint r0;
    public boolean s;
    public boolean s0;
    public float t0;
    public final x63 u0;
    public final Drawable v0;
    public boolean w;
    public float w0;
    public af2 x;
    public ImageView x0;
    public final wh5 y;
    public boolean y0;
    public final Rect z0;

    public vg5(wh5 wh5Var, ze2 ze2Var, uf5 uf5Var) {
        super(wh5Var.getContext());
        this.E = new Paint(1);
        Paint paint = new Paint(1);
        this.T = paint;
        this.a0 = 1.0f;
        this.l0 = new ImageReceiver(null);
        this.m0 = new ArrayList();
        this.z0 = new Rect();
        this.G = ze2Var;
        int i = uf5Var.a;
        this.L = i;
        x63 x63Var = new x63(wh5Var.getContext(), 2131230929, -1);
        this.u0 = x63Var;
        x63Var.a(true, false);
        x63Var.i = -bm.M(4.0f);
        x63Var.j = bm.M(6.0f);
        x63Var.k = bm.M(6.0f);
        x63Var.invalidateSelf();
        float O = bm.O(3.4f);
        x63Var.c.setStrokeWidth(O);
        x63Var.d.setStrokeWidth(O * 1.47f);
        this.v0 = wh5Var.getContext().getResources().getDrawable(2131232705).mutate();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(bm.o());
        textPaint.setTextSize(bm.M(13.0f));
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setTypeface(bm.o());
        textPaint2.setTextSize(bm.M(15.0f));
        textPaint2.setColor(-1);
        String M0 = hi6.M0(2131742778, null);
        String M02 = hi6.M0(2131742775, null);
        int M = bm.M(400.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayout = new StaticLayout(M02, textPaint, M, alignment, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(hi6.a0("VoipVideoNotAvailable", null, 2131742780, hi6.G(lj7.s1(i).n4.V0.f(), "Participants", new Object[0])), textPaint, bm.M(400.0f), alignment, 1.0f, 0.0f, false);
        String M03 = hi6.M0(2131742776, null);
        rg5 rg5Var = new rg5(this, wh5Var.getContext(), ze2Var, wh5Var, textPaint, staticLayout2, textPaint2, M03, textPaint2.measureText(M03), staticLayout, uf5Var, M0, textPaint.measureText(M0));
        this.a = rg5Var;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        pwc pwcVar = rg5Var.d;
        pwcVar.setScalingType(scalingType);
        this.y = wh5Var;
        this.H = uf5Var;
        pwcVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new sg5(this));
        TextureView textureView = rg5Var.e;
        if (textureView != null) {
            pwcVar.setBackgroundRenderer(textureView);
            if (!pwcVar.c.P) {
                textureView.setAlpha(0.0f);
            }
        }
        setClipChildren(false);
        pwcVar.setAlpha(0.0f);
        addView(rg5Var);
        ug5 ug5Var = new ug5(this, getContext());
        this.b0 = ug5Var;
        addView(ug5Var);
        vva vvaVar = new vva(wh5Var.getContext());
        this.M = vvaVar;
        vvaVar.setTextSize(13);
        vvaVar.setTextColor(hp2.o(-1, 229));
        vvaVar.setTypeface(bm.o());
        vvaVar.setFullTextMaxLines(1);
        vvaVar.setBuildFullLayout(true);
        FrameLayout frameLayout = new FrameLayout(wh5Var.getContext());
        this.K = frameLayout;
        frameLayout.addView(vvaVar, h3f.d(-1, -2.0f, 19, 32.0f, 0.0f, 8.0f, 0.0f));
        addView(frameLayout, h3f.c(32.0f, -1));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.M(2.0f));
        paint.setColor(cyb.v0(null, cyb.Zg, false));
        frameLayout.setClipChildren(false);
        ?? imageView = new ImageView(wh5Var.getContext());
        this.U = imageView;
        addView((View) imageView, h3f.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        ImageView imageView2 = new ImageView(wh5Var.getContext());
        this.V = imageView2;
        addView(imageView2, h3f.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        imageView2.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        imageView2.setImageDrawable(wh5Var.getContext().getDrawable(2131232840));
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        int M2 = bm.M(19.0f);
        int o = hp2.o(-1, 100);
        wv9 g0 = cyb.g0(M2, M2, M2, M2, 0, o, o);
        ny0 ny0Var = new ny0((byte) 4, wh5Var.getContext(), this);
        this.O = ny0Var;
        ny0Var.setText(hi6.M0(2131742774, null));
        ny0Var.setTextSize(1, 15.0f);
        ny0Var.setTypeface(bm.o());
        ny0Var.setPadding(bm.M(21.0f), 0, bm.M(21.0f), 0);
        ny0Var.setTextColor(-1);
        ny0Var.setBackground(g0);
        ny0Var.setGravity(17);
        ny0Var.setOnClickListener(new qg5(this, (byte) 0));
        addView(ny0Var, h3f.e(-2, 38, 51));
    }

    public static vg5 c(ArrayList arrayList, qd5 qd5Var, bg5 bg5Var, zf5 zf5Var, bg5 bg5Var2, af2 af2Var, ze2 ze2Var, uf5 uf5Var) {
        vg5 vg5Var;
        int i = 0;
        while (true) {
            if (i < arrayList.size()) {
                if (af2Var.equals(((vg5) arrayList.get(i)).x)) {
                    vg5Var = (vg5) arrayList.get(i);
                    break;
                }
                i++;
            } else {
                vg5Var = null;
                break;
            }
        }
        if (vg5Var == null) {
            vg5Var = new vg5(qd5Var, ze2Var, uf5Var);
        }
        if (bg5Var != null) {
            vg5Var.setPrimaryView(bg5Var);
        }
        if (zf5Var != null) {
            vg5Var.setSecondaryView(zf5Var);
        }
        if (bg5Var2 != null) {
            vg5Var.setTabletGridView(bg5Var2);
        }
        return vg5Var;
    }

    @Override
    public final void a() {
        invalidate();
        k(true);
        ug5 ug5Var = this.b0;
        if (ug5Var.getVisibility() == 0) {
            ug5Var.a(true);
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
                long C1 = ab7.C1(this.x.a.peer);
                af2 af2Var2 = this.x;
                boolean z2 = af2Var2.a.self;
                ImageReceiver imageReceiver = this.l0;
                if (z2 && af2Var2.b) {
                    imageReceiver.g0(new xn7(false, -14602694, -13935795, -14395293, -14203560));
                    return;
                }
                int i = (C1 > 0L ? 1 : (C1 == 0L ? 0 : -1));
                int i2 = this.L;
                if (i > 0) {
                    TLRPC.User X1 = lj7.s1(i2).X1(Long.valueOf(C1));
                    st5 l = st5.l(i2, 1, X1);
                    if (X1 != null) {
                        f2 = ad0.c(X1.id);
                    } else {
                        f2 = hp2.f(0.2f, -16777216, -1);
                    }
                    imageReceiver.d0(l, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{hp2.f(0.2f, f2, -16777216), hp2.f(0.4f, f2, -16777216)}), null, X1, 0);
                    return;
                }
                TLRPC.Chat M0 = lj7.s1(i2).M0(Long.valueOf(-C1));
                st5 a = st5.a(1, M0);
                if (M0 != null) {
                    f = ad0.c(M0.id);
                } else {
                    f = hp2.f(0.2f, -16777216, -1);
                }
                imageReceiver.d0(a, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{hp2.f(0.2f, f, -16777216), hp2.f(0.4f, f, -16777216)}), null, M0, 0);
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M;
        boolean z = this.w;
        wh5 wh5Var = this.y;
        rg5 rg5Var = this.a;
        if (z) {
            float y = (rg5Var.getY() + rg5Var.getMeasuredHeight()) - rg5Var.O;
            FrameLayout frameLayout = this.K;
            float measuredHeight = (y - frameLayout.getMeasuredHeight()) + this.p0;
            boolean z2 = this.h;
            gb9 gb9Var = this.U;
            if (!z2 && !this.f) {
                if (!this.b && !this.r) {
                    if (this.d != null) {
                        frameLayout.setAlpha(1.0f - wh5Var.c);
                        gb9Var.setAlpha(1.0f - wh5Var.c);
                    } else {
                        frameLayout.setAlpha(1.0f);
                        gb9Var.setAlpha(1.0f);
                    }
                } else {
                    if (!uf5.q5 && !uf5.r5) {
                        measuredHeight = d37.z(1.0f, wh5Var.a0, bm.M(90.0f) * wh5Var.c, measuredHeight);
                    }
                    frameLayout.setAlpha(1.0f);
                    gb9Var.setAlpha(1.0f);
                }
            } else {
                frameLayout.setAlpha(1.0f - wh5Var.n);
                gb9Var.setAlpha(1.0f - wh5Var.n);
            }
            boolean z3 = this.b;
            vva vvaVar = this.M;
            if (!z3 && !this.r) {
                vvaVar.setFullAlpha(0.0f);
            } else {
                vvaVar.setFullAlpha(wh5Var.c);
            }
            gb9Var.setTranslationX(frameLayout.getX());
            gb9Var.setTranslationY(measuredHeight - bm.M(2.0f));
            ImageView imageView = this.V;
            if (imageView.getVisibility() == 0) {
                imageView.setTranslationX((rg5Var.getMeasuredWidth() - (rg5Var.P * 2.0f)) - bm.M(32.0f));
                imageView.setTranslationY(measuredHeight - bm.M(2.0f));
                imageView.setAlpha(Math.min(1.0f - wh5Var.c, 1.0f - wh5Var.n));
            }
            frameLayout.setTranslationY(measuredHeight);
            if (this.y0) {
                M = 0.0f;
            } else {
                M = bm.M(6.0f) * wh5Var.c;
            }
            frameLayout.setTranslationX(M);
        }
        super.dispatchDraw(canvas);
        if (this.w) {
            bi5 bi5Var = this.n0;
            if (bi5Var != null) {
                boolean z4 = bi5Var.e;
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
            float f5 = (1.0f - wh5Var.n) * (1.0f - wh5Var.c) * f4;
            if (f4 > 0.0f) {
                int i = (int) (f5 * 255.0f);
                Paint paint = this.T;
                paint.setAlpha(i);
                float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / bm.M(300.0f))) * 0.1f) + 0.9f;
                canvas.save();
                RectF rectF = bm.P;
                rectF.set(rg5Var.getX() + rg5Var.P, rg5Var.getY() + rg5Var.O, (rg5Var.getX() + rg5Var.getMeasuredWidth()) - rg5Var.P, (rg5Var.getY() + rg5Var.getMeasuredHeight()) - rg5Var.O);
                canvas.scale(max, max, rectF.centerX(), rectF.centerY());
                canvas.translate(0.0f, this.p0);
                float f6 = rg5Var.b;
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
        bi5 bi5Var = this.n0;
        if (bi5Var != null) {
            this.H.h4.add(bi5Var);
            this.n0.b();
            bi5 bi5Var2 = this.n0;
            bi5Var2.c = null;
            bi5Var2.c(false);
        }
        this.n0 = null;
    }

    public final void f() {
        if (this.x != null && this.a.d.getMeasuredHeight() != 0 && this.a.d.getMeasuredWidth() != 0) {
            z55 z55Var = new z55(this, (byte) 7);
            exb exbVar = this.a.d.c;
            synchronized (exbVar.c) {
                try {
                    d1 d1Var = exbVar.d;
                    if (d1Var != null) {
                        d1Var.post(new hlc(exbVar, z55Var, (byte) 24));
                    }
                } catch (Exception e) {
                    bg4.g(e, true);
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
        long C1 = ab7.C1(this.x.a.peer);
        boolean D = si3.D(C1);
        int i = dlc.t0;
        if (D) {
            return rlc.r(lj7.s1(k5.a(i).a).X1(Long.valueOf(C1)));
        }
        return lj7.s1(k5.a(i).a).M0(Long.valueOf(-C1)).title;
    }

    public bg5 getPrimaryView() {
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
        bg5 bg5Var = this.c;
        if (bg5Var != null) {
            bg5Var.invalidate();
            uf5 uf5Var = this.H;
            if (uf5Var.I4 == this.c) {
                uf5Var.b.invalidate();
            }
        }
        zf5 zf5Var = this.d;
        if (zf5Var != null) {
            zf5Var.invalidate();
            if (this.d.getParent() != null) {
                ((View) this.d.getParent()).invalidate();
            }
        }
        if (getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    public final void j(boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg5.j(boolean):void");
    }

    public final void k(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg5.k(boolean):void");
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
        this.l0.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.l0.K();
    }

    @Override
    public final void onMeasure(int r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg5.onMeasure(int, int):void");
    }

    public void setAmplitude(double r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg5.setAmplitude(double):void");
    }

    public void setPrimaryView(bg5 bg5Var) {
        if (this.c != bg5Var) {
            this.c = bg5Var;
            this.R = true;
            j(true);
        }
    }

    public void setSecondaryView(zf5 zf5Var) {
        if (this.d != zf5Var) {
            this.d = zf5Var;
            this.R = true;
            j(true);
        }
    }

    public void setTabletGridView(bg5 bg5Var) {
        if (this.e != bg5Var) {
            this.e = bg5Var;
            j(true);
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
    }
}
