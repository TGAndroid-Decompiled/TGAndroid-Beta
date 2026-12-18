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
public final class tw extends FrameLayout implements i1c, j4c {
    public final bu5 a;
    public final dy b;
    public final sw c;
    public ax d;
    public final j1c e;
    public int f;
    public int h;
    public int n;
    public boolean r;
    public TL_iv.pageBlockTable s;
    public final rw w;

    public tw(Activity activity, bu5 bu5Var, dy dyVar) {
        super(activity);
        this.w = new rw(this, (byte) 0);
        this.a = bu5Var;
        this.b = dyVar;
        sw swVar = new sw(this, activity, bu5Var);
        this.c = swVar;
        swVar.setPadding(cm.M(18.0f), 0, cm.M(18.0f), 0);
        swVar.setClipToPadding(false);
        addView(swVar, zdf.c(-2.0f, -1));
        j1c j1cVar = new j1c(activity, this, ((o) bu5Var).T0);
        this.e = j1cVar;
        j1cVar.setOrientation(0);
        j1cVar.setRowOrderPreserved(true);
        swVar.addView(j1cVar, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void a() {
        int i;
        if (this.d == null) {
            i = 0;
        } else {
            i = 1;
        }
        j1c j1cVar = this.e;
        int childCount = j1cVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            c1c e = j1cVar.e(i2);
            b1c b1cVar = e.b;
            if (b1cVar != null) {
                b1cVar.l((cm.M(18.0f) + (e.b() + this.f)) - this.c.getScrollX());
                e.b.j(e.c() + this.h);
                e.b.i(e.j + 10);
                e.r = i;
                i++;
            }
        }
    }

    @Override
    public final b1c c(TL_iv.pageTableCell pagetablecell, int i) {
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
    public final void j(ArrayList arrayList) {
        ax axVar = this.d;
        if (axVar != null) {
            arrayList.add(axVar);
        }
        j1c j1cVar = this.e;
        int childCount = j1cVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            b1c b1cVar = j1cVar.e(i).b;
            if (b1cVar != null) {
                arrayList.add(b1cVar);
            }
        }
    }

    @Override
    public final void k(b1c b1cVar, int i) {
        if (b1cVar instanceof ax) {
            bu5 bu5Var = this.a;
            if (!bu5Var.I.isEmpty() && bu5Var.J != null) {
                ax axVar = (ax) b1cVar;
                String lowerCase = axVar.d.getText().toString().toLowerCase();
                int i2 = 0;
                while (true) {
                    int indexOf = lowerCase.indexOf(bu5Var.J, i2);
                    if (indexOf >= 0) {
                        int length = bu5Var.J.length() + indexOf;
                        if (indexOf == 0 || cm.L1(lowerCase.charAt(indexOf - 1))) {
                            StaticLayout staticLayout = axVar.d;
                            this.b.H.put(bu5Var.J + this.s + axVar.r + indexOf, Integer.valueOf(staticLayout.getLineTop(staticLayout.getLineForOffset(indexOf)) + i));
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
        ax axVar = this.d;
        if (axVar != null) {
            axVar.k(this);
        }
        j1c j1cVar = this.e;
        int childCount = j1cVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            b1c b1cVar = j1cVar.e(i).b;
            if (b1cVar != null) {
                b1cVar.k(this);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ax axVar = this.d;
        if (axVar != null) {
            axVar.h(this);
        }
        j1c j1cVar = this.e;
        int childCount = j1cVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            b1c b1cVar = j1cVar.e(i).b;
            if (b1cVar != null) {
                b1cVar.h(this);
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.s == null) {
            return;
        }
        ax axVar = this.d;
        bu5 bu5Var = this.a;
        if (axVar != null) {
            canvas.save();
            canvas.translate(this.n, 0.0f);
            o.s(bu5Var, canvas, this, 0);
            this.d.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, bu5Var, this.s, getMeasuredHeight());
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(on6.M0(2131754850, null));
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
        sw swVar = this.c;
        swVar.layout(i5, i6, swVar.getMeasuredWidth() + i5, swVar.getMeasuredHeight() + this.h);
        if (this.r) {
            dy dyVar = this.b;
            if (dyVar != null && dyVar.K) {
                swVar.setScrollX(cm.M(36.0f) + (this.e.getMeasuredWidth() - swVar.getMeasuredWidth()));
            } else {
                swVar.setScrollX(0);
            }
            this.r = false;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        tw twVar;
        int i3;
        int M;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockTable pageblocktable = this.s;
        if (pageblocktable != null) {
            int i5 = pageblocktable.level;
            bu5 bu5Var = this.a;
            if (i5 > 0) {
                int M2 = cm.M(i5 * 14);
                this.f = M2;
                M = wz8.D(bu5Var, 18.0f, M2);
                this.n = M;
            } else {
                this.f = 0;
                bu5Var.getClass();
                this.n = cm.M(18.0f);
                M = cm.M(36.0f);
            }
            int i6 = size - M;
            TL_iv.pageBlockTable pageblocktable2 = this.s;
            twVar = this;
            ax n = o.n(this.a, twVar, null, pageblocktable2.title, i6, 0, pageblocktable2, Layout.Alignment.ALIGN_CENTER, 0, this.b);
            twVar.d = n;
            if (n != null) {
                i4 = cm.M(8.0f) + n.d.getHeight();
                twVar.h = i4;
                ax axVar = twVar.d;
                axVar.s = twVar.n;
                axVar.w = 0;
            } else {
                twVar.h = cm.M(8.0f);
                i4 = 0;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - twVar.f, 1073741824);
            sw swVar = twVar.c;
            swVar.measure(makeMeasureSpec, 0);
            i3 = le9.w(8.0f, swVar.getMeasuredHeight(), i4);
            TL_iv.pageBlockTable pageblocktable3 = twVar.s;
            if (pageblocktable3.level > 0 && !pageblocktable3.bottom) {
                i3 += cm.M(8.0f);
            }
        } else {
            twVar = this;
            i3 = 1;
        }
        twVar.setMeasuredDimension(size, i3);
        twVar.a();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        tw twVar;
        MotionEvent motionEvent2;
        j1c j1cVar = this.e;
        int childCount = j1cVar.getChildCount();
        int i = 0;
        while (i < childCount) {
            c1c e = j1cVar.e(i);
            b1c b1cVar = e.b;
            if (b1cVar instanceof ax) {
                ax axVar = (ax) b1cVar;
                sw swVar = this.c;
                tw twVar2 = this;
                MotionEvent motionEvent3 = motionEvent;
                motionEvent2 = motionEvent3;
                twVar = twVar2;
                if (o.i(this.a, this.b, motionEvent3, twVar2, axVar, e.b() + (swVar.getPaddingLeft() - swVar.getScrollX()) + this.f, e.c() + this.h)) {
                    return true;
                }
            } else {
                twVar = this;
                motionEvent2 = motionEvent;
            }
            i++;
            motionEvent = motionEvent2;
            this = twVar;
        }
        tw twVar3 = this;
        MotionEvent motionEvent4 = motionEvent;
        if (!o.i(twVar3.a, twVar3.b, motionEvent4, twVar3, twVar3.d, twVar3.n, 0) && !super.onTouchEvent(motionEvent4)) {
            return false;
        }
        return true;
    }

    public void setBlock(TL_iv.pageBlockTable pageblocktable) {
        boolean z;
        int i;
        this.s = pageblocktable;
        int i2 = j6c.X5;
        ((o) this.a).getClass();
        cm.w3(this.c, j6c.v0(null, i2, false));
        j1c j1cVar = this.e;
        j1cVar.U.clear();
        j1cVar.O.clear();
        j1cVar.i();
        j1cVar.setDrawLines(this.s.bordered);
        j1cVar.setStriped(this.s.striped);
        dy dyVar = this.b;
        if (dyVar != null && dyVar.K) {
            z = true;
        } else {
            z = false;
        }
        j1cVar.setRtl(z);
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
                    j1cVar.c(pagetablecell, i6, i5, i8);
                } else {
                    j1cVar.b(i6, i5, i8, i9);
                }
                i6 += i8;
            }
        }
        j1cVar.setColumnCount(i);
        this.r = true;
        requestLayout();
    }
}
