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
public final class ec5 extends FrameLayout implements kd5 {
    public ec7 A0;
    public int B0;
    public int C0;
    public int D0;
    public final Paint E;
    public ValueAnimator E0;
    public boolean F;
    public int F0;
    public final be2 G;
    public int G0;
    public final db5 H;
    public ValueAnimator H0;
    public boolean I;
    public boolean I0;
    public float J;
    public final FrameLayout K;
    public final int L;
    public final yoa M;
    public int N;
    public final ey0 O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public float S;
    public final Paint T;
    public final t49 U;
    public final ImageView V;
    public boolean W;
    public final ac5 a;
    public float a0;
    public boolean b;
    public final dc5 b0;
    public kb5 c;
    public ValueAnimator c0;
    public ib5 d;
    public boolean d0;
    public kb5 e;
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
    public ld5 n0;
    public boolean o0;
    public float p0;
    public Bitmap q0;
    public boolean r;
    public Paint r0;
    public boolean s;
    public boolean s0;
    public float t0;
    public final j53 u0;
    public final Drawable v0;
    public boolean w;
    public float w0;
    public ce2 x;
    public ImageView x0;
    public final gd5 y;
    public boolean y0;
    public final Rect z0;

    public ec5(gd5 gd5Var, be2 be2Var, db5 db5Var) {
        super(gd5Var.getContext());
        this.E = new Paint(1);
        Paint paint = new Paint(1);
        this.T = paint;
        this.a0 = 1.0f;
        this.l0 = new ImageReceiver(null);
        this.m0 = new ArrayList();
        this.z0 = new Rect();
        this.G = be2Var;
        int i = db5Var.a;
        this.L = i;
        j53 j53Var = new j53(gd5Var.getContext(), 2131230927, -1);
        this.u0 = j53Var;
        j53Var.a(true, false);
        j53Var.i = -hm.L(4.0f);
        j53Var.j = hm.L(6.0f);
        j53Var.k = hm.L(6.0f);
        j53Var.invalidateSelf();
        float N = hm.N(3.4f);
        j53Var.c.setStrokeWidth(N);
        j53Var.d.setStrokeWidth(N * 1.47f);
        this.v0 = gd5Var.getContext().getResources().getDrawable(2131232696).mutate();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(hm.o());
        textPaint.setTextSize(hm.L(13.0f));
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setTypeface(hm.o());
        textPaint2.setTextSize(hm.L(15.0f));
        textPaint2.setColor(-1);
        String M0 = nd6.M0(2131742844, null);
        String M02 = nd6.M0(2131742841, null);
        int L = hm.L(400.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayout = new StaticLayout(M02, textPaint, L, alignment, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(nd6.a0("VoipVideoNotAvailable", null, 2131742846, nd6.G(ye7.t1(i).m4.U0.f(), "Participants", new Object[0])), textPaint, hm.L(400.0f), alignment, 1.0f, 0.0f, false);
        String M03 = nd6.M0(2131742842, null);
        ac5 ac5Var = new ac5(this, gd5Var.getContext(), be2Var, gd5Var, textPaint, staticLayout2, textPaint2, M03, textPaint2.measureText(M03), staticLayout, db5Var, M0, textPaint.measureText(M0));
        this.a = ac5Var;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        jpc jpcVar = ac5Var.d;
        jpcVar.setScalingType(scalingType);
        this.y = gd5Var;
        this.H = db5Var;
        jpcVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new bc5(this));
        TextureView textureView = ac5Var.e;
        if (textureView != null) {
            jpcVar.setBackgroundRenderer(textureView);
            if (!jpcVar.c.P) {
                textureView.setAlpha(0.0f);
            }
        }
        setClipChildren(false);
        jpcVar.setAlpha(0.0f);
        addView(ac5Var);
        dc5 dc5Var = new dc5(this, getContext());
        this.b0 = dc5Var;
        addView(dc5Var);
        yoa yoaVar = new yoa(gd5Var.getContext());
        this.M = yoaVar;
        yoaVar.setTextSize(13);
        yoaVar.setTextColor(co2.p(-1, 229));
        yoaVar.setTypeface(hm.o());
        yoaVar.setFullTextMaxLines(1);
        yoaVar.setBuildFullLayout(true);
        FrameLayout frameLayout = new FrameLayout(gd5Var.getContext());
        this.K = frameLayout;
        frameLayout.addView(yoaVar, dve.d(-1, -2.0f, 19, 32.0f, 0.0f, 8.0f, 0.0f));
        addView(frameLayout, dve.c(32.0f, -1));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(hm.L(2.0f));
        paint.setColor(brb.w0(null, brb.hh, false));
        frameLayout.setClipChildren(false);
        ?? imageView = new ImageView(gd5Var.getContext());
        this.U = imageView;
        addView((View) imageView, dve.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        ImageView imageView2 = new ImageView(gd5Var.getContext());
        this.V = imageView2;
        addView(imageView2, dve.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        imageView2.setPadding(hm.L(4.0f), hm.L(4.0f), hm.L(4.0f), hm.L(4.0f));
        imageView2.setImageDrawable(gd5Var.getContext().getDrawable(2131232830));
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        int L2 = hm.L(19.0f);
        int p = co2.p(-1, 100);
        hg0 i0 = brb.i0(L2, L2, L2, L2, 0, p, p);
        ey0 ey0Var = new ey0((byte) 3, gd5Var.getContext(), this);
        this.O = ey0Var;
        ey0Var.setText(nd6.M0(2131742840, null));
        ey0Var.setTextSize(1, 15.0f);
        ey0Var.setTypeface(hm.o());
        ey0Var.setPadding(hm.L(21.0f), 0, hm.L(21.0f), 0);
        ey0Var.setTextColor(-1);
        ey0Var.setBackground(i0);
        ey0Var.setGravity(17);
        ey0Var.setOnClickListener(new jg3(this, (byte) 29));
        addView(ey0Var, dve.e(-2, 38, 51));
    }

    public static ec5 c(ArrayList arrayList, y85 y85Var, kb5 kb5Var, ib5 ib5Var, kb5 kb5Var2, ce2 ce2Var, be2 be2Var, db5 db5Var) {
        ec5 ec5Var;
        int i = 0;
        while (true) {
            if (i < arrayList.size()) {
                if (ce2Var.equals(((ec5) arrayList.get(i)).x)) {
                    ec5Var = (ec5) arrayList.get(i);
                    break;
                }
                i++;
            } else {
                ec5Var = null;
                break;
            }
        }
        if (ec5Var == null) {
            ec5Var = new ec5(y85Var, be2Var, db5Var);
        }
        if (kb5Var != null) {
            ec5Var.setPrimaryView(kb5Var);
        }
        if (ib5Var != null) {
            ec5Var.setSecondaryView(ib5Var);
        }
        if (kb5Var2 != null) {
            ec5Var.setTabletGridView(kb5Var2);
        }
        return ec5Var;
    }

    @Override
    public final void a() {
        invalidate();
        k(true);
        dc5 dc5Var = this.b0;
        if (dc5Var.getVisibility() == 0) {
            dc5Var.a(true);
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
                ce2 ce2Var = this.x;
                sharedInstance.removeRemoteSink(ce2Var.a, ce2Var.b);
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
            ce2 ce2Var = this.x;
            boolean z = ce2Var.b;
            TLRPC.GroupCallParticipant groupCallParticipant = ce2Var.a;
            if (z) {
                str = groupCallParticipant.presentationEndpoint;
            } else {
                str = groupCallParticipant.videoEndpoint;
            }
            Bitmap bitmap = (Bitmap) hashMap.get(str);
            this.q0 = bitmap;
            this.a.setThumb(bitmap);
            if (this.q0 == null) {
                long B1 = s67.B1(this.x.a.peer);
                ce2 ce2Var2 = this.x;
                boolean z2 = ce2Var2.a.self;
                ImageReceiver imageReceiver = this.l0;
                if (z2 && ce2Var2.b) {
                    imageReceiver.g0(new lj7(-14602694, -13935795, -14395293, -14203560, true, false));
                    return;
                }
                int i = (B1 > 0L ? 1 : (B1 == 0L ? 0 : -1));
                int i2 = this.L;
                if (i > 0) {
                    TLRPC.User Y1 = ye7.t1(i2).Y1(Long.valueOf(B1));
                    ep5 l = ep5.l(i2, 1, Y1);
                    if (Y1 != null) {
                        f2 = rc0.c(Y1.id);
                    } else {
                        f2 = co2.f(0.2f, -16777216, -1);
                    }
                    imageReceiver.d0(l, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{co2.f(0.2f, f2, -16777216), co2.f(0.4f, f2, -16777216)}), null, Y1, 0);
                    return;
                }
                TLRPC.Chat N0 = ye7.t1(i2).N0(Long.valueOf(-B1));
                ep5 a = ep5.a(1, N0);
                if (N0 != null) {
                    f = rc0.c(N0.id);
                } else {
                    f = co2.f(0.2f, -16777216, -1);
                }
                imageReceiver.d0(a, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{co2.f(0.2f, f, -16777216), co2.f(0.4f, f, -16777216)}), null, N0, 0);
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float L;
        boolean z = this.w;
        gd5 gd5Var = this.y;
        ac5 ac5Var = this.a;
        if (z) {
            float y = (ac5Var.getY() + ac5Var.getMeasuredHeight()) - ac5Var.O;
            FrameLayout frameLayout = this.K;
            float measuredHeight = (y - frameLayout.getMeasuredHeight()) + this.p0;
            boolean z2 = this.h;
            t49 t49Var = this.U;
            if (!z2 && !this.f) {
                if (!this.b && !this.r) {
                    if (this.d != null) {
                        frameLayout.setAlpha(1.0f - gd5Var.c);
                        t49Var.setAlpha(1.0f - gd5Var.c);
                    } else {
                        frameLayout.setAlpha(1.0f);
                        t49Var.setAlpha(1.0f);
                    }
                } else {
                    if (!db5.u5 && !db5.v5) {
                        measuredHeight = ow6.B(1.0f, gd5Var.a0, hm.L(90.0f) * gd5Var.c, measuredHeight);
                    }
                    frameLayout.setAlpha(1.0f);
                    t49Var.setAlpha(1.0f);
                }
            } else {
                frameLayout.setAlpha(1.0f - gd5Var.n);
                t49Var.setAlpha(1.0f - gd5Var.n);
            }
            boolean z3 = this.b;
            yoa yoaVar = this.M;
            if (!z3 && !this.r) {
                yoaVar.setFullAlpha(0.0f);
            } else {
                yoaVar.setFullAlpha(gd5Var.c);
            }
            t49Var.setTranslationX(frameLayout.getX());
            t49Var.setTranslationY(measuredHeight - hm.L(2.0f));
            ImageView imageView = this.V;
            if (imageView.getVisibility() == 0) {
                imageView.setTranslationX((ac5Var.getMeasuredWidth() - (ac5Var.P * 2.0f)) - hm.L(32.0f));
                imageView.setTranslationY(measuredHeight - hm.L(2.0f));
                imageView.setAlpha(Math.min(1.0f - gd5Var.c, 1.0f - gd5Var.n));
            }
            frameLayout.setTranslationY(measuredHeight);
            if (this.y0) {
                L = 0.0f;
            } else {
                L = hm.L(6.0f) * gd5Var.c;
            }
            frameLayout.setTranslationX(L);
        }
        super.dispatchDraw(canvas);
        if (this.w) {
            ld5 ld5Var = this.n0;
            if (ld5Var != null) {
                boolean z4 = ld5Var.e;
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
            float f5 = (1.0f - gd5Var.n) * (1.0f - gd5Var.c) * f4;
            if (f4 > 0.0f) {
                int i = (int) (f5 * 255.0f);
                Paint paint = this.T;
                paint.setAlpha(i);
                float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / hm.L(300.0f))) * 0.1f) + 0.9f;
                canvas.save();
                RectF rectF = hm.P;
                rectF.set(ac5Var.getX() + ac5Var.P, ac5Var.getY() + ac5Var.O, (ac5Var.getX() + ac5Var.getMeasuredWidth()) - ac5Var.P, (ac5Var.getY() + ac5Var.getMeasuredHeight()) - ac5Var.O);
                canvas.scale(max, max, rectF.centerX(), rectF.centerY());
                canvas.translate(0.0f, this.p0);
                float f6 = ac5Var.b;
                canvas.drawRoundRect(rectF, f6, f6, paint);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.o0 && (view == this.a || view == this.b0)) {
            float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / hm.L(300.0f))) * 0.1f) + 0.9f;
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
        ld5 ld5Var = this.n0;
        if (ld5Var != null) {
            this.H.l4.add(ld5Var);
            this.n0.b();
            ld5 ld5Var2 = this.n0;
            ld5Var2.c = null;
            ld5Var2.c(false);
        }
        this.n0 = null;
    }

    public final void f() {
        if (this.x != null && this.a.d.getMeasuredHeight() != 0 && this.a.d.getMeasuredWidth() != 0) {
            ux4 ux4Var = new ux4(this, (byte) 10);
            bqb bqbVar = this.a.d.c;
            synchronized (bqbVar.c) {
                try {
                    d1 d1Var = bqbVar.d;
                    if (d1Var != null) {
                        d1Var.post(new mac(bqbVar, ux4Var, (byte) 29));
                    }
                } catch (Exception e) {
                    fd4.g(e, true);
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
        long B1 = s67.B1(this.x.a.peer);
        boolean D = fh3.D(B1);
        int i = aec.t0;
        if (D) {
            return nec.r(ye7.t1(k5.a(i).a).Y1(Long.valueOf(B1)));
        }
        return ye7.t1(k5.a(i).a).N0(Long.valueOf(-B1)).title;
    }

    public kb5 getPrimaryView() {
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
        kb5 kb5Var = this.c;
        if (kb5Var != null) {
            kb5Var.invalidate();
            db5 db5Var = this.H;
            if (db5Var.M4 == this.c) {
                db5Var.b.invalidate();
            }
        }
        ib5 ib5Var = this.d;
        if (ib5Var != null) {
            ib5Var.invalidate();
            if (this.d.getParent() != null) {
                ((View) this.d.getParent()).invalidate();
            }
        }
        if (getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    public final void j(boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec5.j(boolean):void");
    }

    public final void k(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec5.k(boolean):void");
    }

    public final void l(int i) {
        int measuredWidth = this.y.getMeasuredWidth() - hm.L(6.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec5.onMeasure(int, int):void");
    }

    public void setAmplitude(double r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec5.setAmplitude(double):void");
    }

    public void setPrimaryView(kb5 kb5Var) {
        if (this.c != kb5Var) {
            this.c = kb5Var;
            this.R = true;
            j(true);
        }
    }

    public void setSecondaryView(ib5 ib5Var) {
        if (this.d != ib5Var) {
            this.d = ib5Var;
            this.R = true;
            j(true);
        }
    }

    public void setTabletGridView(kb5 kb5Var) {
        if (this.e != kb5Var) {
            this.e = kb5Var;
            j(true);
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
    }
}
