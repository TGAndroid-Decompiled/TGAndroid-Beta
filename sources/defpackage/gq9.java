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
public final class gq9 extends np9 implements vob {
    public VelocityTracker A0;
    public OverScroller B0;
    public final a97 C0;
    public final TL_iv.pageBlockTable Z;
    public final wob a0;
    public final ArrayList b0;
    public final jsb[] c0;
    public final qq9 d0;
    public final int e0;
    public final ArrayList f0;
    public final int g0;
    public final int h0;
    public int i0;
    public int j0;
    public final int k0;
    public int l0;
    public Paint m0;
    public Paint n0;
    public Paint o0;
    public Paint p0;
    public float q0;
    public int r0;
    public boolean s0;
    public qq9 t0;
    public float u0;
    public float v0;
    public boolean w0;
    public int x0;
    public int y0;
    public int z0;

    public gq9(rq9 rq9Var, Rect rect, int i, TL_iv.pageBlockTable pageblocktable) {
        super(rq9Var, rect, i);
        float f;
        int i2;
        int i3;
        int max;
        this.b0 = new ArrayList();
        this.f0 = new ArrayList();
        this.C0 = new a97(this, (byte) 22);
        Rect rect2 = this.b;
        rect2.top = pl.M(10.0f) + rect2.top;
        this.Z = pageblocktable;
        this.g0 = this.c;
        qq9 qq9Var = null;
        wob wobVar = new wob(a.b, this, null);
        this.a0 = wobVar;
        wobVar.setOrientation(0);
        wobVar.setRowOrderPreserved(true);
        wobVar.setDrawLines(pageblocktable.bordered);
        wobVar.setStriped(pageblocktable.striped);
        wobVar.setRtl(rq9Var.H());
        wobVar.setFillWidth(false);
        wobVar.setBalancedColumns(true);
        if (pageblocktable.compact) {
            int M = pl.M(5.0f);
            int M2 = pl.M(5.0f);
            int M3 = pl.M(5.0f);
            if (wobVar.w != M || wobVar.r != M2 || wobVar.s != M3) {
                wobVar.w = M;
                wobVar.r = M2;
                wobVar.s = M3;
                wobVar.requestLayout();
            }
        }
        if (pageblocktable.compact) {
            f = 18.0f;
        } else {
            f = 36.0f;
        }
        wobVar.setMinimumCellHeight(pl.M(f));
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
                wob wobVar2 = this.a0;
                if (richText != null) {
                    wobVar2.c(pagetablecell, i7, i6, i9);
                } else {
                    wobVar2.b(i7, i6, i9, i10);
                }
                i7 += i9;
            }
        }
        this.a0.setColumnCount(i2);
        this.a0.measure(View.MeasureSpec.makeMeasureSpec(this.c, 0), 0);
        int measuredWidth = this.a0.getMeasuredWidth();
        this.j0 = this.a0.getMeasuredHeight();
        this.k0 = Math.max(0, measuredWidth - this.g0);
        TL_iv.RichText richText2 = pageblocktable.title;
        if (richText2 != null && !(richText2 instanceof TL_iv.textEmpty) && !TextUtils.isEmpty(rq9.w(richText2))) {
            qq9 qq9Var2 = new qq9(rq9Var, rq9Var.l(pageblocktable.title, rq9.Q(0, 15)), this.g0, Layout.Alignment.ALIGN_CENTER);
            this.d0 = qq9Var2;
            qq9Var2.r = true;
            this.e0 = pl.M(9.0f) + qq9Var2.b.getHeight();
            qq9Var = qq9Var2;
        } else {
            this.d0 = null;
            this.e0 = 0;
        }
        if (qq9Var != null) {
            i3 = qq9Var.r();
        } else {
            i3 = 0;
        }
        boolean C = rq9Var.C();
        int i11 = this.g0;
        if (C) {
            max = Math.max(0, i11);
        } else {
            max = Math.max(0, Math.min(i11, Math.max(measuredWidth, i3)));
        }
        this.h0 = max;
        this.i0 = max;
        for (int i12 = 0; i12 < this.a0.getChildCount(); i12++) {
            pob e = this.a0.e(i12);
            oob oobVar = e.b;
            if (oobVar instanceof qq9) {
                this.b0.add((qq9) oobVar);
                this.f0.add(new fq9(this, e));
            }
        }
        ArrayList arrayList = new ArrayList();
        qq9 qq9Var3 = this.d0;
        if (qq9Var3 != null) {
            arrayList.add(qq9Var3);
        }
        arrayList.addAll(this.b0);
        this.c0 = (jsb[]) arrayList.toArray(new jsb[0]);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return pl.M(10.0f) + rect.top + this.e0 + this.j0 + rect.bottom;
    }

    @Override
    public final int K() {
        return L();
    }

    @Override
    public final int L() {
        Rect rect = this.b;
        return rect.left + this.h0 + rect.right;
    }

    @Override
    public final jsb[] M() {
        return this.c0;
    }

    @Override
    public final boolean R() {
        if (!this.s0) {
            OverScroller overScroller = this.B0;
            if (overScroller == null || overScroller.isFinished()) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final void U() {
        qq9 qq9Var = this.d0;
        if (qq9Var != null) {
            qq9Var.k(this.Y);
        }
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((qq9) obj).k(this.Y);
        }
    }

    @Override
    public final void W() {
        qq9 qq9Var = this.d0;
        if (qq9Var != null) {
            qq9Var.h(this.Y);
        }
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((qq9) obj).h(this.Y);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        int i2;
        qq9 qq9Var = this.d0;
        if (qq9Var != null) {
            canvas.save();
            canvas.translate(k0(), 0.0f);
            qq9Var.d(canvas, qq9Var.T);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, this.e0);
        rq9 rq9Var = this.a;
        int i3 = rq9Var.S;
        oo3 oo3Var = rq9Var.z;
        Rect rect = this.b;
        canvas.saveLayerAlpha(-i3, 0.0f, ((rq9Var.C + rq9Var.T) - rect.left) - rect.right, this.j0, 255, 31);
        canvas.save();
        canvas.translate(-this.l0, 0.0f);
        wob wobVar = this.a0;
        int childCount = wobVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            wobVar.e(i4).a(canvas, this.Y, true);
        }
        canvas.restore();
        RectF rectF = pl.P;
        rectF.set(-rq9Var.S, 0.0f, pl.M(12.0f) + i, this.j0);
        oo3Var.r(canvas, rectF, 0, 1.0f);
        rectF.set(i2 - pl.M(12.0f), 0.0f, ((rq9Var.C + rq9Var.T) - rect.left) - rect.right, this.j0);
        oo3Var.r(canvas, rectF, 2, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        int i;
        int i2;
        View view;
        int actionMasked = motionEvent.getActionMasked();
        int i3 = this.k0;
        pob pobVar = null;
        int i4 = 0;
        if (actionMasked == 0) {
            if (this.x0 == 0 && (view = this.Y) != null) {
                ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
                this.x0 = viewConfiguration.getScaledTouchSlop();
                this.y0 = viewConfiguration.getScaledMinimumFlingVelocity();
                this.z0 = viewConfiguration.getScaledMaximumFlingVelocity();
            }
            OverScroller overScroller = this.B0;
            if (overScroller == null && this.Y != null) {
                overScroller = new OverScroller(this.Y.getContext());
                this.B0 = overScroller;
            }
            if (overScroller != null && !overScroller.isFinished()) {
                this.B0.forceFinished(true);
            }
            this.q0 = motionEvent.getX();
            motionEvent.getY();
            this.r0 = this.l0;
            this.s0 = false;
            VelocityTracker velocityTracker2 = this.A0;
            if (velocityTracker2 == null) {
                this.A0 = VelocityTracker.obtain();
            } else {
                velocityTracker2.clear();
            }
            this.A0.addMovement(motionEvent);
            this.t0 = null;
            this.w0 = false;
            int i5 = this.e0;
            qq9 qq9Var = this.d0;
            if (qq9Var != null && motionEvent.getY() < i5) {
                float k0 = k0();
                motionEvent.offsetLocation(-k0, 0.0f);
                boolean t = qq9Var.t(motionEvent);
                motionEvent.offsetLocation(k0, 0.0f);
                if (t) {
                    this.t0 = qq9Var;
                    this.u0 = k0;
                    this.v0 = 0.0f;
                    this.w0 = true;
                }
            }
            if (!this.w0) {
                float x = motionEvent.getX();
                float f = x + this.l0;
                float y = motionEvent.getY() - i5;
                wob wobVar = this.a0;
                int childCount = wobVar.getChildCount();
                int i6 = 0;
                while (true) {
                    if (i6 >= childCount) {
                        break;
                    }
                    pob e = wobVar.e(i6);
                    if (e.b instanceof qq9) {
                        if (f >= e.p && f < i + e.k) {
                            if (y >= e.q && y < i2 + e.l) {
                                pobVar = e;
                                break;
                            }
                        }
                    }
                    i6++;
                }
                if (pobVar != null) {
                    this.t0 = (qq9) pobVar.b;
                    this.u0 = pobVar.b() - this.l0;
                    this.v0 = pobVar.c() + i5;
                    this.t0.S.set(pobVar.p - pobVar.b(), pobVar.q - pobVar.c(), (pobVar.p + pobVar.k) - pobVar.b(), (pobVar.q + pobVar.l) - pobVar.c());
                    motionEvent.offsetLocation(-this.u0, -this.v0);
                    this.w0 = this.t0.t(motionEvent);
                    motionEvent.offsetLocation(this.u0, this.v0);
                }
            }
            if (this.w0 || i3 > 0) {
                return true;
            }
            return false;
        }
        if (actionMasked == 2) {
            VelocityTracker velocityTracker3 = this.A0;
            if (velocityTracker3 != null) {
                velocityTracker3.addMovement(motionEvent);
            }
            float x2 = motionEvent.getX() - this.q0;
            if (!this.s0 && i3 > 0 && Math.abs(x2) > this.x0) {
                this.s0 = true;
                b0(true);
                if (this.w0 && this.t0 != null) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.setAction(3);
                    obtain.offsetLocation(-this.u0, -this.v0);
                    this.t0.t(obtain);
                    obtain.recycle();
                    this.w0 = false;
                }
            }
            if (this.s0) {
                int i7 = (int) (this.r0 - x2);
                if (i7 >= 0) {
                    i4 = i7;
                }
                if (i4 <= i3) {
                    i3 = i4;
                }
                if (i3 != this.l0) {
                    this.l0 = i3;
                    a0(this.V, this.W, this.X);
                    View view2 = this.Y;
                    if (view2 != null) {
                        view2.invalidate();
                        return true;
                    }
                }
            } else {
                return this.w0;
            }
        } else {
            if (actionMasked == 1 || actionMasked == 3) {
                boolean z = this.s0;
                this.s0 = false;
                if (z) {
                    b0(false);
                    if (actionMasked == 1 && (velocityTracker = this.A0) != null && this.B0 != null && this.Y != null) {
                        velocityTracker.addMovement(motionEvent);
                        this.A0.computeCurrentVelocity(1000, this.z0);
                        float f2 = -this.A0.getXVelocity();
                        if (Math.abs(f2) > this.y0) {
                            this.B0.fling(this.l0, 0, (int) f2, 0, 0, this.k0, 0, 0);
                            this.Y.postOnAnimation(this.C0);
                        }
                    }
                }
                if (!z && this.w0 && this.t0 != null) {
                    motionEvent.offsetLocation(-this.u0, -this.v0);
                    this.t0.t(motionEvent);
                    motionEvent.offsetLocation(this.u0, this.v0);
                }
                boolean z2 = this.w0;
                this.w0 = false;
                this.t0 = null;
                VelocityTracker velocityTracker4 = this.A0;
                if (velocityTracker4 != null) {
                    velocityTracker4.recycle();
                    this.A0 = null;
                }
                if (z || z2) {
                }
            }
            return false;
        }
        return true;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        this.V = i;
        this.W = i2;
        this.X = i3;
        qq9 qq9Var = this.d0;
        if (qq9Var != null) {
            qq9Var.c = (k0() + i) - qq9Var.n();
            qq9Var.d = i2;
            qq9Var.e = i3;
        }
        wob wobVar = this.a0;
        int childCount = wobVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            pob e = wobVar.e(i4);
            oob oobVar = e.b;
            if (oobVar instanceof qq9) {
                qq9 qq9Var2 = (qq9) oobVar;
                qq9Var2.c = ((e.b() + i) - this.l0) - qq9Var2.n();
                qq9Var2.d = e.c() + this.e0 + i2;
                qq9Var2.e = i3;
            }
        }
    }

    @Override
    public final oob c(TL_iv.pageTableCell pagetablecell, int i) {
        Layout.Alignment alignment;
        if (pagetablecell == null) {
            return null;
        }
        int Q = rq9.Q(0, 14);
        TL_iv.RichText richText = pagetablecell.text;
        rq9 rq9Var = this.a;
        SpannableStringBuilder l = rq9Var.l(richText, Q);
        if (pagetablecell.align_right) {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        } else if (pagetablecell.align_center) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        } else {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        }
        qq9 qq9Var = new qq9(rq9Var, l, i, alignment);
        qq9Var.r = true;
        return qq9Var;
    }

    @Override
    public final Paint getHeaderPaint() {
        j0();
        return this.o0;
    }

    @Override
    public final Paint getLinePaint() {
        j0();
        return this.m0;
    }

    @Override
    public final Paint getStripPaint() {
        j0();
        return this.p0;
    }

    public final void j0() {
        int i;
        int i2;
        if (this.m0 == null) {
            Paint paint = new Paint(1);
            this.m0 = paint;
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            this.m0.setStrokeWidth(pl.O(0.66f));
            Paint paint2 = new Paint();
            this.n0 = paint2;
            paint2.setStyle(style);
            this.n0.setStrokeWidth(pl.O(0.66f));
            this.o0 = new Paint();
            this.p0 = new Paint();
        }
        rq9 rq9Var = this.a;
        if (rq9Var.D()) {
            i = wtb.ll;
        } else {
            i = wtb.kl;
        }
        int v0 = wtb.v0(i, rq9Var.D);
        this.m0.setColor(v0);
        this.n0.setColor(v0);
        Paint paint3 = this.o0;
        if (rq9Var.D()) {
            i2 = wtb.jl;
        } else {
            i2 = wtb.il;
        }
        paint3.setColor(wtb.v0(i2, rq9Var.D));
        this.p0.setColor(167772160);
    }

    public final int k0() {
        qq9 qq9Var = this.d0;
        if (qq9Var == null) {
            return 0;
        }
        int i = this.i0;
        int i2 = qq9Var.h;
        int i3 = qq9Var.f;
        return Math.round(((i - (i2 - i3)) / 2.0f) - i3);
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        np9.n(spannableStringBuilder, this.d0, null);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b0;
            if (i < arrayList.size()) {
                qq9 qq9Var = (qq9) arrayList.get(i);
                if (qq9Var != null && (staticLayout = qq9Var.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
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
    public final void q(ArrayList arrayList) {
        ArrayList arrayList2 = this.f0;
        if (arrayList2.isEmpty()) {
            arrayList.add(this);
        } else {
            arrayList.addAll(arrayList2);
        }
    }

    @Override
    public final boolean t(Canvas canvas, ColorFilter colorFilter) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        pob e;
        int i3;
        wob wobVar;
        int i4;
        int i5;
        oo3 oo3Var;
        qq9 qq9Var;
        lm lmVar;
        lm lmVar2;
        canvas.save();
        Rect rect = this.b;
        canvas.translate(rect.left, rect.top);
        qq9 qq9Var2 = this.d0;
        if (qq9Var2 != null && (lmVar2 = qq9Var2.F) != null && !lmVar2.a.isEmpty()) {
            canvas.save();
            canvas.translate(k0(), 0.0f);
            pm.drawAnimatedEmojis(canvas, qq9Var2.b, qq9Var2.F, 0.0f, qq9Var2.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
            canvas.restore();
            z = true;
        } else {
            z = false;
        }
        canvas.translate(0.0f, this.e0);
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i6 = 0;
        while (true) {
            if (i6 < size) {
                lm lmVar3 = ((qq9) arrayList.get(i6)).F;
                if (lmVar3 != null && !lmVar3.a.isEmpty()) {
                    rq9 rq9Var = this.a;
                    int i7 = rq9Var.S;
                    oo3 oo3Var2 = rq9Var.z;
                    int saveLayerAlpha = canvas.saveLayerAlpha(-i7, 0.0f, ((rq9Var.C + rq9Var.T) - rect.left) - rect.right, this.j0, 255, 31);
                    canvas.save();
                    canvas.translate(-this.l0, 0.0f);
                    wob wobVar2 = this.a0;
                    int childCount = wobVar2.getChildCount();
                    int i8 = 0;
                    while (i8 < childCount) {
                        oob oobVar = wobVar2.e(i8).b;
                        if ((oobVar instanceof qq9) && (lmVar = (qq9Var = (qq9) oobVar).F) != null && !lmVar.a.isEmpty()) {
                            canvas.save();
                            canvas.translate(e.b(), e.c());
                            wobVar = wobVar2;
                            i4 = childCount;
                            i5 = i8;
                            oo3Var = oo3Var2;
                            i3 = saveLayerAlpha;
                            pm.drawAnimatedEmojis(canvas, qq9Var.b, qq9Var.F, 0.0f, qq9Var.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
                            canvas.restore();
                        } else {
                            i3 = saveLayerAlpha;
                            wobVar = wobVar2;
                            i4 = childCount;
                            i5 = i8;
                            oo3Var = oo3Var2;
                        }
                        i8 = i5 + 1;
                        oo3Var2 = oo3Var;
                        wobVar2 = wobVar;
                        childCount = i4;
                        saveLayerAlpha = i3;
                    }
                    int i9 = saveLayerAlpha;
                    oo3 oo3Var3 = oo3Var2;
                    canvas.restore();
                    RectF rectF = pl.P;
                    rectF.set(-rq9Var.S, 0.0f, pl.M(12.0f) + i, this.j0);
                    oo3Var3.r(canvas, rectF, 0, 1.0f);
                    rectF.set(i2 - pl.M(12.0f), 0.0f, ((rq9Var.C + rq9Var.T) - rect.left) - rect.right, this.j0);
                    oo3Var3.r(canvas, rectF, 2, 1.0f);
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
    public final void u(Canvas canvas) {
        int i;
        int i2;
        fq9 fq9Var;
        float f;
        int i3;
        wob wobVar;
        int i4;
        int i5;
        int i6;
        float f2;
        wm7 wm7Var = this.L;
        if (wm7Var != null && wm7Var.h) {
            ArrayList arrayList = this.f0;
            if (!arrayList.isEmpty() && wm7Var.d((um7) arrayList.get(0)) >= 0) {
                float c = wm7Var.c((um7) arrayList.get(0));
                float f3 = 0.0f;
                if (c <= 0.0f) {
                    return;
                }
                canvas.save();
                Rect rect = this.b;
                canvas.translate(rect.left, rect.top);
                qq9 qq9Var = this.d0;
                if (qq9Var != null) {
                    canvas.save();
                    canvas.translate(k0(), 0.0f);
                    qq9Var.d(canvas, qq9Var.T);
                    canvas.restore();
                }
                canvas.translate(0.0f, this.e0);
                rq9 rq9Var = this.a;
                int i7 = rq9Var.S;
                oo3 oo3Var = rq9Var.z;
                float f4 = 255.0f;
                int saveLayerAlpha = canvas.saveLayerAlpha(-i7, 0.0f, ((rq9Var.C + rq9Var.T) - rect.left) - rect.right, this.j0, (int) (c * 255.0f), 31);
                canvas.save();
                canvas.translate(-this.l0, 0.0f);
                wob wobVar2 = this.a0;
                int childCount = wobVar2.getChildCount();
                int i8 = 0;
                int i9 = 0;
                while (i8 < childCount) {
                    float f5 = f4;
                    pob e = wobVar2.e(i8);
                    if (i9 < arrayList.size() && ((fq9) arrayList.get(i9)).b == e) {
                        fq9Var = (fq9) arrayList.get(i9);
                        i9++;
                    } else {
                        fq9Var = null;
                    }
                    int i10 = i9;
                    if (fq9Var == null) {
                        e.a(canvas, this.Y, true);
                    } else if (!wm7Var.i(fq9Var)) {
                        e.a(canvas, this.Y, false);
                    } else {
                        if (wm7Var.g(fq9Var)) {
                            e.a(canvas, this.Y, false);
                            if (e.b instanceof qq9) {
                                canvas.save();
                                f = f3;
                                canvas.translate(e.b(), e.c());
                                qq9 qq9Var2 = (qq9) e.b;
                                if (wm7Var.g(fq9Var)) {
                                    i6 = wm7Var.e;
                                } else {
                                    i6 = -1;
                                }
                                if (wm7Var.g(fq9Var)) {
                                    f2 = wm7Var.f;
                                } else {
                                    f2 = f;
                                }
                                qq9Var2.m(canvas, i6, f2);
                                canvas.restore();
                            } else {
                                f = f3;
                            }
                        } else {
                            f = f3;
                            float c2 = wm7Var.c(fq9Var);
                            if (c2 >= 1.0f) {
                                e.a(canvas, this.Y, true);
                            } else {
                                if (c2 > f && e.b != null) {
                                    e.a(canvas, this.Y, false);
                                    canvas.save();
                                    canvas.translate(e.b(), e.c());
                                    wobVar = wobVar2;
                                    i5 = i8;
                                    i3 = saveLayerAlpha;
                                    i4 = childCount;
                                    int saveLayerAlpha2 = canvas.saveLayerAlpha(0.0f, 0.0f, e.k, e.l, (int) (c2 * f5), 31);
                                    e.b.d(canvas, this.Y);
                                    canvas.restoreToCount(saveLayerAlpha2);
                                    canvas.restore();
                                } else {
                                    i3 = saveLayerAlpha;
                                    wobVar = wobVar2;
                                    i4 = childCount;
                                    i5 = i8;
                                    e.a(canvas, this.Y, false);
                                }
                                i8 = i5 + 1;
                                saveLayerAlpha = i3;
                                f4 = f5;
                                i9 = i10;
                                f3 = f;
                                childCount = i4;
                                wobVar2 = wobVar;
                            }
                        }
                        i3 = saveLayerAlpha;
                        wobVar = wobVar2;
                        i4 = childCount;
                        i5 = i8;
                        i8 = i5 + 1;
                        saveLayerAlpha = i3;
                        f4 = f5;
                        i9 = i10;
                        f3 = f;
                        childCount = i4;
                        wobVar2 = wobVar;
                    }
                    wobVar = wobVar2;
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
                    wobVar2 = wobVar;
                }
                float f6 = f3;
                int i11 = saveLayerAlpha;
                canvas.restore();
                RectF rectF = pl.P;
                rectF.set(-rq9Var.S, f6, pl.M(12.0f) + i, this.j0);
                oo3Var.r(canvas, rectF, 0, 1.0f);
                rectF.set(i2 - pl.M(12.0f), 0.0f, ((rq9Var.C + rq9Var.T) - rect.left) - rect.right, this.j0);
                oo3Var.r(canvas, rectF, 2, 1.0f);
                canvas.restoreToCount(i11);
                canvas.restore();
                return;
            }
        }
        r(canvas);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, fp9 fp9Var) {
        pob e;
        qq9 qq9Var;
        Rect rect = this.b;
        qq9 qq9Var2 = this.d0;
        if (qq9Var2 != null && qq9Var2.o(characterStyle, fp9Var)) {
            fp9Var.e = (k0() + rect.left) - qq9Var2.n();
            fp9Var.f = i + rect.top;
            return true;
        }
        wob wobVar = this.a0;
        int childCount = wobVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            oob oobVar = wobVar.e(i2).b;
            if (oobVar instanceof qq9) {
                if (((qq9) oobVar).o(characterStyle, fp9Var)) {
                    fp9Var.e = ((e.b() + rect.left) - this.l0) - qq9Var.n();
                    fp9Var.f = e.c() + i + rect.top + this.e0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void j(oob oobVar, int i) {
    }
}
