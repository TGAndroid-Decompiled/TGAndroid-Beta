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
public class pha extends FrameLayout implements qr3, kp7, tqb {
    public int E;
    public dn F;
    public float G;
    public float H;
    public StaticLayout I;
    public int J;
    public dn K;
    public float L;
    public float M;
    public StaticLayout N;
    public s67 O;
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
    public final vh2 b;
    public final TextPaint b0;
    public boolean c;
    public final TextPaint c0;
    public boolean d;
    public final wqb d0;
    public boolean e;
    public boolean e0;
    public byte f;
    public float f0;
    public boolean g0;
    public int h;
    public float h0;
    public final TextPaint i0;
    public sfc j0;
    public float k0;
    public xl4 l0;
    public int n;
    public final int r;
    public StaticLayout s;
    public float w;
    public float x;
    public dn y;

    public pha(int i, wqb wqbVar, Context context) {
        super(context);
        float f;
        this.r = hm.L(9.0f);
        this.E = hm.L(29.0f);
        this.J = hm.L(29.0f);
        int i2 = aec.t0;
        this.Q = i2;
        this.g0 = true;
        this.h0 = 0.0f;
        this.k0 = 1.0f;
        this.d0 = wqbVar;
        this.V = i;
        setFocusable(true);
        setImportantForAccessibility(1);
        RadialProgress2 radialProgress2 = new RadialProgress2(this, wqbVar);
        this.U = radialProgress2;
        radialProgress2.g(brb.Ze, brb.af, brb.ld, brb.md);
        this.R = sr3.q(i2).k();
        setWillNotDraw(false);
        vh2 vh2Var = new vh2(22, wqbVar, context);
        this.b = vh2Var;
        vh2Var.setVisibility(4);
        vh2Var.b(-1, brb.d6, brb.k7);
        vh2Var.setDrawUnchecked(false);
        vh2Var.setDrawBackgroundAsArc(3);
        boolean z = nd6.a0;
        int i3 = (z ? 5 : 3) | 48;
        if (z) {
            f = 0.0f;
        } else {
            f = 38.1f;
        }
        addView(vh2Var, dve.d(24, 24.0f, i3, f, 32.1f, z ? 6.0f : 0.0f, 0.0f));
        if (i == 1) {
            TextPaint textPaint = new TextPaint(1);
            this.b0 = textPaint;
            textPaint.setTextSize(hm.L(13.0f));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.a = spannableStringBuilder;
            spannableStringBuilder.setSpan(new uq3(), 0, 1, 0);
        }
        TextPaint textPaint2 = new TextPaint(1);
        this.c0 = textPaint2;
        textPaint2.setTextSize(hm.L(13.0f));
        if (wqbVar != null) {
            TextPaint textPaint3 = new TextPaint(1);
            this.i0 = textPaint3;
            textPaint3.setTypeface(hm.o());
            textPaint3.setTextSize(hm.L(15.0f));
            textPaint3.setColor(brb.v0(brb.G6, wqbVar));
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
    public final void A(boolean z) {
        g(true, z);
    }

    @Override
    public final void N(String str) {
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
                ad4.G(i).X(this.O.F0(), this.O, 1, 0);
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
            if (MediaController.z().U(this.O, true)) {
                this.S = (byte) 0;
                radialProgress2.setIcon(getIconForCurrentState(), false, true);
                invalidate();
            }
        } else if (b == 2) {
            radialProgress2.o(false, 0.0f);
            this.O.P = true;
            ad4.G(i).X(this.O.F0(), this.O, 1, 0);
            this.S = (byte) 4;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
        } else if (b == 4) {
            ad4.G(i).f(this.O.F0());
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
        wqb wqbVar = this.d0;
        if (this.V) {
            this.b0.setColor(brb.v0(brb.A6, wqbVar));
        }
        StaticLayout staticLayout2 = this.W;
        int i3 = this.r;
        int i4 = 0;
        float f7 = 24.0f;
        if (staticLayout2 != null) {
            canvas.save();
            if (nd6.a0) {
                f6 = 24.0f;
            } else {
                f6 = hm.C;
            }
            int L = hm.L(f6);
            if (nd6.a0) {
                i2 = 0;
            } else {
                i2 = this.a0;
            }
            canvas.translate(L + i2, i3);
            this.W.draw(canvas);
            canvas.restore();
        }
        float f8 = 0.0f;
        if (this.s != null) {
            int alpha = brb.f3.getAlpha();
            float f9 = this.h0;
            if (f9 != 1.0f) {
                brb.f3.setAlpha((int) (alpha * f9));
            }
            canvas.save();
            if (nd6.a0) {
                f3 = 24.0f;
            } else {
                f3 = hm.C;
            }
            int L2 = hm.L(f3);
            if (nd6.a0 && (staticLayout = this.W) != null) {
                int width = staticLayout.getWidth();
                if (nd6.a0) {
                    f5 = 12.0f;
                } else {
                    f5 = 4.0f;
                }
                i4 = width + hm.L(f5);
            }
            float f10 = L2 + i4;
            if (nd6.a0) {
                f4 = this.s.getWidth() - this.x;
            } else {
                f4 = 0.0f;
            }
            canvas.translate((f10 + f4) - this.w, i3);
            this.s.draw(canvas);
            hn.drawAnimatedEmojis(canvas, this.s, this.y, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
            if (this.h0 != 1.0f) {
                brb.f3.setAlpha(alpha);
            }
        }
        if (this.N != null) {
            this.c0.setColor(brb.v0(brb.G6, wqbVar));
            canvas.save();
            if (nd6.a0) {
                f = 24.0f;
            } else {
                f = hm.C;
            }
            float L3 = hm.L(f);
            if (nd6.a0) {
                f2 = this.N.getWidth() - this.M;
            } else {
                f2 = 0.0f;
            }
            canvas.translate((L3 + f2) - this.L, this.J);
            this.N.draw(canvas);
            canvas.restore();
        }
        if (this.I != null) {
            brb.g3.setColor(brb.v0(brb.z6, wqbVar));
            int alpha2 = brb.g3.getAlpha();
            float f11 = this.h0;
            if (f11 != 1.0f) {
                brb.g3.setAlpha((int) (alpha2 * f11));
            }
            canvas.save();
            if (!nd6.a0) {
                f7 = hm.C;
            }
            float L4 = hm.L(f7);
            if (nd6.a0) {
                f8 = this.I.getWidth() - this.H;
            }
            canvas.translate((L4 + f8) - this.G, this.E);
            this.I.draw(canvas);
            hn.drawAnimatedEmojis(canvas, this.I, this.F, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
            if (this.h0 != 1.0f) {
                brb.g3.setAlpha(alpha2);
            }
        }
        if (this.d) {
            i = brb.ae;
        } else {
            i = brb.Zd;
        }
        int v0 = brb.v0(i, wqbVar);
        RadialProgress2 radialProgress2 = this.U;
        radialProgress2.d = v0;
        radialProgress2.H = this.h0;
        radialProgress2.draw(canvas);
        if (this.c) {
            if (nd6.a0) {
                canvas.drawLine(0.0f, getHeight() - 1, (getWidth() - hm.L(72.0f)) - getPaddingRight(), getHeight() - 1, brb.U0("paintDivider", wqbVar));
            } else {
                canvas.drawLine(hm.L(72.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, brb.U0("paintDivider", wqbVar));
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
        int measuredWidth = (getMeasuredWidth() - hm.L(12.0f)) - brb.Y0.getIntrinsicWidth();
        int measuredHeight = (getMeasuredHeight() - brb.Y0.getIntrinsicHeight()) >> 1;
        canvas.save();
        float f2 = this.f0;
        canvas.scale(f2, f2, (brb.Y0.getIntrinsicWidth() / 2.0f) + measuredWidth, (brb.Y0.getIntrinsicHeight() / 2.0f) + measuredHeight);
        Drawable drawable = brb.Y0;
        drawable.setBounds(measuredWidth, measuredHeight, drawable.getIntrinsicWidth() + measuredWidth, brb.Y0.getIntrinsicHeight() + measuredHeight);
        brb.Y0.draw(canvas);
        canvas.restore();
    }

    public boolean d(s67 s67Var) {
        sfc sfcVar = this.j0;
        if (sfcVar != null && ((Boolean) sfcVar.a(s67Var)).booleanValue()) {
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
        vh2 vh2Var = this.b;
        if (vh2Var.getVisibility() != 0) {
            vh2Var.setVisibility(0);
        }
        vh2Var.a(z, z2);
    }

    public final void f(s67 s67Var, boolean z) {
        TLRPC.PhotoSize photoSize;
        this.c = z;
        this.O = s67Var;
        TLRPC.Document F0 = s67Var.F0();
        if (F0 != null) {
            photoSize = ad4.w(F0.thumbs, 360, false, null, false);
        } else {
            photoSize = null;
        }
        boolean z2 = photoSize instanceof TLRPC.TL_photoSize;
        RadialProgress2 radialProgress2 = this.U;
        if (!z2 && !(photoSize instanceof TLRPC.TL_photoSizeProgressive)) {
            Bitmap bitmap = s67Var.J1;
            if (bitmap == null) {
                bitmap = null;
            }
            if (bitmap != null) {
                radialProgress2.w.f0(bitmap);
            } else {
                String u0 = s67Var.u0(true);
                if (!TextUtils.isEmpty(u0)) {
                    radialProgress2.h(u0);
                } else {
                    radialProgress2.i(null, null, null);
                }
            }
        } else {
            radialProgress2.i(photoSize, F0, s67Var);
        }
        g(false, false);
        requestLayout();
    }

    public final void g(boolean z, boolean z2) {
        boolean z3;
        byte b;
        int i;
        String S0 = this.O.S0();
        if (TextUtils.isEmpty(S0)) {
            return;
        }
        s67 s67Var = this.O;
        if (!s67Var.y0 && !s67Var.z0) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (rha.x0 && s67Var.I3() && ((int) s67.B0(this.O.k)) != 0) {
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
            if (this.O.O3()) {
                i = brb.Ec;
            } else {
                i = brb.Ze;
            }
            radialProgress2.l(brb.v0(i, this.d0));
            boolean H = MediaController.z().H(this.O);
            if (H && (!H || !MediaController.z().G())) {
                this.S = (byte) 1;
            } else {
                this.S = (byte) 0;
            }
            radialProgress2.setIcon(getIconForCurrentState(), z, z2);
            if (this.f == 1) {
                sr3.q(i2).v(this);
                this.T = -1;
                radialProgress2.k(getMiniIconForCurrentState(), z, z2);
                return;
            }
            sr3.q(i2).a(S0, this.O, this);
            if (!ad4.G(i2).S(S0)) {
                this.T = 0;
                radialProgress2.k(getMiniIconForCurrentState(), z, z2);
                return;
            }
            this.T = 1;
            radialProgress2.k(getMiniIconForCurrentState(), z, z2);
            Float s = dp5.z().s(S0);
            if (s != null) {
                radialProgress2.o(z2, s.floatValue());
            } else {
                radialProgress2.o(z2, 0.0f);
            }
        } else if (z3) {
            sr3.q(i2).v(this);
            boolean H2 = MediaController.z().H(this.O);
            if (H2 && (!H2 || !MediaController.z().G())) {
                this.S = (byte) 1;
            } else {
                this.S = (byte) 0;
            }
            radialProgress2.o(z2, 1.0f);
            radialProgress2.setIcon(getIconForCurrentState(), z, z2);
            invalidate();
        } else {
            sr3.q(i2).a(S0, this.O, this);
            if (!ad4.G(i2).S(S0)) {
                this.S = (byte) 2;
                radialProgress2.o(z2, 0.0f);
            } else {
                this.S = (byte) 4;
                Float s2 = dp5.z().s(S0);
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

    public s67 getMessage() {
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
        op7.f(i).b(this, op7.f2);
        op7.f(i).b(this, op7.g2);
        op7.f(i).b(this, op7.h2);
        this.y = hn.update(0, this, this.y, this.s);
        this.F = hn.update(0, this, this.F, this.I);
        this.K = hn.update(0, this, this.K, this.N);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.Q;
        sr3.q(i).v(this);
        this.U.f();
        op7.f(i).n(this, op7.f2);
        op7.f(i).n(this, op7.g2);
        op7.f(i).n(this, op7.h2);
        hn.release(this, this.y);
        hn.release(this, this.F);
        hn.release(this, this.K);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String M0;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        if (this.O.I3()) {
            accessibilityNodeInfo.setText(nd6.a0("AccDescrMusicInfo", null, 2131754827, this.O.w1(true), this.O.y1(true)));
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
                    M0 = nd6.M0(2131754925, "AccActionPlay");
                } else {
                    M0 = nd6.M0(2131754937, "AccActionCancelDownload");
                }
            } else {
                M0 = nd6.M0(2131754934, "AccActionDownload");
            }
        } else {
            M0 = nd6.M0(2131754926, "AccActionPause");
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, M0));
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return onTouchEvent(motionEvent);
    }

    @Override
    public final void onMeasure(int r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pha.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pha.onTouchEvent(android.view.MotionEvent):boolean");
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

    public void setGlobalGradientView(xl4 xl4Var) {
        this.l0 = xl4Var;
    }

    public void setNeedPlayMessageListener(sfc sfcVar) {
        this.j0 = sfcVar;
    }

    @Override
    public final void updateColors() {
        s67 s67Var;
        int i;
        try {
            TextPaint textPaint = this.i0;
            wqb wqbVar = this.d0;
            if (textPaint != null) {
                textPaint.setColor(brb.v0(brb.G6, wqbVar));
            }
            RadialProgress2 radialProgress2 = this.U;
            if (radialProgress2 != null && this.f != 0 && (s67Var = this.O) != null) {
                if (s67Var.O3()) {
                    i = brb.Ec;
                } else {
                    i = brb.Ze;
                }
                radialProgress2.l(brb.v0(i, wqbVar));
            }
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void l(long j, long j2) {
    }

    public pha(Context context) {
        this(0, null, context);
    }
}
