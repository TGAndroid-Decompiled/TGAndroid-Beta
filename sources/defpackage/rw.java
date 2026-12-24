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
public final class rw extends FrameLayout implements nvb, pyb {
    public final up5 a;
    public final ay b;
    public final qw c;
    public yw d;
    public final ovb e;
    public int f;
    public int h;
    public int n;
    public boolean r;
    public TL_iv.pageBlockTable s;
    public final pw w;

    public rw(Activity activity, up5 up5Var, ay ayVar) {
        super(activity);
        this.w = new pw(this, (byte) 0);
        this.a = up5Var;
        this.b = ayVar;
        qw qwVar = new qw(this, activity, up5Var);
        this.c = qwVar;
        qwVar.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
        qwVar.setClipToPadding(false);
        addView(qwVar, o6f.c(-2.0f, -1));
        ovb ovbVar = new ovb(activity, this, ((o) up5Var).Q0);
        this.e = ovbVar;
        ovbVar.setOrientation(0);
        ovbVar.setRowOrderPreserved(true);
        qwVar.addView(ovbVar, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void a() {
        int i;
        if (this.d == null) {
            i = 0;
        } else {
            i = 1;
        }
        ovb ovbVar = this.e;
        int childCount = ovbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            hvb e = ovbVar.e(i2);
            gvb gvbVar = e.b;
            if (gvbVar != null) {
                gvbVar.l((bm.M(18.0f) + (e.b() + this.f)) - this.c.getScrollX());
                e.b.j(e.c() + this.h);
                e.b.i(e.j + 10);
                e.r = i;
                i++;
            }
        }
    }

    @Override
    public final gvb c(TL_iv.pageTableCell pagetablecell, int i) {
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
    public final void j(ArrayList arrayList) {
        yw ywVar = this.d;
        if (ywVar != null) {
            arrayList.add(ywVar);
        }
        ovb ovbVar = this.e;
        int childCount = ovbVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            gvb gvbVar = ovbVar.e(i).b;
            if (gvbVar != null) {
                arrayList.add(gvbVar);
            }
        }
    }

    @Override
    public final void k(gvb gvbVar, int i) {
        if (gvbVar instanceof yw) {
            up5 up5Var = this.a;
            if (!up5Var.F.isEmpty() && up5Var.G != null) {
                yw ywVar = (yw) gvbVar;
                String lowerCase = ywVar.d.getText().toString().toLowerCase();
                int i2 = 0;
                while (true) {
                    int indexOf = lowerCase.indexOf(up5Var.G, i2);
                    if (indexOf >= 0) {
                        int length = up5Var.G.length() + indexOf;
                        if (indexOf == 0 || bm.M1(lowerCase.charAt(indexOf - 1))) {
                            StaticLayout staticLayout = ywVar.d;
                            this.b.E.put(up5Var.G + this.s + ywVar.r + indexOf, Integer.valueOf(staticLayout.getLineTop(staticLayout.getLineForOffset(indexOf)) + i));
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
        yw ywVar = this.d;
        if (ywVar != null) {
            ywVar.k(this);
        }
        ovb ovbVar = this.e;
        int childCount = ovbVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            gvb gvbVar = ovbVar.e(i).b;
            if (gvbVar != null) {
                gvbVar.k(this);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yw ywVar = this.d;
        if (ywVar != null) {
            ywVar.h(this);
        }
        ovb ovbVar = this.e;
        int childCount = ovbVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            gvb gvbVar = ovbVar.e(i).b;
            if (gvbVar != null) {
                gvbVar.h(this);
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.s == null) {
            return;
        }
        yw ywVar = this.d;
        up5 up5Var = this.a;
        if (ywVar != null) {
            canvas.save();
            canvas.translate(this.n, 0.0f);
            o.s(up5Var, canvas, this, 0);
            this.d.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, up5Var, this.s, getMeasuredHeight());
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(wi6.M0(2131754850, null));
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
        qw qwVar = this.c;
        qwVar.layout(i5, i6, qwVar.getMeasuredWidth() + i5, qwVar.getMeasuredHeight() + this.h);
        if (this.r) {
            ay ayVar = this.b;
            if (ayVar != null && ayVar.H) {
                qwVar.setScrollX(bm.M(36.0f) + (this.e.getMeasuredWidth() - qwVar.getMeasuredWidth()));
            } else {
                qwVar.setScrollX(0);
            }
            this.r = false;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        rw rwVar;
        int i3;
        int M;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockTable pageblocktable = this.s;
        if (pageblocktable != null) {
            int i5 = pageblocktable.level;
            up5 up5Var = this.a;
            if (i5 > 0) {
                int M2 = bm.M(i5 * 14);
                this.f = M2;
                M = vu8.D(up5Var, 18.0f, M2);
                this.n = M;
            } else {
                this.f = 0;
                up5Var.getClass();
                this.n = bm.M(18.0f);
                M = bm.M(36.0f);
            }
            int i6 = size - M;
            TL_iv.pageBlockTable pageblocktable2 = this.s;
            rwVar = this;
            yw n = o.n(this.a, rwVar, null, pageblocktable2.title, i6, 0, pageblocktable2, Layout.Alignment.ALIGN_CENTER, 0, this.b);
            rwVar.d = n;
            if (n != null) {
                i4 = bm.M(8.0f) + n.d.getHeight();
                rwVar.h = i4;
                yw ywVar = rwVar.d;
                ywVar.s = rwVar.n;
                ywVar.w = 0;
            } else {
                rwVar.h = bm.M(8.0f);
                i4 = 0;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - rwVar.f, 1073741824);
            qw qwVar = rwVar.c;
            qwVar.measure(makeMeasureSpec, 0);
            i3 = nu9.w(8.0f, qwVar.getMeasuredHeight(), i4);
            TL_iv.pageBlockTable pageblocktable3 = rwVar.s;
            if (pageblocktable3.level > 0 && !pageblocktable3.bottom) {
                i3 += bm.M(8.0f);
            }
        } else {
            rwVar = this;
            i3 = 1;
        }
        rwVar.setMeasuredDimension(size, i3);
        rwVar.a();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        rw rwVar;
        MotionEvent motionEvent2;
        ovb ovbVar = this.e;
        int childCount = ovbVar.getChildCount();
        int i = 0;
        while (i < childCount) {
            hvb e = ovbVar.e(i);
            gvb gvbVar = e.b;
            if (gvbVar instanceof yw) {
                yw ywVar = (yw) gvbVar;
                qw qwVar = this.c;
                rw rwVar2 = this;
                MotionEvent motionEvent3 = motionEvent;
                motionEvent2 = motionEvent3;
                rwVar = rwVar2;
                if (o.i(this.a, this.b, motionEvent3, rwVar2, ywVar, e.b() + (qwVar.getPaddingLeft() - qwVar.getScrollX()) + this.f, e.c() + this.h)) {
                    return true;
                }
            } else {
                rwVar = this;
                motionEvent2 = motionEvent;
            }
            i++;
            motionEvent = motionEvent2;
            this = rwVar;
        }
        rw rwVar3 = this;
        MotionEvent motionEvent4 = motionEvent;
        if (!o.i(rwVar3.a, rwVar3.b, motionEvent4, rwVar3, rwVar3.d, rwVar3.n, 0) && !super.onTouchEvent(motionEvent4)) {
            return false;
        }
        return true;
    }

    public void setBlock(TL_iv.pageBlockTable pageblocktable) {
        boolean z;
        int i;
        this.s = pageblocktable;
        int i2 = p0c.X5;
        ((o) this.a).getClass();
        bm.x3(this.c, p0c.v0(null, i2, false));
        ovb ovbVar = this.e;
        ovbVar.R.clear();
        ovbVar.L.clear();
        ovbVar.i();
        ovbVar.setDrawLines(this.s.bordered);
        ovbVar.setStriped(this.s.striped);
        ay ayVar = this.b;
        if (ayVar != null && ayVar.H) {
            z = true;
        } else {
            z = false;
        }
        ovbVar.setRtl(z);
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
                    ovbVar.c(pagetablecell, i6, i5, i8);
                } else {
                    ovbVar.b(i6, i5, i8, i9);
                }
                i6 += i8;
            }
        }
        ovbVar.setColumnCount(i);
        this.r = true;
        requestLayout();
    }
}
