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
public class fqa extends FrameLayout implements mt3, tw7, h0c {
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
    public fc7 O;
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
    public final k0c d0;
    public boolean e;
    public boolean e0;
    public byte f;
    public float f0;
    public boolean g0;
    public int h;
    public float h0;
    public final TextPaint i0;
    public dqc j0;
    public float k0;
    public po4 l0;
    public int n;
    public final int r;
    public StaticLayout s;
    public float w;
    public float x;
    public xm y;

    public fqa(int i, k0c k0cVar, Context context) {
        super(context);
        float f;
        this.r = bm.M(9.0f);
        this.E = bm.M(29.0f);
        this.J = bm.M(29.0f);
        int i2 = znc.t0;
        this.Q = i2;
        this.g0 = true;
        this.h0 = 0.0f;
        this.k0 = 1.0f;
        this.d0 = k0cVar;
        this.V = i;
        setFocusable(true);
        setImportantForAccessibility(1);
        RadialProgress2 radialProgress2 = new RadialProgress2(this, k0cVar);
        this.U = radialProgress2;
        radialProgress2.f(p0c.Te, p0c.Ue, p0c.fd, p0c.gd);
        this.R = ot3.q(i2).k();
        setWillNotDraw(false);
        yi2 yi2Var = new yi2(22, k0cVar, context);
        this.b = yi2Var;
        yi2Var.setVisibility(4);
        yi2Var.b(-1, p0c.X5, p0c.e7);
        yi2Var.setDrawUnchecked(false);
        yi2Var.setDrawBackgroundAsArc(3);
        boolean z = wi6.a0;
        int i3 = (z ? 5 : 3) | 48;
        if (z) {
            f = 0.0f;
        } else {
            f = 38.1f;
        }
        addView(yi2Var, o6f.d(24, 24.0f, i3, f, 32.1f, z ? 6.0f : 0.0f, 0.0f));
        if (i == 1) {
            TextPaint textPaint = new TextPaint(1);
            this.b0 = textPaint;
            textPaint.setTextSize(bm.M(13.0f));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.a = spannableStringBuilder;
            spannableStringBuilder.setSpan(new qs3(), 0, 1, 0);
        }
        TextPaint textPaint2 = new TextPaint(1);
        this.c0 = textPaint2;
        textPaint2.setTextSize(bm.M(13.0f));
        if (k0cVar != null) {
            TextPaint textPaint3 = new TextPaint(1);
            this.i0 = textPaint3;
            textPaint3.setTypeface(bm.o());
            textPaint3.setTextSize(bm.M(15.0f));
            textPaint3.setColor(p0c.u0(p0c.A6, k0cVar));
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
    public final void N(String str) {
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
                uf4.I(i).a0(this.O.I0(), this.O, 1, 0);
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
            uf4.I(i).a0(this.O.I0(), this.O, 1, 0);
            this.S = (byte) 4;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
        } else if (b == 4) {
            uf4.I(i).g(this.O.I0());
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
        k0c k0cVar = this.d0;
        if (this.V) {
            this.b0.setColor(p0c.u0(p0c.u6, k0cVar));
        }
        StaticLayout staticLayout2 = this.W;
        int i3 = this.r;
        int i4 = 0;
        float f7 = 24.0f;
        if (staticLayout2 != null) {
            canvas.save();
            if (wi6.a0) {
                f6 = 24.0f;
            } else {
                f6 = bm.C;
            }
            int M = bm.M(f6);
            if (wi6.a0) {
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
            int alpha = p0c.Z2.getAlpha();
            float f9 = this.h0;
            if (f9 != 1.0f) {
                p0c.Z2.setAlpha((int) (alpha * f9));
            }
            canvas.save();
            if (wi6.a0) {
                f3 = 24.0f;
            } else {
                f3 = bm.C;
            }
            int M2 = bm.M(f3);
            if (wi6.a0 && (staticLayout = this.W) != null) {
                int width = staticLayout.getWidth();
                if (wi6.a0) {
                    f5 = 12.0f;
                } else {
                    f5 = 4.0f;
                }
                i4 = width + bm.M(f5);
            }
            float f10 = M2 + i4;
            if (wi6.a0) {
                f4 = this.s.getWidth() - this.x;
            } else {
                f4 = 0.0f;
            }
            canvas.translate((f10 + f4) - this.w, i3);
            this.s.draw(canvas);
            bn.drawAnimatedEmojis(canvas, this.s, this.y, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
            if (this.h0 != 1.0f) {
                p0c.Z2.setAlpha(alpha);
            }
        }
        if (this.N != null) {
            this.c0.setColor(p0c.u0(p0c.A6, k0cVar));
            canvas.save();
            if (wi6.a0) {
                f = 24.0f;
            } else {
                f = bm.C;
            }
            float M3 = bm.M(f);
            if (wi6.a0) {
                f2 = this.N.getWidth() - this.M;
            } else {
                f2 = 0.0f;
            }
            canvas.translate((M3 + f2) - this.L, this.J);
            this.N.draw(canvas);
            canvas.restore();
        }
        if (this.I != null) {
            p0c.a3.setColor(p0c.u0(p0c.t6, k0cVar));
            int alpha2 = p0c.a3.getAlpha();
            float f11 = this.h0;
            if (f11 != 1.0f) {
                p0c.a3.setAlpha((int) (alpha2 * f11));
            }
            canvas.save();
            if (!wi6.a0) {
                f7 = bm.C;
            }
            float M4 = bm.M(f7);
            if (wi6.a0) {
                f8 = this.I.getWidth() - this.H;
            }
            canvas.translate((M4 + f8) - this.G, this.E);
            this.I.draw(canvas);
            bn.drawAnimatedEmojis(canvas, this.I, this.F, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
            if (this.h0 != 1.0f) {
                p0c.a3.setAlpha(alpha2);
            }
        }
        if (this.d) {
            i = p0c.Ud;
        } else {
            i = p0c.Td;
        }
        int u0 = p0c.u0(i, k0cVar);
        RadialProgress2 radialProgress2 = this.U;
        radialProgress2.d = u0;
        radialProgress2.H = this.h0;
        radialProgress2.draw(canvas);
        if (this.c) {
            if (wi6.a0) {
                canvas.drawLine(0.0f, getHeight() - 1, (getWidth() - bm.M(72.0f)) - getPaddingRight(), getHeight() - 1, p0c.U0(k0cVar));
            } else {
                canvas.drawLine(bm.M(72.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, p0c.U0(k0cVar));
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
        int measuredWidth = (getMeasuredWidth() - bm.M(12.0f)) - p0c.W0.getIntrinsicWidth();
        int measuredHeight = (getMeasuredHeight() - p0c.W0.getIntrinsicHeight()) >> 1;
        canvas.save();
        float f2 = this.f0;
        canvas.scale(f2, f2, (p0c.W0.getIntrinsicWidth() / 2.0f) + measuredWidth, (p0c.W0.getIntrinsicHeight() / 2.0f) + measuredHeight);
        Drawable drawable = p0c.W0;
        drawable.setBounds(measuredWidth, measuredHeight, drawable.getIntrinsicWidth() + measuredWidth, p0c.W0.getIntrinsicHeight() + measuredHeight);
        p0c.W0.draw(canvas);
        canvas.restore();
    }

    public boolean d(fc7 fc7Var) {
        dqc dqcVar = this.j0;
        if (dqcVar != null && ((Boolean) dqcVar.a(fc7Var)).booleanValue()) {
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

    public final void f(fc7 fc7Var, boolean z) {
        TLRPC.PhotoSize photoSize;
        this.c = z;
        this.O = fc7Var;
        TLRPC.Document I0 = fc7Var.I0();
        if (I0 != null) {
            photoSize = uf4.y(I0.thumbs, 360, false, null, false);
        } else {
            photoSize = null;
        }
        boolean z2 = photoSize instanceof TLRPC.TL_photoSize;
        RadialProgress2 radialProgress2 = this.U;
        if (!z2 && !(photoSize instanceof TLRPC.TL_photoSizeProgressive)) {
            Bitmap bitmap = fc7Var.J1;
            if (bitmap == null) {
                bitmap = null;
            }
            if (bitmap != null) {
                radialProgress2.w.d0(bitmap);
            } else {
                String v0 = fc7Var.v0(true);
                if (!TextUtils.isEmpty(v0)) {
                    radialProgress2.g(v0);
                } else {
                    radialProgress2.h(null, null, null);
                }
            }
        } else {
            radialProgress2.h(photoSize, I0, fc7Var);
        }
        g(false, false);
        requestLayout();
    }

    public final void g(boolean z, boolean z2) {
        boolean z3;
        byte b;
        int i;
        String W0 = this.O.W0();
        if (TextUtils.isEmpty(W0)) {
            return;
        }
        fc7 fc7Var = this.O;
        if (!fc7Var.y0 && !fc7Var.z0) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (hqa.v0 && fc7Var.S3() && ((int) fc7.E0(this.O.k)) != 0) {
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
            if (this.O.Y3()) {
                i = p0c.yc;
            } else {
                i = p0c.Te;
            }
            radialProgress2.k(p0c.u0(i, this.d0));
            boolean H = MediaController.y().H(this.O);
            if (H && (!H || !MediaController.y().G())) {
                this.S = (byte) 1;
            } else {
                this.S = (byte) 0;
            }
            radialProgress2.setIcon(getIconForCurrentState(), z, z2);
            if (this.f == 1) {
                ot3.q(i2).v(this);
                this.T = -1;
                radialProgress2.j(getMiniIconForCurrentState(), z, z2);
                return;
            }
            ot3.q(i2).a(W0, this.O, this);
            if (!uf4.I(i2).V(W0)) {
                this.T = 0;
                radialProgress2.j(getMiniIconForCurrentState(), z, z2);
                return;
            }
            this.T = 1;
            radialProgress2.j(getMiniIconForCurrentState(), z, z2);
            Float s = fu5.z().s(W0);
            if (s != null) {
                radialProgress2.n(z2, s.floatValue());
            } else {
                radialProgress2.n(z2, 0.0f);
            }
        } else if (z3) {
            ot3.q(i2).v(this);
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
            ot3.q(i2).a(W0, this.O, this);
            if (!uf4.I(i2).V(W0)) {
                this.S = (byte) 2;
                radialProgress2.n(z2, 0.0f);
            } else {
                this.S = (byte) 4;
                Float s2 = fu5.z().s(W0);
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

    public fc7 getMessage() {
        return this.O;
    }

    @Override
    public int getObserverTag() {
        return this.R;
    }

    @Override
    public final void h(long j, long j2) {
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
        xw7.f(i).b(this, xw7.h2);
        xw7.f(i).b(this, xw7.i2);
        xw7.f(i).b(this, xw7.j2);
        this.y = bn.update(0, this, this.y, this.s);
        this.F = bn.update(0, this, this.F, this.I);
        this.K = bn.update(0, this, this.K, this.N);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.Q;
        ot3.q(i).v(this);
        this.U.e();
        xw7.f(i).n(this, xw7.h2);
        xw7.f(i).n(this, xw7.i2);
        xw7.f(i).n(this, xw7.j2);
        bn.release(this, this.y);
        bn.release(this, this.F);
        bn.release(this, this.K);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String M0;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        if (this.O.S3()) {
            accessibilityNodeInfo.setText(wi6.a0("AccDescrMusicInfo", null, 2131754827, this.O.A1(true), this.O.C1(true)));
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
                    M0 = wi6.M0(2131754925, "AccActionPlay");
                } else {
                    M0 = wi6.M0(2131754937, "AccActionCancelDownload");
                }
            } else {
                M0 = wi6.M0(2131754934, "AccActionDownload");
            }
        } else {
            M0 = wi6.M0(2131754926, "AccActionPause");
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, M0));
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return onTouchEvent(motionEvent);
    }

    @Override
    public final void onMeasure(int r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fqa.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fqa.onTouchEvent(android.view.MotionEvent):boolean");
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

    public void setGlobalGradientView(po4 po4Var) {
        this.l0 = po4Var;
    }

    public void setNeedPlayMessageListener(dqc dqcVar) {
        this.j0 = dqcVar;
    }

    @Override
    public final void updateColors() {
        fc7 fc7Var;
        int i;
        try {
            TextPaint textPaint = this.i0;
            k0c k0cVar = this.d0;
            if (textPaint != null) {
                textPaint.setColor(p0c.u0(p0c.A6, k0cVar));
            }
            RadialProgress2 radialProgress2 = this.U;
            if (radialProgress2 != null && this.f != 0 && (fc7Var = this.O) != null) {
                if (fc7Var.Y3()) {
                    i = p0c.yc;
                } else {
                    i = p0c.Te;
                }
                radialProgress2.k(p0c.u0(i, k0cVar));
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
