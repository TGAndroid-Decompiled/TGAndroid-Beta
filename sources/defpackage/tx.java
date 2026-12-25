package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.StaticLayout;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;
public final class tx extends FrameLayout implements d2c, e5c {
    public final ev5 a;
    public final dz b;
    public final sx c;
    public ay d;
    public final e2c e;
    public int f;
    public int h;
    public int n;
    public boolean r;
    public TL_iv.pageBlockTable s;
    public final rx w;

    public tx(Activity activity, ev5 ev5Var, dz dzVar) {
        super(activity);
        this.w = new rx(this, (byte) 0);
        this.a = ev5Var;
        this.b = dzVar;
        sx sxVar = new sx(this, activity, ev5Var);
        this.c = sxVar;
        sxVar.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
        sxVar.setClipToPadding(false);
        addView(sxVar, eff.c(-2.0f, -1));
        e2c e2cVar = new e2c(activity, this, ((o) ev5Var).T0);
        this.e = e2cVar;
        e2cVar.setOrientation(0);
        e2cVar.setRowOrderPreserved(true);
        sxVar.addView(e2cVar, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void a() {
        int i;
        if (this.d == null) {
            i = 0;
        } else {
            i = 1;
        }
        e2c e2cVar = this.e;
        int childCount = e2cVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            x1c e = e2cVar.e(i2);
            w1c w1cVar = e.b;
            if (w1cVar != null) {
                w1cVar.l((cn.M(18.0f) + (e.b() + this.f)) - this.c.getScrollX());
                e.b.j(e.c() + this.h);
                e.b.i(e.j + 10);
                e.r = i;
                i++;
            }
        }
    }

    @Override
    public final w1c c(TL_iv.pageTableCell pagetablecell, int i) {
        Layout.Alignment alignment;
        if (pagetablecell == null) {
            return null;
        }
        if (pagetablecell.align_right) {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        } else if (pagetablecell.align_center) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        } else {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        }
        Layout.Alignment alignment2 = alignment;
        return o.n(this.a, this, null, pagetablecell.text, i, -1, this.s, alignment2, 0, this.b);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.a.getClass();
        } else if (actionMasked != 2 && (actionMasked == 1 || actionMasked == 3)) {
            removeCallbacks(this.w);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void g(ArrayList arrayList) {
        ay ayVar = this.d;
        if (ayVar != null) {
            arrayList.add(ayVar);
        }
        e2c e2cVar = this.e;
        int childCount = e2cVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            w1c w1cVar = e2cVar.e(i).b;
            if (w1cVar != null) {
                arrayList.add(w1cVar);
            }
        }
    }

    public Paint getHalfLinePaint() {
        return o.y1;
    }

    @Override
    public Paint getHeaderPaint() {
        return o.z1;
    }

    @Override
    public Paint getLinePaint() {
        return o.x1;
    }

    @Override
    public Paint getStripPaint() {
        return o.A1;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.e.invalidate();
    }

    @Override
    public final void j(w1c w1cVar, int i) {
        if (w1cVar instanceof ay) {
            ev5 ev5Var = this.a;
            if (!ev5Var.I.isEmpty() && ev5Var.J != null) {
                ay ayVar = (ay) w1cVar;
                String lowerCase = ayVar.d.getText().toString().toLowerCase();
                int i2 = 0;
                while (true) {
                    int indexOf = lowerCase.indexOf(ev5Var.J, i2);
                    if (indexOf >= 0) {
                        int length = ev5Var.J.length() + indexOf;
                        if (indexOf == 0 || cn.M1(lowerCase.charAt(indexOf - 1))) {
                            StaticLayout staticLayout = ayVar.d;
                            this.b.H.put(ev5Var.J + this.s + ayVar.r + indexOf, Integer.valueOf(staticLayout.getLineTop(staticLayout.getLineForOffset(indexOf)) + i));
                        }
                        i2 = length;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ay ayVar = this.d;
        if (ayVar != null) {
            ayVar.k(this);
        }
        e2c e2cVar = this.e;
        int childCount = e2cVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            w1c w1cVar = e2cVar.e(i).b;
            if (w1cVar != null) {
                w1cVar.k(this);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ay ayVar = this.d;
        if (ayVar != null) {
            ayVar.h(this);
        }
        e2c e2cVar = this.e;
        int childCount = e2cVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            w1c w1cVar = e2cVar.e(i).b;
            if (w1cVar != null) {
                w1cVar.h(this);
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.s == null) {
            return;
        }
        ay ayVar = this.d;
        ev5 ev5Var = this.a;
        if (ayVar != null) {
            canvas.save();
            canvas.translate(this.n, 0.0f);
            o.s(ev5Var, canvas, this, 0);
            this.d.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, ev5Var, this.s, getMeasuredHeight());
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(uo6.M0(2131754850, null));
        if (this.d != null) {
            sb.append(", ");
            sb.append(this.d.d.getText());
        }
        accessibilityNodeInfo.setText(sb);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.f;
        int i6 = this.h;
        sx sxVar = this.c;
        sxVar.layout(i5, i6, sxVar.getMeasuredWidth() + i5, sxVar.getMeasuredHeight() + this.h);
        if (this.r) {
            dz dzVar = this.b;
            if (dzVar != null && dzVar.K) {
                sxVar.setScrollX(cn.M(36.0f) + (this.e.getMeasuredWidth() - sxVar.getMeasuredWidth()));
            } else {
                sxVar.setScrollX(0);
            }
            this.r = false;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        tx txVar;
        int i3;
        int M;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockTable pageblocktable = this.s;
        if (pageblocktable != null) {
            int i5 = pageblocktable.level;
            ev5 ev5Var = this.a;
            if (i5 > 0) {
                int M2 = cn.M(i5 * 14);
                this.f = M2;
                M = k09.D(ev5Var, 18.0f, M2);
                this.n = M;
            } else {
                this.f = 0;
                ev5Var.getClass();
                this.n = cn.M(18.0f);
                M = cn.M(36.0f);
            }
            int i6 = size - M;
            TL_iv.pageBlockTable pageblocktable2 = this.s;
            txVar = this;
            ay n = o.n(this.a, txVar, null, pageblocktable2.title, i6, 0, pageblocktable2, Layout.Alignment.ALIGN_CENTER, 0, this.b);
            txVar.d = n;
            if (n != null) {
                i4 = cn.M(8.0f) + n.d.getHeight();
                txVar.h = i4;
                ay ayVar = txVar.d;
                ayVar.s = txVar.n;
                ayVar.w = 0;
            } else {
                txVar.h = cn.M(8.0f);
                i4 = 0;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - txVar.f, 1073741824);
            sx sxVar = txVar.c;
            sxVar.measure(makeMeasureSpec, 0);
            i3 = hd9.v(8.0f, sxVar.getMeasuredHeight(), i4);
            TL_iv.pageBlockTable pageblocktable3 = txVar.s;
            if (pageblocktable3.level > 0 && !pageblocktable3.bottom) {
                i3 += cn.M(8.0f);
            }
        } else {
            txVar = this;
            i3 = 1;
        }
        txVar.setMeasuredDimension(size, i3);
        txVar.a();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        tx txVar;
        MotionEvent motionEvent2;
        e2c e2cVar = this.e;
        int childCount = e2cVar.getChildCount();
        int i = 0;
        while (i < childCount) {
            x1c e = e2cVar.e(i);
            w1c w1cVar = e.b;
            if (w1cVar instanceof ay) {
                ay ayVar = (ay) w1cVar;
                sx sxVar = this.c;
                tx txVar2 = this;
                MotionEvent motionEvent3 = motionEvent;
                motionEvent2 = motionEvent3;
                txVar = txVar2;
                if (o.i(this.a, this.b, motionEvent3, txVar2, ayVar, e.b() + (sxVar.getPaddingLeft() - sxVar.getScrollX()) + this.f, e.c() + this.h)) {
                    return true;
                }
            } else {
                txVar = this;
                motionEvent2 = motionEvent;
            }
            i++;
            motionEvent = motionEvent2;
            this = txVar;
        }
        tx txVar3 = this;
        MotionEvent motionEvent4 = motionEvent;
        if (!o.i(txVar3.a, txVar3.b, motionEvent4, txVar3, txVar3.d, txVar3.n, 0) && !super.onTouchEvent(motionEvent4)) {
            return false;
        }
        return true;
    }

    public void setBlock(TL_iv.pageBlockTable pageblocktable) {
        boolean z;
        int i;
        this.s = pageblocktable;
        int i2 = d7c.X5;
        ((o) this.a).getClass();
        cn.x3(this.c, d7c.v0(null, i2, false));
        e2c e2cVar = this.e;
        e2cVar.U.clear();
        e2cVar.O.clear();
        e2cVar.i();
        e2cVar.setDrawLines(this.s.bordered);
        e2cVar.setStriped(this.s.striped);
        dz dzVar = this.b;
        if (dzVar != null && dzVar.K) {
            z = true;
        } else {
            z = false;
        }
        e2cVar.setRtl(z);
        if (!this.s.rows.isEmpty()) {
            TL_iv.pageTableRow pagetablerow = this.s.rows.get(0);
            int size = pagetablerow.cells.size();
            i = 0;
            for (int i3 = 0; i3 < size; i3++) {
                int i4 = pagetablerow.cells.get(i3).colspan;
                if (i4 == 0) {
                    i4 = 1;
                }
                i += i4;
            }
        } else {
            i = 0;
        }
        int size2 = this.s.rows.size();
        for (int i5 = 0; i5 < size2; i5++) {
            TL_iv.pageTableRow pagetablerow2 = this.s.rows.get(i5);
            int size3 = pagetablerow2.cells.size();
            int i6 = 0;
            for (int i7 = 0; i7 < size3; i7++) {
                TL_iv.pageTableCell pagetablecell = pagetablerow2.cells.get(i7);
                int i8 = pagetablecell.colspan;
                if (i8 == 0) {
                    i8 = 1;
                }
                int i9 = pagetablecell.rowspan;
                if (i9 == 0) {
                    i9 = 1;
                }
                if (pagetablecell.text != null) {
                    e2cVar.c(pagetablecell, i6, i5, i8);
                } else {
                    e2cVar.b(i6, i5, i8, i9);
                }
                i6 += i8;
            }
        }
        e2cVar.setColumnCount(i);
        this.r = true;
        requestLayout();
    }
}
