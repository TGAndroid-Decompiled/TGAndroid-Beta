package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.tl.TL_iv;
public final class en9 extends lm9 implements nlb {
    public final uj7 A0;
    public final TL_iv.pageBlockTable X;
    public final olb Y;
    public final ArrayList Z;
    public final apb[] a0;
    public final on9 b0;
    public final int c0;
    public final ArrayList d0;
    public final int e0;
    public final int f0;
    public int g0;
    public int h0;
    public final int i0;
    public int j0;
    public Paint k0;
    public Paint l0;
    public Paint m0;
    public Paint n0;
    public float o0;
    public int p0;
    public boolean q0;
    public on9 r0;
    public float s0;
    public float t0;
    public boolean u0;
    public int v0;
    public int w0;
    public int x0;
    public VelocityTracker y0;
    public OverScroller z0;

    public en9(pn9 pn9Var, Rect rect, int i, TL_iv.pageBlockTable pageblocktable) {
        super(pn9Var, rect, i);
        float f;
        int i2;
        int i3;
        int max;
        this.Z = new ArrayList();
        this.d0 = new ArrayList();
        this.A0 = new uj7(this, (byte) 20);
        Rect rect2 = this.b;
        rect2.top = gl.M(10.0f) + rect2.top;
        this.X = pageblocktable;
        this.e0 = this.c;
        on9 on9Var = null;
        olb olbVar = new olb(a.b, this, null);
        this.Y = olbVar;
        olbVar.setOrientation(0);
        olbVar.setRowOrderPreserved(true);
        olbVar.setDrawLines(pageblocktable.bordered);
        olbVar.setStriped(pageblocktable.striped);
        olbVar.setRtl(pn9Var.H());
        olbVar.setFillWidth(false);
        olbVar.setBalancedColumns(true);
        if (pageblocktable.compact) {
            int M = gl.M(5.0f);
            int M2 = gl.M(5.0f);
            int M3 = gl.M(5.0f);
            if (olbVar.w != M || olbVar.r != M2 || olbVar.s != M3) {
                olbVar.w = M;
                olbVar.r = M2;
                olbVar.s = M3;
                olbVar.requestLayout();
            }
        }
        if (pageblocktable.compact) {
            f = 18.0f;
        } else {
            f = 36.0f;
        }
        olbVar.setMinimumCellHeight(gl.M(f));
        if (!pageblocktable.rows.isEmpty()) {
            TL_iv.pageTableRow pagetablerow = pageblocktable.rows.get(0);
            i2 = 0;
            for (int i4 = 0; i4 < pagetablerow.cells.size(); i4++) {
                int i5 = pagetablerow.cells.get(i4).colspan;
                if (i5 == 0) {
                    i5 = 1;
                }
                i2 += i5;
            }
        } else {
            i2 = 0;
        }
        for (int i6 = 0; i6 < pageblocktable.rows.size(); i6++) {
            TL_iv.pageTableRow pagetablerow2 = pageblocktable.rows.get(i6);
            int i7 = 0;
            for (int i8 = 0; i8 < pagetablerow2.cells.size(); i8++) {
                TL_iv.pageTableCell pagetablecell = pagetablerow2.cells.get(i8);
                int i9 = pagetablecell.colspan;
                i9 = i9 == 0 ? 1 : i9;
                int i10 = pagetablecell.rowspan;
                i10 = i10 == 0 ? 1 : i10;
                TL_iv.RichText richText = pagetablecell.text;
                olb olbVar2 = this.Y;
                if (richText != null) {
                    olbVar2.c(pagetablecell, i7, i6, i9);
                } else {
                    olbVar2.b(i7, i6, i9, i10);
                }
                i7 += i9;
            }
        }
        this.Y.setColumnCount(i2);
        this.Y.measure(View.MeasureSpec.makeMeasureSpec(this.c, 0), 0);
        int measuredWidth = this.Y.getMeasuredWidth();
        this.h0 = this.Y.getMeasuredHeight();
        this.i0 = Math.max(0, measuredWidth - this.e0);
        TL_iv.RichText richText2 = pageblocktable.title;
        if (richText2 != null && !(richText2 instanceof TL_iv.textEmpty) && !TextUtils.isEmpty(pn9.w(richText2))) {
            on9 on9Var2 = new on9(pn9Var, pn9Var.l(pageblocktable.title, pn9.Q(0, 15)), this.e0, Layout.Alignment.ALIGN_CENTER);
            this.b0 = on9Var2;
            on9Var2.r = true;
            this.c0 = gl.M(9.0f) + on9Var2.b.getHeight();
            on9Var = on9Var2;
        } else {
            this.b0 = null;
            this.c0 = 0;
        }
        if (on9Var != null) {
            i3 = on9Var.r();
        } else {
            i3 = 0;
        }
        boolean C = pn9Var.C();
        int i11 = this.e0;
        if (C) {
            max = Math.max(0, i11);
        } else {
            max = Math.max(0, Math.min(i11, Math.max(measuredWidth, i3)));
        }
        this.f0 = max;
        this.g0 = max;
        for (int i12 = 0; i12 < this.Y.getChildCount(); i12++) {
            hlb e = this.Y.e(i12);
            glb glbVar = e.b;
            if (glbVar instanceof on9) {
                this.Z.add((on9) glbVar);
                this.d0.add(new dn9(e));
            }
        }
        ArrayList arrayList = new ArrayList();
        on9 on9Var3 = this.b0;
        if (on9Var3 != null) {
            arrayList.add(on9Var3);
        }
        arrayList.addAll(this.Z);
        this.a0 = (apb[]) arrayList.toArray(new apb[0]);
    }

    @Override
    public final int H() {
        Rect rect = this.b;
        return gl.M(10.0f) + rect.top + this.c0 + this.h0 + rect.bottom;
    }

    @Override
    public final int I() {
        return J();
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return rect.left + this.f0 + rect.right;
    }

    @Override
    public final apb[] K() {
        return this.a0;
    }

    @Override
    public final boolean P() {
        if (!this.q0) {
            OverScroller overScroller = this.z0;
            if (overScroller == null || overScroller.isFinished()) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final void S() {
        on9 on9Var = this.b0;
        if (on9Var != null) {
            on9Var.i(this.W);
        }
        ArrayList arrayList = this.Z;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((on9) obj).i(this.W);
        }
    }

    @Override
    public final void U() {
        on9 on9Var = this.b0;
        if (on9Var != null) {
            on9Var.f(this.W);
        }
        ArrayList arrayList = this.Z;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((on9) obj).f(this.W);
        }
    }

    @Override
    public final void V(Canvas canvas) {
        int i;
        int i2;
        on9 on9Var = this.b0;
        if (on9Var != null) {
            canvas.save();
            canvas.translate(i0(), 0.0f);
            on9Var.d(canvas, on9Var.T);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, this.c0);
        pn9 pn9Var = this.a;
        int i3 = pn9Var.S;
        zm3 zm3Var = pn9Var.z;
        Rect rect = this.b;
        canvas.saveLayerAlpha(-i3, 0.0f, ((pn9Var.C + pn9Var.T) - rect.left) - rect.right, this.h0, 255, 31);
        canvas.save();
        canvas.translate(-this.j0, 0.0f);
        olb olbVar = this.Y;
        int childCount = olbVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            olbVar.e(i4).a(canvas, this.W, true);
        }
        canvas.restore();
        RectF rectF = gl.P;
        rectF.set(-pn9Var.S, 0.0f, gl.M(12.0f) + i, this.h0);
        zm3Var.r(canvas, rectF, 0, 1.0f);
        rectF.set(i2 - gl.M(12.0f), 0.0f, ((pn9Var.C + pn9Var.T) - rect.left) - rect.right, this.h0);
        zm3Var.r(canvas, rectF, 2, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override
    public final boolean X(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        int i;
        int i2;
        View view;
        int actionMasked = motionEvent.getActionMasked();
        int i3 = this.i0;
        hlb hlbVar = null;
        int i4 = 0;
        if (actionMasked == 0) {
            if (this.v0 == 0 && (view = this.W) != null) {
                ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
                this.v0 = viewConfiguration.getScaledTouchSlop();
                this.w0 = viewConfiguration.getScaledMinimumFlingVelocity();
                this.x0 = viewConfiguration.getScaledMaximumFlingVelocity();
            }
            OverScroller overScroller = this.z0;
            if (overScroller == null && this.W != null) {
                overScroller = new OverScroller(this.W.getContext());
                this.z0 = overScroller;
            }
            if (overScroller != null && !overScroller.isFinished()) {
                this.z0.forceFinished(true);
            }
            this.o0 = motionEvent.getX();
            motionEvent.getY();
            this.p0 = this.j0;
            this.q0 = false;
            VelocityTracker velocityTracker2 = this.y0;
            if (velocityTracker2 == null) {
                this.y0 = VelocityTracker.obtain();
            } else {
                velocityTracker2.clear();
            }
            this.y0.addMovement(motionEvent);
            this.r0 = null;
            this.u0 = false;
            int i5 = this.c0;
            on9 on9Var = this.b0;
            if (on9Var != null && motionEvent.getY() < i5) {
                float i0 = i0();
                motionEvent.offsetLocation(-i0, 0.0f);
                boolean t = on9Var.t(motionEvent);
                motionEvent.offsetLocation(i0, 0.0f);
                if (t) {
                    this.r0 = on9Var;
                    this.s0 = i0;
                    this.t0 = 0.0f;
                    this.u0 = true;
                }
            }
            if (!this.u0) {
                float x = motionEvent.getX();
                float f = x + this.j0;
                float y = motionEvent.getY() - i5;
                olb olbVar = this.Y;
                int childCount = olbVar.getChildCount();
                int i6 = 0;
                while (true) {
                    if (i6 >= childCount) {
                        break;
                    }
                    hlb e = olbVar.e(i6);
                    if (e.b instanceof on9) {
                        if (f >= e.p && f < i + e.k) {
                            if (y >= e.q && y < i2 + e.l) {
                                hlbVar = e;
                                break;
                            }
                        }
                    }
                    i6++;
                }
                if (hlbVar != null) {
                    this.r0 = (on9) hlbVar.b;
                    this.s0 = hlbVar.b() - this.j0;
                    this.t0 = hlbVar.c() + i5;
                    this.r0.S.set(hlbVar.p - hlbVar.b(), hlbVar.q - hlbVar.c(), (hlbVar.p + hlbVar.k) - hlbVar.b(), (hlbVar.q + hlbVar.l) - hlbVar.c());
                    motionEvent.offsetLocation(-this.s0, -this.t0);
                    this.u0 = this.r0.t(motionEvent);
                    motionEvent.offsetLocation(this.s0, this.t0);
                }
            }
            if (this.u0 || i3 > 0) {
                return true;
            }
            return false;
        }
        if (actionMasked == 2) {
            VelocityTracker velocityTracker3 = this.y0;
            if (velocityTracker3 != null) {
                velocityTracker3.addMovement(motionEvent);
            }
            float x2 = motionEvent.getX() - this.o0;
            if (!this.q0 && i3 > 0 && Math.abs(x2) > this.v0) {
                this.q0 = true;
                Z(true);
                if (this.u0 && this.r0 != null) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.setAction(3);
                    obtain.offsetLocation(-this.s0, -this.t0);
                    this.r0.t(obtain);
                    obtain.recycle();
                    this.u0 = false;
                }
            }
            if (this.q0) {
                int i7 = (int) (this.p0 - x2);
                if (i7 >= 0) {
                    i4 = i7;
                }
                if (i4 <= i3) {
                    i3 = i4;
                }
                if (i3 != this.j0) {
                    this.j0 = i3;
                    Y(this.T, this.U, this.V);
                    View view2 = this.W;
                    if (view2 != null) {
                        view2.invalidate();
                        return true;
                    }
                }
            } else {
                return this.u0;
            }
        } else {
            if (actionMasked == 1 || actionMasked == 3) {
                boolean z = this.q0;
                this.q0 = false;
                if (z) {
                    Z(false);
                    if (actionMasked == 1 && (velocityTracker = this.y0) != null && this.z0 != null && this.W != null) {
                        velocityTracker.addMovement(motionEvent);
                        this.y0.computeCurrentVelocity(1000, this.x0);
                        float f2 = -this.y0.getXVelocity();
                        if (Math.abs(f2) > this.w0) {
                            this.z0.fling(this.j0, 0, (int) f2, 0, 0, this.i0, 0, 0);
                            this.W.postOnAnimation(this.A0);
                        }
                    }
                }
                if (!z && this.u0 && this.r0 != null) {
                    motionEvent.offsetLocation(-this.s0, -this.t0);
                    this.r0.t(motionEvent);
                    motionEvent.offsetLocation(this.s0, this.t0);
                }
                boolean z2 = this.u0;
                this.u0 = false;
                this.r0 = null;
                VelocityTracker velocityTracker4 = this.y0;
                if (velocityTracker4 != null) {
                    velocityTracker4.recycle();
                    this.y0 = null;
                }
                if (z || z2) {
                }
            }
            return false;
        }
        return true;
    }

    @Override
    public final void Y(int i, int i2, int i3) {
        this.T = i;
        this.U = i2;
        this.V = i3;
        on9 on9Var = this.b0;
        if (on9Var != null) {
            on9Var.c = (i0() + i) - on9Var.n();
            on9Var.d = i2;
            on9Var.e = i3;
        }
        olb olbVar = this.Y;
        int childCount = olbVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            hlb e = olbVar.e(i4);
            glb glbVar = e.b;
            if (glbVar instanceof on9) {
                on9 on9Var2 = (on9) glbVar;
                on9Var2.c = ((e.b() + i) - this.j0) - on9Var2.n();
                on9Var2.d = e.c() + this.c0 + i2;
                on9Var2.e = i3;
            }
        }
    }

    @Override
    public final glb c(TL_iv.pageTableCell pagetablecell, int i) {
        Layout.Alignment alignment;
        if (pagetablecell == null) {
            return null;
        }
        int Q = pn9.Q(0, 14);
        TL_iv.RichText richText = pagetablecell.text;
        pn9 pn9Var = this.a;
        SpannableStringBuilder l = pn9Var.l(richText, Q);
        if (pagetablecell.align_right) {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        } else if (pagetablecell.align_center) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        } else {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        }
        on9 on9Var = new on9(pn9Var, l, i, alignment);
        on9Var.r = true;
        return on9Var;
    }

    @Override
    public final Paint getHeaderPaint() {
        h0();
        return this.m0;
    }

    @Override
    public final Paint getLinePaint() {
        h0();
        return this.k0;
    }

    @Override
    public final Paint getStripPaint() {
        h0();
        return this.n0;
    }

    public final void h0() {
        int i;
        int i2;
        if (this.k0 == null) {
            Paint paint = new Paint(1);
            this.k0 = paint;
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            this.k0.setStrokeWidth(gl.O(0.66f));
            Paint paint2 = new Paint();
            this.l0 = paint2;
            paint2.setStyle(style);
            this.l0.setStrokeWidth(gl.O(0.66f));
            this.m0 = new Paint();
            this.n0 = new Paint();
        }
        pn9 pn9Var = this.a;
        if (pn9Var.D()) {
            i = pqb.ll;
        } else {
            i = pqb.kl;
        }
        int v0 = pqb.v0(i, pn9Var.D);
        this.k0.setColor(v0);
        this.l0.setColor(v0);
        Paint paint3 = this.m0;
        if (pn9Var.D()) {
            i2 = pqb.jl;
        } else {
            i2 = pqb.il;
        }
        paint3.setColor(pqb.v0(i2, pn9Var.D));
        this.n0.setColor(167772160);
    }

    public final int i0() {
        on9 on9Var = this.b0;
        if (on9Var == null) {
            return 0;
        }
        int i = this.g0;
        int i2 = on9Var.h;
        int i3 = on9Var.f;
        return Math.round(((i - (i2 - i3)) / 2.0f) - i3);
    }

    @Override
    public final void j(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        lm9.k(spannableStringBuilder, this.b0, null);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Z;
            if (i < arrayList.size()) {
                on9 on9Var = (on9) arrayList.get(i);
                if (on9Var != null && (staticLayout = on9Var.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
                    if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
                        spannableStringBuilder.append(", ");
                    }
                    spannableStringBuilder.append(staticLayout.getText());
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void o(ArrayList arrayList) {
        ArrayList arrayList2 = this.d0;
        if (arrayList2.isEmpty()) {
            arrayList.add(this);
        } else {
            arrayList.addAll(arrayList2);
        }
    }

    @Override
    public final boolean r(Canvas canvas, ColorFilter colorFilter) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        hlb e;
        int i3;
        olb olbVar;
        int i4;
        int i5;
        zm3 zm3Var;
        on9 on9Var;
        cm cmVar;
        cm cmVar2;
        canvas.save();
        Rect rect = this.b;
        canvas.translate(rect.left, rect.top);
        on9 on9Var2 = this.b0;
        if (on9Var2 != null && (cmVar2 = on9Var2.F) != null && !cmVar2.a.isEmpty()) {
            canvas.save();
            canvas.translate(i0(), 0.0f);
            gm.drawAnimatedEmojis(canvas, on9Var2.b, on9Var2.F, 0.0f, on9Var2.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
            canvas.restore();
            z = true;
        } else {
            z = false;
        }
        canvas.translate(0.0f, this.c0);
        ArrayList arrayList = this.Z;
        int size = arrayList.size();
        int i6 = 0;
        while (true) {
            if (i6 < size) {
                cm cmVar3 = ((on9) arrayList.get(i6)).F;
                if (cmVar3 != null && !cmVar3.a.isEmpty()) {
                    pn9 pn9Var = this.a;
                    int i7 = pn9Var.S;
                    zm3 zm3Var2 = pn9Var.z;
                    int saveLayerAlpha = canvas.saveLayerAlpha(-i7, 0.0f, ((pn9Var.C + pn9Var.T) - rect.left) - rect.right, this.h0, 255, 31);
                    canvas.save();
                    canvas.translate(-this.j0, 0.0f);
                    olb olbVar2 = this.Y;
                    int childCount = olbVar2.getChildCount();
                    int i8 = 0;
                    while (i8 < childCount) {
                        glb glbVar = olbVar2.e(i8).b;
                        if ((glbVar instanceof on9) && (cmVar = (on9Var = (on9) glbVar).F) != null && !cmVar.a.isEmpty()) {
                            canvas.save();
                            canvas.translate(e.b(), e.c());
                            olbVar = olbVar2;
                            i4 = childCount;
                            i5 = i8;
                            zm3Var = zm3Var2;
                            i3 = saveLayerAlpha;
                            gm.drawAnimatedEmojis(canvas, on9Var.b, on9Var.F, 0.0f, on9Var.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
                            canvas.restore();
                        } else {
                            i3 = saveLayerAlpha;
                            olbVar = olbVar2;
                            i4 = childCount;
                            i5 = i8;
                            zm3Var = zm3Var2;
                        }
                        i8 = i5 + 1;
                        zm3Var2 = zm3Var;
                        olbVar2 = olbVar;
                        childCount = i4;
                        saveLayerAlpha = i3;
                    }
                    int i9 = saveLayerAlpha;
                    zm3 zm3Var3 = zm3Var2;
                    canvas.restore();
                    RectF rectF = gl.P;
                    rectF.set(-pn9Var.S, 0.0f, gl.M(12.0f) + i, this.h0);
                    zm3Var3.r(canvas, rectF, 0, 1.0f);
                    rectF.set(i2 - gl.M(12.0f), 0.0f, ((pn9Var.C + pn9Var.T) - rect.left) - rect.right, this.h0);
                    zm3Var3.r(canvas, rectF, 2, 1.0f);
                    canvas.restoreToCount(i9);
                    z2 = true;
                } else {
                    i6++;
                }
            } else {
                z2 = z;
                break;
            }
        }
        canvas.restore();
        return z2;
    }

    @Override
    public final void s(Canvas canvas) {
        int i;
        int i2;
        dn9 dn9Var;
        float f;
        int i3;
        olb olbVar;
        int i4;
        int i5;
        int i6;
        float f2;
        ek7 ek7Var = this.L;
        if (ek7Var != null && ek7Var.h) {
            ArrayList arrayList = this.d0;
            if (!arrayList.isEmpty() && ek7Var.d((ck7) arrayList.get(0)) >= 0) {
                float c = ek7Var.c((ck7) arrayList.get(0));
                float f3 = 0.0f;
                if (c <= 0.0f) {
                    return;
                }
                canvas.save();
                Rect rect = this.b;
                canvas.translate(rect.left, rect.top);
                on9 on9Var = this.b0;
                if (on9Var != null) {
                    canvas.save();
                    canvas.translate(i0(), 0.0f);
                    on9Var.d(canvas, on9Var.T);
                    canvas.restore();
                }
                canvas.translate(0.0f, this.c0);
                pn9 pn9Var = this.a;
                int i7 = pn9Var.S;
                zm3 zm3Var = pn9Var.z;
                float f4 = 255.0f;
                int saveLayerAlpha = canvas.saveLayerAlpha(-i7, 0.0f, ((pn9Var.C + pn9Var.T) - rect.left) - rect.right, this.h0, (int) (c * 255.0f), 31);
                canvas.save();
                canvas.translate(-this.j0, 0.0f);
                olb olbVar2 = this.Y;
                int childCount = olbVar2.getChildCount();
                int i8 = 0;
                int i9 = 0;
                while (i8 < childCount) {
                    float f5 = f4;
                    hlb e = olbVar2.e(i8);
                    if (i9 < arrayList.size() && ((dn9) arrayList.get(i9)).a == e) {
                        dn9Var = (dn9) arrayList.get(i9);
                        i9++;
                    } else {
                        dn9Var = null;
                    }
                    int i10 = i9;
                    if (dn9Var == null) {
                        e.a(canvas, this.W, true);
                    } else if (!ek7Var.i(dn9Var)) {
                        e.a(canvas, this.W, false);
                    } else {
                        if (ek7Var.g(dn9Var)) {
                            e.a(canvas, this.W, false);
                            if (e.b instanceof on9) {
                                canvas.save();
                                f = f3;
                                canvas.translate(e.b(), e.c());
                                on9 on9Var2 = (on9) e.b;
                                if (ek7Var.g(dn9Var)) {
                                    i6 = ek7Var.e;
                                } else {
                                    i6 = -1;
                                }
                                if (ek7Var.g(dn9Var)) {
                                    f2 = ek7Var.f;
                                } else {
                                    f2 = f;
                                }
                                on9Var2.m(canvas, i6, f2);
                                canvas.restore();
                            } else {
                                f = f3;
                            }
                        } else {
                            f = f3;
                            float c2 = ek7Var.c(dn9Var);
                            if (c2 >= 1.0f) {
                                e.a(canvas, this.W, true);
                            } else {
                                if (c2 > f && e.b != null) {
                                    e.a(canvas, this.W, false);
                                    canvas.save();
                                    canvas.translate(e.b(), e.c());
                                    olbVar = olbVar2;
                                    i5 = i8;
                                    i3 = saveLayerAlpha;
                                    i4 = childCount;
                                    int saveLayerAlpha2 = canvas.saveLayerAlpha(0.0f, 0.0f, e.k, e.l, (int) (c2 * f5), 31);
                                    e.b.d(canvas, this.W);
                                    canvas.restoreToCount(saveLayerAlpha2);
                                    canvas.restore();
                                } else {
                                    i3 = saveLayerAlpha;
                                    olbVar = olbVar2;
                                    i4 = childCount;
                                    i5 = i8;
                                    e.a(canvas, this.W, false);
                                }
                                i8 = i5 + 1;
                                saveLayerAlpha = i3;
                                f4 = f5;
                                i9 = i10;
                                f3 = f;
                                childCount = i4;
                                olbVar2 = olbVar;
                            }
                        }
                        i3 = saveLayerAlpha;
                        olbVar = olbVar2;
                        i4 = childCount;
                        i5 = i8;
                        i8 = i5 + 1;
                        saveLayerAlpha = i3;
                        f4 = f5;
                        i9 = i10;
                        f3 = f;
                        childCount = i4;
                        olbVar2 = olbVar;
                    }
                    olbVar = olbVar2;
                    i4 = childCount;
                    i5 = i8;
                    f = f3;
                    i3 = saveLayerAlpha;
                    i8 = i5 + 1;
                    saveLayerAlpha = i3;
                    f4 = f5;
                    i9 = i10;
                    f3 = f;
                    childCount = i4;
                    olbVar2 = olbVar;
                }
                float f6 = f3;
                int i11 = saveLayerAlpha;
                canvas.restore();
                RectF rectF = gl.P;
                rectF.set(-pn9Var.S, f6, gl.M(12.0f) + i, this.h0);
                zm3Var.r(canvas, rectF, 0, 1.0f);
                rectF.set(i2 - gl.M(12.0f), 0.0f, ((pn9Var.C + pn9Var.T) - rect.left) - rect.right, this.h0);
                zm3Var.r(canvas, rectF, 2, 1.0f);
                canvas.restoreToCount(i11);
                canvas.restore();
                return;
            }
        }
        p(canvas);
    }

    @Override
    public final boolean t(CharacterStyle characterStyle, int i, dm9 dm9Var) {
        hlb e;
        on9 on9Var;
        Rect rect = this.b;
        on9 on9Var2 = this.b0;
        if (on9Var2 != null && on9Var2.o(characterStyle, dm9Var)) {
            dm9Var.e = (i0() + rect.left) - on9Var2.n();
            dm9Var.f = i + rect.top;
            return true;
        }
        olb olbVar = this.Y;
        int childCount = olbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            glb glbVar = olbVar.e(i2).b;
            if (glbVar instanceof on9) {
                if (((on9) glbVar).o(characterStyle, dm9Var)) {
                    dm9Var.e = ((e.b() + rect.left) - this.j0) - on9Var.n();
                    dm9Var.f = e.c() + i + rect.top + this.c0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void g(glb glbVar, int i) {
    }
}
