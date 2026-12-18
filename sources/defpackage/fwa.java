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
public class fwa extends FrameLayout implements zv3, r18, c6c {
    public int H;
    public ym I;
    public float J;
    public float K;
    public StaticLayout L;
    public int M;
    public ym N;
    public float O;
    public float P;
    public StaticLayout Q;
    public ug7 R;
    public boolean S;
    public final int T;
    public final int U;
    public byte V;
    public int W;
    public final SpannableStringBuilder a;
    public final RadialProgress2 a0;
    public final ck2 b;
    public final boolean b0;
    public boolean c;
    public StaticLayout c0;
    public boolean d;
    public int d0;
    public boolean e;
    public final TextPaint e0;
    public byte f;
    public final TextPaint f0;
    public final f6c g0;
    public int h;
    public boolean h0;
    public float i0;
    public boolean j0;
    public float k0;
    public final TextPaint l0;
    public zvc m0;
    public int n;
    public float n0;
    public js4 o0;
    public final int r;
    public StaticLayout s;
    public float w;
    public float x;
    public ym y;

    public fwa(int i, f6c f6cVar, Context context) {
        super(context);
        float f;
        this.r = cm.M(9.0f);
        this.H = cm.M(29.0f);
        this.M = cm.M(29.0f);
        int i2 = ztc.w0;
        this.T = i2;
        this.j0 = true;
        this.k0 = 0.0f;
        this.n0 = 1.0f;
        this.g0 = f6cVar;
        this.b0 = i;
        setFocusable(true);
        setImportantForAccessibility(1);
        RadialProgress2 radialProgress2 = new RadialProgress2(this, f6cVar);
        this.a0 = radialProgress2;
        radialProgress2.f(j6c.Te, j6c.Ue, j6c.fd, j6c.gd);
        this.U = bw3.q(i2).k();
        setWillNotDraw(false);
        ck2 ck2Var = new ck2(22, f6cVar, context);
        this.b = ck2Var;
        ck2Var.setVisibility(4);
        ck2Var.b(-1, j6c.X5, j6c.e7);
        ck2Var.setDrawUnchecked(false);
        ck2Var.setDrawBackgroundAsArc(3);
        boolean z = on6.a0;
        int i3 = (z ? 5 : 3) | 48;
        if (z) {
            f = 0.0f;
        } else {
            f = 38.1f;
        }
        addView(ck2Var, zdf.d(24, 24.0f, i3, f, 32.1f, z ? 6.0f : 0.0f, 0.0f));
        if (i == 1) {
            TextPaint textPaint = new TextPaint(1);
            this.e0 = textPaint;
            textPaint.setTextSize(cm.M(13.0f));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.a = spannableStringBuilder;
            spannableStringBuilder.setSpan(new dv3(), 0, 1, 0);
        }
        TextPaint textPaint2 = new TextPaint(1);
        this.f0 = textPaint2;
        textPaint2.setTextSize(cm.M(13.0f));
        if (f6cVar != null) {
            TextPaint textPaint3 = new TextPaint(1);
            this.l0 = textPaint3;
            textPaint3.setTypeface(cm.o());
            textPaint3.setTextSize(cm.M(15.0f));
            textPaint3.setColor(j6c.u0(j6c.A6, f6cVar));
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
                kj4.H(i).Z(this.R.F0(), this.R, 1, 0);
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
            kj4.H(i).Z(this.R.F0(), this.R, 1, 0);
            this.V = (byte) 4;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
        } else if (b == 4) {
            kj4.H(i).g(this.R.F0());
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
        f6c f6cVar = this.g0;
        if (this.b0) {
            this.e0.setColor(j6c.u0(j6c.u6, f6cVar));
        }
        StaticLayout staticLayout2 = this.c0;
        int i3 = this.r;
        int i4 = 0;
        float f7 = 24.0f;
        if (staticLayout2 != null) {
            canvas.save();
            if (on6.a0) {
                f6 = 24.0f;
            } else {
                f6 = cm.C;
            }
            int M = cm.M(f6);
            if (on6.a0) {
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
            int alpha = j6c.Z2.getAlpha();
            float f9 = this.k0;
            if (f9 != 1.0f) {
                j6c.Z2.setAlpha((int) (alpha * f9));
            }
            canvas.save();
            if (on6.a0) {
                f3 = 24.0f;
            } else {
                f3 = cm.C;
            }
            int M2 = cm.M(f3);
            if (on6.a0 && (staticLayout = this.c0) != null) {
                int width = staticLayout.getWidth();
                if (on6.a0) {
                    f5 = 12.0f;
                } else {
                    f5 = 4.0f;
                }
                i4 = width + cm.M(f5);
            }
            float f10 = M2 + i4;
            if (on6.a0) {
                f4 = this.s.getWidth() - this.x;
            } else {
                f4 = 0.0f;
            }
            canvas.translate((f10 + f4) - this.w, i3);
            this.s.draw(canvas);
            cn.drawAnimatedEmojis(canvas, this.s, this.y, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
            if (this.k0 != 1.0f) {
                j6c.Z2.setAlpha(alpha);
            }
        }
        if (this.Q != null) {
            this.f0.setColor(j6c.u0(j6c.A6, f6cVar));
            canvas.save();
            if (on6.a0) {
                f = 24.0f;
            } else {
                f = cm.C;
            }
            float M3 = cm.M(f);
            if (on6.a0) {
                f2 = this.Q.getWidth() - this.P;
            } else {
                f2 = 0.0f;
            }
            canvas.translate((M3 + f2) - this.O, this.M);
            this.Q.draw(canvas);
            canvas.restore();
        }
        if (this.L != null) {
            j6c.a3.setColor(j6c.u0(j6c.t6, f6cVar));
            int alpha2 = j6c.a3.getAlpha();
            float f11 = this.k0;
            if (f11 != 1.0f) {
                j6c.a3.setAlpha((int) (alpha2 * f11));
            }
            canvas.save();
            if (!on6.a0) {
                f7 = cm.C;
            }
            float M4 = cm.M(f7);
            if (on6.a0) {
                f8 = this.L.getWidth() - this.K;
            }
            canvas.translate((M4 + f8) - this.J, this.H);
            this.L.draw(canvas);
            cn.drawAnimatedEmojis(canvas, this.L, this.I, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
            if (this.k0 != 1.0f) {
                j6c.a3.setAlpha(alpha2);
            }
        }
        if (this.d) {
            i = j6c.Ud;
        } else {
            i = j6c.Td;
        }
        int u0 = j6c.u0(i, f6cVar);
        RadialProgress2 radialProgress2 = this.a0;
        radialProgress2.d = u0;
        radialProgress2.H = this.k0;
        radialProgress2.draw(canvas);
        if (this.c) {
            if (on6.a0) {
                canvas.drawLine(0.0f, getHeight() - 1, (getWidth() - cm.M(72.0f)) - getPaddingRight(), getHeight() - 1, j6c.T0(f6cVar));
            } else {
                canvas.drawLine(cm.M(72.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, j6c.T0(f6cVar));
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
        int measuredWidth = (getMeasuredWidth() - cm.M(12.0f)) - j6c.W0.getIntrinsicWidth();
        int measuredHeight = (getMeasuredHeight() - j6c.W0.getIntrinsicHeight()) >> 1;
        canvas.save();
        float f2 = this.i0;
        canvas.scale(f2, f2, (j6c.W0.getIntrinsicWidth() / 2.0f) + measuredWidth, (j6c.W0.getIntrinsicHeight() / 2.0f) + measuredHeight);
        Drawable drawable = j6c.W0;
        drawable.setBounds(measuredWidth, measuredHeight, drawable.getIntrinsicWidth() + measuredWidth, j6c.W0.getIntrinsicHeight() + measuredHeight);
        j6c.W0.draw(canvas);
        canvas.restore();
    }

    public boolean d(ug7 ug7Var) {
        zvc zvcVar = this.m0;
        if (zvcVar != null && ((Boolean) zvcVar.a(ug7Var)).booleanValue()) {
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
        ck2 ck2Var = this.b;
        if (ck2Var.getVisibility() != 0) {
            ck2Var.setVisibility(0);
        }
        ck2Var.a(z, z2);
    }

    public final void f(ug7 ug7Var, boolean z) {
        TLRPC.PhotoSize photoSize;
        this.c = z;
        this.R = ug7Var;
        TLRPC.Document F0 = ug7Var.F0();
        if (F0 != null) {
            photoSize = kj4.x(F0.thumbs, 360, false, null, false);
        } else {
            photoSize = null;
        }
        boolean z2 = photoSize instanceof TLRPC.TL_photoSize;
        RadialProgress2 radialProgress2 = this.a0;
        if (!z2 && !(photoSize instanceof TLRPC.TL_photoSizeProgressive)) {
            Bitmap bitmap = ug7Var.J1;
            if (bitmap == null) {
                bitmap = null;
            }
            if (bitmap != null) {
                radialProgress2.w.e0(bitmap);
            } else {
                String u0 = ug7Var.u0(true);
                if (!TextUtils.isEmpty(u0)) {
                    radialProgress2.g(u0);
                } else {
                    radialProgress2.h(null, null, null);
                }
            }
        } else {
            radialProgress2.h(photoSize, F0, ug7Var);
        }
        g(false, false);
        requestLayout();
    }

    public final void g(boolean z, boolean z2) {
        boolean z3;
        byte b;
        int i;
        String T0 = this.R.T0();
        if (TextUtils.isEmpty(T0)) {
            return;
        }
        ug7 ug7Var = this.R;
        if (!ug7Var.y0 && !ug7Var.z0) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (hwa.w0 && ug7Var.N3() && ((int) ug7.B0(this.R.k)) != 0) {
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
            if (this.R.T3()) {
                i = j6c.yc;
            } else {
                i = j6c.Te;
            }
            radialProgress2.k(j6c.u0(i, this.g0));
            boolean H = MediaController.x().H(this.R);
            if (H && (!H || !MediaController.x().G())) {
                this.V = (byte) 1;
            } else {
                this.V = (byte) 0;
            }
            radialProgress2.setIcon(getIconForCurrentState(), z, z2);
            if (this.f == 1) {
                bw3.q(i2).v(this);
                this.W = -1;
                radialProgress2.j(getMiniIconForCurrentState(), z, z2);
                return;
            }
            bw3.q(i2).a(T0, this.R, this);
            if (!kj4.H(i2).U(T0)) {
                this.W = 0;
                radialProgress2.j(getMiniIconForCurrentState(), z, z2);
                return;
            }
            this.W = 1;
            radialProgress2.j(getMiniIconForCurrentState(), z, z2);
            Float s = py5.z().s(T0);
            if (s != null) {
                radialProgress2.n(z2, s.floatValue());
            } else {
                radialProgress2.n(z2, 0.0f);
            }
        } else if (z3) {
            bw3.q(i2).v(this);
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
            bw3.q(i2).a(T0, this.R, this);
            if (!kj4.H(i2).U(T0)) {
                this.V = (byte) 2;
                radialProgress2.n(z2, 0.0f);
            } else {
                this.V = (byte) 4;
                Float s2 = py5.z().s(T0);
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

    public ug7 getMessage() {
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
        v18.f(i).b(this, v18.h2);
        v18.f(i).b(this, v18.i2);
        v18.f(i).b(this, v18.j2);
        this.y = cn.update(0, this, this.y, this.s);
        this.I = cn.update(0, this, this.I, this.L);
        this.N = cn.update(0, this, this.N, this.Q);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.T;
        bw3.q(i).v(this);
        this.a0.e();
        v18.f(i).n(this, v18.h2);
        v18.f(i).n(this, v18.i2);
        v18.f(i).n(this, v18.j2);
        cn.release(this, this.y);
        cn.release(this, this.I);
        cn.release(this, this.N);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String M0;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        if (this.R.N3()) {
            accessibilityNodeInfo.setText(on6.a0("AccDescrMusicInfo", null, 2131754827, this.R.x1(true), this.R.z1(true)));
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
                    M0 = on6.M0(2131754925, "AccActionPlay");
                } else {
                    M0 = on6.M0(2131754937, "AccActionCancelDownload");
                }
            } else {
                M0 = on6.M0(2131754934, "AccActionDownload");
            }
        } else {
            M0 = on6.M0(2131754926, "AccActionPause");
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, M0));
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return onTouchEvent(motionEvent);
    }

    @Override
    public final void onMeasure(int r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fwa.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fwa.onTouchEvent(android.view.MotionEvent):boolean");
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

    public void setGlobalGradientView(js4 js4Var) {
        this.o0 = js4Var;
    }

    public void setNeedPlayMessageListener(zvc zvcVar) {
        this.m0 = zvcVar;
    }

    @Override
    public final void updateColors() {
        ug7 ug7Var;
        int i;
        try {
            TextPaint textPaint = this.l0;
            f6c f6cVar = this.g0;
            if (textPaint != null) {
                textPaint.setColor(j6c.u0(j6c.A6, f6cVar));
            }
            RadialProgress2 radialProgress2 = this.a0;
            if (radialProgress2 != null && this.f != 0 && (ug7Var = this.R) != null) {
                if (ug7Var.T3()) {
                    i = j6c.yc;
                } else {
                    i = j6c.Te;
                }
                radialProgress2.k(j6c.u0(i, f6cVar));
            }
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void n(long j, long j2) {
    }
}
