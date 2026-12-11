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
public final class js9 extends qr9 implements irb {
    public VelocityTracker A0;
    public OverScroller B0;
    public final ic7 C0;
    public final TL_iv.pageBlockTable Z;
    public final jrb a0;
    public final ArrayList b0;
    public final vub[] c0;
    public final ts9 d0;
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
    public ts9 t0;
    public float u0;
    public float v0;
    public boolean w0;
    public int x0;
    public int y0;
    public int z0;

    public js9(us9 us9Var, Rect rect, int i, TL_iv.pageBlockTable pageblocktable) {
        super(us9Var, rect, i);
        float f;
        int i2;
        int i3;
        int max;
        this.b0 = new ArrayList();
        this.f0 = new ArrayList();
        this.C0 = new ic7(this, (byte) 21);
        Rect rect2 = this.b;
        rect2.top = am.M(10.0f) + rect2.top;
        this.Z = pageblocktable;
        this.g0 = this.c;
        ts9 ts9Var = null;
        jrb jrbVar = new jrb(a.b, this, null);
        this.a0 = jrbVar;
        jrbVar.setOrientation(0);
        jrbVar.setRowOrderPreserved(true);
        jrbVar.setDrawLines(pageblocktable.bordered);
        jrbVar.setStriped(pageblocktable.striped);
        jrbVar.setRtl(us9Var.H());
        jrbVar.setFillWidth(false);
        jrbVar.setBalancedColumns(true);
        if (pageblocktable.compact) {
            int M = am.M(5.0f);
            int M2 = am.M(5.0f);
            int M3 = am.M(5.0f);
            if (jrbVar.w != M || jrbVar.r != M2 || jrbVar.s != M3) {
                jrbVar.w = M;
                jrbVar.r = M2;
                jrbVar.s = M3;
                jrbVar.requestLayout();
            }
        }
        if (pageblocktable.compact) {
            f = 18.0f;
        } else {
            f = 36.0f;
        }
        jrbVar.setMinimumCellHeight(am.M(f));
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
                jrb jrbVar2 = this.a0;
                if (richText != null) {
                    jrbVar2.c(pagetablecell, i7, i6, i9);
                } else {
                    jrbVar2.b(i7, i6, i9, i10);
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
        if (richText2 != null && !(richText2 instanceof TL_iv.textEmpty) && !TextUtils.isEmpty(us9.w(richText2))) {
            ts9 ts9Var2 = new ts9(us9Var, us9Var.l(pageblocktable.title, us9.Q(0, 15)), this.g0, Layout.Alignment.ALIGN_CENTER);
            this.d0 = ts9Var2;
            ts9Var2.r = true;
            this.e0 = am.M(9.0f) + ts9Var2.b.getHeight();
            ts9Var = ts9Var2;
        } else {
            this.d0 = null;
            this.e0 = 0;
        }
        if (ts9Var != null) {
            i3 = ts9Var.r();
        } else {
            i3 = 0;
        }
        boolean C = us9Var.C();
        int i11 = this.g0;
        if (C) {
            max = Math.max(0, i11);
        } else {
            max = Math.max(0, Math.min(i11, Math.max(measuredWidth, i3)));
        }
        this.h0 = max;
        this.i0 = max;
        for (int i12 = 0; i12 < this.a0.getChildCount(); i12++) {
            crb e = this.a0.e(i12);
            brb brbVar = e.b;
            if (brbVar instanceof ts9) {
                this.b0.add((ts9) brbVar);
                this.f0.add(new is9(this, e));
            }
        }
        ArrayList arrayList = new ArrayList();
        ts9 ts9Var3 = this.d0;
        if (ts9Var3 != null) {
            arrayList.add(ts9Var3);
        }
        arrayList.addAll(this.b0);
        this.c0 = (vub[]) arrayList.toArray(new vub[0]);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return am.M(10.0f) + rect.top + this.e0 + this.j0 + rect.bottom;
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
    public final vub[] M() {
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
        ts9 ts9Var = this.d0;
        if (ts9Var != null) {
            ts9Var.k(this.Y);
        }
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ts9) obj).k(this.Y);
        }
    }

    @Override
    public final void W() {
        ts9 ts9Var = this.d0;
        if (ts9Var != null) {
            ts9Var.h(this.Y);
        }
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ts9) obj).h(this.Y);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        int i2;
        ts9 ts9Var = this.d0;
        if (ts9Var != null) {
            canvas.save();
            canvas.translate(k0(), 0.0f);
            ts9Var.d(canvas, ts9Var.T);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, this.e0);
        us9 us9Var = this.a;
        int i3 = us9Var.S;
        wo3 wo3Var = us9Var.z;
        Rect rect = this.b;
        canvas.saveLayerAlpha(-i3, 0.0f, ((us9Var.C + us9Var.T) - rect.left) - rect.right, this.j0, 255, 31);
        canvas.save();
        canvas.translate(-this.l0, 0.0f);
        jrb jrbVar = this.a0;
        int childCount = jrbVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            jrbVar.e(i4).a(canvas, this.Y, true);
        }
        canvas.restore();
        RectF rectF = am.P;
        rectF.set(-us9Var.S, 0.0f, am.M(12.0f) + i, this.j0);
        wo3Var.r(canvas, rectF, 0, 1.0f);
        rectF.set(i2 - am.M(12.0f), 0.0f, ((us9Var.C + us9Var.T) - rect.left) - rect.right, this.j0);
        wo3Var.r(canvas, rectF, 2, 1.0f);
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
        crb crbVar = null;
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
            ts9 ts9Var = this.d0;
            if (ts9Var != null && motionEvent.getY() < i5) {
                float k0 = k0();
                motionEvent.offsetLocation(-k0, 0.0f);
                boolean t = ts9Var.t(motionEvent);
                motionEvent.offsetLocation(k0, 0.0f);
                if (t) {
                    this.t0 = ts9Var;
                    this.u0 = k0;
                    this.v0 = 0.0f;
                    this.w0 = true;
                }
            }
            if (!this.w0) {
                float x = motionEvent.getX();
                float f = x + this.l0;
                float y = motionEvent.getY() - i5;
                jrb jrbVar = this.a0;
                int childCount = jrbVar.getChildCount();
                int i6 = 0;
                while (true) {
                    if (i6 >= childCount) {
                        break;
                    }
                    crb e = jrbVar.e(i6);
                    if (e.b instanceof ts9) {
                        if (f >= e.p && f < i + e.k) {
                            if (y >= e.q && y < i2 + e.l) {
                                crbVar = e;
                                break;
                            }
                        }
                    }
                    i6++;
                }
                if (crbVar != null) {
                    this.t0 = (ts9) crbVar.b;
                    this.u0 = crbVar.b() - this.l0;
                    this.v0 = crbVar.c() + i5;
                    this.t0.S.set(crbVar.p - crbVar.b(), crbVar.q - crbVar.c(), (crbVar.p + crbVar.k) - crbVar.b(), (crbVar.q + crbVar.l) - crbVar.c());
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
        ts9 ts9Var = this.d0;
        if (ts9Var != null) {
            ts9Var.c = (k0() + i) - ts9Var.n();
            ts9Var.d = i2;
            ts9Var.e = i3;
        }
        jrb jrbVar = this.a0;
        int childCount = jrbVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            crb e = jrbVar.e(i4);
            brb brbVar = e.b;
            if (brbVar instanceof ts9) {
                ts9 ts9Var2 = (ts9) brbVar;
                ts9Var2.c = ((e.b() + i) - this.l0) - ts9Var2.n();
                ts9Var2.d = e.c() + this.e0 + i2;
                ts9Var2.e = i3;
            }
        }
    }

    @Override
    public final brb c(TL_iv.pageTableCell pagetablecell, int i) {
        Layout.Alignment alignment;
        if (pagetablecell == null) {
            return null;
        }
        int Q = us9.Q(0, 14);
        TL_iv.RichText richText = pagetablecell.text;
        us9 us9Var = this.a;
        SpannableStringBuilder l = us9Var.l(richText, Q);
        if (pagetablecell.align_right) {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        } else if (pagetablecell.align_center) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        } else {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        }
        ts9 ts9Var = new ts9(us9Var, l, i, alignment);
        ts9Var.r = true;
        return ts9Var;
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
            this.m0.setStrokeWidth(am.O(0.66f));
            Paint paint2 = new Paint();
            this.n0 = paint2;
            paint2.setStyle(style);
            this.n0.setStrokeWidth(am.O(0.66f));
            this.o0 = new Paint();
            this.p0 = new Paint();
        }
        us9 us9Var = this.a;
        if (us9Var.D()) {
            i = jwb.jl;
        } else {
            i = jwb.il;
        }
        int w0 = jwb.w0(i, us9Var.D);
        this.m0.setColor(w0);
        this.n0.setColor(w0);
        Paint paint3 = this.o0;
        if (us9Var.D()) {
            i2 = jwb.hl;
        } else {
            i2 = jwb.gl;
        }
        paint3.setColor(jwb.w0(i2, us9Var.D));
        this.p0.setColor(167772160);
    }

    public final int k0() {
        ts9 ts9Var = this.d0;
        if (ts9Var == null) {
            return 0;
        }
        int i = this.i0;
        int i2 = ts9Var.h;
        int i3 = ts9Var.f;
        return Math.round(((i - (i2 - i3)) / 2.0f) - i3);
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        qr9.n(spannableStringBuilder, this.d0, null);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b0;
            if (i < arrayList.size()) {
                ts9 ts9Var = (ts9) arrayList.get(i);
                if (ts9Var != null && (staticLayout = ts9Var.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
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
        crb e;
        int i3;
        jrb jrbVar;
        int i4;
        int i5;
        wo3 wo3Var;
        ts9 ts9Var;
        wm wmVar;
        wm wmVar2;
        canvas.save();
        Rect rect = this.b;
        canvas.translate(rect.left, rect.top);
        ts9 ts9Var2 = this.d0;
        if (ts9Var2 != null && (wmVar2 = ts9Var2.F) != null && !wmVar2.a.isEmpty()) {
            canvas.save();
            canvas.translate(k0(), 0.0f);
            an.drawAnimatedEmojis(canvas, ts9Var2.b, ts9Var2.F, 0.0f, ts9Var2.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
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
                wm wmVar3 = ((ts9) arrayList.get(i6)).F;
                if (wmVar3 != null && !wmVar3.a.isEmpty()) {
                    us9 us9Var = this.a;
                    int i7 = us9Var.S;
                    wo3 wo3Var2 = us9Var.z;
                    int saveLayerAlpha = canvas.saveLayerAlpha(-i7, 0.0f, ((us9Var.C + us9Var.T) - rect.left) - rect.right, this.j0, 255, 31);
                    canvas.save();
                    canvas.translate(-this.l0, 0.0f);
                    jrb jrbVar2 = this.a0;
                    int childCount = jrbVar2.getChildCount();
                    int i8 = 0;
                    while (i8 < childCount) {
                        brb brbVar = jrbVar2.e(i8).b;
                        if ((brbVar instanceof ts9) && (wmVar = (ts9Var = (ts9) brbVar).F) != null && !wmVar.a.isEmpty()) {
                            canvas.save();
                            canvas.translate(e.b(), e.c());
                            jrbVar = jrbVar2;
                            i4 = childCount;
                            i5 = i8;
                            wo3Var = wo3Var2;
                            i3 = saveLayerAlpha;
                            an.drawAnimatedEmojis(canvas, ts9Var.b, ts9Var.F, 0.0f, ts9Var.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
                            canvas.restore();
                        } else {
                            i3 = saveLayerAlpha;
                            jrbVar = jrbVar2;
                            i4 = childCount;
                            i5 = i8;
                            wo3Var = wo3Var2;
                        }
                        i8 = i5 + 1;
                        wo3Var2 = wo3Var;
                        jrbVar2 = jrbVar;
                        childCount = i4;
                        saveLayerAlpha = i3;
                    }
                    int i9 = saveLayerAlpha;
                    wo3 wo3Var3 = wo3Var2;
                    canvas.restore();
                    RectF rectF = am.P;
                    rectF.set(-us9Var.S, 0.0f, am.M(12.0f) + i, this.j0);
                    wo3Var3.r(canvas, rectF, 0, 1.0f);
                    rectF.set(i2 - am.M(12.0f), 0.0f, ((us9Var.C + us9Var.T) - rect.left) - rect.right, this.j0);
                    wo3Var3.r(canvas, rectF, 2, 1.0f);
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
        is9 is9Var;
        float f;
        int i3;
        jrb jrbVar;
        int i4;
        int i5;
        int i6;
        float f2;
        ho7 ho7Var = this.L;
        if (ho7Var != null && ho7Var.h) {
            ArrayList arrayList = this.f0;
            if (!arrayList.isEmpty() && ho7Var.d((fo7) arrayList.get(0)) >= 0) {
                float c = ho7Var.c((fo7) arrayList.get(0));
                float f3 = 0.0f;
                if (c <= 0.0f) {
                    return;
                }
                canvas.save();
                Rect rect = this.b;
                canvas.translate(rect.left, rect.top);
                ts9 ts9Var = this.d0;
                if (ts9Var != null) {
                    canvas.save();
                    canvas.translate(k0(), 0.0f);
                    ts9Var.d(canvas, ts9Var.T);
                    canvas.restore();
                }
                canvas.translate(0.0f, this.e0);
                us9 us9Var = this.a;
                int i7 = us9Var.S;
                wo3 wo3Var = us9Var.z;
                float f4 = 255.0f;
                int saveLayerAlpha = canvas.saveLayerAlpha(-i7, 0.0f, ((us9Var.C + us9Var.T) - rect.left) - rect.right, this.j0, (int) (c * 255.0f), 31);
                canvas.save();
                canvas.translate(-this.l0, 0.0f);
                jrb jrbVar2 = this.a0;
                int childCount = jrbVar2.getChildCount();
                int i8 = 0;
                int i9 = 0;
                while (i8 < childCount) {
                    float f5 = f4;
                    crb e = jrbVar2.e(i8);
                    if (i9 < arrayList.size() && ((is9) arrayList.get(i9)).b == e) {
                        is9Var = (is9) arrayList.get(i9);
                        i9++;
                    } else {
                        is9Var = null;
                    }
                    int i10 = i9;
                    if (is9Var == null) {
                        e.a(canvas, this.Y, true);
                    } else if (!ho7Var.i(is9Var)) {
                        e.a(canvas, this.Y, false);
                    } else {
                        if (ho7Var.g(is9Var)) {
                            e.a(canvas, this.Y, false);
                            if (e.b instanceof ts9) {
                                canvas.save();
                                f = f3;
                                canvas.translate(e.b(), e.c());
                                ts9 ts9Var2 = (ts9) e.b;
                                if (ho7Var.g(is9Var)) {
                                    i6 = ho7Var.e;
                                } else {
                                    i6 = -1;
                                }
                                if (ho7Var.g(is9Var)) {
                                    f2 = ho7Var.f;
                                } else {
                                    f2 = f;
                                }
                                ts9Var2.m(canvas, i6, f2);
                                canvas.restore();
                            } else {
                                f = f3;
                            }
                        } else {
                            f = f3;
                            float c2 = ho7Var.c(is9Var);
                            if (c2 >= 1.0f) {
                                e.a(canvas, this.Y, true);
                            } else {
                                if (c2 > f && e.b != null) {
                                    e.a(canvas, this.Y, false);
                                    canvas.save();
                                    canvas.translate(e.b(), e.c());
                                    jrbVar = jrbVar2;
                                    i5 = i8;
                                    i3 = saveLayerAlpha;
                                    i4 = childCount;
                                    int saveLayerAlpha2 = canvas.saveLayerAlpha(0.0f, 0.0f, e.k, e.l, (int) (c2 * f5), 31);
                                    e.b.d(canvas, this.Y);
                                    canvas.restoreToCount(saveLayerAlpha2);
                                    canvas.restore();
                                } else {
                                    i3 = saveLayerAlpha;
                                    jrbVar = jrbVar2;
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
                                jrbVar2 = jrbVar;
                            }
                        }
                        i3 = saveLayerAlpha;
                        jrbVar = jrbVar2;
                        i4 = childCount;
                        i5 = i8;
                        i8 = i5 + 1;
                        saveLayerAlpha = i3;
                        f4 = f5;
                        i9 = i10;
                        f3 = f;
                        childCount = i4;
                        jrbVar2 = jrbVar;
                    }
                    jrbVar = jrbVar2;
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
                    jrbVar2 = jrbVar;
                }
                float f6 = f3;
                int i11 = saveLayerAlpha;
                canvas.restore();
                RectF rectF = am.P;
                rectF.set(-us9Var.S, f6, am.M(12.0f) + i, this.j0);
                wo3Var.r(canvas, rectF, 0, 1.0f);
                rectF.set(i2 - am.M(12.0f), 0.0f, ((us9Var.C + us9Var.T) - rect.left) - rect.right, this.j0);
                wo3Var.r(canvas, rectF, 2, 1.0f);
                canvas.restoreToCount(i11);
                canvas.restore();
                return;
            }
        }
        r(canvas);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, ir9 ir9Var) {
        crb e;
        ts9 ts9Var;
        Rect rect = this.b;
        ts9 ts9Var2 = this.d0;
        if (ts9Var2 != null && ts9Var2.o(characterStyle, ir9Var)) {
            ir9Var.e = (k0() + rect.left) - ts9Var2.n();
            ir9Var.f = i + rect.top;
            return true;
        }
        jrb jrbVar = this.a0;
        int childCount = jrbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            brb brbVar = jrbVar.e(i2).b;
            if (brbVar instanceof ts9) {
                if (((ts9) brbVar).o(characterStyle, ir9Var)) {
                    ir9Var.e = ((e.b() + rect.left) - this.l0) - ts9Var.n();
                    ir9Var.f = e.c() + i + rect.top + this.e0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void k(brb brbVar, int i) {
    }
}
