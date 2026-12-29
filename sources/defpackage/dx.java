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
import org.telegram.ui.l;
public final class dx extends FrameLayout implements bhe, xje {
    public final mp5 a;
    public final my b;
    public final cx c;
    public kx d;
    public final che e;
    public int f;
    public int h;
    public int n;
    public boolean r;
    public TL_iv.pageBlockTable s;
    public final bx w;

    public dx(Activity activity, mp5 mp5Var, my myVar) {
        super(activity);
        this.w = new bx(this, (byte) 0);
        this.a = mp5Var;
        this.b = myVar;
        cx cxVar = new cx(this, activity, mp5Var);
        this.c = cxVar;
        cxVar.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
        cxVar.setClipToPadding(false);
        addView(cxVar, euh.c(-2.0f, -1));
        che cheVar = new che(activity, this, ((l) mp5Var).T0);
        this.e = cheVar;
        cheVar.setOrientation(0);
        cheVar.setRowOrderPreserved(true);
        cxVar.addView(cheVar, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void a() {
        int i;
        if (this.d == null) {
            i = 0;
        } else {
            i = 1;
        }
        che cheVar = this.e;
        int childCount = cheVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            wge e = cheVar.e(i2);
            vge vgeVar = e.b;
            if (vgeVar != null) {
                vgeVar.l((nm.M(18.0f) + (e.b() + this.f)) - this.c.getScrollX());
                e.b.j(e.c() + this.h);
                e.b.i(e.j + 10);
                e.r = i;
                i++;
            }
        }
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
        return l.y1;
    }

    @Override
    public Paint getHeaderPaint() {
        return l.z1;
    }

    @Override
    public Paint getLinePaint() {
        return l.x1;
    }

    @Override
    public Paint getStripPaint() {
        return l.A1;
    }

    @Override
    public final void h(ArrayList arrayList) {
        kx kxVar = this.d;
        if (kxVar != null) {
            arrayList.add(kxVar);
        }
        che cheVar = this.e;
        int childCount = cheVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            vge vgeVar = cheVar.e(i).b;
            if (vgeVar != null) {
                arrayList.add(vgeVar);
            }
        }
    }

    @Override
    public final void i(vge vgeVar, int i) {
        if (vgeVar instanceof kx) {
            mp5 mp5Var = this.a;
            if (!mp5Var.I.isEmpty() && mp5Var.J != null) {
                kx kxVar = (kx) vgeVar;
                String lowerCase = kxVar.d.getText().toString().toLowerCase();
                int i2 = 0;
                while (true) {
                    int indexOf = lowerCase.indexOf(mp5Var.J, i2);
                    if (indexOf >= 0) {
                        int length = mp5Var.J.length() + indexOf;
                        if (indexOf == 0 || nm.M1(lowerCase.charAt(indexOf - 1))) {
                            StaticLayout staticLayout = kxVar.d;
                            this.b.H.put(mp5Var.J + this.s + kxVar.r + indexOf, Integer.valueOf(staticLayout.getLineTop(staticLayout.getLineForOffset(indexOf)) + i));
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
    public final void invalidate() {
        super.invalidate();
        this.e.invalidate();
    }

    @Override
    public final vge k(ikc ikcVar, int i) {
        Layout.Alignment alignment;
        if (ikcVar == null) {
            return null;
        }
        if (ikcVar.align_right) {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        } else if (ikcVar.align_center) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        } else {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        }
        Layout.Alignment alignment2 = alignment;
        return l.n(this.a, this, null, ikcVar.text, i, -1, this.s, alignment2, 0, this.b);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kx kxVar = this.d;
        if (kxVar != null) {
            kxVar.k(this);
        }
        che cheVar = this.e;
        int childCount = cheVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            vge vgeVar = cheVar.e(i).b;
            if (vgeVar != null) {
                vgeVar.k(this);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kx kxVar = this.d;
        if (kxVar != null) {
            kxVar.h(this);
        }
        che cheVar = this.e;
        int childCount = cheVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            vge vgeVar = cheVar.e(i).b;
            if (vgeVar != null) {
                vgeVar.h(this);
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.s == null) {
            return;
        }
        kx kxVar = this.d;
        mp5 mp5Var = this.a;
        if (kxVar != null) {
            canvas.save();
            canvas.translate(this.n, 0.0f);
            l.s(mp5Var, canvas, this, 0);
            this.d.d(canvas, this);
            canvas.restore();
        }
        l.r(canvas, mp5Var, this.s, getMeasuredHeight());
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(fj6.M0(2131754850, null));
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
        cx cxVar = this.c;
        cxVar.layout(i5, i6, cxVar.getMeasuredWidth() + i5, cxVar.getMeasuredHeight() + this.h);
        if (this.r) {
            my myVar = this.b;
            if (myVar != null && myVar.K) {
                cxVar.setScrollX(nm.M(36.0f) + (this.e.getMeasuredWidth() - cxVar.getMeasuredWidth()));
            } else {
                cxVar.setScrollX(0);
            }
            this.r = false;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        dx dxVar;
        int i3;
        int M;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockTable pageblocktable = this.s;
        if (pageblocktable != null) {
            int i5 = pageblocktable.level;
            mp5 mp5Var = this.a;
            if (i5 > 0) {
                int M2 = nm.M(i5 * 14);
                this.f = M2;
                M = nu8.D(mp5Var, 18.0f, M2);
                this.n = M;
            } else {
                this.f = 0;
                mp5Var.getClass();
                this.n = nm.M(18.0f);
                M = nm.M(36.0f);
            }
            int i6 = size - M;
            TL_iv.pageBlockTable pageblocktable2 = this.s;
            dxVar = this;
            kx n = l.n(this.a, dxVar, null, pageblocktable2.title, i6, 0, pageblocktable2, Layout.Alignment.ALIGN_CENTER, 0, this.b);
            dxVar.d = n;
            if (n != null) {
                i4 = nm.M(8.0f) + n.d.getHeight();
                dxVar.h = i4;
                kx kxVar = dxVar.d;
                kxVar.s = dxVar.n;
                kxVar.w = 0;
            } else {
                dxVar.h = nm.M(8.0f);
                i4 = 0;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - dxVar.f, 1073741824);
            cx cxVar = dxVar.c;
            cxVar.measure(makeMeasureSpec, 0);
            i3 = y69.v(8.0f, cxVar.getMeasuredHeight(), i4);
            TL_iv.pageBlockTable pageblocktable3 = dxVar.s;
            if (pageblocktable3.level > 0 && !pageblocktable3.bottom) {
                i3 += nm.M(8.0f);
            }
        } else {
            dxVar = this;
            i3 = 1;
        }
        dxVar.setMeasuredDimension(size, i3);
        dxVar.a();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        dx dxVar;
        MotionEvent motionEvent2;
        che cheVar = this.e;
        int childCount = cheVar.getChildCount();
        int i = 0;
        while (i < childCount) {
            wge e = cheVar.e(i);
            vge vgeVar = e.b;
            if (vgeVar instanceof kx) {
                kx kxVar = (kx) vgeVar;
                cx cxVar = this.c;
                dx dxVar2 = this;
                MotionEvent motionEvent3 = motionEvent;
                motionEvent2 = motionEvent3;
                dxVar = dxVar2;
                if (l.i(this.a, this.b, motionEvent3, dxVar2, kxVar, e.b() + (cxVar.getPaddingLeft() - cxVar.getScrollX()) + this.f, e.c() + this.h)) {
                    return true;
                }
            } else {
                dxVar = this;
                motionEvent2 = motionEvent;
            }
            i++;
            motionEvent = motionEvent2;
            this = dxVar;
        }
        dx dxVar3 = this;
        MotionEvent motionEvent4 = motionEvent;
        if (!l.i(dxVar3.a, dxVar3.b, motionEvent4, dxVar3, dxVar3.d, dxVar3.n, 0) && !super.onTouchEvent(motionEvent4)) {
            return false;
        }
        return true;
    }

    public void setBlock(TL_iv.pageBlockTable pageblocktable) {
        boolean z;
        int i;
        this.s = pageblocktable;
        int i2 = yle.X5;
        ((l) this.a).getClass();
        nm.y3(this.c, yle.v0(null, i2, false));
        che cheVar = this.e;
        cheVar.U.clear();
        cheVar.O.clear();
        cheVar.i();
        cheVar.setDrawLines(this.s.bordered);
        cheVar.setStriped(this.s.striped);
        my myVar = this.b;
        if (myVar != null && myVar.K) {
            z = true;
        } else {
            z = false;
        }
        cheVar.setRtl(z);
        if (!this.s.rows.isEmpty()) {
            jkc jkcVar = this.s.rows.get(0);
            int size = jkcVar.cells.size();
            i = 0;
            for (int i3 = 0; i3 < size; i3++) {
                int i4 = jkcVar.cells.get(i3).colspan;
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
            jkc jkcVar2 = this.s.rows.get(i5);
            int size3 = jkcVar2.cells.size();
            int i6 = 0;
            for (int i7 = 0; i7 < size3; i7++) {
                ikc ikcVar = jkcVar2.cells.get(i7);
                int i8 = ikcVar.colspan;
                if (i8 == 0) {
                    i8 = 1;
                }
                int i9 = ikcVar.rowspan;
                if (i9 == 0) {
                    i9 = 1;
                }
                if (ikcVar.text != null) {
                    cheVar.c(ikcVar, i6, i5, i8);
                } else {
                    cheVar.b(i6, i5, i8, i9);
                }
                i6 += i8;
            }
        }
        cheVar.setColumnCount(i);
        this.r = true;
        requestLayout();
    }
}
