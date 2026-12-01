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
public final class tv extends FrameLayout implements bob, drb {
    public final yl5 a;
    public final cx b;
    public final sv c;
    public aw d;
    public final cob e;
    public int f;
    public int h;
    public int n;
    public boolean r;
    public TL_iv.pageBlockTable s;
    public final rv w;

    public tv(Activity activity, yl5 yl5Var, cx cxVar) {
        super(activity);
        this.w = new rv(this, (byte) 0);
        this.a = yl5Var;
        this.b = cxVar;
        sv svVar = new sv(this, activity, yl5Var);
        this.c = svVar;
        svVar.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
        svVar.setClipToPadding(false);
        addView(svVar, uxe.c(-2.0f, -1));
        cob cobVar = new cob(activity, this, ((o) yl5Var).Q0);
        this.e = cobVar;
        cobVar.setOrientation(0);
        cobVar.setRowOrderPreserved(true);
        svVar.addView(cobVar, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void a() {
        int i;
        if (this.d == null) {
            i = 0;
        } else {
            i = 1;
        }
        cob cobVar = this.e;
        int childCount = cobVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            vnb e = cobVar.e(i2);
            unb unbVar = e.b;
            if (unbVar != null) {
                unbVar.l((gl.M(18.0f) + (e.b() + this.f)) - this.c.getScrollX());
                e.b.j(e.c() + this.h);
                e.b.i(e.j + 10);
                e.r = i;
                i++;
            }
        }
    }

    @Override
    public final unb c(TL_iv.pageTableCell pagetablecell, int i) {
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
    public final void j(unb unbVar, int i) {
        if (unbVar instanceof aw) {
            yl5 yl5Var = this.a;
            if (!yl5Var.F.isEmpty() && yl5Var.G != null) {
                aw awVar = (aw) unbVar;
                String lowerCase = awVar.d.getText().toString().toLowerCase();
                int i2 = 0;
                while (true) {
                    int indexOf = lowerCase.indexOf(yl5Var.G, i2);
                    if (indexOf >= 0) {
                        int length = yl5Var.G.length() + indexOf;
                        if (indexOf == 0 || gl.J1(lowerCase.charAt(indexOf - 1))) {
                            StaticLayout staticLayout = awVar.d;
                            this.b.E.put(yl5Var.G + this.s + awVar.r + indexOf, Integer.valueOf(staticLayout.getLineTop(staticLayout.getLineForOffset(indexOf)) + i));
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
        aw awVar = this.d;
        if (awVar != null) {
            arrayList.add(awVar);
        }
        cob cobVar = this.e;
        int childCount = cobVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            unb unbVar = cobVar.e(i).b;
            if (unbVar != null) {
                arrayList.add(unbVar);
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        aw awVar = this.d;
        if (awVar != null) {
            awVar.k(this);
        }
        cob cobVar = this.e;
        int childCount = cobVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            unb unbVar = cobVar.e(i).b;
            if (unbVar != null) {
                unbVar.k(this);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        aw awVar = this.d;
        if (awVar != null) {
            awVar.h(this);
        }
        cob cobVar = this.e;
        int childCount = cobVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            unb unbVar = cobVar.e(i).b;
            if (unbVar != null) {
                unbVar.h(this);
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.s == null) {
            return;
        }
        aw awVar = this.d;
        yl5 yl5Var = this.a;
        if (awVar != null) {
            canvas.save();
            canvas.translate(this.n, 0.0f);
            o.s(yl5Var, canvas, this, 0);
            this.d.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, yl5Var, this.s, getMeasuredHeight());
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(ve6.M0(2131754850, null));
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
        sv svVar = this.c;
        svVar.layout(i5, i6, svVar.getMeasuredWidth() + i5, svVar.getMeasuredHeight() + this.h);
        if (this.r) {
            cx cxVar = this.b;
            if (cxVar != null && cxVar.H) {
                svVar.setScrollX(gl.M(36.0f) + (this.e.getMeasuredWidth() - svVar.getMeasuredWidth()));
            } else {
                svVar.setScrollX(0);
            }
            this.r = false;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        tv tvVar;
        int i3;
        int M;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockTable pageblocktable = this.s;
        if (pageblocktable != null) {
            int i5 = pageblocktable.level;
            yl5 yl5Var = this.a;
            if (i5 > 0) {
                int M2 = gl.M(i5 * 14);
                this.f = M2;
                M = yo8.C(yl5Var, 18.0f, M2);
                this.n = M;
            } else {
                this.f = 0;
                yl5Var.getClass();
                this.n = gl.M(18.0f);
                M = gl.M(36.0f);
            }
            int i6 = size - M;
            TL_iv.pageBlockTable pageblocktable2 = this.s;
            tvVar = this;
            aw n = o.n(this.a, tvVar, null, pageblocktable2.title, i6, 0, pageblocktable2, Layout.Alignment.ALIGN_CENTER, 0, this.b);
            tvVar.d = n;
            if (n != null) {
                i4 = gl.M(8.0f) + n.d.getHeight();
                tvVar.h = i4;
                aw awVar = tvVar.d;
                awVar.s = tvVar.n;
                awVar.w = 0;
            } else {
                tvVar.h = gl.M(8.0f);
                i4 = 0;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - tvVar.f, 1073741824);
            sv svVar = tvVar.c;
            svVar.measure(makeMeasureSpec, 0);
            i3 = mm9.v(8.0f, svVar.getMeasuredHeight(), i4);
            TL_iv.pageBlockTable pageblocktable3 = tvVar.s;
            if (pageblocktable3.level > 0 && !pageblocktable3.bottom) {
                i3 += gl.M(8.0f);
            }
        } else {
            tvVar = this;
            i3 = 1;
        }
        tvVar.setMeasuredDimension(size, i3);
        tvVar.a();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        tv tvVar;
        MotionEvent motionEvent2;
        cob cobVar = this.e;
        int childCount = cobVar.getChildCount();
        int i = 0;
        while (i < childCount) {
            vnb e = cobVar.e(i);
            unb unbVar = e.b;
            if (unbVar instanceof aw) {
                aw awVar = (aw) unbVar;
                sv svVar = this.c;
                tv tvVar2 = this;
                MotionEvent motionEvent3 = motionEvent;
                motionEvent2 = motionEvent3;
                tvVar = tvVar2;
                if (o.i(this.a, this.b, motionEvent3, tvVar2, awVar, e.b() + (svVar.getPaddingLeft() - svVar.getScrollX()) + this.f, e.c() + this.h)) {
                    return true;
                }
            } else {
                tvVar = this;
                motionEvent2 = motionEvent;
            }
            i++;
            motionEvent = motionEvent2;
            this = tvVar;
        }
        tv tvVar3 = this;
        MotionEvent motionEvent4 = motionEvent;
        if (!o.i(tvVar3.a, tvVar3.b, motionEvent4, tvVar3, tvVar3.d, tvVar3.n, 0) && !super.onTouchEvent(motionEvent4)) {
            return false;
        }
        return true;
    }

    public void setBlock(TL_iv.pageBlockTable pageblocktable) {
        boolean z;
        int i;
        this.s = pageblocktable;
        int i2 = ctb.d6;
        ((o) this.a).getClass();
        gl.u3(this.c, ctb.w0(null, i2, false));
        cob cobVar = this.e;
        cobVar.R.clear();
        cobVar.L.clear();
        cobVar.i();
        cobVar.setDrawLines(this.s.bordered);
        cobVar.setStriped(this.s.striped);
        cx cxVar = this.b;
        if (cxVar != null && cxVar.H) {
            z = true;
        } else {
            z = false;
        }
        cobVar.setRtl(z);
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
                    cobVar.c(pagetablecell, i6, i5, i8);
                } else {
                    cobVar.b(i6, i5, i8, i9);
                }
                i6 += i8;
            }
        }
        cobVar.setColumnCount(i);
        this.r = true;
        requestLayout();
    }
}
