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
public final class hw extends FrameLayout implements iqb, ltb {
    public final an5 a;
    public final qx b;
    public final gw c;
    public ow d;
    public final jqb e;
    public int f;
    public int h;
    public int n;
    public boolean r;
    public TL_iv.pageBlockTable s;
    public final fw w;

    public hw(Activity activity, an5 an5Var, qx qxVar) {
        super(activity);
        this.w = new fw(this, (byte) 0);
        this.a = an5Var;
        this.b = qxVar;
        gw gwVar = new gw(this, activity, an5Var);
        this.c = gwVar;
        gwVar.setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
        gwVar.setClipToPadding(false);
        addView(gwVar, j0f.c(-2.0f, -1));
        jqb jqbVar = new jqb(activity, this, ((o) an5Var).Q0);
        this.e = jqbVar;
        jqbVar.setOrientation(0);
        jqbVar.setRowOrderPreserved(true);
        gwVar.addView(jqbVar, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void a() {
        int i;
        if (this.d == null) {
            i = 0;
        } else {
            i = 1;
        }
        jqb jqbVar = this.e;
        int childCount = jqbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            cqb e = jqbVar.e(i2);
            bqb bqbVar = e.b;
            if (bqbVar != null) {
                bqbVar.l((pl.M(18.0f) + (e.b() + this.f)) - this.c.getScrollX());
                e.b.j(e.c() + this.h);
                e.b.i(e.j + 10);
                e.r = i;
                i++;
            }
        }
    }

    @Override
    public final bqb c(TL_iv.pageTableCell pagetablecell, int i) {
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

    public Paint getHalfLinePaint() {
        return o.v1;
    }

    @Override
    public Paint getHeaderPaint() {
        return o.w1;
    }

    @Override
    public Paint getLinePaint() {
        return o.u1;
    }

    @Override
    public Paint getStripPaint() {
        return o.x1;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.e.invalidate();
    }

    @Override
    public final void j(bqb bqbVar, int i) {
        if (bqbVar instanceof ow) {
            an5 an5Var = this.a;
            if (!an5Var.F.isEmpty() && an5Var.G != null) {
                ow owVar = (ow) bqbVar;
                String lowerCase = owVar.d.getText().toString().toLowerCase();
                int i2 = 0;
                while (true) {
                    int indexOf = lowerCase.indexOf(an5Var.G, i2);
                    if (indexOf >= 0) {
                        int length = an5Var.G.length() + indexOf;
                        if (indexOf == 0 || pl.K1(lowerCase.charAt(indexOf - 1))) {
                            StaticLayout staticLayout = owVar.d;
                            this.b.E.put(an5Var.G + this.s + owVar.r + indexOf, Integer.valueOf(staticLayout.getLineTop(staticLayout.getLineForOffset(indexOf)) + i));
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
    public final void k(ArrayList arrayList) {
        ow owVar = this.d;
        if (owVar != null) {
            arrayList.add(owVar);
        }
        jqb jqbVar = this.e;
        int childCount = jqbVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            bqb bqbVar = jqbVar.e(i).b;
            if (bqbVar != null) {
                arrayList.add(bqbVar);
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ow owVar = this.d;
        if (owVar != null) {
            owVar.k(this);
        }
        jqb jqbVar = this.e;
        int childCount = jqbVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            bqb bqbVar = jqbVar.e(i).b;
            if (bqbVar != null) {
                bqbVar.k(this);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ow owVar = this.d;
        if (owVar != null) {
            owVar.h(this);
        }
        jqb jqbVar = this.e;
        int childCount = jqbVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            bqb bqbVar = jqbVar.e(i).b;
            if (bqbVar != null) {
                bqbVar.h(this);
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.s == null) {
            return;
        }
        ow owVar = this.d;
        an5 an5Var = this.a;
        if (owVar != null) {
            canvas.save();
            canvas.translate(this.n, 0.0f);
            o.s(an5Var, canvas, this, 0);
            this.d.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, an5Var, this.s, getMeasuredHeight());
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(ag6.M0(2131754850, null));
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
        gw gwVar = this.c;
        gwVar.layout(i5, i6, gwVar.getMeasuredWidth() + i5, gwVar.getMeasuredHeight() + this.h);
        if (this.r) {
            qx qxVar = this.b;
            if (qxVar != null && qxVar.H) {
                gwVar.setScrollX(pl.M(36.0f) + (this.e.getMeasuredWidth() - gwVar.getMeasuredWidth()));
            } else {
                gwVar.setScrollX(0);
            }
            this.r = false;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        hw hwVar;
        int i3;
        int M;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockTable pageblocktable = this.s;
        if (pageblocktable != null) {
            int i5 = pageblocktable.level;
            an5 an5Var = this.a;
            if (i5 > 0) {
                int M2 = pl.M(i5 * 14);
                this.f = M2;
                M = xq8.C(an5Var, 18.0f, M2);
                this.n = M;
            } else {
                this.f = 0;
                an5Var.getClass();
                this.n = pl.M(18.0f);
                M = pl.M(36.0f);
            }
            int i6 = size - M;
            TL_iv.pageBlockTable pageblocktable2 = this.s;
            hwVar = this;
            ow n = o.n(this.a, hwVar, null, pageblocktable2.title, i6, 0, pageblocktable2, Layout.Alignment.ALIGN_CENTER, 0, this.b);
            hwVar.d = n;
            if (n != null) {
                i4 = pl.M(8.0f) + n.d.getHeight();
                hwVar.h = i4;
                ow owVar = hwVar.d;
                owVar.s = hwVar.n;
                owVar.w = 0;
            } else {
                hwVar.h = pl.M(8.0f);
                i4 = 0;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - hwVar.f, 1073741824);
            gw gwVar = hwVar.c;
            gwVar.measure(makeMeasureSpec, 0);
            i3 = io9.v(8.0f, gwVar.getMeasuredHeight(), i4);
            TL_iv.pageBlockTable pageblocktable3 = hwVar.s;
            if (pageblocktable3.level > 0 && !pageblocktable3.bottom) {
                i3 += pl.M(8.0f);
            }
        } else {
            hwVar = this;
            i3 = 1;
        }
        hwVar.setMeasuredDimension(size, i3);
        hwVar.a();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        hw hwVar;
        MotionEvent motionEvent2;
        jqb jqbVar = this.e;
        int childCount = jqbVar.getChildCount();
        int i = 0;
        while (i < childCount) {
            cqb e = jqbVar.e(i);
            bqb bqbVar = e.b;
            if (bqbVar instanceof ow) {
                ow owVar = (ow) bqbVar;
                gw gwVar = this.c;
                hw hwVar2 = this;
                MotionEvent motionEvent3 = motionEvent;
                motionEvent2 = motionEvent3;
                hwVar = hwVar2;
                if (o.i(this.a, this.b, motionEvent3, hwVar2, owVar, e.b() + (gwVar.getPaddingLeft() - gwVar.getScrollX()) + this.f, e.c() + this.h)) {
                    return true;
                }
            } else {
                hwVar = this;
                motionEvent2 = motionEvent;
            }
            i++;
            motionEvent = motionEvent2;
            this = hwVar;
        }
        hw hwVar3 = this;
        MotionEvent motionEvent4 = motionEvent;
        if (!o.i(hwVar3.a, hwVar3.b, motionEvent4, hwVar3, hwVar3.d, hwVar3.n, 0) && !super.onTouchEvent(motionEvent4)) {
            return false;
        }
        return true;
    }

    public void setBlock(TL_iv.pageBlockTable pageblocktable) {
        boolean z;
        int i;
        this.s = pageblocktable;
        int i2 = lvb.d6;
        ((o) this.a).getClass();
        pl.v3(this.c, lvb.w0(null, i2, false));
        jqb jqbVar = this.e;
        jqbVar.R.clear();
        jqbVar.L.clear();
        jqbVar.i();
        jqbVar.setDrawLines(this.s.bordered);
        jqbVar.setStriped(this.s.striped);
        qx qxVar = this.b;
        if (qxVar != null && qxVar.H) {
            z = true;
        } else {
            z = false;
        }
        jqbVar.setRtl(z);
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
                    jqbVar.c(pagetablecell, i6, i5, i8);
                } else {
                    jqbVar.b(i6, i5, i8, i9);
                }
                i6 += i8;
            }
        }
        jqbVar.setColumnCount(i);
        this.r = true;
        requestLayout();
    }
}
