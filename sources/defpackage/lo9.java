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
public final class lo9 extends sn9 implements vmb {
    public VelocityTracker A0;
    public OverScroller B0;
    public final wk7 C0;
    public final TL_iv.pageBlockTable Z;
    public final wmb a0;
    public final ArrayList b0;
    public final iqb[] c0;
    public final vo9 d0;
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
    public vo9 t0;
    public float u0;
    public float v0;
    public boolean w0;
    public int x0;
    public int y0;
    public int z0;

    public lo9(wo9 wo9Var, Rect rect, int i, TL_iv.pageBlockTable pageblocktable) {
        super(wo9Var, rect, i);
        float f;
        int i2;
        int i3;
        int max;
        this.b0 = new ArrayList();
        this.f0 = new ArrayList();
        this.C0 = new wk7(this, (byte) 20);
        Rect rect2 = this.b;
        rect2.top = hl.M(10.0f) + rect2.top;
        this.Z = pageblocktable;
        this.g0 = this.c;
        vo9 vo9Var = null;
        wmb wmbVar = new wmb(a.b, this, null);
        this.a0 = wmbVar;
        wmbVar.setOrientation(0);
        wmbVar.setRowOrderPreserved(true);
        wmbVar.setDrawLines(pageblocktable.bordered);
        wmbVar.setStriped(pageblocktable.striped);
        wmbVar.setRtl(wo9Var.H());
        wmbVar.setFillWidth(false);
        wmbVar.setBalancedColumns(true);
        if (pageblocktable.compact) {
            int M = hl.M(5.0f);
            int M2 = hl.M(5.0f);
            int M3 = hl.M(5.0f);
            if (wmbVar.w != M || wmbVar.r != M2 || wmbVar.s != M3) {
                wmbVar.w = M;
                wmbVar.r = M2;
                wmbVar.s = M3;
                wmbVar.requestLayout();
            }
        }
        if (pageblocktable.compact) {
            f = 18.0f;
        } else {
            f = 36.0f;
        }
        wmbVar.setMinimumCellHeight(hl.M(f));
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
                wmb wmbVar2 = this.a0;
                if (richText != null) {
                    wmbVar2.c(pagetablecell, i7, i6, i9);
                } else {
                    wmbVar2.b(i7, i6, i9, i10);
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
        if (richText2 != null && !(richText2 instanceof TL_iv.textEmpty) && !TextUtils.isEmpty(wo9.w(richText2))) {
            vo9 vo9Var2 = new vo9(wo9Var, wo9Var.l(pageblocktable.title, wo9.Q(0, 15)), this.g0, Layout.Alignment.ALIGN_CENTER);
            this.d0 = vo9Var2;
            vo9Var2.r = true;
            this.e0 = hl.M(9.0f) + vo9Var2.b.getHeight();
            vo9Var = vo9Var2;
        } else {
            this.d0 = null;
            this.e0 = 0;
        }
        if (vo9Var != null) {
            i3 = vo9Var.r();
        } else {
            i3 = 0;
        }
        boolean C = wo9Var.C();
        int i11 = this.g0;
        if (C) {
            max = Math.max(0, i11);
        } else {
            max = Math.max(0, Math.min(i11, Math.max(measuredWidth, i3)));
        }
        this.h0 = max;
        this.i0 = max;
        for (int i12 = 0; i12 < this.a0.getChildCount(); i12++) {
            pmb e = this.a0.e(i12);
            omb ombVar = e.b;
            if (ombVar instanceof vo9) {
                this.b0.add((vo9) ombVar);
                this.f0.add(new ko9(this, e));
            }
        }
        ArrayList arrayList = new ArrayList();
        vo9 vo9Var3 = this.d0;
        if (vo9Var3 != null) {
            arrayList.add(vo9Var3);
        }
        arrayList.addAll(this.b0);
        this.c0 = (iqb[]) arrayList.toArray(new iqb[0]);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return hl.M(10.0f) + rect.top + this.e0 + this.j0 + rect.bottom;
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
    public final iqb[] N() {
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
        vo9 vo9Var = this.d0;
        if (vo9Var != null) {
            vo9Var.k(this.Y);
        }
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((vo9) obj).k(this.Y);
        }
    }

    @Override
    public final void W() {
        vo9 vo9Var = this.d0;
        if (vo9Var != null) {
            vo9Var.h(this.Y);
        }
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((vo9) obj).h(this.Y);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        int i2;
        vo9 vo9Var = this.d0;
        if (vo9Var != null) {
            canvas.save();
            canvas.translate(k0(), 0.0f);
            vo9Var.d(canvas, vo9Var.T);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, this.e0);
        wo9 wo9Var = this.a;
        int i3 = wo9Var.S;
        cn3 cn3Var = wo9Var.z;
        Rect rect = this.b;
        canvas.saveLayerAlpha(-i3, 0.0f, ((wo9Var.C + wo9Var.T) - rect.left) - rect.right, this.j0, 255, 31);
        canvas.save();
        canvas.translate(-this.l0, 0.0f);
        wmb wmbVar = this.a0;
        int childCount = wmbVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            wmbVar.e(i4).a(canvas, this.Y, true);
        }
        canvas.restore();
        RectF rectF = hl.P;
        rectF.set(-wo9Var.S, 0.0f, hl.M(12.0f) + i, this.j0);
        cn3Var.r(canvas, rectF, 0, 1.0f);
        rectF.set(i2 - hl.M(12.0f), 0.0f, ((wo9Var.C + wo9Var.T) - rect.left) - rect.right, this.j0);
        cn3Var.r(canvas, rectF, 2, 1.0f);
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
        pmb pmbVar = null;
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
            vo9 vo9Var = this.d0;
            if (vo9Var != null && motionEvent.getY() < i5) {
                float k0 = k0();
                motionEvent.offsetLocation(-k0, 0.0f);
                boolean t = vo9Var.t(motionEvent);
                motionEvent.offsetLocation(k0, 0.0f);
                if (t) {
                    this.t0 = vo9Var;
                    this.u0 = k0;
                    this.v0 = 0.0f;
                    this.w0 = true;
                }
            }
            if (!this.w0) {
                float x = motionEvent.getX();
                float f = x + this.l0;
                float y = motionEvent.getY() - i5;
                wmb wmbVar = this.a0;
                int childCount = wmbVar.getChildCount();
                int i6 = 0;
                while (true) {
                    if (i6 >= childCount) {
                        break;
                    }
                    pmb e = wmbVar.e(i6);
                    if (e.b instanceof vo9) {
                        if (f >= e.p && f < i + e.k) {
                            if (y >= e.q && y < i2 + e.l) {
                                pmbVar = e;
                                break;
                            }
                        }
                    }
                    i6++;
                }
                if (pmbVar != null) {
                    this.t0 = (vo9) pmbVar.b;
                    this.u0 = pmbVar.b() - this.l0;
                    this.v0 = pmbVar.c() + i5;
                    this.t0.S.set(pmbVar.p - pmbVar.b(), pmbVar.q - pmbVar.c(), (pmbVar.p + pmbVar.k) - pmbVar.b(), (pmbVar.q + pmbVar.l) - pmbVar.c());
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
        vo9 vo9Var = this.d0;
        if (vo9Var != null) {
            vo9Var.c = (k0() + i) - vo9Var.n();
            vo9Var.d = i2;
            vo9Var.e = i3;
        }
        wmb wmbVar = this.a0;
        int childCount = wmbVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            pmb e = wmbVar.e(i4);
            omb ombVar = e.b;
            if (ombVar instanceof vo9) {
                vo9 vo9Var2 = (vo9) ombVar;
                vo9Var2.c = ((e.b() + i) - this.l0) - vo9Var2.n();
                vo9Var2.d = e.c() + this.e0 + i2;
                vo9Var2.e = i3;
            }
        }
    }

    @Override
    public final omb c(TL_iv.pageTableCell pagetablecell, int i) {
        Layout.Alignment alignment;
        if (pagetablecell == null) {
            return null;
        }
        int Q = wo9.Q(0, 14);
        TL_iv.RichText richText = pagetablecell.text;
        wo9 wo9Var = this.a;
        SpannableStringBuilder l = wo9Var.l(richText, Q);
        if (pagetablecell.align_right) {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        } else if (pagetablecell.align_center) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        } else {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        }
        vo9 vo9Var = new vo9(wo9Var, l, i, alignment);
        vo9Var.r = true;
        return vo9Var;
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
            this.m0.setStrokeWidth(hl.O(0.66f));
            Paint paint2 = new Paint();
            this.n0 = paint2;
            paint2.setStyle(style);
            this.n0.setStrokeWidth(hl.O(0.66f));
            this.o0 = new Paint();
            this.p0 = new Paint();
        }
        wo9 wo9Var = this.a;
        if (wo9Var.D()) {
            i = xrb.ll;
        } else {
            i = xrb.kl;
        }
        int v0 = xrb.v0(i, wo9Var.D);
        this.m0.setColor(v0);
        this.n0.setColor(v0);
        Paint paint3 = this.o0;
        if (wo9Var.D()) {
            i2 = xrb.jl;
        } else {
            i2 = xrb.il;
        }
        paint3.setColor(xrb.v0(i2, wo9Var.D));
        this.p0.setColor(167772160);
    }

    public final int k0() {
        vo9 vo9Var = this.d0;
        if (vo9Var == null) {
            return 0;
        }
        int i = this.i0;
        int i2 = vo9Var.h;
        int i3 = vo9Var.f;
        return Math.round(((i - (i2 - i3)) / 2.0f) - i3);
    }

    @Override
    public final void m(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        sn9.n(spannableStringBuilder, this.d0, null);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b0;
            if (i < arrayList.size()) {
                vo9 vo9Var = (vo9) arrayList.get(i);
                if (vo9Var != null && (staticLayout = vo9Var.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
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
        pmb e;
        int i3;
        wmb wmbVar;
        int i4;
        int i5;
        cn3 cn3Var;
        vo9 vo9Var;
        dm dmVar;
        dm dmVar2;
        canvas.save();
        Rect rect = this.b;
        canvas.translate(rect.left, rect.top);
        vo9 vo9Var2 = this.d0;
        if (vo9Var2 != null && (dmVar2 = vo9Var2.F) != null && !dmVar2.a.isEmpty()) {
            canvas.save();
            canvas.translate(k0(), 0.0f);
            hm.drawAnimatedEmojis(canvas, vo9Var2.b, vo9Var2.F, 0.0f, vo9Var2.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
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
                dm dmVar3 = ((vo9) arrayList.get(i6)).F;
                if (dmVar3 != null && !dmVar3.a.isEmpty()) {
                    wo9 wo9Var = this.a;
                    int i7 = wo9Var.S;
                    cn3 cn3Var2 = wo9Var.z;
                    int saveLayerAlpha = canvas.saveLayerAlpha(-i7, 0.0f, ((wo9Var.C + wo9Var.T) - rect.left) - rect.right, this.j0, 255, 31);
                    canvas.save();
                    canvas.translate(-this.l0, 0.0f);
                    wmb wmbVar2 = this.a0;
                    int childCount = wmbVar2.getChildCount();
                    int i8 = 0;
                    while (i8 < childCount) {
                        omb ombVar = wmbVar2.e(i8).b;
                        if ((ombVar instanceof vo9) && (dmVar = (vo9Var = (vo9) ombVar).F) != null && !dmVar.a.isEmpty()) {
                            canvas.save();
                            canvas.translate(e.b(), e.c());
                            wmbVar = wmbVar2;
                            i4 = childCount;
                            i5 = i8;
                            cn3Var = cn3Var2;
                            i3 = saveLayerAlpha;
                            hm.drawAnimatedEmojis(canvas, vo9Var.b, vo9Var.F, 0.0f, vo9Var.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
                            canvas.restore();
                        } else {
                            i3 = saveLayerAlpha;
                            wmbVar = wmbVar2;
                            i4 = childCount;
                            i5 = i8;
                            cn3Var = cn3Var2;
                        }
                        i8 = i5 + 1;
                        cn3Var2 = cn3Var;
                        wmbVar2 = wmbVar;
                        childCount = i4;
                        saveLayerAlpha = i3;
                    }
                    int i9 = saveLayerAlpha;
                    cn3 cn3Var3 = cn3Var2;
                    canvas.restore();
                    RectF rectF = hl.P;
                    rectF.set(-wo9Var.S, 0.0f, hl.M(12.0f) + i, this.j0);
                    cn3Var3.r(canvas, rectF, 0, 1.0f);
                    rectF.set(i2 - hl.M(12.0f), 0.0f, ((wo9Var.C + wo9Var.T) - rect.left) - rect.right, this.j0);
                    cn3Var3.r(canvas, rectF, 2, 1.0f);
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
        ko9 ko9Var;
        float f;
        int i3;
        wmb wmbVar;
        int i4;
        int i5;
        int i6;
        float f2;
        gl7 gl7Var = this.L;
        if (gl7Var != null && gl7Var.h) {
            ArrayList arrayList = this.f0;
            if (!arrayList.isEmpty() && gl7Var.d((el7) arrayList.get(0)) >= 0) {
                float c = gl7Var.c((el7) arrayList.get(0));
                float f3 = 0.0f;
                if (c <= 0.0f) {
                    return;
                }
                canvas.save();
                Rect rect = this.b;
                canvas.translate(rect.left, rect.top);
                vo9 vo9Var = this.d0;
                if (vo9Var != null) {
                    canvas.save();
                    canvas.translate(k0(), 0.0f);
                    vo9Var.d(canvas, vo9Var.T);
                    canvas.restore();
                }
                canvas.translate(0.0f, this.e0);
                wo9 wo9Var = this.a;
                int i7 = wo9Var.S;
                cn3 cn3Var = wo9Var.z;
                float f4 = 255.0f;
                int saveLayerAlpha = canvas.saveLayerAlpha(-i7, 0.0f, ((wo9Var.C + wo9Var.T) - rect.left) - rect.right, this.j0, (int) (c * 255.0f), 31);
                canvas.save();
                canvas.translate(-this.l0, 0.0f);
                wmb wmbVar2 = this.a0;
                int childCount = wmbVar2.getChildCount();
                int i8 = 0;
                int i9 = 0;
                while (i8 < childCount) {
                    float f5 = f4;
                    pmb e = wmbVar2.e(i8);
                    if (i9 < arrayList.size() && ((ko9) arrayList.get(i9)).b == e) {
                        ko9Var = (ko9) arrayList.get(i9);
                        i9++;
                    } else {
                        ko9Var = null;
                    }
                    int i10 = i9;
                    if (ko9Var == null) {
                        e.a(canvas, this.Y, true);
                    } else if (!gl7Var.i(ko9Var)) {
                        e.a(canvas, this.Y, false);
                    } else {
                        if (gl7Var.g(ko9Var)) {
                            e.a(canvas, this.Y, false);
                            if (e.b instanceof vo9) {
                                canvas.save();
                                f = f3;
                                canvas.translate(e.b(), e.c());
                                vo9 vo9Var2 = (vo9) e.b;
                                if (gl7Var.g(ko9Var)) {
                                    i6 = gl7Var.e;
                                } else {
                                    i6 = -1;
                                }
                                if (gl7Var.g(ko9Var)) {
                                    f2 = gl7Var.f;
                                } else {
                                    f2 = f;
                                }
                                vo9Var2.m(canvas, i6, f2);
                                canvas.restore();
                            } else {
                                f = f3;
                            }
                        } else {
                            f = f3;
                            float c2 = gl7Var.c(ko9Var);
                            if (c2 >= 1.0f) {
                                e.a(canvas, this.Y, true);
                            } else {
                                if (c2 > f && e.b != null) {
                                    e.a(canvas, this.Y, false);
                                    canvas.save();
                                    canvas.translate(e.b(), e.c());
                                    wmbVar = wmbVar2;
                                    i5 = i8;
                                    i3 = saveLayerAlpha;
                                    i4 = childCount;
                                    int saveLayerAlpha2 = canvas.saveLayerAlpha(0.0f, 0.0f, e.k, e.l, (int) (c2 * f5), 31);
                                    e.b.d(canvas, this.Y);
                                    canvas.restoreToCount(saveLayerAlpha2);
                                    canvas.restore();
                                } else {
                                    i3 = saveLayerAlpha;
                                    wmbVar = wmbVar2;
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
                                wmbVar2 = wmbVar;
                            }
                        }
                        i3 = saveLayerAlpha;
                        wmbVar = wmbVar2;
                        i4 = childCount;
                        i5 = i8;
                        i8 = i5 + 1;
                        saveLayerAlpha = i3;
                        f4 = f5;
                        i9 = i10;
                        f3 = f;
                        childCount = i4;
                        wmbVar2 = wmbVar;
                    }
                    wmbVar = wmbVar2;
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
                    wmbVar2 = wmbVar;
                }
                float f6 = f3;
                int i11 = saveLayerAlpha;
                canvas.restore();
                RectF rectF = hl.P;
                rectF.set(-wo9Var.S, f6, hl.M(12.0f) + i, this.j0);
                cn3Var.r(canvas, rectF, 0, 1.0f);
                rectF.set(i2 - hl.M(12.0f), 0.0f, ((wo9Var.C + wo9Var.T) - rect.left) - rect.right, this.j0);
                cn3Var.r(canvas, rectF, 2, 1.0f);
                canvas.restoreToCount(i11);
                canvas.restore();
                return;
            }
        }
        r(canvas);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, kn9 kn9Var) {
        pmb e;
        vo9 vo9Var;
        Rect rect = this.b;
        vo9 vo9Var2 = this.d0;
        if (vo9Var2 != null && vo9Var2.o(characterStyle, kn9Var)) {
            kn9Var.e = (k0() + rect.left) - vo9Var2.n();
            kn9Var.f = i + rect.top;
            return true;
        }
        wmb wmbVar = this.a0;
        int childCount = wmbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            omb ombVar = wmbVar.e(i2).b;
            if (ombVar instanceof vo9) {
                if (((vo9) ombVar).o(characterStyle, kn9Var)) {
                    kn9Var.e = ((e.b() + rect.left) - this.l0) - vo9Var.n();
                    kn9Var.f = e.c() + i + rect.top + this.e0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void j(omb ombVar, int i) {
    }
}
