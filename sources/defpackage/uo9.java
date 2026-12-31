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
public final class uo9 extends bo9 implements eqe {
    public int A0;
    public int B0;
    public int C0;
    public VelocityTracker D0;
    public OverScroller E0;
    public final js6 F0;
    public final slc c0;
    public final fqe d0;
    public final ArrayList e0;
    public final kte[] f0;
    public final ep9 g0;
    public final int h0;
    public final ArrayList i0;
    public final int j0;
    public final int k0;
    public int l0;
    public int m0;
    public final int n0;
    public int o0;
    public Paint p0;
    public Paint q0;
    public Paint r0;
    public Paint s0;
    public float t0;
    public int u0;
    public boolean v0;
    public ep9 w0;
    public float x0;
    public float y0;
    public boolean z0;

    public uo9(fp9 fp9Var, Rect rect, int i, slc slcVar) {
        super(fp9Var, rect, i);
        float f;
        int i2;
        int i3;
        int max;
        this.e0 = new ArrayList();
        this.i0 = new ArrayList();
        this.F0 = new js6(this, (byte) 25);
        Rect rect2 = this.b;
        rect2.top = pm.M(10.0f) + rect2.top;
        this.c0 = slcVar;
        this.j0 = this.c;
        ep9 ep9Var = null;
        fqe fqeVar = new fqe(a.b, this, null);
        this.d0 = fqeVar;
        fqeVar.setOrientation(0);
        fqeVar.setRowOrderPreserved(true);
        fqeVar.setDrawLines(slcVar.bordered);
        fqeVar.setStriped(slcVar.striped);
        fqeVar.setRtl(fp9Var.H());
        fqeVar.setFillWidth(false);
        fqeVar.setBalancedColumns(true);
        if (slcVar.compact) {
            int M = pm.M(5.0f);
            int M2 = pm.M(5.0f);
            int M3 = pm.M(5.0f);
            if (fqeVar.w != M || fqeVar.r != M2 || fqeVar.s != M3) {
                fqeVar.w = M;
                fqeVar.r = M2;
                fqeVar.s = M3;
                fqeVar.requestLayout();
            }
        }
        if (slcVar.compact) {
            f = 18.0f;
        } else {
            f = 36.0f;
        }
        fqeVar.setMinimumCellHeight(pm.M(f));
        if (!slcVar.rows.isEmpty()) {
            lmc lmcVar = slcVar.rows.get(0);
            i2 = 0;
            for (int i4 = 0; i4 < lmcVar.cells.size(); i4++) {
                int i5 = lmcVar.cells.get(i4).colspan;
                if (i5 == 0) {
                    i5 = 1;
                }
                i2 += i5;
            }
        } else {
            i2 = 0;
        }
        for (int i6 = 0; i6 < slcVar.rows.size(); i6++) {
            lmc lmcVar2 = slcVar.rows.get(i6);
            int i7 = 0;
            for (int i8 = 0; i8 < lmcVar2.cells.size(); i8++) {
                kmc kmcVar = lmcVar2.cells.get(i8);
                int i9 = kmcVar.colspan;
                i9 = i9 == 0 ? 1 : i9;
                int i10 = kmcVar.rowspan;
                i10 = i10 == 0 ? 1 : i10;
                urc urcVar = kmcVar.text;
                fqe fqeVar2 = this.d0;
                if (urcVar != null) {
                    fqeVar2.c(kmcVar, i7, i6, i9);
                } else {
                    fqeVar2.b(i7, i6, i9, i10);
                }
                i7 += i9;
            }
        }
        this.d0.setColumnCount(i2);
        this.d0.measure(View.MeasureSpec.makeMeasureSpec(this.c, 0), 0);
        int measuredWidth = this.d0.getMeasuredWidth();
        this.m0 = this.d0.getMeasuredHeight();
        this.n0 = Math.max(0, measuredWidth - this.j0);
        urc urcVar2 = slcVar.title;
        if (urcVar2 != null && !(urcVar2 instanceof isc) && !TextUtils.isEmpty(fp9.w(urcVar2))) {
            ep9 ep9Var2 = new ep9(fp9Var, fp9Var.l(slcVar.title, fp9.Q(0, 15)), this.j0, Layout.Alignment.ALIGN_CENTER);
            this.g0 = ep9Var2;
            ep9Var2.r = true;
            this.h0 = pm.M(9.0f) + ep9Var2.b.getHeight();
            ep9Var = ep9Var2;
        } else {
            this.g0 = null;
            this.h0 = 0;
        }
        if (ep9Var != null) {
            i3 = ep9Var.r();
        } else {
            i3 = 0;
        }
        boolean C = fp9Var.C();
        int i11 = this.j0;
        if (C) {
            max = Math.max(0, i11);
        } else {
            max = Math.max(0, Math.min(i11, Math.max(measuredWidth, i3)));
        }
        this.k0 = max;
        this.l0 = max;
        for (int i12 = 0; i12 < this.d0.getChildCount(); i12++) {
            zpe e = this.d0.e(i12);
            ype ypeVar = e.b;
            if (ypeVar instanceof ep9) {
                this.e0.add((ep9) ypeVar);
                this.i0.add(new to9(this, e));
            }
        }
        ArrayList arrayList = new ArrayList();
        ep9 ep9Var3 = this.g0;
        if (ep9Var3 != null) {
            arrayList.add(ep9Var3);
        }
        arrayList.addAll(this.e0);
        this.f0 = (kte[]) arrayList.toArray(new kte[0]);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return pm.M(10.0f) + rect.top + this.h0 + this.m0 + rect.bottom;
    }

    @Override
    public final int K() {
        return L();
    }

    @Override
    public final int L() {
        Rect rect = this.b;
        return rect.left + this.k0 + rect.right;
    }

    @Override
    public final kte[] M() {
        return this.f0;
    }

    @Override
    public final boolean Q() {
        if (!this.v0) {
            OverScroller overScroller = this.E0;
            if (overScroller == null || overScroller.isFinished()) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final void U() {
        ep9 ep9Var = this.g0;
        if (ep9Var != null) {
            ep9Var.k(this.b0);
        }
        ArrayList arrayList = this.e0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ep9) obj).k(this.b0);
        }
    }

    @Override
    public final void W() {
        ep9 ep9Var = this.g0;
        if (ep9Var != null) {
            ep9Var.h(this.b0);
        }
        ArrayList arrayList = this.e0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ep9) obj).h(this.b0);
        }
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        int i2;
        ep9 ep9Var = this.g0;
        if (ep9Var != null) {
            canvas.save();
            canvas.translate(l0(), 0.0f);
            ep9Var.d(canvas, ep9Var.W);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(0.0f, this.h0);
        fp9 fp9Var = this.a;
        int i3 = fp9Var.S;
        oh2 oh2Var = fp9Var.z;
        Rect rect = this.b;
        canvas.saveLayerAlpha(-i3, 0.0f, ((fp9Var.C + fp9Var.T) - rect.left) - rect.right, this.m0, 255, 31);
        canvas.save();
        canvas.translate(-this.o0, 0.0f);
        fqe fqeVar = this.d0;
        int childCount = fqeVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            fqeVar.e(i4).a(canvas, this.b0, true);
        }
        canvas.restore();
        RectF rectF = pm.P;
        rectF.set(-fp9Var.S, 0.0f, pm.M(12.0f) + i, this.m0);
        oh2Var.l(canvas, rectF, 0, 1.0f);
        rectF.set(i2 - pm.M(12.0f), 0.0f, ((fp9Var.C + fp9Var.T) - rect.left) - rect.right, this.m0);
        oh2Var.l(canvas, rectF, 2, 1.0f);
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
        int i3 = this.n0;
        zpe zpeVar = null;
        int i4 = 0;
        if (actionMasked == 0) {
            if (this.A0 == 0 && (view = this.b0) != null) {
                ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
                this.A0 = viewConfiguration.getScaledTouchSlop();
                this.B0 = viewConfiguration.getScaledMinimumFlingVelocity();
                this.C0 = viewConfiguration.getScaledMaximumFlingVelocity();
            }
            OverScroller overScroller = this.E0;
            if (overScroller == null && this.b0 != null) {
                overScroller = new OverScroller(this.b0.getContext());
                this.E0 = overScroller;
            }
            if (overScroller != null && !overScroller.isFinished()) {
                this.E0.forceFinished(true);
            }
            this.t0 = motionEvent.getX();
            motionEvent.getY();
            this.u0 = this.o0;
            this.v0 = false;
            VelocityTracker velocityTracker2 = this.D0;
            if (velocityTracker2 == null) {
                this.D0 = VelocityTracker.obtain();
            } else {
                velocityTracker2.clear();
            }
            this.D0.addMovement(motionEvent);
            this.w0 = null;
            this.z0 = false;
            int i5 = this.h0;
            ep9 ep9Var = this.g0;
            if (ep9Var != null && motionEvent.getY() < i5) {
                float l0 = l0();
                motionEvent.offsetLocation(-l0, 0.0f);
                boolean t = ep9Var.t(motionEvent);
                motionEvent.offsetLocation(l0, 0.0f);
                if (t) {
                    this.w0 = ep9Var;
                    this.x0 = l0;
                    this.y0 = 0.0f;
                    this.z0 = true;
                }
            }
            if (!this.z0) {
                float x = motionEvent.getX();
                float f = x + this.o0;
                float y = motionEvent.getY() - i5;
                fqe fqeVar = this.d0;
                int childCount = fqeVar.getChildCount();
                int i6 = 0;
                while (true) {
                    if (i6 >= childCount) {
                        break;
                    }
                    zpe e = fqeVar.e(i6);
                    if (e.b instanceof ep9) {
                        if (f >= e.p && f < i + e.k) {
                            if (y >= e.q && y < i2 + e.l) {
                                zpeVar = e;
                                break;
                            }
                        }
                    }
                    i6++;
                }
                if (zpeVar != null) {
                    this.w0 = (ep9) zpeVar.b;
                    this.x0 = zpeVar.b() - this.o0;
                    this.y0 = zpeVar.c() + i5;
                    this.w0.V.set(zpeVar.p - zpeVar.b(), zpeVar.q - zpeVar.c(), (zpeVar.p + zpeVar.k) - zpeVar.b(), (zpeVar.q + zpeVar.l) - zpeVar.c());
                    motionEvent.offsetLocation(-this.x0, -this.y0);
                    this.z0 = this.w0.t(motionEvent);
                    motionEvent.offsetLocation(this.x0, this.y0);
                }
            }
            if (this.z0 || i3 > 0) {
                return true;
            }
            return false;
        }
        if (actionMasked == 2) {
            VelocityTracker velocityTracker3 = this.D0;
            if (velocityTracker3 != null) {
                velocityTracker3.addMovement(motionEvent);
            }
            float x2 = motionEvent.getX() - this.t0;
            if (!this.v0 && i3 > 0 && Math.abs(x2) > this.A0) {
                this.v0 = true;
                b0(true);
                if (this.z0 && this.w0 != null) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.setAction(3);
                    obtain.offsetLocation(-this.x0, -this.y0);
                    this.w0.t(obtain);
                    obtain.recycle();
                    this.z0 = false;
                }
            }
            if (this.v0) {
                int i7 = (int) (this.u0 - x2);
                if (i7 >= 0) {
                    i4 = i7;
                }
                if (i4 <= i3) {
                    i3 = i4;
                }
                if (i3 != this.o0) {
                    this.o0 = i3;
                    a0(this.Y, this.Z, this.a0);
                    k0();
                    return true;
                }
            } else {
                return this.z0;
            }
        } else {
            if (actionMasked == 1 || actionMasked == 3) {
                boolean z = this.v0;
                this.v0 = false;
                if (z) {
                    b0(false);
                    if (actionMasked == 1 && (velocityTracker = this.D0) != null && this.E0 != null && this.b0 != null) {
                        velocityTracker.addMovement(motionEvent);
                        this.D0.computeCurrentVelocity(1000, this.C0);
                        float f2 = -this.D0.getXVelocity();
                        if (Math.abs(f2) > this.B0) {
                            this.E0.fling(this.o0, 0, (int) f2, 0, 0, this.n0, 0, 0);
                            this.b0.postOnAnimation(this.F0);
                        }
                    }
                }
                if (!z && this.z0 && this.w0 != null) {
                    motionEvent.offsetLocation(-this.x0, -this.y0);
                    this.w0.t(motionEvent);
                    motionEvent.offsetLocation(this.x0, this.y0);
                }
                boolean z2 = this.z0;
                this.z0 = false;
                this.w0 = null;
                VelocityTracker velocityTracker4 = this.D0;
                if (velocityTracker4 != null) {
                    velocityTracker4.recycle();
                    this.D0 = null;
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
        this.Y = i;
        this.Z = i2;
        this.a0 = i3;
        ep9 ep9Var = this.g0;
        if (ep9Var != null) {
            ep9Var.c = (l0() + i) - ep9Var.n();
            ep9Var.d = i2;
            ep9Var.e = i3;
        }
        fqe fqeVar = this.d0;
        int childCount = fqeVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            zpe e = fqeVar.e(i4);
            ype ypeVar = e.b;
            if (ypeVar instanceof ep9) {
                ep9 ep9Var2 = (ep9) ypeVar;
                ep9Var2.c = ((e.b() + i) - this.o0) - ep9Var2.n();
                ep9Var2.d = e.c() + this.h0 + i2;
                ep9Var2.e = i3;
            }
        }
    }

    @Override
    public final Paint getHeaderPaint() {
        j0();
        return this.r0;
    }

    @Override
    public final Paint getLinePaint() {
        j0();
        return this.p0;
    }

    @Override
    public final Paint getStripPaint() {
        j0();
        return this.s0;
    }

    @Override
    public final ype j(kmc kmcVar, int i) {
        Layout.Alignment alignment;
        if (kmcVar == null) {
            return null;
        }
        int Q = fp9.Q(0, 14);
        urc urcVar = kmcVar.text;
        fp9 fp9Var = this.a;
        SpannableStringBuilder l = fp9Var.l(urcVar, Q);
        if (kmcVar.align_right) {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        } else if (kmcVar.align_center) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        } else {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        }
        ep9 ep9Var = new ep9(fp9Var, l, i, alignment);
        ep9Var.r = true;
        return ep9Var;
    }

    public final void j0() {
        int i;
        int i2;
        if (this.p0 == null) {
            Paint paint = new Paint(1);
            this.p0 = paint;
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            this.p0.setStrokeWidth(pm.O(0.66f));
            Paint paint2 = new Paint();
            this.q0 = paint2;
            paint2.setStyle(style);
            this.q0.setStrokeWidth(pm.O(0.66f));
            this.r0 = new Paint();
            this.s0 = new Paint();
        }
        fp9 fp9Var = this.a;
        if (fp9Var.D()) {
            i = ave.dl;
        } else {
            i = ave.cl;
        }
        int u0 = ave.u0(i, fp9Var.D);
        this.p0.setColor(u0);
        this.q0.setColor(u0);
        Paint paint3 = this.r0;
        if (fp9Var.D()) {
            i2 = ave.bl;
        } else {
            i2 = ave.al;
        }
        paint3.setColor(ave.u0(i2, fp9Var.D));
        this.s0.setColor(167772160);
    }

    public final void k0() {
        View view = this.b0;
        if (view != null) {
            view.invalidate();
            if (this.a.v && (this.b0.getParent() instanceof View)) {
                ((View) this.b0.getParent()).invalidate();
            }
        }
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        bo9.n(spannableStringBuilder, this.g0, null);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.e0;
            if (i < arrayList.size()) {
                ep9 ep9Var = (ep9) arrayList.get(i);
                if (ep9Var != null && (staticLayout = ep9Var.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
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

    public final int l0() {
        ep9 ep9Var = this.g0;
        if (ep9Var == null) {
            return 0;
        }
        int i = this.l0;
        int i2 = ep9Var.h;
        int i3 = ep9Var.f;
        return Math.round(((i - (i2 - i3)) / 2.0f) - i3);
    }

    @Override
    public final void q(ArrayList arrayList) {
        ArrayList arrayList2 = this.i0;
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
        zpe e;
        int i3;
        fqe fqeVar;
        int i4;
        int i5;
        oh2 oh2Var;
        ep9 ep9Var;
        ln lnVar;
        ln lnVar2;
        canvas.save();
        Rect rect = this.b;
        canvas.translate(rect.left, rect.top);
        ep9 ep9Var2 = this.g0;
        if (ep9Var2 != null && (lnVar2 = ep9Var2.I) != null && !lnVar2.a.isEmpty()) {
            canvas.save();
            canvas.translate(l0(), 0.0f);
            pn.drawAnimatedEmojis(canvas, ep9Var2.b, ep9Var2.I, 0.0f, ep9Var2.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
            canvas.restore();
            z = true;
        } else {
            z = false;
        }
        canvas.translate(0.0f, this.h0);
        ArrayList arrayList = this.e0;
        int size = arrayList.size();
        int i6 = 0;
        while (true) {
            if (i6 < size) {
                ln lnVar3 = ((ep9) arrayList.get(i6)).I;
                if (lnVar3 != null && !lnVar3.a.isEmpty()) {
                    fp9 fp9Var = this.a;
                    int i7 = fp9Var.S;
                    oh2 oh2Var2 = fp9Var.z;
                    int saveLayerAlpha = canvas.saveLayerAlpha(-i7, 0.0f, ((fp9Var.C + fp9Var.T) - rect.left) - rect.right, this.m0, 255, 31);
                    canvas.save();
                    canvas.translate(-this.o0, 0.0f);
                    fqe fqeVar2 = this.d0;
                    int childCount = fqeVar2.getChildCount();
                    int i8 = 0;
                    while (i8 < childCount) {
                        ype ypeVar = fqeVar2.e(i8).b;
                        if ((ypeVar instanceof ep9) && (lnVar = (ep9Var = (ep9) ypeVar).I) != null && !lnVar.a.isEmpty()) {
                            canvas.save();
                            canvas.translate(e.b(), e.c());
                            fqeVar = fqeVar2;
                            i4 = childCount;
                            i5 = i8;
                            oh2Var = oh2Var2;
                            i3 = saveLayerAlpha;
                            pn.drawAnimatedEmojis(canvas, ep9Var.b, ep9Var.I, 0.0f, ep9Var.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
                            canvas.restore();
                        } else {
                            i3 = saveLayerAlpha;
                            fqeVar = fqeVar2;
                            i4 = childCount;
                            i5 = i8;
                            oh2Var = oh2Var2;
                        }
                        i8 = i5 + 1;
                        oh2Var2 = oh2Var;
                        fqeVar2 = fqeVar;
                        childCount = i4;
                        saveLayerAlpha = i3;
                    }
                    int i9 = saveLayerAlpha;
                    oh2 oh2Var3 = oh2Var2;
                    canvas.restore();
                    RectF rectF = pm.P;
                    rectF.set(-fp9Var.S, 0.0f, pm.M(12.0f) + i, this.m0);
                    oh2Var3.l(canvas, rectF, 0, 1.0f);
                    rectF.set(i2 - pm.M(12.0f), 0.0f, ((fp9Var.C + fp9Var.T) - rect.left) - rect.right, this.m0);
                    oh2Var3.l(canvas, rectF, 2, 1.0f);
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
        to9 to9Var;
        float f;
        int i3;
        fqe fqeVar;
        int i4;
        int i5;
        int i6;
        float f2;
        gm7 gm7Var = this.O;
        if (gm7Var != null && gm7Var.h) {
            ArrayList arrayList = this.i0;
            if (!arrayList.isEmpty() && gm7Var.d((em7) arrayList.get(0)) >= 0) {
                float c = gm7Var.c((em7) arrayList.get(0));
                float f3 = 0.0f;
                if (c <= 0.0f) {
                    return;
                }
                canvas.save();
                Rect rect = this.b;
                canvas.translate(rect.left, rect.top);
                ep9 ep9Var = this.g0;
                if (ep9Var != null) {
                    canvas.save();
                    canvas.translate(l0(), 0.0f);
                    ep9Var.d(canvas, ep9Var.W);
                    canvas.restore();
                }
                canvas.translate(0.0f, this.h0);
                fp9 fp9Var = this.a;
                int i7 = fp9Var.S;
                oh2 oh2Var = fp9Var.z;
                float f4 = 255.0f;
                int saveLayerAlpha = canvas.saveLayerAlpha(-i7, 0.0f, ((fp9Var.C + fp9Var.T) - rect.left) - rect.right, this.m0, (int) (c * 255.0f), 31);
                canvas.save();
                canvas.translate(-this.o0, 0.0f);
                fqe fqeVar2 = this.d0;
                int childCount = fqeVar2.getChildCount();
                int i8 = 0;
                int i9 = 0;
                while (i8 < childCount) {
                    float f5 = f4;
                    zpe e = fqeVar2.e(i8);
                    if (i9 < arrayList.size() && ((to9) arrayList.get(i9)).b == e) {
                        to9Var = (to9) arrayList.get(i9);
                        i9++;
                    } else {
                        to9Var = null;
                    }
                    int i10 = i9;
                    if (to9Var == null) {
                        e.a(canvas, this.b0, true);
                    } else if (!gm7Var.i(to9Var)) {
                        e.a(canvas, this.b0, false);
                    } else {
                        if (gm7Var.g(to9Var)) {
                            e.a(canvas, this.b0, false);
                            if (e.b instanceof ep9) {
                                canvas.save();
                                f = f3;
                                canvas.translate(e.b(), e.c());
                                ep9 ep9Var2 = (ep9) e.b;
                                if (gm7Var.g(to9Var)) {
                                    i6 = gm7Var.e;
                                } else {
                                    i6 = -1;
                                }
                                if (gm7Var.g(to9Var)) {
                                    f2 = gm7Var.f;
                                } else {
                                    f2 = f;
                                }
                                ep9Var2.m(canvas, i6, f2);
                                canvas.restore();
                            } else {
                                f = f3;
                            }
                        } else {
                            f = f3;
                            float c2 = gm7Var.c(to9Var);
                            if (c2 >= 1.0f) {
                                e.a(canvas, this.b0, true);
                            } else {
                                if (c2 > f && e.b != null) {
                                    e.a(canvas, this.b0, false);
                                    canvas.save();
                                    canvas.translate(e.b(), e.c());
                                    fqeVar = fqeVar2;
                                    i5 = i8;
                                    i3 = saveLayerAlpha;
                                    i4 = childCount;
                                    int saveLayerAlpha2 = canvas.saveLayerAlpha(0.0f, 0.0f, e.k, e.l, (int) (c2 * f5), 31);
                                    e.b.d(canvas, this.b0);
                                    canvas.restoreToCount(saveLayerAlpha2);
                                    canvas.restore();
                                } else {
                                    i3 = saveLayerAlpha;
                                    fqeVar = fqeVar2;
                                    i4 = childCount;
                                    i5 = i8;
                                    e.a(canvas, this.b0, false);
                                }
                                i8 = i5 + 1;
                                saveLayerAlpha = i3;
                                f4 = f5;
                                i9 = i10;
                                f3 = f;
                                childCount = i4;
                                fqeVar2 = fqeVar;
                            }
                        }
                        i3 = saveLayerAlpha;
                        fqeVar = fqeVar2;
                        i4 = childCount;
                        i5 = i8;
                        i8 = i5 + 1;
                        saveLayerAlpha = i3;
                        f4 = f5;
                        i9 = i10;
                        f3 = f;
                        childCount = i4;
                        fqeVar2 = fqeVar;
                    }
                    fqeVar = fqeVar2;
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
                    fqeVar2 = fqeVar;
                }
                float f6 = f3;
                int i11 = saveLayerAlpha;
                canvas.restore();
                RectF rectF = pm.P;
                rectF.set(-fp9Var.S, f6, pm.M(12.0f) + i, this.m0);
                oh2Var.l(canvas, rectF, 0, 1.0f);
                rectF.set(i2 - pm.M(12.0f), 0.0f, ((fp9Var.C + fp9Var.T) - rect.left) - rect.right, this.m0);
                oh2Var.l(canvas, rectF, 2, 1.0f);
                canvas.restoreToCount(i11);
                canvas.restore();
                return;
            }
        }
        r(canvas);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, un9 un9Var) {
        zpe e;
        ep9 ep9Var;
        Rect rect = this.b;
        ep9 ep9Var2 = this.g0;
        if (ep9Var2 != null && ep9Var2.o(characterStyle, un9Var)) {
            un9Var.e = (l0() + rect.left) - ep9Var2.n();
            un9Var.f = i + rect.top;
            return true;
        }
        fqe fqeVar = this.d0;
        int childCount = fqeVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            ype ypeVar = fqeVar.e(i2).b;
            if (ypeVar instanceof ep9) {
                if (((ep9) ypeVar).o(characterStyle, un9Var)) {
                    un9Var.e = ((e.b() + rect.left) - this.o0) - ep9Var.n();
                    un9Var.f = e.c() + i + rect.top + this.h0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void h(ype ypeVar, int i) {
    }
}
