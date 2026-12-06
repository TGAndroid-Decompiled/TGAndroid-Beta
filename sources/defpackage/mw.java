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
public final class mw extends FrameLayout implements qqb, stb {
    public final gn5 a;
    public final vx b;
    public final lw c;
    public tw d;
    public final rqb e;
    public int f;
    public int h;
    public int n;
    public boolean r;
    public TL_iv.pageBlockTable s;
    public final kw w;

    public mw(Activity activity, gn5 gn5Var, vx vxVar) {
        super(activity);
        this.w = new kw(this, (byte) 0);
        this.a = gn5Var;
        this.b = vxVar;
        lw lwVar = new lw(this, activity, gn5Var);
        this.c = lwVar;
        lwVar.setPadding(ul.M(18.0f), 0, ul.M(18.0f), 0);
        lwVar.setClipToPadding(false);
        addView(lwVar, n0f.c(-2.0f, -1));
        rqb rqbVar = new rqb(activity, this, ((o) gn5Var).Q0);
        this.e = rqbVar;
        rqbVar.setOrientation(0);
        rqbVar.setRowOrderPreserved(true);
        lwVar.addView(rqbVar, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void a() {
        int i;
        if (this.d == null) {
            i = 0;
        } else {
            i = 1;
        }
        rqb rqbVar = this.e;
        int childCount = rqbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            kqb e = rqbVar.e(i2);
            jqb jqbVar = e.b;
            if (jqbVar != null) {
                jqbVar.l((ul.M(18.0f) + (e.b() + this.f)) - this.c.getScrollX());
                e.b.j(e.c() + this.h);
                e.b.i(e.j + 10);
                e.r = i;
                i++;
            }
        }
    }

    @Override
    public final jqb c(TL_iv.pageTableCell pagetablecell, int i) {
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
        tw twVar = this.d;
        if (twVar != null) {
            arrayList.add(twVar);
        }
        rqb rqbVar = this.e;
        int childCount = rqbVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            jqb jqbVar = rqbVar.e(i).b;
            if (jqbVar != null) {
                arrayList.add(jqbVar);
            }
        }
    }

    @Override
    public final void k(jqb jqbVar, int i) {
        if (jqbVar instanceof tw) {
            gn5 gn5Var = this.a;
            if (!gn5Var.F.isEmpty() && gn5Var.G != null) {
                tw twVar = (tw) jqbVar;
                String lowerCase = twVar.d.getText().toString().toLowerCase();
                int i2 = 0;
                while (true) {
                    int indexOf = lowerCase.indexOf(gn5Var.G, i2);
                    if (indexOf >= 0) {
                        int length = gn5Var.G.length() + indexOf;
                        if (indexOf == 0 || ul.K1(lowerCase.charAt(indexOf - 1))) {
                            StaticLayout staticLayout = twVar.d;
                            this.b.E.put(gn5Var.G + this.s + twVar.r + indexOf, Integer.valueOf(staticLayout.getLineTop(staticLayout.getLineForOffset(indexOf)) + i));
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
        tw twVar = this.d;
        if (twVar != null) {
            twVar.k(this);
        }
        rqb rqbVar = this.e;
        int childCount = rqbVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            jqb jqbVar = rqbVar.e(i).b;
            if (jqbVar != null) {
                jqbVar.k(this);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tw twVar = this.d;
        if (twVar != null) {
            twVar.h(this);
        }
        rqb rqbVar = this.e;
        int childCount = rqbVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            jqb jqbVar = rqbVar.e(i).b;
            if (jqbVar != null) {
                jqbVar.h(this);
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.s == null) {
            return;
        }
        tw twVar = this.d;
        gn5 gn5Var = this.a;
        if (twVar != null) {
            canvas.save();
            canvas.translate(this.n, 0.0f);
            o.s(gn5Var, canvas, this, 0);
            this.d.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, gn5Var, this.s, getMeasuredHeight());
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(fg6.M0(2131754850, null));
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
        lw lwVar = this.c;
        lwVar.layout(i5, i6, lwVar.getMeasuredWidth() + i5, lwVar.getMeasuredHeight() + this.h);
        if (this.r) {
            vx vxVar = this.b;
            if (vxVar != null && vxVar.H) {
                lwVar.setScrollX(ul.M(36.0f) + (this.e.getMeasuredWidth() - lwVar.getMeasuredWidth()));
            } else {
                lwVar.setScrollX(0);
            }
            this.r = false;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        mw mwVar;
        int i3;
        int M;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockTable pageblocktable = this.s;
        if (pageblocktable != null) {
            int i5 = pageblocktable.level;
            gn5 gn5Var = this.a;
            if (i5 > 0) {
                int M2 = ul.M(i5 * 14);
                this.f = M2;
                M = er8.C(gn5Var, 18.0f, M2);
                this.n = M;
            } else {
                this.f = 0;
                gn5Var.getClass();
                this.n = ul.M(18.0f);
                M = ul.M(36.0f);
            }
            int i6 = size - M;
            TL_iv.pageBlockTable pageblocktable2 = this.s;
            mwVar = this;
            tw n = o.n(this.a, mwVar, null, pageblocktable2.title, i6, 0, pageblocktable2, Layout.Alignment.ALIGN_CENTER, 0, this.b);
            mwVar.d = n;
            if (n != null) {
                i4 = ul.M(8.0f) + n.d.getHeight();
                mwVar.h = i4;
                tw twVar = mwVar.d;
                twVar.s = mwVar.n;
                twVar.w = 0;
            } else {
                mwVar.h = ul.M(8.0f);
                i4 = 0;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - mwVar.f, 1073741824);
            lw lwVar = mwVar.c;
            lwVar.measure(makeMeasureSpec, 0);
            i3 = to9.w(8.0f, lwVar.getMeasuredHeight(), i4);
            TL_iv.pageBlockTable pageblocktable3 = mwVar.s;
            if (pageblocktable3.level > 0 && !pageblocktable3.bottom) {
                i3 += ul.M(8.0f);
            }
        } else {
            mwVar = this;
            i3 = 1;
        }
        mwVar.setMeasuredDimension(size, i3);
        mwVar.a();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        mw mwVar;
        MotionEvent motionEvent2;
        rqb rqbVar = this.e;
        int childCount = rqbVar.getChildCount();
        int i = 0;
        while (i < childCount) {
            kqb e = rqbVar.e(i);
            jqb jqbVar = e.b;
            if (jqbVar instanceof tw) {
                tw twVar = (tw) jqbVar;
                lw lwVar = this.c;
                mw mwVar2 = this;
                MotionEvent motionEvent3 = motionEvent;
                motionEvent2 = motionEvent3;
                mwVar = mwVar2;
                if (o.i(this.a, this.b, motionEvent3, mwVar2, twVar, e.b() + (lwVar.getPaddingLeft() - lwVar.getScrollX()) + this.f, e.c() + this.h)) {
                    return true;
                }
            } else {
                mwVar = this;
                motionEvent2 = motionEvent;
            }
            i++;
            motionEvent = motionEvent2;
            this = mwVar;
        }
        mw mwVar3 = this;
        MotionEvent motionEvent4 = motionEvent;
        if (!o.i(mwVar3.a, mwVar3.b, motionEvent4, mwVar3, mwVar3.d, mwVar3.n, 0) && !super.onTouchEvent(motionEvent4)) {
            return false;
        }
        return true;
    }

    public void setBlock(TL_iv.pageBlockTable pageblocktable) {
        boolean z;
        int i;
        this.s = pageblocktable;
        int i2 = svb.d6;
        ((o) this.a).getClass();
        ul.v3(this.c, svb.x0(null, i2, false));
        rqb rqbVar = this.e;
        rqbVar.R.clear();
        rqbVar.L.clear();
        rqbVar.i();
        rqbVar.setDrawLines(this.s.bordered);
        rqbVar.setStriped(this.s.striped);
        vx vxVar = this.b;
        if (vxVar != null && vxVar.H) {
            z = true;
        } else {
            z = false;
        }
        rqbVar.setRtl(z);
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
                    rqbVar.c(pagetablecell, i6, i5, i8);
                } else {
                    rqbVar.b(i6, i5, i8, i9);
                }
                i6 += i8;
            }
        }
        rqbVar.setColumnCount(i);
        this.r = true;
        requestLayout();
    }
}
