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
public final class rx extends FrameLayout implements omd, ppd {
    public final zu5 a;
    public final bz b;
    public final qx c;
    public yx d;
    public final pmd e;
    public int f;
    public int h;
    public int n;
    public boolean r;
    public TL_iv.pageBlockTable s;
    public final px w;

    public rx(Activity activity, zu5 zu5Var, bz bzVar) {
        super(activity);
        this.w = new px(this, (byte) 0);
        this.a = zu5Var;
        this.b = bzVar;
        qx qxVar = new qx(this, activity, zu5Var);
        this.c = qxVar;
        qxVar.setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
        qxVar.setClipToPadding(false);
        addView(qxVar, tzg.c(-2.0f, -1));
        pmd pmdVar = new pmd(activity, this, ((o) zu5Var).T0);
        this.e = pmdVar;
        pmdVar.setOrientation(0);
        pmdVar.setRowOrderPreserved(true);
        qxVar.addView(pmdVar, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void a() {
        int i;
        if (this.d == null) {
            i = 0;
        } else {
            i = 1;
        }
        pmd pmdVar = this.e;
        int childCount = pmdVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            imd e = pmdVar.e(i2);
            hmd hmdVar = e.b;
            if (hmdVar != null) {
                hmdVar.l((an.M(18.0f) + (e.b() + this.f)) - this.c.getScrollX());
                e.b.j(e.c() + this.h);
                e.b.i(e.j + 10);
                e.r = i;
                i++;
            }
        }
    }

    @Override
    public final hmd c(TL_iv.pageTableCell pagetablecell, int i) {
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
        yx yxVar = this.d;
        if (yxVar != null) {
            arrayList.add(yxVar);
        }
        pmd pmdVar = this.e;
        int childCount = pmdVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            hmd hmdVar = pmdVar.e(i).b;
            if (hmdVar != null) {
                arrayList.add(hmdVar);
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
    public final void j(hmd hmdVar, int i) {
        if (hmdVar instanceof yx) {
            zu5 zu5Var = this.a;
            if (!zu5Var.I.isEmpty() && zu5Var.J != null) {
                yx yxVar = (yx) hmdVar;
                String lowerCase = yxVar.d.getText().toString().toLowerCase();
                int i2 = 0;
                while (true) {
                    int indexOf = lowerCase.indexOf(zu5Var.J, i2);
                    if (indexOf >= 0) {
                        int length = zu5Var.J.length() + indexOf;
                        if (indexOf == 0 || an.M1(lowerCase.charAt(indexOf - 1))) {
                            StaticLayout staticLayout = yxVar.d;
                            this.b.H.put(zu5Var.J + this.s + yxVar.r + indexOf, Integer.valueOf(staticLayout.getLineTop(staticLayout.getLineForOffset(indexOf)) + i));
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
        yx yxVar = this.d;
        if (yxVar != null) {
            yxVar.k(this);
        }
        pmd pmdVar = this.e;
        int childCount = pmdVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            hmd hmdVar = pmdVar.e(i).b;
            if (hmdVar != null) {
                hmdVar.k(this);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yx yxVar = this.d;
        if (yxVar != null) {
            yxVar.h(this);
        }
        pmd pmdVar = this.e;
        int childCount = pmdVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            hmd hmdVar = pmdVar.e(i).b;
            if (hmdVar != null) {
                hmdVar.h(this);
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.s == null) {
            return;
        }
        yx yxVar = this.d;
        zu5 zu5Var = this.a;
        if (yxVar != null) {
            canvas.save();
            canvas.translate(this.n, 0.0f);
            o.s(zu5Var, canvas, this, 0);
            this.d.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, zu5Var, this.s, getMeasuredHeight());
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(qo6.M0(2131754850, null));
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
        qx qxVar = this.c;
        qxVar.layout(i5, i6, qxVar.getMeasuredWidth() + i5, qxVar.getMeasuredHeight() + this.h);
        if (this.r) {
            bz bzVar = this.b;
            if (bzVar != null && bzVar.K) {
                qxVar.setScrollX(an.M(36.0f) + (this.e.getMeasuredWidth() - qxVar.getMeasuredWidth()));
            } else {
                qxVar.setScrollX(0);
            }
            this.r = false;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        rx rxVar;
        int i3;
        int M;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockTable pageblocktable = this.s;
        if (pageblocktable != null) {
            int i5 = pageblocktable.level;
            zu5 zu5Var = this.a;
            if (i5 > 0) {
                int M2 = an.M(i5 * 14);
                this.f = M2;
                M = g19.D(zu5Var, 18.0f, M2);
                this.n = M;
            } else {
                this.f = 0;
                zu5Var.getClass();
                this.n = an.M(18.0f);
                M = an.M(36.0f);
            }
            int i6 = size - M;
            TL_iv.pageBlockTable pageblocktable2 = this.s;
            rxVar = this;
            yx n = o.n(this.a, rxVar, null, pageblocktable2.title, i6, 0, pageblocktable2, Layout.Alignment.ALIGN_CENTER, 0, this.b);
            rxVar.d = n;
            if (n != null) {
                i4 = an.M(8.0f) + n.d.getHeight();
                rxVar.h = i4;
                yx yxVar = rxVar.d;
                yxVar.s = rxVar.n;
                yxVar.w = 0;
            } else {
                rxVar.h = an.M(8.0f);
                i4 = 0;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - rxVar.f, 1073741824);
            qx qxVar = rxVar.c;
            qxVar.measure(makeMeasureSpec, 0);
            i3 = de9.v(8.0f, qxVar.getMeasuredHeight(), i4);
            TL_iv.pageBlockTable pageblocktable3 = rxVar.s;
            if (pageblocktable3.level > 0 && !pageblocktable3.bottom) {
                i3 += an.M(8.0f);
            }
        } else {
            rxVar = this;
            i3 = 1;
        }
        rxVar.setMeasuredDimension(size, i3);
        rxVar.a();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        rx rxVar;
        MotionEvent motionEvent2;
        pmd pmdVar = this.e;
        int childCount = pmdVar.getChildCount();
        int i = 0;
        while (i < childCount) {
            imd e = pmdVar.e(i);
            hmd hmdVar = e.b;
            if (hmdVar instanceof yx) {
                yx yxVar = (yx) hmdVar;
                qx qxVar = this.c;
                rx rxVar2 = this;
                MotionEvent motionEvent3 = motionEvent;
                motionEvent2 = motionEvent3;
                rxVar = rxVar2;
                if (o.i(this.a, this.b, motionEvent3, rxVar2, yxVar, e.b() + (qxVar.getPaddingLeft() - qxVar.getScrollX()) + this.f, e.c() + this.h)) {
                    return true;
                }
            } else {
                rxVar = this;
                motionEvent2 = motionEvent;
            }
            i++;
            motionEvent = motionEvent2;
            this = rxVar;
        }
        rx rxVar3 = this;
        MotionEvent motionEvent4 = motionEvent;
        if (!o.i(rxVar3.a, rxVar3.b, motionEvent4, rxVar3, rxVar3.d, rxVar3.n, 0) && !super.onTouchEvent(motionEvent4)) {
            return false;
        }
        return true;
    }

    public void setBlock(TL_iv.pageBlockTable pageblocktable) {
        boolean z;
        int i;
        this.s = pageblocktable;
        int i2 = ord.X5;
        ((o) this.a).getClass();
        an.y3(this.c, ord.v0(null, i2, false));
        pmd pmdVar = this.e;
        pmdVar.U.clear();
        pmdVar.O.clear();
        pmdVar.i();
        pmdVar.setDrawLines(this.s.bordered);
        pmdVar.setStriped(this.s.striped);
        bz bzVar = this.b;
        if (bzVar != null && bzVar.K) {
            z = true;
        } else {
            z = false;
        }
        pmdVar.setRtl(z);
        if (!this.s.rows.isEmpty()) {
            l6c l6cVar = this.s.rows.get(0);
            int size = l6cVar.cells.size();
            i = 0;
            for (int i3 = 0; i3 < size; i3++) {
                int i4 = l6cVar.cells.get(i3).colspan;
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
            l6c l6cVar2 = this.s.rows.get(i5);
            int size3 = l6cVar2.cells.size();
            int i6 = 0;
            for (int i7 = 0; i7 < size3; i7++) {
                TL_iv.pageTableCell pagetablecell = l6cVar2.cells.get(i7);
                int i8 = pagetablecell.colspan;
                if (i8 == 0) {
                    i8 = 1;
                }
                int i9 = pagetablecell.rowspan;
                if (i9 == 0) {
                    i9 = 1;
                }
                if (pagetablecell.text != null) {
                    pmdVar.c(pagetablecell, i6, i5, i8);
                } else {
                    pmdVar.b(i6, i5, i8, i9);
                }
                i6 += i8;
            }
        }
        pmdVar.setColumnCount(i);
        this.r = true;
        requestLayout();
    }
}
