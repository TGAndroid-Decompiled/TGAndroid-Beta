package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.tl.TL_iv;
public final class fr9 extends rq9 {
    public final ur9 Z;
    public final ur9[] a0;
    public final int b0;
    public final int c0;
    public final int d0;
    public int e0;
    public float f0;
    public int g0;
    public boolean h0;
    public boolean i0;
    public int j0;
    public final Paint k0;
    private final Path l0;
    public final asb m0;
    public Drawable n0;
    public int o0;
    public boolean p0;
    public final String q0;
    public final SpannableString r0;
    public final String s0;
    public final int t0;
    public int u0;
    public int v0;
    public VelocityTracker w0;
    public OverScroller x0;
    public final k97 y0;

    public fr9(vr9 vr9Var, Rect rect, int i, TL_iv.pageBlockPreformatted pageblockpreformatted, fr9 fr9Var) {
        super(vr9Var, rect, i);
        int i2;
        asb asbVar;
        int i3;
        StaticLayout staticLayout;
        this.k0 = new Paint(1);
        this.l0 = new Path();
        this.y0 = new k97(this, (byte) 21);
        this.b0 = this.c;
        this.s0 = pageblockpreformatted.language;
        String w = vr9.w(pageblockpreformatted.text);
        this.q0 = w;
        SpannableString spannableString = new SpannableString(w);
        this.r0 = spannableString;
        int length = w.length();
        if (length > 500) {
            i2 = 3;
        } else if (length > 220) {
            i2 = 2;
        } else if (length > 80) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        this.t0 = i2;
        if (spannableString.length() > 0) {
            sr9 sr9Var = new sr9(this.a, 8, false);
            sr9Var.e = i2;
            spannableString.setSpan(sr9Var, 0, spannableString.length(), 33);
            spannableString.setSpan(new pq9(pageblockpreformatted.text, 0), 0, spannableString.length(), 33);
            if (fr9Var != null) {
                CharSequence charSequence = fr9Var.r0;
                if (charSequence instanceof xl2) {
                    xl2 xl2Var = (xl2) charSequence;
                    if (!xl2Var.a) {
                        charSequence = xl2Var.c;
                    }
                }
                if (charSequence != null && charSequence.length() > 0 && w.length() >= charSequence.length()) {
                    if (charSequence instanceof xl2) {
                        ((xl2) charSequence).c = null;
                    }
                    SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) w.substring(charSequence.length()));
                    for (sr9 sr9Var2 : (sr9[]) append.getSpans(0, append.length(), sr9.class)) {
                        append.removeSpan(sr9Var2);
                    }
                    sr9 sr9Var3 = new sr9(this.a, 8, false);
                    sr9Var3.e = this.t0;
                    append.setSpan(sr9Var3, 0, append.length(), 33);
                    zl2[] zl2VarArr = (zl2[]) append.getSpans(0, append.length(), zl2.class);
                    for (int i4 = 0; i4 < zl2VarArr.length; i4++) {
                        int spanStart = append.getSpanStart(zl2VarArr[i4]);
                        int spanStart2 = append.getSpanStart(zl2VarArr[i4]);
                        append.removeSpan(zl2VarArr[i4]);
                        append.setSpan(zl2VarArr[i4], spanStart, spanStart2, 33);
                    }
                    ?? wl2Var = new wl2(this.r0);
                    wl2Var.c = append;
                    this.r0 = wl2Var;
                }
            }
            if (!TextUtils.isEmpty(pageblockpreformatted.language)) {
                SpannableString spannableString2 = this.r0;
                cm2.c(spannableString2, 0, spannableString2.length(), pageblockpreformatted.language);
            }
        }
        ur9 ur9Var = new ur9(vr9Var, this.r0, pl.M(5000.0f), Layout.Alignment.ALIGN_NORMAL, 1.22f);
        this.Z = ur9Var;
        this.a0 = new ur9[]{ur9Var};
        if (!TextUtils.isEmpty(this.s0)) {
            this.m0 = new asb(this.s0, Math.max(8, tla.R0 - 4), null);
        }
        int M = pl.M(14.0f);
        if (this.m0 != null) {
            i3 = pl.M(12.0f) + ((int) Math.ceil(asbVar.c));
        } else {
            i3 = 0;
        }
        int M2 = pl.M(28.0f) + M + i3;
        int max = Math.max(0, ur9Var.h - ur9Var.f) + (pl.M(14.0f) << 1);
        if (this.m0 == null && (staticLayout = ur9Var.b) != null && staticLayout.getLineCount() > 0) {
            max = wx6.e(36.0f, pl.M(14.0f) + (((int) Math.ceil(ur9Var.b.getLineRight(0))) - ur9Var.f), max);
        }
        int max2 = Math.max(M2, max);
        this.c0 = max2;
        int max3 = Math.max(0, max2 - this.b0);
        this.d0 = max3;
        if (fr9Var != null) {
            this.e0 = Utilities.j(fr9Var.e0, max3, 0);
        }
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return m0() + rect.top + (pl.M(6.0f) << 1) + rect.bottom;
    }

    @Override
    public final int K() {
        return L();
    }

    @Override
    public final int L() {
        Rect rect = this.b;
        return Math.min(this.b0, this.c0) + rect.left + rect.right;
    }

    @Override
    public final wtb[] M() {
        return this.a0;
    }

    @Override
    public final boolean R() {
        if (!this.h0) {
            OverScroller overScroller = this.x0;
            if (overScroller == null || overScroller.isFinished()) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final void U() {
        this.Z.k(this.Y);
    }

    @Override
    public final void W() {
        this.Z.h(this.Y);
    }

    @Override
    public final void X(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, pl.M(6.0f));
        j0(canvas);
        l0(canvas, false, 0, 0.0f);
        k0(canvas);
        canvas.restore();
    }

    @Override
    public final void Y(Canvas canvas, int i, float f) {
        StaticLayout staticLayout = this.Z.b;
        if (staticLayout != null && i >= 0 && i < staticLayout.getLineCount()) {
            canvas.save();
            canvas.translate(0.0f, pl.M(6.0f));
            j0(canvas);
            l0(canvas, true, i, f);
            k0(canvas);
            canvas.restore();
            return;
        }
        X(canvas);
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        View view;
        int actionMasked = motionEvent.getActionMasked();
        float M = pl.M(14.0f) - this.e0;
        float o0 = o0() + pl.M(6.0f);
        if (actionMasked == 0 && q0(motionEvent.getX(), motionEvent.getY() - pl.M(6.0f))) {
            this.p0 = true;
            View view2 = this.Y;
            if (view2 != null) {
                view2.invalidate();
                return true;
            }
        } else {
            int i = 0;
            if (this.p0) {
                if (actionMasked == 2 && !q0(motionEvent.getX(), motionEvent.getY() - pl.M(6.0f))) {
                    this.p0 = false;
                    View view3 = this.Y;
                    if (view3 != null) {
                        view3.invalidate();
                        return true;
                    }
                } else if (actionMasked == 1 || actionMasked == 3) {
                    this.p0 = false;
                    View view4 = this.Y;
                    if (view4 != null) {
                        view4.invalidate();
                    }
                    fd2 fd2Var = this.a.F;
                    if (actionMasked == 1 && fd2Var != null) {
                        fd2Var.L1(this.q0, this.s0);
                        return true;
                    }
                }
            } else {
                ur9 ur9Var = this.Z;
                if (actionMasked == 0) {
                    if (this.j0 == 0 && (view = this.Y) != null) {
                        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
                        this.j0 = viewConfiguration.getScaledTouchSlop();
                        this.u0 = viewConfiguration.getScaledMinimumFlingVelocity();
                        this.v0 = viewConfiguration.getScaledMaximumFlingVelocity();
                    }
                    OverScroller overScroller = this.x0;
                    if (overScroller == null && this.Y != null) {
                        overScroller = new OverScroller(this.Y.getContext());
                        this.x0 = overScroller;
                    }
                    if (overScroller != null && !overScroller.isFinished()) {
                        this.x0.forceFinished(true);
                    }
                    this.f0 = motionEvent.getX();
                    this.g0 = this.e0;
                    this.h0 = false;
                    VelocityTracker velocityTracker2 = this.w0;
                    if (velocityTracker2 == null) {
                        this.w0 = VelocityTracker.obtain();
                    } else {
                        velocityTracker2.clear();
                    }
                    this.w0.addMovement(motionEvent);
                    motionEvent.offsetLocation(-M, -o0);
                    this.i0 = ur9Var.t(motionEvent);
                    motionEvent.offsetLocation(M, o0);
                    return true;
                } else if (actionMasked == 2) {
                    VelocityTracker velocityTracker3 = this.w0;
                    if (velocityTracker3 != null) {
                        velocityTracker3.addMovement(motionEvent);
                    }
                    float x = motionEvent.getX() - this.f0;
                    boolean z = this.h0;
                    int i2 = this.d0;
                    if (!z && i2 > 0 && Math.abs(x) > this.j0) {
                        this.h0 = true;
                        b0(true);
                        if (this.i0) {
                            MotionEvent obtain = MotionEvent.obtain(motionEvent);
                            obtain.setAction(3);
                            obtain.offsetLocation(-M, -o0);
                            ur9Var.t(obtain);
                            obtain.recycle();
                            this.i0 = false;
                        }
                    }
                    if (this.h0) {
                        int i3 = (int) (this.g0 - x);
                        if (i3 >= 0) {
                            i = i3;
                        }
                        if (i <= i2) {
                            i2 = i;
                        }
                        if (i2 != this.e0) {
                            this.e0 = i2;
                            a0(this.V, this.W, this.X);
                            View view5 = this.Y;
                            if (view5 != null) {
                                view5.invalidate();
                                return true;
                            }
                        }
                    } else {
                        return this.i0;
                    }
                } else {
                    if (actionMasked == 1 || actionMasked == 3) {
                        boolean z2 = this.h0;
                        this.h0 = false;
                        if (z2) {
                            b0(false);
                            if (actionMasked == 1 && (velocityTracker = this.w0) != null && this.x0 != null && this.Y != null) {
                                velocityTracker.addMovement(motionEvent);
                                this.w0.computeCurrentVelocity(1000, this.v0);
                                float f = -this.w0.getXVelocity();
                                if (Math.abs(f) > this.u0) {
                                    this.x0.fling(this.e0, 0, (int) f, 0, 0, this.d0, 0, 0);
                                    this.Y.postOnAnimation(this.y0);
                                }
                            }
                        }
                        if (!z2 && this.i0) {
                            motionEvent.offsetLocation(-M, -o0);
                            ur9Var.t(motionEvent);
                            motionEvent.offsetLocation(M, o0);
                        }
                        this.i0 = false;
                        VelocityTracker velocityTracker4 = this.w0;
                        if (velocityTracker4 != null) {
                            velocityTracker4.recycle();
                            this.w0 = null;
                        }
                        if (z2 || actionMasked == 1) {
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public final Layout a() {
        return this.Z.b;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        this.V = i;
        this.W = i2;
        this.X = i3;
        int M = (pl.M(14.0f) + i) - this.e0;
        ur9 ur9Var = this.Z;
        ur9Var.c = M - ur9Var.f;
        ur9Var.d = o0() + pl.M(6.0f) + i2;
        ur9Var.e = i3;
    }

    public final void j0(Canvas canvas) {
        int i;
        vr9 vr9Var = this.a;
        if (vr9Var.D()) {
            i = lvb.pl;
        } else {
            i = lvb.ol;
        }
        int v0 = lvb.v0(i, vr9Var.D);
        Paint paint = this.k0;
        paint.setColor(v0);
        RectF rectF = pl.P;
        rectF.set(0.0f, 0.0f, n0(), m0());
        canvas.drawRoundRect(rectF, pl.M(12.0f), pl.M(12.0f), paint);
    }

    public final void k0(Canvas canvas) {
        int i;
        Canvas canvas2;
        int i2;
        vr9 vr9Var = this.a;
        if (vr9Var.D()) {
            i = lvb.Wc;
        } else {
            i = lvb.Vc;
        }
        int p1 = lvb.p1(0.5f, lvb.v0(i, vr9Var.D));
        asb asbVar = this.m0;
        if (asbVar != null) {
            asbVar.p = n0() - pl.M(54.0f);
            canvas2 = canvas;
            this.m0.c(pl.M(14.0f), pl.M(17.0f), 1.0f, p1, canvas2);
        } else {
            canvas2 = canvas;
        }
        Drawable drawable = this.n0;
        if (drawable == null) {
            drawable = a10.e(a.b, 2131232111);
            this.n0 = drawable;
        }
        if (this.o0 != p1) {
            this.o0 = p1;
            drawable.setColorFilter(new PorterDuffColorFilter(p1, PorterDuff.Mode.SRC_IN));
        }
        Drawable drawable2 = this.n0;
        if (this.p0) {
            i2 = 128;
        } else {
            i2 = 255;
        }
        drawable2.setAlpha(i2);
        int n0 = n0() - pl.M(10.0f);
        int p0 = p0();
        this.n0.setBounds(n0 - pl.M(18.0f), p0, n0, pl.M(18.0f) + p0);
        this.n0.draw(canvas2);
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        rq9.n(spannableStringBuilder, this.Z, this.a0);
    }

    public final void l0(Canvas canvas, boolean z, int i, float f) {
        boolean z2;
        float f2;
        int n0 = n0();
        int m0 = m0();
        int i2 = this.d0;
        if (i2 > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        canvas.save();
        this.l0.rewind();
        RectF rectF = pl.P;
        float f3 = n0;
        float f4 = m0;
        rectF.set(0.0f, 0.0f, f3, f4);
        this.l0.addRoundRect(rectF, pl.M(12.0f), pl.M(12.0f), Path.Direction.CW);
        canvas.clipPath(this.l0);
        if (z2) {
            canvas.saveLayerAlpha(0.0f, 0.0f, f3, f4, 255, 31);
        }
        canvas.save();
        canvas.translate(pl.M(14.0f) - this.e0, o0());
        ur9 ur9Var = this.Z;
        if (z) {
            ur9Var.m(canvas, i, f);
        } else {
            ur9Var.d(canvas, ur9Var.T);
        }
        canvas.restore();
        if (z2) {
            if (this.m0 != null) {
                f2 = pl.M(30.0f);
            } else {
                f2 = 0.0f;
            }
            int i3 = this.e0;
            vr9 vr9Var = this.a;
            if (i3 > 0) {
                rectF.set(0.0f, f2, pl.M(14.0f), f4);
                vr9Var.z.r(canvas, rectF, 0, Math.min(1.0f, this.e0 / pl.M(14.0f)));
            }
            if (this.e0 < i2) {
                rectF.set(n0 - pl.M(14.0f), f2, f3, f4);
                vr9Var.z.r(canvas, rectF, 2, Math.min(1.0f, (i2 - this.e0) / pl.M(14.0f)));
            }
            canvas.restore();
        }
        canvas.restore();
    }

    public final int m0() {
        return pl.M(12.0f) + this.Z.b.getHeight() + o0();
    }

    public final int n0() {
        int i = this.a.C;
        Rect rect = this.b;
        return (i - rect.left) - rect.right;
    }

    public final int o0() {
        float f;
        if (this.m0 != null) {
            f = 32.0f;
        } else {
            f = 12.0f;
        }
        return pl.M(f);
    }

    public final int p0() {
        ur9 ur9Var;
        StaticLayout staticLayout;
        if (this.m0 == null && (staticLayout = (ur9Var = this.Z).b) != null && staticLayout.getLineCount() != 0) {
            return Math.round(((ur9Var.b.getLineBaseline(0) + o0()) - (pl.M(Math.max(Math.min(10, tla.R0 - 2), (tla.R0 - 2) - this.t0)) * 0.36f)) - (pl.M(18.0f) / 2.0f));
        }
        return pl.M(8.0f);
    }

    public final boolean q0(float f, float f2) {
        int n0 = n0();
        if (f >= n0 - pl.M(38.0f) && f <= n0 && f2 >= 0.0f) {
            if (f2 <= pl.M(26.0f) + p0()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, jq9 jq9Var) {
        ur9 ur9Var = this.Z;
        if (ur9Var.o(characterStyle, jq9Var)) {
            Rect rect = this.b;
            jq9Var.e = ((pl.M(14.0f) + rect.left) - this.e0) - ur9Var.f;
            int i2 = i + rect.top;
            jq9Var.f = o0() + pl.M(6.0f) + i2;
            return true;
        }
        return false;
    }

    @Override
    public final CharSequence z() {
        CharSequence z = super.z();
        String str = this.s0;
        if (!TextUtils.isEmpty(str)) {
            String b = b97.b(str);
            if (!TextUtils.isEmpty(b)) {
                return TextUtils.concat(z, " (", b, ")");
            }
        }
        return z;
    }
}
