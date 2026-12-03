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
public final class fq9 extends mp9 implements uob {
    public VelocityTracker A0;
    public OverScroller B0;
    public final y87 C0;
    public final TL_iv.pageBlockTable Z;
    public final vob a0;
    public final ArrayList b0;
    public final isb[] c0;
    public final pq9 d0;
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
    public pq9 t0;
    public float u0;
    public float v0;
    public boolean w0;
    public int x0;
    public int y0;
    public int z0;

    public fq9(qq9 qq9Var, Rect rect, int i, TL_iv.pageBlockTable pageblocktable) {
        super(qq9Var, rect, i);
        float f;
        int i2;
        int i3;
        int max;
        this.b0 = new ArrayList();
        this.f0 = new ArrayList();
        this.C0 = new y87(this, (byte) 22);
        Rect rect2 = this.b;
        rect2.top = ol.M(10.0f) + rect2.top;
        this.Z = pageblocktable;
        this.g0 = this.c;
        pq9 pq9Var = null;
        vob vobVar = new vob(a.b, this, null);
        this.a0 = vobVar;
        vobVar.setOrientation(0);
        vobVar.setRowOrderPreserved(true);
        vobVar.setDrawLines(pageblocktable.bordered);
        vobVar.setStriped(pageblocktable.striped);
        vobVar.setRtl(qq9Var.H());
        vobVar.setFillWidth(false);
        vobVar.setBalancedColumns(true);
        if (pageblocktable.compact) {
            int M = ol.M(5.0f);
            int M2 = ol.M(5.0f);
            int M3 = ol.M(5.0f);
            if (vobVar.w != M || vobVar.r != M2 || vobVar.s != M3) {
                vobVar.w = M;
                vobVar.r = M2;
                vobVar.s = M3;
                vobVar.requestLayout();
            }
        }
        if (pageblocktable.compact) {
            f = 18.0f;
        } else {
            f = 36.0f;
        }
        vobVar.setMinimumCellHeight(ol.M(f));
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
                vob vobVar2 = this.a0;
                if (richText != null) {
                    vobVar2.c(pagetablecell, i7, i6, i9);
                } else {
                    vobVar2.b(i7, i6, i9, i10);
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
        if (richText2 != null && !(richText2 instanceof TL_iv.textEmpty) && !TextUtils.isEmpty(qq9.w(richText2))) {
            pq9 pq9Var2 = new pq9(qq9Var, qq9Var.l(pageblocktable.title, qq9.Q(0, 15)), this.g0, Layout.Alignment.ALIGN_CENTER);
            this.d0 = pq9Var2;
            pq9Var2.r = true;
            this.e0 = ol.M(9.0f) + pq9Var2.b.getHeight();
            pq9Var = pq9Var2;
        } else {
            this.d0 = null;
            this.e0 = 0;
        }
        if (pq9Var != null) {
            i3 = pq9Var.r();
        } else {
            i3 = 0;
        }
        boolean C = qq9Var.C();
        int i11 = this.g0;
        if (C) {
            max = Math.max(0, i11);
        } else {
            max = Math.max(0, Math.min(i11, Math.max(measuredWidth, i3)));
        }
        this.h0 = max;
        this.i0 = max;
        for (int i12 = 0; i12 < this.a0.getChildCount(); i12++) {
            oob e = this.a0.e(i12);
            nob nobVar = e.b;
            if (nobVar instanceof pq9) {
                this.b0.add((pq9) nobVar);
                this.f0.add(new eq9(this, e));
            }
        }
        ArrayList arrayList = new ArrayList();
        pq9 pq9Var3 = this.d0;
        if (pq9Var3 != null) {
            arrayList.add(pq9Var3);
        }
        arrayList.addAll(this.b0);
        this.c0 = (isb[]) arrayList.toArray(new isb[0]);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return ol.M(10.0f) + rect.top + this.e0 + this.j0 + rect.bottom;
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
    public final isb[] M() {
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
        pq9 pq9Var = this.d0;
        if (pq9Var != null) {
            pq9Var.k(this.Y);
        }
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((pq9) obj).k(this.Y);
        }
    }

    @Override
    public final void W() {
        pq9 pq9Var = this.d0;
        if (pq9Var != null) {
            pq9Var.h(this.Y);
        }
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((pq9) obj).h(this.Y);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        int i2;
        pq9 pq9Var = this.d0;
        if (pq9Var != null) {
            canvas.save();
            canvas.translate(k0(), 0.0f);
            pq9Var.d(canvas, pq9Var.T);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, this.e0);
        qq9 qq9Var = this.a;
        int i3 = qq9Var.S;
        no3 no3Var = qq9Var.z;
        Rect rect = this.b;
        canvas.saveLayerAlpha(-i3, 0.0f, ((qq9Var.C + qq9Var.T) - rect.left) - rect.right, this.j0, 255, 31);
        canvas.save();
        canvas.translate(-this.l0, 0.0f);
        vob vobVar = this.a0;
        int childCount = vobVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            vobVar.e(i4).a(canvas, this.Y, true);
        }
        canvas.restore();
        RectF rectF = ol.P;
        rectF.set(-qq9Var.S, 0.0f, ol.M(12.0f) + i, this.j0);
        no3Var.r(canvas, rectF, 0, 1.0f);
        rectF.set(i2 - ol.M(12.0f), 0.0f, ((qq9Var.C + qq9Var.T) - rect.left) - rect.right, this.j0);
        no3Var.r(canvas, rectF, 2, 1.0f);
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
        oob oobVar = null;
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
            pq9 pq9Var = this.d0;
            if (pq9Var != null && motionEvent.getY() < i5) {
                float k0 = k0();
                motionEvent.offsetLocation(-k0, 0.0f);
                boolean t = pq9Var.t(motionEvent);
                motionEvent.offsetLocation(k0, 0.0f);
                if (t) {
                    this.t0 = pq9Var;
                    this.u0 = k0;
                    this.v0 = 0.0f;
                    this.w0 = true;
                }
            }
            if (!this.w0) {
                float x = motionEvent.getX();
                float f = x + this.l0;
                float y = motionEvent.getY() - i5;
                vob vobVar = this.a0;
                int childCount = vobVar.getChildCount();
                int i6 = 0;
                while (true) {
                    if (i6 >= childCount) {
                        break;
                    }
                    oob e = vobVar.e(i6);
                    if (e.b instanceof pq9) {
                        if (f >= e.p && f < i + e.k) {
                            if (y >= e.q && y < i2 + e.l) {
                                oobVar = e;
                                break;
                            }
                        }
                    }
                    i6++;
                }
                if (oobVar != null) {
                    this.t0 = (pq9) oobVar.b;
                    this.u0 = oobVar.b() - this.l0;
                    this.v0 = oobVar.c() + i5;
                    this.t0.S.set(oobVar.p - oobVar.b(), oobVar.q - oobVar.c(), (oobVar.p + oobVar.k) - oobVar.b(), (oobVar.q + oobVar.l) - oobVar.c());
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
        pq9 pq9Var = this.d0;
        if (pq9Var != null) {
            pq9Var.c = (k0() + i) - pq9Var.n();
            pq9Var.d = i2;
            pq9Var.e = i3;
        }
        vob vobVar = this.a0;
        int childCount = vobVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            oob e = vobVar.e(i4);
            nob nobVar = e.b;
            if (nobVar instanceof pq9) {
                pq9 pq9Var2 = (pq9) nobVar;
                pq9Var2.c = ((e.b() + i) - this.l0) - pq9Var2.n();
                pq9Var2.d = e.c() + this.e0 + i2;
                pq9Var2.e = i3;
            }
        }
    }

    @Override
    public final nob c(TL_iv.pageTableCell pagetablecell, int i) {
        Layout.Alignment alignment;
        if (pagetablecell == null) {
            return null;
        }
        int Q = qq9.Q(0, 14);
        TL_iv.RichText richText = pagetablecell.text;
        qq9 qq9Var = this.a;
        SpannableStringBuilder l = qq9Var.l(richText, Q);
        if (pagetablecell.align_right) {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        } else if (pagetablecell.align_center) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        } else {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        }
        pq9 pq9Var = new pq9(qq9Var, l, i, alignment);
        pq9Var.r = true;
        return pq9Var;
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
            this.m0.setStrokeWidth(ol.O(0.66f));
            Paint paint2 = new Paint();
            this.n0 = paint2;
            paint2.setStyle(style);
            this.n0.setStrokeWidth(ol.O(0.66f));
            this.o0 = new Paint();
            this.p0 = new Paint();
        }
        qq9 qq9Var = this.a;
        if (qq9Var.D()) {
            i = wtb.ll;
        } else {
            i = wtb.kl;
        }
        int v0 = wtb.v0(i, qq9Var.D);
        this.m0.setColor(v0);
        this.n0.setColor(v0);
        Paint paint3 = this.o0;
        if (qq9Var.D()) {
            i2 = wtb.jl;
        } else {
            i2 = wtb.il;
        }
        paint3.setColor(wtb.v0(i2, qq9Var.D));
        this.p0.setColor(167772160);
    }

    public final int k0() {
        pq9 pq9Var = this.d0;
        if (pq9Var == null) {
            return 0;
        }
        int i = this.i0;
        int i2 = pq9Var.h;
        int i3 = pq9Var.f;
        return Math.round(((i - (i2 - i3)) / 2.0f) - i3);
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        mp9.n(spannableStringBuilder, this.d0, null);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b0;
            if (i < arrayList.size()) {
                pq9 pq9Var = (pq9) arrayList.get(i);
                if (pq9Var != null && (staticLayout = pq9Var.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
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
        oob e;
        int i3;
        vob vobVar;
        int i4;
        int i5;
        no3 no3Var;
        pq9 pq9Var;
        km kmVar;
        km kmVar2;
        canvas.save();
        Rect rect = this.b;
        canvas.translate(rect.left, rect.top);
        pq9 pq9Var2 = this.d0;
        if (pq9Var2 != null && (kmVar2 = pq9Var2.F) != null && !kmVar2.a.isEmpty()) {
            canvas.save();
            canvas.translate(k0(), 0.0f);
            om.drawAnimatedEmojis(canvas, pq9Var2.b, pq9Var2.F, 0.0f, pq9Var2.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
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
                km kmVar3 = ((pq9) arrayList.get(i6)).F;
                if (kmVar3 != null && !kmVar3.a.isEmpty()) {
                    qq9 qq9Var = this.a;
                    int i7 = qq9Var.S;
                    no3 no3Var2 = qq9Var.z;
                    int saveLayerAlpha = canvas.saveLayerAlpha(-i7, 0.0f, ((qq9Var.C + qq9Var.T) - rect.left) - rect.right, this.j0, 255, 31);
                    canvas.save();
                    canvas.translate(-this.l0, 0.0f);
                    vob vobVar2 = this.a0;
                    int childCount = vobVar2.getChildCount();
                    int i8 = 0;
                    while (i8 < childCount) {
                        nob nobVar = vobVar2.e(i8).b;
                        if ((nobVar instanceof pq9) && (kmVar = (pq9Var = (pq9) nobVar).F) != null && !kmVar.a.isEmpty()) {
                            canvas.save();
                            canvas.translate(e.b(), e.c());
                            vobVar = vobVar2;
                            i4 = childCount;
                            i5 = i8;
                            no3Var = no3Var2;
                            i3 = saveLayerAlpha;
                            om.drawAnimatedEmojis(canvas, pq9Var.b, pq9Var.F, 0.0f, pq9Var.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
                            canvas.restore();
                        } else {
                            i3 = saveLayerAlpha;
                            vobVar = vobVar2;
                            i4 = childCount;
                            i5 = i8;
                            no3Var = no3Var2;
                        }
                        i8 = i5 + 1;
                        no3Var2 = no3Var;
                        vobVar2 = vobVar;
                        childCount = i4;
                        saveLayerAlpha = i3;
                    }
                    int i9 = saveLayerAlpha;
                    no3 no3Var3 = no3Var2;
                    canvas.restore();
                    RectF rectF = ol.P;
                    rectF.set(-qq9Var.S, 0.0f, ol.M(12.0f) + i, this.j0);
                    no3Var3.r(canvas, rectF, 0, 1.0f);
                    rectF.set(i2 - ol.M(12.0f), 0.0f, ((qq9Var.C + qq9Var.T) - rect.left) - rect.right, this.j0);
                    no3Var3.r(canvas, rectF, 2, 1.0f);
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
        eq9 eq9Var;
        float f;
        int i3;
        vob vobVar;
        int i4;
        int i5;
        int i6;
        float f2;
        vm7 vm7Var = this.L;
        if (vm7Var != null && vm7Var.h) {
            ArrayList arrayList = this.f0;
            if (!arrayList.isEmpty() && vm7Var.d((tm7) arrayList.get(0)) >= 0) {
                float c = vm7Var.c((tm7) arrayList.get(0));
                float f3 = 0.0f;
                if (c <= 0.0f) {
                    return;
                }
                canvas.save();
                Rect rect = this.b;
                canvas.translate(rect.left, rect.top);
                pq9 pq9Var = this.d0;
                if (pq9Var != null) {
                    canvas.save();
                    canvas.translate(k0(), 0.0f);
                    pq9Var.d(canvas, pq9Var.T);
                    canvas.restore();
                }
                canvas.translate(0.0f, this.e0);
                qq9 qq9Var = this.a;
                int i7 = qq9Var.S;
                no3 no3Var = qq9Var.z;
                float f4 = 255.0f;
                int saveLayerAlpha = canvas.saveLayerAlpha(-i7, 0.0f, ((qq9Var.C + qq9Var.T) - rect.left) - rect.right, this.j0, (int) (c * 255.0f), 31);
                canvas.save();
                canvas.translate(-this.l0, 0.0f);
                vob vobVar2 = this.a0;
                int childCount = vobVar2.getChildCount();
                int i8 = 0;
                int i9 = 0;
                while (i8 < childCount) {
                    float f5 = f4;
                    oob e = vobVar2.e(i8);
                    if (i9 < arrayList.size() && ((eq9) arrayList.get(i9)).b == e) {
                        eq9Var = (eq9) arrayList.get(i9);
                        i9++;
                    } else {
                        eq9Var = null;
                    }
                    int i10 = i9;
                    if (eq9Var == null) {
                        e.a(canvas, this.Y, true);
                    } else if (!vm7Var.i(eq9Var)) {
                        e.a(canvas, this.Y, false);
                    } else {
                        if (vm7Var.g(eq9Var)) {
                            e.a(canvas, this.Y, false);
                            if (e.b instanceof pq9) {
                                canvas.save();
                                f = f3;
                                canvas.translate(e.b(), e.c());
                                pq9 pq9Var2 = (pq9) e.b;
                                if (vm7Var.g(eq9Var)) {
                                    i6 = vm7Var.e;
                                } else {
                                    i6 = -1;
                                }
                                if (vm7Var.g(eq9Var)) {
                                    f2 = vm7Var.f;
                                } else {
                                    f2 = f;
                                }
                                pq9Var2.m(canvas, i6, f2);
                                canvas.restore();
                            } else {
                                f = f3;
                            }
                        } else {
                            f = f3;
                            float c2 = vm7Var.c(eq9Var);
                            if (c2 >= 1.0f) {
                                e.a(canvas, this.Y, true);
                            } else {
                                if (c2 > f && e.b != null) {
                                    e.a(canvas, this.Y, false);
                                    canvas.save();
                                    canvas.translate(e.b(), e.c());
                                    vobVar = vobVar2;
                                    i5 = i8;
                                    i3 = saveLayerAlpha;
                                    i4 = childCount;
                                    int saveLayerAlpha2 = canvas.saveLayerAlpha(0.0f, 0.0f, e.k, e.l, (int) (c2 * f5), 31);
                                    e.b.d(canvas, this.Y);
                                    canvas.restoreToCount(saveLayerAlpha2);
                                    canvas.restore();
                                } else {
                                    i3 = saveLayerAlpha;
                                    vobVar = vobVar2;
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
                                vobVar2 = vobVar;
                            }
                        }
                        i3 = saveLayerAlpha;
                        vobVar = vobVar2;
                        i4 = childCount;
                        i5 = i8;
                        i8 = i5 + 1;
                        saveLayerAlpha = i3;
                        f4 = f5;
                        i9 = i10;
                        f3 = f;
                        childCount = i4;
                        vobVar2 = vobVar;
                    }
                    vobVar = vobVar2;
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
                    vobVar2 = vobVar;
                }
                float f6 = f3;
                int i11 = saveLayerAlpha;
                canvas.restore();
                RectF rectF = ol.P;
                rectF.set(-qq9Var.S, f6, ol.M(12.0f) + i, this.j0);
                no3Var.r(canvas, rectF, 0, 1.0f);
                rectF.set(i2 - ol.M(12.0f), 0.0f, ((qq9Var.C + qq9Var.T) - rect.left) - rect.right, this.j0);
                no3Var.r(canvas, rectF, 2, 1.0f);
                canvas.restoreToCount(i11);
                canvas.restore();
                return;
            }
        }
        r(canvas);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, ep9 ep9Var) {
        oob e;
        pq9 pq9Var;
        Rect rect = this.b;
        pq9 pq9Var2 = this.d0;
        if (pq9Var2 != null && pq9Var2.o(characterStyle, ep9Var)) {
            ep9Var.e = (k0() + rect.left) - pq9Var2.n();
            ep9Var.f = i + rect.top;
            return true;
        }
        vob vobVar = this.a0;
        int childCount = vobVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            nob nobVar = vobVar.e(i2).b;
            if (nobVar instanceof pq9) {
                if (((pq9) nobVar).o(characterStyle, ep9Var)) {
                    ep9Var.e = ((e.b() + rect.left) - this.l0) - pq9Var.n();
                    ep9Var.f = e.c() + i + rect.top + this.e0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void j(nob nobVar, int i) {
    }
}
