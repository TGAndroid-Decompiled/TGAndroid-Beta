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
public final class op9 extends vo9 implements bob {
    public VelocityTracker A0;
    public OverScroller B0;
    public final g87 C0;
    public final TL_iv.pageBlockTable Z;
    public final cob a0;
    public final ArrayList b0;
    public final orb[] c0;
    public final yp9 d0;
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
    public yp9 t0;
    public float u0;
    public float v0;
    public boolean w0;
    public int x0;
    public int y0;
    public int z0;

    public op9(zp9 zp9Var, Rect rect, int i, TL_iv.pageBlockTable pageblocktable) {
        super(zp9Var, rect, i);
        float f;
        int i2;
        int i3;
        int max;
        this.b0 = new ArrayList();
        this.f0 = new ArrayList();
        this.C0 = new g87(this, (byte) 22);
        Rect rect2 = this.b;
        rect2.top = gl.M(10.0f) + rect2.top;
        this.Z = pageblocktable;
        this.g0 = this.c;
        yp9 yp9Var = null;
        cob cobVar = new cob(a.b, this, null);
        this.a0 = cobVar;
        cobVar.setOrientation(0);
        cobVar.setRowOrderPreserved(true);
        cobVar.setDrawLines(pageblocktable.bordered);
        cobVar.setStriped(pageblocktable.striped);
        cobVar.setRtl(zp9Var.H());
        cobVar.setFillWidth(false);
        cobVar.setBalancedColumns(true);
        if (pageblocktable.compact) {
            int M = gl.M(5.0f);
            int M2 = gl.M(5.0f);
            int M3 = gl.M(5.0f);
            if (cobVar.w != M || cobVar.r != M2 || cobVar.s != M3) {
                cobVar.w = M;
                cobVar.r = M2;
                cobVar.s = M3;
                cobVar.requestLayout();
            }
        }
        if (pageblocktable.compact) {
            f = 18.0f;
        } else {
            f = 36.0f;
        }
        cobVar.setMinimumCellHeight(gl.M(f));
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
                cob cobVar2 = this.a0;
                if (richText != null) {
                    cobVar2.c(pagetablecell, i7, i6, i9);
                } else {
                    cobVar2.b(i7, i6, i9, i10);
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
        if (richText2 != null && !(richText2 instanceof TL_iv.textEmpty) && !TextUtils.isEmpty(zp9.w(richText2))) {
            yp9 yp9Var2 = new yp9(zp9Var, zp9Var.l(pageblocktable.title, zp9.Q(0, 15)), this.g0, Layout.Alignment.ALIGN_CENTER);
            this.d0 = yp9Var2;
            yp9Var2.r = true;
            this.e0 = gl.M(9.0f) + yp9Var2.b.getHeight();
            yp9Var = yp9Var2;
        } else {
            this.d0 = null;
            this.e0 = 0;
        }
        if (yp9Var != null) {
            i3 = yp9Var.r();
        } else {
            i3 = 0;
        }
        boolean C = zp9Var.C();
        int i11 = this.g0;
        if (C) {
            max = Math.max(0, i11);
        } else {
            max = Math.max(0, Math.min(i11, Math.max(measuredWidth, i3)));
        }
        this.h0 = max;
        this.i0 = max;
        for (int i12 = 0; i12 < this.a0.getChildCount(); i12++) {
            vnb e = this.a0.e(i12);
            unb unbVar = e.b;
            if (unbVar instanceof yp9) {
                this.b0.add((yp9) unbVar);
                this.f0.add(new np9(this, e));
            }
        }
        ArrayList arrayList = new ArrayList();
        yp9 yp9Var3 = this.d0;
        if (yp9Var3 != null) {
            arrayList.add(yp9Var3);
        }
        arrayList.addAll(this.b0);
        this.c0 = (orb[]) arrayList.toArray(new orb[0]);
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
    public final orb[] M() {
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
        yp9 yp9Var = this.d0;
        if (yp9Var != null) {
            yp9Var.k(this.Y);
        }
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((yp9) obj).k(this.Y);
        }
    }

    @Override
    public final void W() {
        yp9 yp9Var = this.d0;
        if (yp9Var != null) {
            yp9Var.h(this.Y);
        }
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((yp9) obj).h(this.Y);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        int i2;
        yp9 yp9Var = this.d0;
        if (yp9Var != null) {
            canvas.save();
            canvas.translate(k0(), 0.0f);
            yp9Var.d(canvas, yp9Var.T);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, this.e0);
        zp9 zp9Var = this.a;
        int i3 = zp9Var.S;
        vn3 vn3Var = zp9Var.z;
        Rect rect = this.b;
        canvas.saveLayerAlpha(-i3, 0.0f, ((zp9Var.C + zp9Var.T) - rect.left) - rect.right, this.j0, 255, 31);
        canvas.save();
        canvas.translate(-this.l0, 0.0f);
        cob cobVar = this.a0;
        int childCount = cobVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            cobVar.e(i4).a(canvas, this.Y, true);
        }
        canvas.restore();
        RectF rectF = gl.P;
        rectF.set(-zp9Var.S, 0.0f, gl.M(12.0f) + i, this.j0);
        vn3Var.s(canvas, rectF, 0, 1.0f);
        rectF.set(i2 - gl.M(12.0f), 0.0f, ((zp9Var.C + zp9Var.T) - rect.left) - rect.right, this.j0);
        vn3Var.s(canvas, rectF, 2, 1.0f);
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
        vnb vnbVar = null;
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
            yp9 yp9Var = this.d0;
            if (yp9Var != null && motionEvent.getY() < i5) {
                float k0 = k0();
                motionEvent.offsetLocation(-k0, 0.0f);
                boolean t = yp9Var.t(motionEvent);
                motionEvent.offsetLocation(k0, 0.0f);
                if (t) {
                    this.t0 = yp9Var;
                    this.u0 = k0;
                    this.v0 = 0.0f;
                    this.w0 = true;
                }
            }
            if (!this.w0) {
                float x = motionEvent.getX();
                float f = x + this.l0;
                float y = motionEvent.getY() - i5;
                cob cobVar = this.a0;
                int childCount = cobVar.getChildCount();
                int i6 = 0;
                while (true) {
                    if (i6 >= childCount) {
                        break;
                    }
                    vnb e = cobVar.e(i6);
                    if (e.b instanceof yp9) {
                        if (f >= e.p && f < i + e.k) {
                            if (y >= e.q && y < i2 + e.l) {
                                vnbVar = e;
                                break;
                            }
                        }
                    }
                    i6++;
                }
                if (vnbVar != null) {
                    this.t0 = (yp9) vnbVar.b;
                    this.u0 = vnbVar.b() - this.l0;
                    this.v0 = vnbVar.c() + i5;
                    this.t0.S.set(vnbVar.p - vnbVar.b(), vnbVar.q - vnbVar.c(), (vnbVar.p + vnbVar.k) - vnbVar.b(), (vnbVar.q + vnbVar.l) - vnbVar.c());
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
        yp9 yp9Var = this.d0;
        if (yp9Var != null) {
            yp9Var.c = (k0() + i) - yp9Var.n();
            yp9Var.d = i2;
            yp9Var.e = i3;
        }
        cob cobVar = this.a0;
        int childCount = cobVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            vnb e = cobVar.e(i4);
            unb unbVar = e.b;
            if (unbVar instanceof yp9) {
                yp9 yp9Var2 = (yp9) unbVar;
                yp9Var2.c = ((e.b() + i) - this.l0) - yp9Var2.n();
                yp9Var2.d = e.c() + this.e0 + i2;
                yp9Var2.e = i3;
            }
        }
    }

    @Override
    public final unb c(TL_iv.pageTableCell pagetablecell, int i) {
        Layout.Alignment alignment;
        if (pagetablecell == null) {
            return null;
        }
        int Q = zp9.Q(0, 14);
        TL_iv.RichText richText = pagetablecell.text;
        zp9 zp9Var = this.a;
        SpannableStringBuilder l = zp9Var.l(richText, Q);
        if (pagetablecell.align_right) {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        } else if (pagetablecell.align_center) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        } else {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        }
        yp9 yp9Var = new yp9(zp9Var, l, i, alignment);
        yp9Var.r = true;
        return yp9Var;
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
        zp9 zp9Var = this.a;
        if (zp9Var.D()) {
            i = ctb.ll;
        } else {
            i = ctb.kl;
        }
        int v0 = ctb.v0(i, zp9Var.D);
        this.m0.setColor(v0);
        this.n0.setColor(v0);
        Paint paint3 = this.o0;
        if (zp9Var.D()) {
            i2 = ctb.jl;
        } else {
            i2 = ctb.il;
        }
        paint3.setColor(ctb.v0(i2, zp9Var.D));
        this.p0.setColor(167772160);
    }

    public final int k0() {
        yp9 yp9Var = this.d0;
        if (yp9Var == null) {
            return 0;
        }
        int i = this.i0;
        int i2 = yp9Var.h;
        int i3 = yp9Var.f;
        return Math.round(((i - (i2 - i3)) / 2.0f) - i3);
    }

    @Override
    public final void m(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        vo9.n(spannableStringBuilder, this.d0, null);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b0;
            if (i < arrayList.size()) {
                yp9 yp9Var = (yp9) arrayList.get(i);
                if (yp9Var != null && (staticLayout = yp9Var.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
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
        vnb e;
        int i3;
        cob cobVar;
        int i4;
        int i5;
        vn3 vn3Var;
        yp9 yp9Var;
        cm cmVar;
        cm cmVar2;
        canvas.save();
        Rect rect = this.b;
        canvas.translate(rect.left, rect.top);
        yp9 yp9Var2 = this.d0;
        if (yp9Var2 != null && (cmVar2 = yp9Var2.F) != null && !cmVar2.a.isEmpty()) {
            canvas.save();
            canvas.translate(k0(), 0.0f);
            gm.drawAnimatedEmojis(canvas, yp9Var2.b, yp9Var2.F, 0.0f, yp9Var2.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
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
                cm cmVar3 = ((yp9) arrayList.get(i6)).F;
                if (cmVar3 != null && !cmVar3.a.isEmpty()) {
                    zp9 zp9Var = this.a;
                    int i7 = zp9Var.S;
                    vn3 vn3Var2 = zp9Var.z;
                    int saveLayerAlpha = canvas.saveLayerAlpha(-i7, 0.0f, ((zp9Var.C + zp9Var.T) - rect.left) - rect.right, this.j0, 255, 31);
                    canvas.save();
                    canvas.translate(-this.l0, 0.0f);
                    cob cobVar2 = this.a0;
                    int childCount = cobVar2.getChildCount();
                    int i8 = 0;
                    while (i8 < childCount) {
                        unb unbVar = cobVar2.e(i8).b;
                        if ((unbVar instanceof yp9) && (cmVar = (yp9Var = (yp9) unbVar).F) != null && !cmVar.a.isEmpty()) {
                            canvas.save();
                            canvas.translate(e.b(), e.c());
                            cobVar = cobVar2;
                            i4 = childCount;
                            i5 = i8;
                            vn3Var = vn3Var2;
                            i3 = saveLayerAlpha;
                            gm.drawAnimatedEmojis(canvas, yp9Var.b, yp9Var.F, 0.0f, yp9Var.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
                            canvas.restore();
                        } else {
                            i3 = saveLayerAlpha;
                            cobVar = cobVar2;
                            i4 = childCount;
                            i5 = i8;
                            vn3Var = vn3Var2;
                        }
                        i8 = i5 + 1;
                        vn3Var2 = vn3Var;
                        cobVar2 = cobVar;
                        childCount = i4;
                        saveLayerAlpha = i3;
                    }
                    int i9 = saveLayerAlpha;
                    vn3 vn3Var3 = vn3Var2;
                    canvas.restore();
                    RectF rectF = gl.P;
                    rectF.set(-zp9Var.S, 0.0f, gl.M(12.0f) + i, this.j0);
                    vn3Var3.s(canvas, rectF, 0, 1.0f);
                    rectF.set(i2 - gl.M(12.0f), 0.0f, ((zp9Var.C + zp9Var.T) - rect.left) - rect.right, this.j0);
                    vn3Var3.s(canvas, rectF, 2, 1.0f);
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
        np9 np9Var;
        float f;
        int i3;
        cob cobVar;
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
                yp9 yp9Var = this.d0;
                if (yp9Var != null) {
                    canvas.save();
                    canvas.translate(k0(), 0.0f);
                    yp9Var.d(canvas, yp9Var.T);
                    canvas.restore();
                }
                canvas.translate(0.0f, this.e0);
                zp9 zp9Var = this.a;
                int i7 = zp9Var.S;
                vn3 vn3Var = zp9Var.z;
                float f4 = 255.0f;
                int saveLayerAlpha = canvas.saveLayerAlpha(-i7, 0.0f, ((zp9Var.C + zp9Var.T) - rect.left) - rect.right, this.j0, (int) (c * 255.0f), 31);
                canvas.save();
                canvas.translate(-this.l0, 0.0f);
                cob cobVar2 = this.a0;
                int childCount = cobVar2.getChildCount();
                int i8 = 0;
                int i9 = 0;
                while (i8 < childCount) {
                    float f5 = f4;
                    vnb e = cobVar2.e(i8);
                    if (i9 < arrayList.size() && ((np9) arrayList.get(i9)).b == e) {
                        np9Var = (np9) arrayList.get(i9);
                        i9++;
                    } else {
                        np9Var = null;
                    }
                    int i10 = i9;
                    if (np9Var == null) {
                        e.a(canvas, this.Y, true);
                    } else if (!gm7Var.i(np9Var)) {
                        e.a(canvas, this.Y, false);
                    } else {
                        if (gm7Var.g(np9Var)) {
                            e.a(canvas, this.Y, false);
                            if (e.b instanceof yp9) {
                                canvas.save();
                                f = f3;
                                canvas.translate(e.b(), e.c());
                                yp9 yp9Var2 = (yp9) e.b;
                                if (gm7Var.g(np9Var)) {
                                    i6 = gm7Var.e;
                                } else {
                                    i6 = -1;
                                }
                                if (gm7Var.g(np9Var)) {
                                    f2 = gm7Var.f;
                                } else {
                                    f2 = f;
                                }
                                yp9Var2.m(canvas, i6, f2);
                                canvas.restore();
                            } else {
                                f = f3;
                            }
                        } else {
                            f = f3;
                            float c2 = gm7Var.c(np9Var);
                            if (c2 >= 1.0f) {
                                e.a(canvas, this.Y, true);
                            } else {
                                if (c2 > f && e.b != null) {
                                    e.a(canvas, this.Y, false);
                                    canvas.save();
                                    canvas.translate(e.b(), e.c());
                                    cobVar = cobVar2;
                                    i5 = i8;
                                    i3 = saveLayerAlpha;
                                    i4 = childCount;
                                    int saveLayerAlpha2 = canvas.saveLayerAlpha(0.0f, 0.0f, e.k, e.l, (int) (c2 * f5), 31);
                                    e.b.d(canvas, this.Y);
                                    canvas.restoreToCount(saveLayerAlpha2);
                                    canvas.restore();
                                } else {
                                    i3 = saveLayerAlpha;
                                    cobVar = cobVar2;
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
                                cobVar2 = cobVar;
                            }
                        }
                        i3 = saveLayerAlpha;
                        cobVar = cobVar2;
                        i4 = childCount;
                        i5 = i8;
                        i8 = i5 + 1;
                        saveLayerAlpha = i3;
                        f4 = f5;
                        i9 = i10;
                        f3 = f;
                        childCount = i4;
                        cobVar2 = cobVar;
                    }
                    cobVar = cobVar2;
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
                    cobVar2 = cobVar;
                }
                float f6 = f3;
                int i11 = saveLayerAlpha;
                canvas.restore();
                RectF rectF = gl.P;
                rectF.set(-zp9Var.S, f6, gl.M(12.0f) + i, this.j0);
                vn3Var.s(canvas, rectF, 0, 1.0f);
                rectF.set(i2 - gl.M(12.0f), 0.0f, ((zp9Var.C + zp9Var.T) - rect.left) - rect.right, this.j0);
                vn3Var.s(canvas, rectF, 2, 1.0f);
                canvas.restoreToCount(i11);
                canvas.restore();
                return;
            }
        }
        r(canvas);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, no9 no9Var) {
        vnb e;
        yp9 yp9Var;
        Rect rect = this.b;
        yp9 yp9Var2 = this.d0;
        if (yp9Var2 != null && yp9Var2.o(characterStyle, no9Var)) {
            no9Var.e = (k0() + rect.left) - yp9Var2.n();
            no9Var.f = i + rect.top;
            return true;
        }
        cob cobVar = this.a0;
        int childCount = cobVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            unb unbVar = cobVar.e(i2).b;
            if (unbVar instanceof yp9) {
                if (((yp9) unbVar).o(characterStyle, no9Var)) {
                    no9Var.e = ((e.b() + rect.left) - this.l0) - yp9Var.n();
                    no9Var.f = e.c() + i + rect.top + this.e0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void j(unb unbVar, int i) {
    }
}
