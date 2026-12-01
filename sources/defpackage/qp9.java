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
public final class qp9 extends xo9 implements cob {
    public VelocityTracker A0;
    public OverScroller B0;
    public final f87 C0;
    public final TL_iv.pageBlockTable Z;
    public final dob a0;
    public final ArrayList b0;
    public final qrb[] c0;
    public final aq9 d0;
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
    public aq9 t0;
    public float u0;
    public float v0;
    public boolean w0;
    public int x0;
    public int y0;
    public int z0;

    public qp9(bq9 bq9Var, Rect rect, int i, TL_iv.pageBlockTable pageblocktable) {
        super(bq9Var, rect, i);
        float f;
        int i2;
        int i3;
        int max;
        this.b0 = new ArrayList();
        this.f0 = new ArrayList();
        this.C0 = new f87(this, (byte) 22);
        Rect rect2 = this.b;
        rect2.top = gl.M(10.0f) + rect2.top;
        this.Z = pageblocktable;
        this.g0 = this.c;
        aq9 aq9Var = null;
        dob dobVar = new dob(a.b, this, null);
        this.a0 = dobVar;
        dobVar.setOrientation(0);
        dobVar.setRowOrderPreserved(true);
        dobVar.setDrawLines(pageblocktable.bordered);
        dobVar.setStriped(pageblocktable.striped);
        dobVar.setRtl(bq9Var.H());
        dobVar.setFillWidth(false);
        dobVar.setBalancedColumns(true);
        if (pageblocktable.compact) {
            int M = gl.M(5.0f);
            int M2 = gl.M(5.0f);
            int M3 = gl.M(5.0f);
            if (dobVar.w != M || dobVar.r != M2 || dobVar.s != M3) {
                dobVar.w = M;
                dobVar.r = M2;
                dobVar.s = M3;
                dobVar.requestLayout();
            }
        }
        if (pageblocktable.compact) {
            f = 18.0f;
        } else {
            f = 36.0f;
        }
        dobVar.setMinimumCellHeight(gl.M(f));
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
                dob dobVar2 = this.a0;
                if (richText != null) {
                    dobVar2.c(pagetablecell, i7, i6, i9);
                } else {
                    dobVar2.b(i7, i6, i9, i10);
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
        if (richText2 != null && !(richText2 instanceof TL_iv.textEmpty) && !TextUtils.isEmpty(bq9.w(richText2))) {
            aq9 aq9Var2 = new aq9(bq9Var, bq9Var.l(pageblocktable.title, bq9.Q(0, 15)), this.g0, Layout.Alignment.ALIGN_CENTER);
            this.d0 = aq9Var2;
            aq9Var2.r = true;
            this.e0 = gl.M(9.0f) + aq9Var2.b.getHeight();
            aq9Var = aq9Var2;
        } else {
            this.d0 = null;
            this.e0 = 0;
        }
        if (aq9Var != null) {
            i3 = aq9Var.r();
        } else {
            i3 = 0;
        }
        boolean C = bq9Var.C();
        int i11 = this.g0;
        if (C) {
            max = Math.max(0, i11);
        } else {
            max = Math.max(0, Math.min(i11, Math.max(measuredWidth, i3)));
        }
        this.h0 = max;
        this.i0 = max;
        for (int i12 = 0; i12 < this.a0.getChildCount(); i12++) {
            wnb e = this.a0.e(i12);
            vnb vnbVar = e.b;
            if (vnbVar instanceof aq9) {
                this.b0.add((aq9) vnbVar);
                this.f0.add(new pp9(this, e));
            }
        }
        ArrayList arrayList = new ArrayList();
        aq9 aq9Var3 = this.d0;
        if (aq9Var3 != null) {
            arrayList.add(aq9Var3);
        }
        arrayList.addAll(this.b0);
        this.c0 = (qrb[]) arrayList.toArray(new qrb[0]);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return gl.M(10.0f) + rect.top + this.e0 + this.j0 + rect.bottom;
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
    public final qrb[] M() {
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
        aq9 aq9Var = this.d0;
        if (aq9Var != null) {
            aq9Var.k(this.Y);
        }
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((aq9) obj).k(this.Y);
        }
    }

    @Override
    public final void W() {
        aq9 aq9Var = this.d0;
        if (aq9Var != null) {
            aq9Var.h(this.Y);
        }
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((aq9) obj).h(this.Y);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        int i2;
        aq9 aq9Var = this.d0;
        if (aq9Var != null) {
            canvas.save();
            canvas.translate(k0(), 0.0f);
            aq9Var.d(canvas, aq9Var.T);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, this.e0);
        bq9 bq9Var = this.a;
        int i3 = bq9Var.S;
        un3 un3Var = bq9Var.z;
        Rect rect = this.b;
        canvas.saveLayerAlpha(-i3, 0.0f, ((bq9Var.C + bq9Var.T) - rect.left) - rect.right, this.j0, 255, 31);
        canvas.save();
        canvas.translate(-this.l0, 0.0f);
        dob dobVar = this.a0;
        int childCount = dobVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            dobVar.e(i4).a(canvas, this.Y, true);
        }
        canvas.restore();
        RectF rectF = gl.P;
        rectF.set(-bq9Var.S, 0.0f, gl.M(12.0f) + i, this.j0);
        un3Var.s(canvas, rectF, 0, 1.0f);
        rectF.set(i2 - gl.M(12.0f), 0.0f, ((bq9Var.C + bq9Var.T) - rect.left) - rect.right, this.j0);
        un3Var.s(canvas, rectF, 2, 1.0f);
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
        wnb wnbVar = null;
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
            aq9 aq9Var = this.d0;
            if (aq9Var != null && motionEvent.getY() < i5) {
                float k0 = k0();
                motionEvent.offsetLocation(-k0, 0.0f);
                boolean t = aq9Var.t(motionEvent);
                motionEvent.offsetLocation(k0, 0.0f);
                if (t) {
                    this.t0 = aq9Var;
                    this.u0 = k0;
                    this.v0 = 0.0f;
                    this.w0 = true;
                }
            }
            if (!this.w0) {
                float x = motionEvent.getX();
                float f = x + this.l0;
                float y = motionEvent.getY() - i5;
                dob dobVar = this.a0;
                int childCount = dobVar.getChildCount();
                int i6 = 0;
                while (true) {
                    if (i6 >= childCount) {
                        break;
                    }
                    wnb e = dobVar.e(i6);
                    if (e.b instanceof aq9) {
                        if (f >= e.p && f < i + e.k) {
                            if (y >= e.q && y < i2 + e.l) {
                                wnbVar = e;
                                break;
                            }
                        }
                    }
                    i6++;
                }
                if (wnbVar != null) {
                    this.t0 = (aq9) wnbVar.b;
                    this.u0 = wnbVar.b() - this.l0;
                    this.v0 = wnbVar.c() + i5;
                    this.t0.S.set(wnbVar.p - wnbVar.b(), wnbVar.q - wnbVar.c(), (wnbVar.p + wnbVar.k) - wnbVar.b(), (wnbVar.q + wnbVar.l) - wnbVar.c());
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
        aq9 aq9Var = this.d0;
        if (aq9Var != null) {
            aq9Var.c = (k0() + i) - aq9Var.n();
            aq9Var.d = i2;
            aq9Var.e = i3;
        }
        dob dobVar = this.a0;
        int childCount = dobVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            wnb e = dobVar.e(i4);
            vnb vnbVar = e.b;
            if (vnbVar instanceof aq9) {
                aq9 aq9Var2 = (aq9) vnbVar;
                aq9Var2.c = ((e.b() + i) - this.l0) - aq9Var2.n();
                aq9Var2.d = e.c() + this.e0 + i2;
                aq9Var2.e = i3;
            }
        }
    }

    @Override
    public final vnb c(TL_iv.pageTableCell pagetablecell, int i) {
        Layout.Alignment alignment;
        if (pagetablecell == null) {
            return null;
        }
        int Q = bq9.Q(0, 14);
        TL_iv.RichText richText = pagetablecell.text;
        bq9 bq9Var = this.a;
        SpannableStringBuilder l = bq9Var.l(richText, Q);
        if (pagetablecell.align_right) {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        } else if (pagetablecell.align_center) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        } else {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        }
        aq9 aq9Var = new aq9(bq9Var, l, i, alignment);
        aq9Var.r = true;
        return aq9Var;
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
            this.m0.setStrokeWidth(gl.O(0.66f));
            Paint paint2 = new Paint();
            this.n0 = paint2;
            paint2.setStyle(style);
            this.n0.setStrokeWidth(gl.O(0.66f));
            this.o0 = new Paint();
            this.p0 = new Paint();
        }
        bq9 bq9Var = this.a;
        if (bq9Var.D()) {
            i = etb.ll;
        } else {
            i = etb.kl;
        }
        int v0 = etb.v0(i, bq9Var.D);
        this.m0.setColor(v0);
        this.n0.setColor(v0);
        Paint paint3 = this.o0;
        if (bq9Var.D()) {
            i2 = etb.jl;
        } else {
            i2 = etb.il;
        }
        paint3.setColor(etb.v0(i2, bq9Var.D));
        this.p0.setColor(167772160);
    }

    public final int k0() {
        aq9 aq9Var = this.d0;
        if (aq9Var == null) {
            return 0;
        }
        int i = this.i0;
        int i2 = aq9Var.h;
        int i3 = aq9Var.f;
        return Math.round(((i - (i2 - i3)) / 2.0f) - i3);
    }

    @Override
    public final void m(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        xo9.n(spannableStringBuilder, this.d0, null);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b0;
            if (i < arrayList.size()) {
                aq9 aq9Var = (aq9) arrayList.get(i);
                if (aq9Var != null && (staticLayout = aq9Var.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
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
        wnb e;
        int i3;
        dob dobVar;
        int i4;
        int i5;
        un3 un3Var;
        aq9 aq9Var;
        cm cmVar;
        cm cmVar2;
        canvas.save();
        Rect rect = this.b;
        canvas.translate(rect.left, rect.top);
        aq9 aq9Var2 = this.d0;
        if (aq9Var2 != null && (cmVar2 = aq9Var2.F) != null && !cmVar2.a.isEmpty()) {
            canvas.save();
            canvas.translate(k0(), 0.0f);
            gm.drawAnimatedEmojis(canvas, aq9Var2.b, aq9Var2.F, 0.0f, aq9Var2.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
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
                cm cmVar3 = ((aq9) arrayList.get(i6)).F;
                if (cmVar3 != null && !cmVar3.a.isEmpty()) {
                    bq9 bq9Var = this.a;
                    int i7 = bq9Var.S;
                    un3 un3Var2 = bq9Var.z;
                    int saveLayerAlpha = canvas.saveLayerAlpha(-i7, 0.0f, ((bq9Var.C + bq9Var.T) - rect.left) - rect.right, this.j0, 255, 31);
                    canvas.save();
                    canvas.translate(-this.l0, 0.0f);
                    dob dobVar2 = this.a0;
                    int childCount = dobVar2.getChildCount();
                    int i8 = 0;
                    while (i8 < childCount) {
                        vnb vnbVar = dobVar2.e(i8).b;
                        if ((vnbVar instanceof aq9) && (cmVar = (aq9Var = (aq9) vnbVar).F) != null && !cmVar.a.isEmpty()) {
                            canvas.save();
                            canvas.translate(e.b(), e.c());
                            dobVar = dobVar2;
                            i4 = childCount;
                            i5 = i8;
                            un3Var = un3Var2;
                            i3 = saveLayerAlpha;
                            gm.drawAnimatedEmojis(canvas, aq9Var.b, aq9Var.F, 0.0f, aq9Var.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
                            canvas.restore();
                        } else {
                            i3 = saveLayerAlpha;
                            dobVar = dobVar2;
                            i4 = childCount;
                            i5 = i8;
                            un3Var = un3Var2;
                        }
                        i8 = i5 + 1;
                        un3Var2 = un3Var;
                        dobVar2 = dobVar;
                        childCount = i4;
                        saveLayerAlpha = i3;
                    }
                    int i9 = saveLayerAlpha;
                    un3 un3Var3 = un3Var2;
                    canvas.restore();
                    RectF rectF = gl.P;
                    rectF.set(-bq9Var.S, 0.0f, gl.M(12.0f) + i, this.j0);
                    un3Var3.s(canvas, rectF, 0, 1.0f);
                    rectF.set(i2 - gl.M(12.0f), 0.0f, ((bq9Var.C + bq9Var.T) - rect.left) - rect.right, this.j0);
                    un3Var3.s(canvas, rectF, 2, 1.0f);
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
        pp9 pp9Var;
        float f;
        int i3;
        dob dobVar;
        int i4;
        int i5;
        int i6;
        float f2;
        gm7 gm7Var = this.L;
        if (gm7Var != null && gm7Var.h) {
            ArrayList arrayList = this.f0;
            if (!arrayList.isEmpty() && gm7Var.d((em7) arrayList.get(0)) >= 0) {
                float c = gm7Var.c((em7) arrayList.get(0));
                float f3 = 0.0f;
                if (c <= 0.0f) {
                    return;
                }
                canvas.save();
                Rect rect = this.b;
                canvas.translate(rect.left, rect.top);
                aq9 aq9Var = this.d0;
                if (aq9Var != null) {
                    canvas.save();
                    canvas.translate(k0(), 0.0f);
                    aq9Var.d(canvas, aq9Var.T);
                    canvas.restore();
                }
                canvas.translate(0.0f, this.e0);
                bq9 bq9Var = this.a;
                int i7 = bq9Var.S;
                un3 un3Var = bq9Var.z;
                float f4 = 255.0f;
                int saveLayerAlpha = canvas.saveLayerAlpha(-i7, 0.0f, ((bq9Var.C + bq9Var.T) - rect.left) - rect.right, this.j0, (int) (c * 255.0f), 31);
                canvas.save();
                canvas.translate(-this.l0, 0.0f);
                dob dobVar2 = this.a0;
                int childCount = dobVar2.getChildCount();
                int i8 = 0;
                int i9 = 0;
                while (i8 < childCount) {
                    float f5 = f4;
                    wnb e = dobVar2.e(i8);
                    if (i9 < arrayList.size() && ((pp9) arrayList.get(i9)).b == e) {
                        pp9Var = (pp9) arrayList.get(i9);
                        i9++;
                    } else {
                        pp9Var = null;
                    }
                    int i10 = i9;
                    if (pp9Var == null) {
                        e.a(canvas, this.Y, true);
                    } else if (!gm7Var.i(pp9Var)) {
                        e.a(canvas, this.Y, false);
                    } else {
                        if (gm7Var.g(pp9Var)) {
                            e.a(canvas, this.Y, false);
                            if (e.b instanceof aq9) {
                                canvas.save();
                                f = f3;
                                canvas.translate(e.b(), e.c());
                                aq9 aq9Var2 = (aq9) e.b;
                                if (gm7Var.g(pp9Var)) {
                                    i6 = gm7Var.e;
                                } else {
                                    i6 = -1;
                                }
                                if (gm7Var.g(pp9Var)) {
                                    f2 = gm7Var.f;
                                } else {
                                    f2 = f;
                                }
                                aq9Var2.m(canvas, i6, f2);
                                canvas.restore();
                            } else {
                                f = f3;
                            }
                        } else {
                            f = f3;
                            float c2 = gm7Var.c(pp9Var);
                            if (c2 >= 1.0f) {
                                e.a(canvas, this.Y, true);
                            } else {
                                if (c2 > f && e.b != null) {
                                    e.a(canvas, this.Y, false);
                                    canvas.save();
                                    canvas.translate(e.b(), e.c());
                                    dobVar = dobVar2;
                                    i5 = i8;
                                    i3 = saveLayerAlpha;
                                    i4 = childCount;
                                    int saveLayerAlpha2 = canvas.saveLayerAlpha(0.0f, 0.0f, e.k, e.l, (int) (c2 * f5), 31);
                                    e.b.d(canvas, this.Y);
                                    canvas.restoreToCount(saveLayerAlpha2);
                                    canvas.restore();
                                } else {
                                    i3 = saveLayerAlpha;
                                    dobVar = dobVar2;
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
                                dobVar2 = dobVar;
                            }
                        }
                        i3 = saveLayerAlpha;
                        dobVar = dobVar2;
                        i4 = childCount;
                        i5 = i8;
                        i8 = i5 + 1;
                        saveLayerAlpha = i3;
                        f4 = f5;
                        i9 = i10;
                        f3 = f;
                        childCount = i4;
                        dobVar2 = dobVar;
                    }
                    dobVar = dobVar2;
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
                    dobVar2 = dobVar;
                }
                float f6 = f3;
                int i11 = saveLayerAlpha;
                canvas.restore();
                RectF rectF = gl.P;
                rectF.set(-bq9Var.S, f6, gl.M(12.0f) + i, this.j0);
                un3Var.s(canvas, rectF, 0, 1.0f);
                rectF.set(i2 - gl.M(12.0f), 0.0f, ((bq9Var.C + bq9Var.T) - rect.left) - rect.right, this.j0);
                un3Var.s(canvas, rectF, 2, 1.0f);
                canvas.restoreToCount(i11);
                canvas.restore();
                return;
            }
        }
        r(canvas);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, po9 po9Var) {
        wnb e;
        aq9 aq9Var;
        Rect rect = this.b;
        aq9 aq9Var2 = this.d0;
        if (aq9Var2 != null && aq9Var2.o(characterStyle, po9Var)) {
            po9Var.e = (k0() + rect.left) - aq9Var2.n();
            po9Var.f = i + rect.top;
            return true;
        }
        dob dobVar = this.a0;
        int childCount = dobVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            vnb vnbVar = dobVar.e(i2).b;
            if (vnbVar instanceof aq9) {
                if (((aq9) vnbVar).o(characterStyle, po9Var)) {
                    po9Var.e = ((e.b() + rect.left) - this.l0) - aq9Var.n();
                    po9Var.f = e.c() + i + rect.top + this.e0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void j(vnb vnbVar, int i) {
    }
}
