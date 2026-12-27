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
public class nxa extends FrameLayout implements ax3, a38, hrd {
    public int H;
    public wn I;
    public float J;
    public float K;
    public StaticLayout L;
    public int M;
    public wn N;
    public float O;
    public float P;
    public StaticLayout Q;
    public vh7 R;
    public boolean S;
    public final int T;
    public final int U;
    public byte V;
    public int W;
    public final SpannableStringBuilder a;
    public final RadialProgress2 a0;
    public final wk2 b;
    public final boolean b0;
    public boolean c;
    public StaticLayout c0;
    public boolean d;
    public int d0;
    public boolean e;
    public final TextPaint e0;
    public byte f;
    public final TextPaint f0;
    public final krd g0;
    public int h;
    public boolean h0;
    public float i0;
    public boolean j0;
    public float k0;
    public final TextPaint l0;
    public rhe m0;
    public int n;
    public float n0;
    public it4 o0;
    public final int r;
    public StaticLayout s;
    public float w;
    public float x;
    public wn y;

    public nxa(int i, krd krdVar, Context context) {
        super(context);
        float f;
        this.r = an.M(9.0f);
        this.H = an.M(29.0f);
        this.M = an.M(29.0f);
        int i2 = mfe.w0;
        this.T = i2;
        this.j0 = true;
        this.k0 = 0.0f;
        this.n0 = 1.0f;
        this.g0 = krdVar;
        this.b0 = i;
        setFocusable(true);
        setImportantForAccessibility(1);
        RadialProgress2 radialProgress2 = new RadialProgress2(this, krdVar);
        this.a0 = radialProgress2;
        radialProgress2.f(ord.Te, ord.Ue, ord.fd, ord.gd);
        this.U = cx3.q(i2).k();
        setWillNotDraw(false);
        wk2 wk2Var = new wk2(22, krdVar, context);
        this.b = wk2Var;
        wk2Var.setVisibility(4);
        wk2Var.b(-1, ord.X5, ord.e7);
        wk2Var.setDrawUnchecked(false);
        wk2Var.setDrawBackgroundAsArc(3);
        boolean z = qo6.a0;
        int i3 = (z ? 5 : 3) | 48;
        if (z) {
            f = 0.0f;
        } else {
            f = 38.1f;
        }
        addView(wk2Var, tzg.d(24, 24.0f, i3, f, 32.1f, z ? 6.0f : 0.0f, 0.0f));
        if (i == 1) {
            TextPaint textPaint = new TextPaint(1);
            this.e0 = textPaint;
            textPaint.setTextSize(an.M(13.0f));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.a = spannableStringBuilder;
            spannableStringBuilder.setSpan(new ew3(), 0, 1, 0);
        }
        TextPaint textPaint2 = new TextPaint(1);
        this.f0 = textPaint2;
        textPaint2.setTextSize(an.M(13.0f));
        if (krdVar != null) {
            TextPaint textPaint3 = new TextPaint(1);
            this.l0 = textPaint3;
            textPaint3.setTypeface(an.o());
            textPaint3.setTextSize(an.M(15.0f));
            textPaint3.setColor(ord.u0(ord.A6, krdVar));
        }
    }

    private int getIconForCurrentState() {
        byte b = this.V;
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
        int i = this.W;
        if (i < 0) {
            return 4;
        }
        if (i == 0) {
            return 2;
        }
        return 3;
    }

    @Override
    public final void F(boolean z) {
        g(true, z);
    }

    @Override
    public final void S(String str) {
        this.a0.n(true, 1.0f);
        g(false, true);
    }

    public void a() {
        byte b = this.V;
        int i = this.T;
        RadialProgress2 radialProgress2 = this.a0;
        if (b == 0) {
            if (this.W == 0) {
                this.R.P = true;
                hk4.I(i).a0(this.R.I0(), this.R, 1, 0);
            }
            if (d(this.R)) {
                if (this.f == 2 && this.W != 1) {
                    this.W = 1;
                    radialProgress2.n(false, 0.0f);
                    radialProgress2.j(getMiniIconForCurrentState(), false, true);
                }
                this.V = (byte) 1;
                radialProgress2.setIcon(getIconForCurrentState(), false, true);
                invalidate();
            }
        } else if (b == 1) {
            if (MediaController.x().P(this.R, true)) {
                this.V = (byte) 0;
                radialProgress2.setIcon(getIconForCurrentState(), false, true);
                invalidate();
            }
        } else if (b == 2) {
            radialProgress2.n(false, 0.0f);
            this.R.P = true;
            hk4.I(i).a0(this.R.I0(), this.R, 1, 0);
            this.V = (byte) 4;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
        } else if (b == 4) {
            hk4.I(i).g(this.R.I0());
            this.V = (byte) 2;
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
        krd krdVar = this.g0;
        if (this.b0) {
            this.e0.setColor(ord.u0(ord.u6, krdVar));
        }
        StaticLayout staticLayout2 = this.c0;
        int i3 = this.r;
        int i4 = 0;
        float f7 = 24.0f;
        if (staticLayout2 != null) {
            canvas.save();
            if (qo6.a0) {
                f6 = 24.0f;
            } else {
                f6 = an.C;
            }
            int M = an.M(f6);
            if (qo6.a0) {
                i2 = 0;
            } else {
                i2 = this.d0;
            }
            canvas.translate(M + i2, i3);
            this.c0.draw(canvas);
            canvas.restore();
        }
        float f8 = 0.0f;
        if (this.s != null) {
            int alpha = ord.Z2.getAlpha();
            float f9 = this.k0;
            if (f9 != 1.0f) {
                ord.Z2.setAlpha((int) (alpha * f9));
            }
            canvas.save();
            if (qo6.a0) {
                f3 = 24.0f;
            } else {
                f3 = an.C;
            }
            int M2 = an.M(f3);
            if (qo6.a0 && (staticLayout = this.c0) != null) {
                int width = staticLayout.getWidth();
                if (qo6.a0) {
                    f5 = 12.0f;
                } else {
                    f5 = 4.0f;
                }
                i4 = width + an.M(f5);
            }
            float f10 = M2 + i4;
            if (qo6.a0) {
                f4 = this.s.getWidth() - this.x;
            } else {
                f4 = 0.0f;
            }
            canvas.translate((f10 + f4) - this.w, i3);
            this.s.draw(canvas);
            ao.drawAnimatedEmojis(canvas, this.s, this.y, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
            if (this.k0 != 1.0f) {
                ord.Z2.setAlpha(alpha);
            }
        }
        if (this.Q != null) {
            this.f0.setColor(ord.u0(ord.A6, krdVar));
            canvas.save();
            if (qo6.a0) {
                f = 24.0f;
            } else {
                f = an.C;
            }
            float M3 = an.M(f);
            if (qo6.a0) {
                f2 = this.Q.getWidth() - this.P;
            } else {
                f2 = 0.0f;
            }
            canvas.translate((M3 + f2) - this.O, this.M);
            this.Q.draw(canvas);
            canvas.restore();
        }
        if (this.L != null) {
            ord.a3.setColor(ord.u0(ord.t6, krdVar));
            int alpha2 = ord.a3.getAlpha();
            float f11 = this.k0;
            if (f11 != 1.0f) {
                ord.a3.setAlpha((int) (alpha2 * f11));
            }
            canvas.save();
            if (!qo6.a0) {
                f7 = an.C;
            }
            float M4 = an.M(f7);
            if (qo6.a0) {
                f8 = this.L.getWidth() - this.K;
            }
            canvas.translate((M4 + f8) - this.J, this.H);
            this.L.draw(canvas);
            ao.drawAnimatedEmojis(canvas, this.L, this.I, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
            if (this.k0 != 1.0f) {
                ord.a3.setAlpha(alpha2);
            }
        }
        if (this.d) {
            i = ord.Ud;
        } else {
            i = ord.Td;
        }
        int u0 = ord.u0(i, krdVar);
        RadialProgress2 radialProgress2 = this.a0;
        radialProgress2.d = u0;
        radialProgress2.H = this.k0;
        radialProgress2.draw(canvas);
        if (this.c) {
            if (qo6.a0) {
                canvas.drawLine(0.0f, getHeight() - 1, (getWidth() - an.M(72.0f)) - getPaddingRight(), getHeight() - 1, ord.V0(krdVar));
            } else {
                canvas.drawLine(an.M(72.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, ord.V0(krdVar));
            }
        }
    }

    public final void c(Canvas canvas) {
        boolean z = this.h0;
        float f = this.i0;
        if (!z) {
            if (f != 0.0f) {
                if (f != 0.0f) {
                    this.i0 = f - 0.10666667f;
                    invalidate();
                }
            } else {
                return;
            }
        } else if (f != 1.0f) {
            this.i0 = f + 0.10666667f;
            invalidate();
        }
        this.i0 = Utilities.i(this.i0, 1.0f, 0.0f);
        int measuredWidth = (getMeasuredWidth() - an.M(12.0f)) - ord.W0.getIntrinsicWidth();
        int measuredHeight = (getMeasuredHeight() - ord.W0.getIntrinsicHeight()) >> 1;
        canvas.save();
        float f2 = this.i0;
        canvas.scale(f2, f2, (ord.W0.getIntrinsicWidth() / 2.0f) + measuredWidth, (ord.W0.getIntrinsicHeight() / 2.0f) + measuredHeight);
        Drawable drawable = ord.W0;
        drawable.setBounds(measuredWidth, measuredHeight, drawable.getIntrinsicWidth() + measuredWidth, ord.W0.getIntrinsicHeight() + measuredHeight);
        ord.W0.draw(canvas);
        canvas.restore();
    }

    public boolean d(vh7 vh7Var) {
        rhe rheVar = this.m0;
        if (rheVar != null && ((Boolean) rheVar.a(vh7Var)).booleanValue()) {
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
        boolean z = this.j0;
        if (z) {
            float f = this.k0;
            if (f != 1.0f) {
                this.k0 = f + 0.10666667f;
                invalidate();
                this.k0 = Utilities.i(this.k0, 1.0f, 0.0f);
                if (this.n0 == 1.0f && this.o0 != null) {
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) ((1.0f - this.n0) * 255.0f), 31);
                    this.o0.setViewType(4);
                    this.o0.updateColors();
                    this.o0.f();
                    this.o0.draw(canvas);
                    canvas.restore();
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (this.n0 * 255.0f), 31);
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
            float f2 = this.k0;
            if (f2 != 0.0f) {
                this.k0 = f2 - 0.10666667f;
                invalidate();
            }
        }
        this.k0 = Utilities.i(this.k0, 1.0f, 0.0f);
        if (this.n0 == 1.0f) {
        }
        b(canvas);
        c(canvas);
        super.dispatchDraw(canvas);
    }

    public final void e(boolean z, boolean z2) {
        wk2 wk2Var = this.b;
        if (wk2Var.getVisibility() != 0) {
            wk2Var.setVisibility(0);
        }
        wk2Var.a(z, z2);
    }

    public final void f(vh7 vh7Var, boolean z) {
        TLRPC.PhotoSize photoSize;
        this.c = z;
        this.R = vh7Var;
        TLRPC.Document I0 = vh7Var.I0();
        if (I0 != null) {
            photoSize = hk4.y(I0.thumbs, 360, false, null, false);
        } else {
            photoSize = null;
        }
        boolean z2 = photoSize instanceof TLRPC.TL_photoSize;
        RadialProgress2 radialProgress2 = this.a0;
        if (!z2 && !(photoSize instanceof TLRPC.TL_photoSizeProgressive)) {
            Bitmap bitmap = vh7Var.J1;
            if (bitmap == null) {
                bitmap = null;
            }
            if (bitmap != null) {
                radialProgress2.w.e0(bitmap);
            } else {
                String v0 = vh7Var.v0(true);
                if (!TextUtils.isEmpty(v0)) {
                    radialProgress2.g(v0);
                } else {
                    radialProgress2.h(null, null, null);
                }
            }
        } else {
            radialProgress2.h(photoSize, I0, vh7Var);
        }
        g(false, false);
        requestLayout();
    }

    public final void g(boolean z, boolean z2) {
        boolean z3;
        byte b;
        int i;
        String W0 = this.R.W0();
        if (TextUtils.isEmpty(W0)) {
            return;
        }
        vh7 vh7Var = this.R;
        if (!vh7Var.y0 && !vh7Var.z0) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (pxa.v0 && vh7Var.U3() && ((int) vh7.E0(this.R.k)) != 0) {
            if (z3) {
                b = 1;
            } else {
                b = 2;
            }
            this.f = b;
            z3 = true;
        } else {
            this.f = (byte) 0;
            this.W = -1;
            b = 0;
        }
        int i2 = this.T;
        RadialProgress2 radialProgress2 = this.a0;
        if (b != 0) {
            if (this.R.a4()) {
                i = ord.yc;
            } else {
                i = ord.Te;
            }
            radialProgress2.k(ord.u0(i, this.g0));
            boolean H = MediaController.x().H(this.R);
            if (H && (!H || !MediaController.x().G())) {
                this.V = (byte) 1;
            } else {
                this.V = (byte) 0;
            }
            radialProgress2.setIcon(getIconForCurrentState(), z, z2);
            if (this.f == 1) {
                cx3.q(i2).v(this);
                this.W = -1;
                radialProgress2.j(getMiniIconForCurrentState(), z, z2);
                return;
            }
            cx3.q(i2).a(W0, this.R, this);
            if (!hk4.I(i2).V(W0)) {
                this.W = 0;
                radialProgress2.j(getMiniIconForCurrentState(), z, z2);
                return;
            }
            this.W = 1;
            radialProgress2.j(getMiniIconForCurrentState(), z, z2);
            Float s = nz5.z().s(W0);
            if (s != null) {
                radialProgress2.n(z2, s.floatValue());
            } else {
                radialProgress2.n(z2, 0.0f);
            }
        } else if (z3) {
            cx3.q(i2).v(this);
            boolean H2 = MediaController.x().H(this.R);
            if (H2 && (!H2 || !MediaController.x().G())) {
                this.V = (byte) 1;
            } else {
                this.V = (byte) 0;
            }
            radialProgress2.n(z2, 1.0f);
            radialProgress2.setIcon(getIconForCurrentState(), z, z2);
            invalidate();
        } else {
            cx3.q(i2).a(W0, this.R, this);
            if (!hk4.I(i2).V(W0)) {
                this.V = (byte) 2;
                radialProgress2.n(z2, 0.0f);
            } else {
                this.V = (byte) 4;
                Float s2 = nz5.z().s(W0);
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

    public vh7 getMessage() {
        return this.R;
    }

    @Override
    public int getObserverTag() {
        return this.U;
    }

    @Override
    public final void i(long j, long j2) {
        this.a0.n(true, Math.min(1.0f, ((float) j) / ((float) j2)));
        if (this.f != 0) {
            if (this.W != 1) {
                g(false, true);
            }
        } else if (this.V != 4) {
            g(false, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a0.d();
        g(false, false);
        int i = this.T;
        e38.f(i).b(this, e38.h2);
        e38.f(i).b(this, e38.i2);
        e38.f(i).b(this, e38.j2);
        this.y = ao.update(0, this, this.y, this.s);
        this.I = ao.update(0, this, this.I, this.L);
        this.N = ao.update(0, this, this.N, this.Q);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.T;
        cx3.q(i).v(this);
        this.a0.e();
        e38.f(i).n(this, e38.h2);
        e38.f(i).n(this, e38.i2);
        e38.f(i).n(this, e38.j2);
        ao.release(this, this.y);
        ao.release(this, this.I);
        ao.release(this, this.N);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String M0;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        if (this.R.U3()) {
            accessibilityNodeInfo.setText(qo6.a0("AccDescrMusicInfo", null, 2131754827, this.R.A1(true), this.R.C1(true)));
        } else if (this.s != null && this.L != null) {
            accessibilityNodeInfo.setText(((Object) this.s.getText()) + ", " + ((Object) this.L.getText()));
        }
        if (this.b.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(true);
        }
        int iconForCurrentState = getIconForCurrentState();
        if (iconForCurrentState != 1) {
            if (iconForCurrentState != 2) {
                if (iconForCurrentState != 3) {
                    M0 = qo6.M0(2131754925, "AccActionPlay");
                } else {
                    M0 = qo6.M0(2131754937, "AccActionCancelDownload");
                }
            } else {
                M0 = qo6.M0(2131754934, "AccActionDownload");
            }
        } else {
            M0 = qo6.M0(2131754926, "AccActionPause");
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, M0));
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return onTouchEvent(motionEvent);
    }

    @Override
    public final void onMeasure(int r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nxa.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nxa.onTouchEvent(android.view.MotionEvent):boolean");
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
        this.S = z;
    }

    public void setEnterAnimationAlpha(float f) {
        if (this.n0 != f) {
            this.n0 = f;
            invalidate();
        }
    }

    public void setGlobalGradientView(it4 it4Var) {
        this.o0 = it4Var;
    }

    public void setNeedPlayMessageListener(rhe rheVar) {
        this.m0 = rheVar;
    }

    @Override
    public final void updateColors() {
        vh7 vh7Var;
        int i;
        try {
            TextPaint textPaint = this.l0;
            krd krdVar = this.g0;
            if (textPaint != null) {
                textPaint.setColor(ord.u0(ord.A6, krdVar));
            }
            RadialProgress2 radialProgress2 = this.a0;
            if (radialProgress2 != null && this.f != 0 && (vh7Var = this.R) != null) {
                if (vh7Var.a4()) {
                    i = ord.yc;
                } else {
                    i = ord.Te;
                }
                radialProgress2.k(ord.u0(i, krdVar));
            }
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void n(long j, long j2) {
    }
}
