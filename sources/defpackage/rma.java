package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
public class rma extends FrameLayout implements ss3, nu7, bwb {
    public int E;
    public wm F;
    public float G;
    public float H;
    public StaticLayout I;
    public int J;
    public wm K;
    public float L;
    public float M;
    public StaticLayout N;
    public ca7 O;
    public boolean P;
    public final int Q;
    public final int R;
    public byte S;
    public int T;
    public final RadialProgress2 U;
    public final boolean V;
    public StaticLayout W;
    public final SpannableStringBuilder a;
    public int a0;
    public final mi2 b;
    public final TextPaint b0;
    public boolean c;
    public final TextPaint c0;
    public boolean d;
    public final ewb d0;
    public boolean e;
    public boolean e0;
    public byte f;
    public float f0;
    public boolean g0;
    public int h;
    public float h0;
    public final TextPaint i0;
    public ykc j0;
    public float k0;
    public ao4 l0;
    public int n;
    public final int r;
    public StaticLayout s;
    public float w;
    public float x;
    public wm y;

    public rma(int i, ewb ewbVar, Context context) {
        super(context);
        float f;
        this.r = am.M(9.0f);
        this.E = am.M(29.0f);
        this.J = am.M(29.0f);
        int i2 = djc.t0;
        this.Q = i2;
        this.g0 = true;
        this.h0 = 0.0f;
        this.k0 = 1.0f;
        this.d0 = ewbVar;
        this.V = i;
        setFocusable(true);
        setImportantForAccessibility(1);
        RadialProgress2 radialProgress2 = new RadialProgress2(this, ewbVar);
        this.U = radialProgress2;
        radialProgress2.g(jwb.Ze, jwb.af, jwb.ld, jwb.md);
        this.R = us3.q(i2).k();
        setWillNotDraw(false);
        mi2 mi2Var = new mi2(22, ewbVar, context);
        this.b = mi2Var;
        mi2Var.setVisibility(4);
        mi2Var.b(-1, jwb.d6, jwb.k7);
        mi2Var.setDrawUnchecked(false);
        mi2Var.setDrawBackgroundAsArc(3);
        boolean z = jh6.a0;
        int i3 = (z ? 5 : 3) | 48;
        if (z) {
            f = 0.0f;
        } else {
            f = 38.1f;
        }
        addView(mi2Var, b1f.d(24, 24.0f, i3, f, 32.1f, z ? 6.0f : 0.0f, 0.0f));
        if (i == 1) {
            TextPaint textPaint = new TextPaint(1);
            this.b0 = textPaint;
            textPaint.setTextSize(am.M(13.0f));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.a = spannableStringBuilder;
            spannableStringBuilder.setSpan(new wr3(), 0, 1, 0);
        }
        TextPaint textPaint2 = new TextPaint(1);
        this.c0 = textPaint2;
        textPaint2.setTextSize(am.M(13.0f));
        if (ewbVar != null) {
            TextPaint textPaint3 = new TextPaint(1);
            this.i0 = textPaint3;
            textPaint3.setTypeface(am.o());
            textPaint3.setTextSize(am.M(15.0f));
            textPaint3.setColor(jwb.w0(jwb.G6, ewbVar));
        }
    }

    private int getIconForCurrentState() {
        byte b = this.S;
        if (b == 1) {
            return 1;
        }
        if (b == 2) {
            return 2;
        }
        if (b == 4) {
            return 3;
        }
        return 0;
    }

    private int getMiniIconForCurrentState() {
        int i = this.T;
        if (i < 0) {
            return 4;
        }
        if (i == 0) {
            return 2;
        }
        return 3;
    }

    @Override
    public final void C(boolean z) {
        g(true, z);
    }

    @Override
    public final void O(String str) {
        this.U.o(true, 1.0f);
        g(false, true);
    }

    public void a() {
        byte b = this.S;
        int i = this.Q;
        RadialProgress2 radialProgress2 = this.U;
        if (b == 0) {
            if (this.T == 0) {
                this.O.P = true;
                gf4.H(i).Z(this.O.F0(), this.O, 1, 0);
            }
            if (d(this.O)) {
                if (this.f == 2 && this.T != 1) {
                    this.T = 1;
                    radialProgress2.o(false, 0.0f);
                    radialProgress2.k(getMiniIconForCurrentState(), false, true);
                }
                this.S = (byte) 1;
                radialProgress2.setIcon(getIconForCurrentState(), false, true);
                invalidate();
            }
        } else if (b == 1) {
            if (MediaController.y().Q(this.O, true)) {
                this.S = (byte) 0;
                radialProgress2.setIcon(getIconForCurrentState(), false, true);
                invalidate();
            }
        } else if (b == 2) {
            radialProgress2.o(false, 0.0f);
            this.O.P = true;
            gf4.H(i).Z(this.O.F0(), this.O, 1, 0);
            this.S = (byte) 4;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
        } else if (b == 4) {
            gf4.H(i).g(this.O.F0());
            this.S = (byte) 2;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
        }
    }

    public final void b(Canvas canvas) {
        int i;
        float f;
        float f2;
        float f3;
        float f4;
        StaticLayout staticLayout;
        float f5;
        float f6;
        int i2;
        ewb ewbVar = this.d0;
        if (this.V) {
            this.b0.setColor(jwb.w0(jwb.A6, ewbVar));
        }
        StaticLayout staticLayout2 = this.W;
        int i3 = this.r;
        int i4 = 0;
        float f7 = 24.0f;
        if (staticLayout2 != null) {
            canvas.save();
            if (jh6.a0) {
                f6 = 24.0f;
            } else {
                f6 = am.C;
            }
            int M = am.M(f6);
            if (jh6.a0) {
                i2 = 0;
            } else {
                i2 = this.a0;
            }
            canvas.translate(M + i2, i3);
            this.W.draw(canvas);
            canvas.restore();
        }
        float f8 = 0.0f;
        if (this.s != null) {
            int alpha = jwb.f3.getAlpha();
            float f9 = this.h0;
            if (f9 != 1.0f) {
                jwb.f3.setAlpha((int) (alpha * f9));
            }
            canvas.save();
            if (jh6.a0) {
                f3 = 24.0f;
            } else {
                f3 = am.C;
            }
            int M2 = am.M(f3);
            if (jh6.a0 && (staticLayout = this.W) != null) {
                int width = staticLayout.getWidth();
                if (jh6.a0) {
                    f5 = 12.0f;
                } else {
                    f5 = 4.0f;
                }
                i4 = width + am.M(f5);
            }
            float f10 = M2 + i4;
            if (jh6.a0) {
                f4 = this.s.getWidth() - this.x;
            } else {
                f4 = 0.0f;
            }
            canvas.translate((f10 + f4) - this.w, i3);
            this.s.draw(canvas);
            an.drawAnimatedEmojis(canvas, this.s, this.y, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
            if (this.h0 != 1.0f) {
                jwb.f3.setAlpha(alpha);
            }
        }
        if (this.N != null) {
            this.c0.setColor(jwb.w0(jwb.G6, ewbVar));
            canvas.save();
            if (jh6.a0) {
                f = 24.0f;
            } else {
                f = am.C;
            }
            float M3 = am.M(f);
            if (jh6.a0) {
                f2 = this.N.getWidth() - this.M;
            } else {
                f2 = 0.0f;
            }
            canvas.translate((M3 + f2) - this.L, this.J);
            this.N.draw(canvas);
            canvas.restore();
        }
        if (this.I != null) {
            jwb.g3.setColor(jwb.w0(jwb.z6, ewbVar));
            int alpha2 = jwb.g3.getAlpha();
            float f11 = this.h0;
            if (f11 != 1.0f) {
                jwb.g3.setAlpha((int) (alpha2 * f11));
            }
            canvas.save();
            if (!jh6.a0) {
                f7 = am.C;
            }
            float M4 = am.M(f7);
            if (jh6.a0) {
                f8 = this.I.getWidth() - this.H;
            }
            canvas.translate((M4 + f8) - this.G, this.E);
            this.I.draw(canvas);
            an.drawAnimatedEmojis(canvas, this.I, this.F, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
            if (this.h0 != 1.0f) {
                jwb.g3.setAlpha(alpha2);
            }
        }
        if (this.d) {
            i = jwb.ae;
        } else {
            i = jwb.Zd;
        }
        int w0 = jwb.w0(i, ewbVar);
        RadialProgress2 radialProgress2 = this.U;
        radialProgress2.d = w0;
        radialProgress2.H = this.h0;
        radialProgress2.draw(canvas);
        if (this.c) {
            if (jh6.a0) {
                canvas.drawLine(0.0f, getHeight() - 1, (getWidth() - am.M(72.0f)) - getPaddingRight(), getHeight() - 1, jwb.V0("paintDivider", ewbVar));
            } else {
                canvas.drawLine(am.M(72.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, jwb.V0("paintDivider", ewbVar));
            }
        }
    }

    public final void c(Canvas canvas) {
        boolean z = this.e0;
        float f = this.f0;
        if (!z) {
            if (f != 0.0f) {
                if (f != 0.0f) {
                    this.f0 = f - 0.10666667f;
                    invalidate();
                }
            } else {
                return;
            }
        } else if (f != 1.0f) {
            this.f0 = f + 0.10666667f;
            invalidate();
        }
        this.f0 = Utilities.i(this.f0, 1.0f, 0.0f);
        int measuredWidth = (getMeasuredWidth() - am.M(12.0f)) - jwb.Y0.getIntrinsicWidth();
        int measuredHeight = (getMeasuredHeight() - jwb.Y0.getIntrinsicHeight()) >> 1;
        canvas.save();
        float f2 = this.f0;
        canvas.scale(f2, f2, (jwb.Y0.getIntrinsicWidth() / 2.0f) + measuredWidth, (jwb.Y0.getIntrinsicHeight() / 2.0f) + measuredHeight);
        Drawable drawable = jwb.Y0;
        drawable.setBounds(measuredWidth, measuredHeight, drawable.getIntrinsicWidth() + measuredWidth, jwb.Y0.getIntrinsicHeight() + measuredHeight);
        jwb.Y0.draw(canvas);
        canvas.restore();
    }

    public boolean d(ca7 ca7Var) {
        ykc ykcVar = this.j0;
        if (ykcVar != null && ((Boolean) ykcVar.a(ca7Var)).booleanValue()) {
            return true;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        g(false, true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z = this.g0;
        if (z) {
            float f = this.h0;
            if (f != 1.0f) {
                this.h0 = f + 0.10666667f;
                invalidate();
                this.h0 = Utilities.i(this.h0, 1.0f, 0.0f);
                if (this.k0 == 1.0f && this.l0 != null) {
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) ((1.0f - this.k0) * 255.0f), 31);
                    this.l0.setViewType(4);
                    this.l0.updateColors();
                    this.l0.f();
                    this.l0.draw(canvas);
                    canvas.restore();
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (this.k0 * 255.0f), 31);
                    b(canvas);
                    super.dispatchDraw(canvas);
                    c(canvas);
                    canvas.restore();
                    return;
                }
                b(canvas);
                c(canvas);
                super.dispatchDraw(canvas);
            }
        }
        if (!z) {
            float f2 = this.h0;
            if (f2 != 0.0f) {
                this.h0 = f2 - 0.10666667f;
                invalidate();
            }
        }
        this.h0 = Utilities.i(this.h0, 1.0f, 0.0f);
        if (this.k0 == 1.0f) {
        }
        b(canvas);
        c(canvas);
        super.dispatchDraw(canvas);
    }

    public final void e(boolean z, boolean z2) {
        mi2 mi2Var = this.b;
        if (mi2Var.getVisibility() != 0) {
            mi2Var.setVisibility(0);
        }
        mi2Var.a(z, z2);
    }

    public final void f(ca7 ca7Var, boolean z) {
        TLRPC.PhotoSize photoSize;
        this.c = z;
        this.O = ca7Var;
        TLRPC.Document F0 = ca7Var.F0();
        if (F0 != null) {
            photoSize = gf4.x(F0.thumbs, 360, false, null, false);
        } else {
            photoSize = null;
        }
        boolean z2 = photoSize instanceof TLRPC.TL_photoSize;
        RadialProgress2 radialProgress2 = this.U;
        if (!z2 && !(photoSize instanceof TLRPC.TL_photoSizeProgressive)) {
            Bitmap bitmap = ca7Var.J1;
            if (bitmap == null) {
                bitmap = null;
            }
            if (bitmap != null) {
                radialProgress2.w.f0(bitmap);
            } else {
                String u0 = ca7Var.u0(true);
                if (!TextUtils.isEmpty(u0)) {
                    radialProgress2.h(u0);
                } else {
                    radialProgress2.i(null, null, null);
                }
            }
        } else {
            radialProgress2.i(photoSize, F0, ca7Var);
        }
        g(false, false);
        requestLayout();
    }

    public final void g(boolean z, boolean z2) {
        boolean z3;
        byte b;
        int i;
        String T0 = this.O.T0();
        if (TextUtils.isEmpty(T0)) {
            return;
        }
        ca7 ca7Var = this.O;
        if (!ca7Var.y0 && !ca7Var.z0) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (uma.w0 && ca7Var.J3() && ((int) ca7.B0(this.O.k)) != 0) {
            if (z3) {
                b = 1;
            } else {
                b = 2;
            }
            this.f = b;
            z3 = true;
        } else {
            this.f = (byte) 0;
            this.T = -1;
            b = 0;
        }
        int i2 = this.Q;
        RadialProgress2 radialProgress2 = this.U;
        if (b != 0) {
            if (this.O.P3()) {
                i = jwb.Ec;
            } else {
                i = jwb.Ze;
            }
            radialProgress2.l(jwb.w0(i, this.d0));
            boolean I = MediaController.y().I(this.O);
            if (I && (!I || !MediaController.y().H())) {
                this.S = (byte) 1;
            } else {
                this.S = (byte) 0;
            }
            radialProgress2.setIcon(getIconForCurrentState(), z, z2);
            if (this.f == 1) {
                us3.q(i2).v(this);
                this.T = -1;
                radialProgress2.k(getMiniIconForCurrentState(), z, z2);
                return;
            }
            us3.q(i2).a(T0, this.O, this);
            if (!gf4.H(i2).U(T0)) {
                this.T = 0;
                radialProgress2.k(getMiniIconForCurrentState(), z, z2);
                return;
            }
            this.T = 1;
            radialProgress2.k(getMiniIconForCurrentState(), z, z2);
            Float s = us5.z().s(T0);
            if (s != null) {
                radialProgress2.o(z2, s.floatValue());
            } else {
                radialProgress2.o(z2, 0.0f);
            }
        } else if (z3) {
            us3.q(i2).v(this);
            boolean I2 = MediaController.y().I(this.O);
            if (I2 && (!I2 || !MediaController.y().H())) {
                this.S = (byte) 1;
            } else {
                this.S = (byte) 0;
            }
            radialProgress2.o(z2, 1.0f);
            radialProgress2.setIcon(getIconForCurrentState(), z, z2);
            invalidate();
        } else {
            us3.q(i2).a(T0, this.O, this);
            if (!gf4.H(i2).U(T0)) {
                this.S = (byte) 2;
                radialProgress2.o(z2, 0.0f);
            } else {
                this.S = (byte) 4;
                Float s2 = us5.z().s(T0);
                if (s2 != null) {
                    radialProgress2.o(z2, s2.floatValue());
                } else {
                    radialProgress2.o(z2, 0.0f);
                }
            }
            radialProgress2.setIcon(getIconForCurrentState(), z, z2);
            invalidate();
        }
    }

    public ca7 getMessage() {
        return this.O;
    }

    @Override
    public int getObserverTag() {
        return this.R;
    }

    @Override
    public final void h(long j, long j2) {
        this.U.o(true, Math.min(1.0f, ((float) j) / ((float) j2)));
        if (this.f != 0) {
            if (this.T != 1) {
                g(false, true);
            }
        } else if (this.S != 4) {
            g(false, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.U.e();
        g(false, false);
        int i = this.Q;
        ru7.f(i).b(this, ru7.h2);
        ru7.f(i).b(this, ru7.i2);
        ru7.f(i).b(this, ru7.j2);
        this.y = an.update(0, this, this.y, this.s);
        this.F = an.update(0, this, this.F, this.I);
        this.K = an.update(0, this, this.K, this.N);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.Q;
        us3.q(i).v(this);
        this.U.f();
        ru7.f(i).n(this, ru7.h2);
        ru7.f(i).n(this, ru7.i2);
        ru7.f(i).n(this, ru7.j2);
        an.release(this, this.y);
        an.release(this, this.F);
        an.release(this, this.K);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String M0;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        if (this.O.J3()) {
            accessibilityNodeInfo.setText(jh6.a0("AccDescrMusicInfo", null, 2131754827, this.O.x1(true), this.O.z1(true)));
        } else if (this.s != null && this.I != null) {
            accessibilityNodeInfo.setText(((Object) this.s.getText()) + ", " + ((Object) this.I.getText()));
        }
        if (this.b.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(true);
        }
        int iconForCurrentState = getIconForCurrentState();
        if (iconForCurrentState != 1) {
            if (iconForCurrentState != 2) {
                if (iconForCurrentState != 3) {
                    M0 = jh6.M0(2131754925, "AccActionPlay");
                } else {
                    M0 = jh6.M0(2131754937, "AccActionCancelDownload");
                }
            } else {
                M0 = jh6.M0(2131754934, "AccActionDownload");
            }
        } else {
            M0 = jh6.M0(2131754926, "AccActionPause");
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, M0));
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return onTouchEvent(motionEvent);
    }

    @Override
    public final void onMeasure(int r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rma.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rma.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        if (i == 16) {
            a();
            return true;
        }
        return super.performAccessibilityAction(i, bundle);
    }

    public void setCheckForButtonPress(boolean z) {
        this.P = z;
    }

    public void setEnterAnimationAlpha(float f) {
        if (this.k0 != f) {
            this.k0 = f;
            invalidate();
        }
    }

    public void setGlobalGradientView(ao4 ao4Var) {
        this.l0 = ao4Var;
    }

    public void setNeedPlayMessageListener(ykc ykcVar) {
        this.j0 = ykcVar;
    }

    @Override
    public final void updateColors() {
        ca7 ca7Var;
        int i;
        try {
            TextPaint textPaint = this.i0;
            ewb ewbVar = this.d0;
            if (textPaint != null) {
                textPaint.setColor(jwb.w0(jwb.G6, ewbVar));
            }
            RadialProgress2 radialProgress2 = this.U;
            if (radialProgress2 != null && this.f != 0 && (ca7Var = this.O) != null) {
                if (ca7Var.P3()) {
                    i = jwb.Ec;
                } else {
                    i = jwb.Ze;
                }
                radialProgress2.l(jwb.w0(i, ewbVar));
            }
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void m(long j, long j2) {
    }
}
