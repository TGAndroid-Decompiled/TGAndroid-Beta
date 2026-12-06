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
public final class vr9 extends cr9 implements qqb {
    public VelocityTracker A0;
    public OverScroller B0;
    public final q97 C0;
    public final TL_iv.pageBlockTable Z;
    public final rqb a0;
    public final ArrayList b0;
    public final dub[] c0;
    public final fs9 d0;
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
    public fs9 t0;
    public float u0;
    public float v0;
    public boolean w0;
    public int x0;
    public int y0;
    public int z0;

    public vr9(gs9 gs9Var, Rect rect, int i, TL_iv.pageBlockTable pageblocktable) {
        super(gs9Var, rect, i);
        float f;
        int i2;
        int i3;
        int max;
        this.b0 = new ArrayList();
        this.f0 = new ArrayList();
        this.C0 = new q97(this, (byte) 22);
        Rect rect2 = this.b;
        rect2.top = ul.M(10.0f) + rect2.top;
        this.Z = pageblocktable;
        this.g0 = this.c;
        fs9 fs9Var = null;
        rqb rqbVar = new rqb(a.b, this, null);
        this.a0 = rqbVar;
        rqbVar.setOrientation(0);
        rqbVar.setRowOrderPreserved(true);
        rqbVar.setDrawLines(pageblocktable.bordered);
        rqbVar.setStriped(pageblocktable.striped);
        rqbVar.setRtl(gs9Var.H());
        rqbVar.setFillWidth(false);
        rqbVar.setBalancedColumns(true);
        if (pageblocktable.compact) {
            int M = ul.M(5.0f);
            int M2 = ul.M(5.0f);
            int M3 = ul.M(5.0f);
            if (rqbVar.w != M || rqbVar.r != M2 || rqbVar.s != M3) {
                rqbVar.w = M;
                rqbVar.r = M2;
                rqbVar.s = M3;
                rqbVar.requestLayout();
            }
        }
        if (pageblocktable.compact) {
            f = 18.0f;
        } else {
            f = 36.0f;
        }
        rqbVar.setMinimumCellHeight(ul.M(f));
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
                rqb rqbVar2 = this.a0;
                if (richText != null) {
                    rqbVar2.c(pagetablecell, i7, i6, i9);
                } else {
                    rqbVar2.b(i7, i6, i9, i10);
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
        if (richText2 != null && !(richText2 instanceof TL_iv.textEmpty) && !TextUtils.isEmpty(gs9.w(richText2))) {
            fs9 fs9Var2 = new fs9(gs9Var, gs9Var.l(pageblocktable.title, gs9.Q(0, 15)), this.g0, Layout.Alignment.ALIGN_CENTER);
            this.d0 = fs9Var2;
            fs9Var2.r = true;
            this.e0 = ul.M(9.0f) + fs9Var2.b.getHeight();
            fs9Var = fs9Var2;
        } else {
            this.d0 = null;
            this.e0 = 0;
        }
        if (fs9Var != null) {
            i3 = fs9Var.r();
        } else {
            i3 = 0;
        }
        boolean C = gs9Var.C();
        int i11 = this.g0;
        if (C) {
            max = Math.max(0, i11);
        } else {
            max = Math.max(0, Math.min(i11, Math.max(measuredWidth, i3)));
        }
        this.h0 = max;
        this.i0 = max;
        for (int i12 = 0; i12 < this.a0.getChildCount(); i12++) {
            kqb e = this.a0.e(i12);
            jqb jqbVar = e.b;
            if (jqbVar instanceof fs9) {
                this.b0.add((fs9) jqbVar);
                this.f0.add(new ur9(this, e));
            }
        }
        ArrayList arrayList = new ArrayList();
        fs9 fs9Var3 = this.d0;
        if (fs9Var3 != null) {
            arrayList.add(fs9Var3);
        }
        arrayList.addAll(this.b0);
        this.c0 = (dub[]) arrayList.toArray(new dub[0]);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return ul.M(10.0f) + rect.top + this.e0 + this.j0 + rect.bottom;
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
    public final dub[] M() {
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
        fs9 fs9Var = this.d0;
        if (fs9Var != null) {
            fs9Var.k(this.Y);
        }
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((fs9) obj).k(this.Y);
        }
    }

    @Override
    public final void W() {
        fs9 fs9Var = this.d0;
        if (fs9Var != null) {
            fs9Var.h(this.Y);
        }
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((fs9) obj).h(this.Y);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        int i2;
        fs9 fs9Var = this.d0;
        if (fs9Var != null) {
            canvas.save();
            canvas.translate(k0(), 0.0f);
            fs9Var.d(canvas, fs9Var.T);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, this.e0);
        gs9 gs9Var = this.a;
        int i3 = gs9Var.S;
        uo3 uo3Var = gs9Var.z;
        Rect rect = this.b;
        canvas.saveLayerAlpha(-i3, 0.0f, ((gs9Var.C + gs9Var.T) - rect.left) - rect.right, this.j0, 255, 31);
        canvas.save();
        canvas.translate(-this.l0, 0.0f);
        rqb rqbVar = this.a0;
        int childCount = rqbVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            rqbVar.e(i4).a(canvas, this.Y, true);
        }
        canvas.restore();
        RectF rectF = ul.P;
        rectF.set(-gs9Var.S, 0.0f, ul.M(12.0f) + i, this.j0);
        uo3Var.r(canvas, rectF, 0, 1.0f);
        rectF.set(i2 - ul.M(12.0f), 0.0f, ((gs9Var.C + gs9Var.T) - rect.left) - rect.right, this.j0);
        uo3Var.r(canvas, rectF, 2, 1.0f);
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
        kqb kqbVar = null;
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
            fs9 fs9Var = this.d0;
            if (fs9Var != null && motionEvent.getY() < i5) {
                float k0 = k0();
                motionEvent.offsetLocation(-k0, 0.0f);
                boolean t = fs9Var.t(motionEvent);
                motionEvent.offsetLocation(k0, 0.0f);
                if (t) {
                    this.t0 = fs9Var;
                    this.u0 = k0;
                    this.v0 = 0.0f;
                    this.w0 = true;
                }
            }
            if (!this.w0) {
                float x = motionEvent.getX();
                float f = x + this.l0;
                float y = motionEvent.getY() - i5;
                rqb rqbVar = this.a0;
                int childCount = rqbVar.getChildCount();
                int i6 = 0;
                while (true) {
                    if (i6 >= childCount) {
                        break;
                    }
                    kqb e = rqbVar.e(i6);
                    if (e.b instanceof fs9) {
                        if (f >= e.p && f < i + e.k) {
                            if (y >= e.q && y < i2 + e.l) {
                                kqbVar = e;
                                break;
                            }
                        }
                    }
                    i6++;
                }
                if (kqbVar != null) {
                    this.t0 = (fs9) kqbVar.b;
                    this.u0 = kqbVar.b() - this.l0;
                    this.v0 = kqbVar.c() + i5;
                    this.t0.S.set(kqbVar.p - kqbVar.b(), kqbVar.q - kqbVar.c(), (kqbVar.p + kqbVar.k) - kqbVar.b(), (kqbVar.q + kqbVar.l) - kqbVar.c());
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
        fs9 fs9Var = this.d0;
        if (fs9Var != null) {
            fs9Var.c = (k0() + i) - fs9Var.n();
            fs9Var.d = i2;
            fs9Var.e = i3;
        }
        rqb rqbVar = this.a0;
        int childCount = rqbVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            kqb e = rqbVar.e(i4);
            jqb jqbVar = e.b;
            if (jqbVar instanceof fs9) {
                fs9 fs9Var2 = (fs9) jqbVar;
                fs9Var2.c = ((e.b() + i) - this.l0) - fs9Var2.n();
                fs9Var2.d = e.c() + this.e0 + i2;
                fs9Var2.e = i3;
            }
        }
    }

    @Override
    public final jqb c(TL_iv.pageTableCell pagetablecell, int i) {
        Layout.Alignment alignment;
        if (pagetablecell == null) {
            return null;
        }
        int Q = gs9.Q(0, 14);
        TL_iv.RichText richText = pagetablecell.text;
        gs9 gs9Var = this.a;
        SpannableStringBuilder l = gs9Var.l(richText, Q);
        if (pagetablecell.align_right) {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        } else if (pagetablecell.align_center) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        } else {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        }
        fs9 fs9Var = new fs9(gs9Var, l, i, alignment);
        fs9Var.r = true;
        return fs9Var;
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
            this.m0.setStrokeWidth(ul.O(0.66f));
            Paint paint2 = new Paint();
            this.n0 = paint2;
            paint2.setStyle(style);
            this.n0.setStrokeWidth(ul.O(0.66f));
            this.o0 = new Paint();
            this.p0 = new Paint();
        }
        gs9 gs9Var = this.a;
        if (gs9Var.D()) {
            i = svb.jl;
        } else {
            i = svb.il;
        }
        int w0 = svb.w0(i, gs9Var.D);
        this.m0.setColor(w0);
        this.n0.setColor(w0);
        Paint paint3 = this.o0;
        if (gs9Var.D()) {
            i2 = svb.hl;
        } else {
            i2 = svb.gl;
        }
        paint3.setColor(svb.w0(i2, gs9Var.D));
        this.p0.setColor(167772160);
    }

    public final int k0() {
        fs9 fs9Var = this.d0;
        if (fs9Var == null) {
            return 0;
        }
        int i = this.i0;
        int i2 = fs9Var.h;
        int i3 = fs9Var.f;
        return Math.round(((i - (i2 - i3)) / 2.0f) - i3);
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        cr9.n(spannableStringBuilder, this.d0, null);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b0;
            if (i < arrayList.size()) {
                fs9 fs9Var = (fs9) arrayList.get(i);
                if (fs9Var != null && (staticLayout = fs9Var.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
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
        kqb e;
        int i3;
        rqb rqbVar;
        int i4;
        int i5;
        uo3 uo3Var;
        fs9 fs9Var;
        qm qmVar;
        qm qmVar2;
        canvas.save();
        Rect rect = this.b;
        canvas.translate(rect.left, rect.top);
        fs9 fs9Var2 = this.d0;
        if (fs9Var2 != null && (qmVar2 = fs9Var2.F) != null && !qmVar2.a.isEmpty()) {
            canvas.save();
            canvas.translate(k0(), 0.0f);
            um.drawAnimatedEmojis(canvas, fs9Var2.b, fs9Var2.F, 0.0f, fs9Var2.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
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
                qm qmVar3 = ((fs9) arrayList.get(i6)).F;
                if (qmVar3 != null && !qmVar3.a.isEmpty()) {
                    gs9 gs9Var = this.a;
                    int i7 = gs9Var.S;
                    uo3 uo3Var2 = gs9Var.z;
                    int saveLayerAlpha = canvas.saveLayerAlpha(-i7, 0.0f, ((gs9Var.C + gs9Var.T) - rect.left) - rect.right, this.j0, 255, 31);
                    canvas.save();
                    canvas.translate(-this.l0, 0.0f);
                    rqb rqbVar2 = this.a0;
                    int childCount = rqbVar2.getChildCount();
                    int i8 = 0;
                    while (i8 < childCount) {
                        jqb jqbVar = rqbVar2.e(i8).b;
                        if ((jqbVar instanceof fs9) && (qmVar = (fs9Var = (fs9) jqbVar).F) != null && !qmVar.a.isEmpty()) {
                            canvas.save();
                            canvas.translate(e.b(), e.c());
                            rqbVar = rqbVar2;
                            i4 = childCount;
                            i5 = i8;
                            uo3Var = uo3Var2;
                            i3 = saveLayerAlpha;
                            um.drawAnimatedEmojis(canvas, fs9Var.b, fs9Var.F, 0.0f, fs9Var.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
                            canvas.restore();
                        } else {
                            i3 = saveLayerAlpha;
                            rqbVar = rqbVar2;
                            i4 = childCount;
                            i5 = i8;
                            uo3Var = uo3Var2;
                        }
                        i8 = i5 + 1;
                        uo3Var2 = uo3Var;
                        rqbVar2 = rqbVar;
                        childCount = i4;
                        saveLayerAlpha = i3;
                    }
                    int i9 = saveLayerAlpha;
                    uo3 uo3Var3 = uo3Var2;
                    canvas.restore();
                    RectF rectF = ul.P;
                    rectF.set(-gs9Var.S, 0.0f, ul.M(12.0f) + i, this.j0);
                    uo3Var3.r(canvas, rectF, 0, 1.0f);
                    rectF.set(i2 - ul.M(12.0f), 0.0f, ((gs9Var.C + gs9Var.T) - rect.left) - rect.right, this.j0);
                    uo3Var3.r(canvas, rectF, 2, 1.0f);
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
        ur9 ur9Var;
        float f;
        int i3;
        rqb rqbVar;
        int i4;
        int i5;
        int i6;
        float f2;
        nn7 nn7Var = this.L;
        if (nn7Var != null && nn7Var.h) {
            ArrayList arrayList = this.f0;
            if (!arrayList.isEmpty() && nn7Var.d((ln7) arrayList.get(0)) >= 0) {
                float c = nn7Var.c((ln7) arrayList.get(0));
                float f3 = 0.0f;
                if (c <= 0.0f) {
                    return;
                }
                canvas.save();
                Rect rect = this.b;
                canvas.translate(rect.left, rect.top);
                fs9 fs9Var = this.d0;
                if (fs9Var != null) {
                    canvas.save();
                    canvas.translate(k0(), 0.0f);
                    fs9Var.d(canvas, fs9Var.T);
                    canvas.restore();
                }
                canvas.translate(0.0f, this.e0);
                gs9 gs9Var = this.a;
                int i7 = gs9Var.S;
                uo3 uo3Var = gs9Var.z;
                float f4 = 255.0f;
                int saveLayerAlpha = canvas.saveLayerAlpha(-i7, 0.0f, ((gs9Var.C + gs9Var.T) - rect.left) - rect.right, this.j0, (int) (c * 255.0f), 31);
                canvas.save();
                canvas.translate(-this.l0, 0.0f);
                rqb rqbVar2 = this.a0;
                int childCount = rqbVar2.getChildCount();
                int i8 = 0;
                int i9 = 0;
                while (i8 < childCount) {
                    float f5 = f4;
                    kqb e = rqbVar2.e(i8);
                    if (i9 < arrayList.size() && ((ur9) arrayList.get(i9)).b == e) {
                        ur9Var = (ur9) arrayList.get(i9);
                        i9++;
                    } else {
                        ur9Var = null;
                    }
                    int i10 = i9;
                    if (ur9Var == null) {
                        e.a(canvas, this.Y, true);
                    } else if (!nn7Var.i(ur9Var)) {
                        e.a(canvas, this.Y, false);
                    } else {
                        if (nn7Var.g(ur9Var)) {
                            e.a(canvas, this.Y, false);
                            if (e.b instanceof fs9) {
                                canvas.save();
                                f = f3;
                                canvas.translate(e.b(), e.c());
                                fs9 fs9Var2 = (fs9) e.b;
                                if (nn7Var.g(ur9Var)) {
                                    i6 = nn7Var.e;
                                } else {
                                    i6 = -1;
                                }
                                if (nn7Var.g(ur9Var)) {
                                    f2 = nn7Var.f;
                                } else {
                                    f2 = f;
                                }
                                fs9Var2.m(canvas, i6, f2);
                                canvas.restore();
                            } else {
                                f = f3;
                            }
                        } else {
                            f = f3;
                            float c2 = nn7Var.c(ur9Var);
                            if (c2 >= 1.0f) {
                                e.a(canvas, this.Y, true);
                            } else {
                                if (c2 > f && e.b != null) {
                                    e.a(canvas, this.Y, false);
                                    canvas.save();
                                    canvas.translate(e.b(), e.c());
                                    rqbVar = rqbVar2;
                                    i5 = i8;
                                    i3 = saveLayerAlpha;
                                    i4 = childCount;
                                    int saveLayerAlpha2 = canvas.saveLayerAlpha(0.0f, 0.0f, e.k, e.l, (int) (c2 * f5), 31);
                                    e.b.d(canvas, this.Y);
                                    canvas.restoreToCount(saveLayerAlpha2);
                                    canvas.restore();
                                } else {
                                    i3 = saveLayerAlpha;
                                    rqbVar = rqbVar2;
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
                                rqbVar2 = rqbVar;
                            }
                        }
                        i3 = saveLayerAlpha;
                        rqbVar = rqbVar2;
                        i4 = childCount;
                        i5 = i8;
                        i8 = i5 + 1;
                        saveLayerAlpha = i3;
                        f4 = f5;
                        i9 = i10;
                        f3 = f;
                        childCount = i4;
                        rqbVar2 = rqbVar;
                    }
                    rqbVar = rqbVar2;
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
                    rqbVar2 = rqbVar;
                }
                float f6 = f3;
                int i11 = saveLayerAlpha;
                canvas.restore();
                RectF rectF = ul.P;
                rectF.set(-gs9Var.S, f6, ul.M(12.0f) + i, this.j0);
                uo3Var.r(canvas, rectF, 0, 1.0f);
                rectF.set(i2 - ul.M(12.0f), 0.0f, ((gs9Var.C + gs9Var.T) - rect.left) - rect.right, this.j0);
                uo3Var.r(canvas, rectF, 2, 1.0f);
                canvas.restoreToCount(i11);
                canvas.restore();
                return;
            }
        }
        r(canvas);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, uq9 uq9Var) {
        kqb e;
        fs9 fs9Var;
        Rect rect = this.b;
        fs9 fs9Var2 = this.d0;
        if (fs9Var2 != null && fs9Var2.o(characterStyle, uq9Var)) {
            uq9Var.e = (k0() + rect.left) - fs9Var2.n();
            uq9Var.f = i + rect.top;
            return true;
        }
        rqb rqbVar = this.a0;
        int childCount = rqbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            jqb jqbVar = rqbVar.e(i2).b;
            if (jqbVar instanceof fs9) {
                if (((fs9) jqbVar).o(characterStyle, uq9Var)) {
                    uq9Var.e = ((e.b() + rect.left) - this.l0) - fs9Var.n();
                    uq9Var.f = e.c() + i + rect.top + this.e0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void k(jqb jqbVar, int i) {
    }
}
