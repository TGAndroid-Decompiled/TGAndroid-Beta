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
public class boa extends FrameLayout implements gt3, kv7, oxb {
    public int E;
    public xm F;
    public float G;
    public float H;
    public StaticLayout I;
    public int J;
    public xm K;
    public float L;
    public float M;
    public StaticLayout N;
    public xa7 O;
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
    public final yi2 b;
    public final TextPaint b0;
    public boolean c;
    public final TextPaint c0;
    public boolean d;
    public final rxb d0;
    public boolean e;
    public boolean e0;
    public byte f;
    public float f0;
    public boolean g0;
    public int h;
    public float h0;
    public final TextPaint i0;
    public rmc j0;
    public float k0;
    public oo4 l0;
    public int n;
    public final int r;
    public StaticLayout s;
    public float w;
    public float x;
    public xm y;

    public boa(int i, rxb rxbVar, Context context) {
        super(context);
        float f;
        this.r = bm.M(9.0f);
        this.E = bm.M(29.0f);
        this.J = bm.M(29.0f);
        int i2 = wkc.t0;
        this.Q = i2;
        this.g0 = true;
        this.h0 = 0.0f;
        this.k0 = 1.0f;
        this.d0 = rxbVar;
        this.V = i;
        setFocusable(true);
        setImportantForAccessibility(1);
        RadialProgress2 radialProgress2 = new RadialProgress2(this, rxbVar);
        this.U = radialProgress2;
        radialProgress2.f(vxb.Te, vxb.Ue, vxb.fd, vxb.gd);
        this.R = it3.q(i2).k();
        setWillNotDraw(false);
        yi2 yi2Var = new yi2(22, rxbVar, context);
        this.b = yi2Var;
        yi2Var.setVisibility(4);
        yi2Var.b(-1, vxb.X5, vxb.e7);
        yi2Var.setDrawUnchecked(false);
        yi2Var.setDrawBackgroundAsArc(3);
        boolean z = fi6.a0;
        int i3 = (z ? 5 : 3) | 48;
        if (z) {
            f = 0.0f;
        } else {
            f = 38.1f;
        }
        addView(yi2Var, x2f.d(24, 24.0f, i3, f, 32.1f, z ? 6.0f : 0.0f, 0.0f));
        if (i == 1) {
            TextPaint textPaint = new TextPaint(1);
            this.b0 = textPaint;
            textPaint.setTextSize(bm.M(13.0f));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.a = spannableStringBuilder;
            spannableStringBuilder.setSpan(new ks3(), 0, 1, 0);
        }
        TextPaint textPaint2 = new TextPaint(1);
        this.c0 = textPaint2;
        textPaint2.setTextSize(bm.M(13.0f));
        if (rxbVar != null) {
            TextPaint textPaint3 = new TextPaint(1);
            this.i0 = textPaint3;
            textPaint3.setTypeface(bm.o());
            textPaint3.setTextSize(bm.M(15.0f));
            textPaint3.setColor(vxb.u0(vxb.A6, rxbVar));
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
        this.U.n(true, 1.0f);
        g(false, true);
    }

    public void a() {
        byte b = this.S;
        int i = this.Q;
        RadialProgress2 radialProgress2 = this.U;
        if (b == 0) {
            if (this.T == 0) {
                this.O.P = true;
                uf4.H(i).Z(this.O.F0(), this.O, 1, 0);
            }
            if (d(this.O)) {
                if (this.f == 2 && this.T != 1) {
                    this.T = 1;
                    radialProgress2.n(false, 0.0f);
                    radialProgress2.j(getMiniIconForCurrentState(), false, true);
                }
                this.S = (byte) 1;
                radialProgress2.setIcon(getIconForCurrentState(), false, true);
                invalidate();
            }
        } else if (b == 1) {
            if (MediaController.y().P(this.O, true)) {
                this.S = (byte) 0;
                radialProgress2.setIcon(getIconForCurrentState(), false, true);
                invalidate();
            }
        } else if (b == 2) {
            radialProgress2.n(false, 0.0f);
            this.O.P = true;
            uf4.H(i).Z(this.O.F0(), this.O, 1, 0);
            this.S = (byte) 4;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
        } else if (b == 4) {
            uf4.H(i).g(this.O.F0());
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
        rxb rxbVar = this.d0;
        if (this.V) {
            this.b0.setColor(vxb.u0(vxb.u6, rxbVar));
        }
        StaticLayout staticLayout2 = this.W;
        int i3 = this.r;
        int i4 = 0;
        float f7 = 24.0f;
        if (staticLayout2 != null) {
            canvas.save();
            if (fi6.a0) {
                f6 = 24.0f;
            } else {
                f6 = bm.C;
            }
            int M = bm.M(f6);
            if (fi6.a0) {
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
            int alpha = vxb.Z2.getAlpha();
            float f9 = this.h0;
            if (f9 != 1.0f) {
                vxb.Z2.setAlpha((int) (alpha * f9));
            }
            canvas.save();
            if (fi6.a0) {
                f3 = 24.0f;
            } else {
                f3 = bm.C;
            }
            int M2 = bm.M(f3);
            if (fi6.a0 && (staticLayout = this.W) != null) {
                int width = staticLayout.getWidth();
                if (fi6.a0) {
                    f5 = 12.0f;
                } else {
                    f5 = 4.0f;
                }
                i4 = width + bm.M(f5);
            }
            float f10 = M2 + i4;
            if (fi6.a0) {
                f4 = this.s.getWidth() - this.x;
            } else {
                f4 = 0.0f;
            }
            canvas.translate((f10 + f4) - this.w, i3);
            this.s.draw(canvas);
            bn.drawAnimatedEmojis(canvas, this.s, this.y, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
            if (this.h0 != 1.0f) {
                vxb.Z2.setAlpha(alpha);
            }
        }
        if (this.N != null) {
            this.c0.setColor(vxb.u0(vxb.A6, rxbVar));
            canvas.save();
            if (fi6.a0) {
                f = 24.0f;
            } else {
                f = bm.C;
            }
            float M3 = bm.M(f);
            if (fi6.a0) {
                f2 = this.N.getWidth() - this.M;
            } else {
                f2 = 0.0f;
            }
            canvas.translate((M3 + f2) - this.L, this.J);
            this.N.draw(canvas);
            canvas.restore();
        }
        if (this.I != null) {
            vxb.a3.setColor(vxb.u0(vxb.t6, rxbVar));
            int alpha2 = vxb.a3.getAlpha();
            float f11 = this.h0;
            if (f11 != 1.0f) {
                vxb.a3.setAlpha((int) (alpha2 * f11));
            }
            canvas.save();
            if (!fi6.a0) {
                f7 = bm.C;
            }
            float M4 = bm.M(f7);
            if (fi6.a0) {
                f8 = this.I.getWidth() - this.H;
            }
            canvas.translate((M4 + f8) - this.G, this.E);
            this.I.draw(canvas);
            bn.drawAnimatedEmojis(canvas, this.I, this.F, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
            if (this.h0 != 1.0f) {
                vxb.a3.setAlpha(alpha2);
            }
        }
        if (this.d) {
            i = vxb.Ud;
        } else {
            i = vxb.Td;
        }
        int u0 = vxb.u0(i, rxbVar);
        RadialProgress2 radialProgress2 = this.U;
        radialProgress2.d = u0;
        radialProgress2.H = this.h0;
        radialProgress2.draw(canvas);
        if (this.c) {
            if (fi6.a0) {
                canvas.drawLine(0.0f, getHeight() - 1, (getWidth() - bm.M(72.0f)) - getPaddingRight(), getHeight() - 1, vxb.T0(rxbVar));
            } else {
                canvas.drawLine(bm.M(72.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, vxb.T0(rxbVar));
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
        int measuredWidth = (getMeasuredWidth() - bm.M(12.0f)) - vxb.W0.getIntrinsicWidth();
        int measuredHeight = (getMeasuredHeight() - vxb.W0.getIntrinsicHeight()) >> 1;
        canvas.save();
        float f2 = this.f0;
        canvas.scale(f2, f2, (vxb.W0.getIntrinsicWidth() / 2.0f) + measuredWidth, (vxb.W0.getIntrinsicHeight() / 2.0f) + measuredHeight);
        Drawable drawable = vxb.W0;
        drawable.setBounds(measuredWidth, measuredHeight, drawable.getIntrinsicWidth() + measuredWidth, vxb.W0.getIntrinsicHeight() + measuredHeight);
        vxb.W0.draw(canvas);
        canvas.restore();
    }

    public boolean d(xa7 xa7Var) {
        rmc rmcVar = this.j0;
        if (rmcVar != null && ((Boolean) rmcVar.a(xa7Var)).booleanValue()) {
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
        yi2 yi2Var = this.b;
        if (yi2Var.getVisibility() != 0) {
            yi2Var.setVisibility(0);
        }
        yi2Var.a(z, z2);
    }

    public final void f(xa7 xa7Var, boolean z) {
        TLRPC.PhotoSize photoSize;
        this.c = z;
        this.O = xa7Var;
        TLRPC.Document F0 = xa7Var.F0();
        if (F0 != null) {
            photoSize = uf4.x(F0.thumbs, 360, false, null, false);
        } else {
            photoSize = null;
        }
        boolean z2 = photoSize instanceof TLRPC.TL_photoSize;
        RadialProgress2 radialProgress2 = this.U;
        if (!z2 && !(photoSize instanceof TLRPC.TL_photoSizeProgressive)) {
            Bitmap bitmap = xa7Var.J1;
            if (bitmap == null) {
                bitmap = null;
            }
            if (bitmap != null) {
                radialProgress2.w.f0(bitmap);
            } else {
                String u0 = xa7Var.u0(true);
                if (!TextUtils.isEmpty(u0)) {
                    radialProgress2.g(u0);
                } else {
                    radialProgress2.h(null, null, null);
                }
            }
        } else {
            radialProgress2.h(photoSize, F0, xa7Var);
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
        xa7 xa7Var = this.O;
        if (!xa7Var.y0 && !xa7Var.z0) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (doa.w0 && xa7Var.K3() && ((int) xa7.B0(this.O.k)) != 0) {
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
            if (this.O.Q3()) {
                i = vxb.yc;
            } else {
                i = vxb.Te;
            }
            radialProgress2.k(vxb.u0(i, this.d0));
            boolean H = MediaController.y().H(this.O);
            if (H && (!H || !MediaController.y().G())) {
                this.S = (byte) 1;
            } else {
                this.S = (byte) 0;
            }
            radialProgress2.setIcon(getIconForCurrentState(), z, z2);
            if (this.f == 1) {
                it3.q(i2).v(this);
                this.T = -1;
                radialProgress2.j(getMiniIconForCurrentState(), z, z2);
                return;
            }
            it3.q(i2).a(T0, this.O, this);
            if (!uf4.H(i2).U(T0)) {
                this.T = 0;
                radialProgress2.j(getMiniIconForCurrentState(), z, z2);
                return;
            }
            this.T = 1;
            radialProgress2.j(getMiniIconForCurrentState(), z, z2);
            Float s = pt5.z().s(T0);
            if (s != null) {
                radialProgress2.n(z2, s.floatValue());
            } else {
                radialProgress2.n(z2, 0.0f);
            }
        } else if (z3) {
            it3.q(i2).v(this);
            boolean H2 = MediaController.y().H(this.O);
            if (H2 && (!H2 || !MediaController.y().G())) {
                this.S = (byte) 1;
            } else {
                this.S = (byte) 0;
            }
            radialProgress2.n(z2, 1.0f);
            radialProgress2.setIcon(getIconForCurrentState(), z, z2);
            invalidate();
        } else {
            it3.q(i2).a(T0, this.O, this);
            if (!uf4.H(i2).U(T0)) {
                this.S = (byte) 2;
                radialProgress2.n(z2, 0.0f);
            } else {
                this.S = (byte) 4;
                Float s2 = pt5.z().s(T0);
                if (s2 != null) {
                    radialProgress2.n(z2, s2.floatValue());
                } else {
                    radialProgress2.n(z2, 0.0f);
                }
            }
            radialProgress2.setIcon(getIconForCurrentState(), z, z2);
            invalidate();
        }
    }

    public xa7 getMessage() {
        return this.O;
    }

    @Override
    public int getObserverTag() {
        return this.R;
    }

    @Override
    public final void i(long j, long j2) {
        this.U.n(true, Math.min(1.0f, ((float) j) / ((float) j2)));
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
        this.U.d();
        g(false, false);
        int i = this.Q;
        ov7.f(i).b(this, ov7.h2);
        ov7.f(i).b(this, ov7.i2);
        ov7.f(i).b(this, ov7.j2);
        this.y = bn.update(0, this, this.y, this.s);
        this.F = bn.update(0, this, this.F, this.I);
        this.K = bn.update(0, this, this.K, this.N);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.Q;
        it3.q(i).v(this);
        this.U.e();
        ov7.f(i).n(this, ov7.h2);
        ov7.f(i).n(this, ov7.i2);
        ov7.f(i).n(this, ov7.j2);
        bn.release(this, this.y);
        bn.release(this, this.F);
        bn.release(this, this.K);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String M0;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        if (this.O.K3()) {
            accessibilityNodeInfo.setText(fi6.a0("AccDescrMusicInfo", null, 2131754827, this.O.x1(true), this.O.z1(true)));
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
                    M0 = fi6.M0(2131754925, "AccActionPlay");
                } else {
                    M0 = fi6.M0(2131754937, "AccActionCancelDownload");
                }
            } else {
                M0 = fi6.M0(2131754934, "AccActionDownload");
            }
        } else {
            M0 = fi6.M0(2131754926, "AccActionPause");
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, M0));
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return onTouchEvent(motionEvent);
    }

    @Override
    public final void onMeasure(int r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.boa.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.boa.onTouchEvent(android.view.MotionEvent):boolean");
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

    public void setGlobalGradientView(oo4 oo4Var) {
        this.l0 = oo4Var;
    }

    public void setNeedPlayMessageListener(rmc rmcVar) {
        this.j0 = rmcVar;
    }

    @Override
    public final void updateColors() {
        xa7 xa7Var;
        int i;
        try {
            TextPaint textPaint = this.i0;
            rxb rxbVar = this.d0;
            if (textPaint != null) {
                textPaint.setColor(vxb.u0(vxb.A6, rxbVar));
            }
            RadialProgress2 radialProgress2 = this.U;
            if (radialProgress2 != null && this.f != 0 && (xa7Var = this.O) != null) {
                if (xa7Var.Q3()) {
                    i = vxb.yc;
                } else {
                    i = vxb.Te;
                }
                radialProgress2.k(vxb.u0(i, rxbVar));
            }
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void m(long j, long j2) {
    }
}
