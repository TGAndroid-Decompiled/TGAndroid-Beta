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
public final class qw extends FrameLayout implements irb, kub {
    public final jo5 a;
    public final zx b;
    public final pw c;
    public xw d;
    public final jrb e;
    public int f;
    public int h;
    public int n;
    public boolean r;
    public TL_iv.pageBlockTable s;
    public final ow w;

    public qw(Activity activity, jo5 jo5Var, zx zxVar) {
        super(activity);
        this.w = new ow(this, (byte) 0);
        this.a = jo5Var;
        this.b = zxVar;
        pw pwVar = new pw(this, activity, jo5Var);
        this.c = pwVar;
        pwVar.setPadding(am.M(18.0f), 0, am.M(18.0f), 0);
        pwVar.setClipToPadding(false);
        addView(pwVar, b1f.c(-2.0f, -1));
        jrb jrbVar = new jrb(activity, this, ((o) jo5Var).Q0);
        this.e = jrbVar;
        jrbVar.setOrientation(0);
        jrbVar.setRowOrderPreserved(true);
        pwVar.addView(jrbVar, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void a() {
        int i;
        if (this.d == null) {
            i = 0;
        } else {
            i = 1;
        }
        jrb jrbVar = this.e;
        int childCount = jrbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            crb e = jrbVar.e(i2);
            brb brbVar = e.b;
            if (brbVar != null) {
                brbVar.l((am.M(18.0f) + (e.b() + this.f)) - this.c.getScrollX());
                e.b.j(e.c() + this.h);
                e.b.i(e.j + 10);
                e.r = i;
                i++;
            }
        }
    }

    @Override
    public final brb c(TL_iv.pageTableCell pagetablecell, int i) {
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
        xw xwVar = this.d;
        if (xwVar != null) {
            arrayList.add(xwVar);
        }
        jrb jrbVar = this.e;
        int childCount = jrbVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            brb brbVar = jrbVar.e(i).b;
            if (brbVar != null) {
                arrayList.add(brbVar);
            }
        }
    }

    @Override
    public final void k(brb brbVar, int i) {
        if (brbVar instanceof xw) {
            jo5 jo5Var = this.a;
            if (!jo5Var.F.isEmpty() && jo5Var.G != null) {
                xw xwVar = (xw) brbVar;
                String lowerCase = xwVar.d.getText().toString().toLowerCase();
                int i2 = 0;
                while (true) {
                    int indexOf = lowerCase.indexOf(jo5Var.G, i2);
                    if (indexOf >= 0) {
                        int length = jo5Var.G.length() + indexOf;
                        if (indexOf == 0 || am.L1(lowerCase.charAt(indexOf - 1))) {
                            StaticLayout staticLayout = xwVar.d;
                            this.b.E.put(jo5Var.G + this.s + xwVar.r + indexOf, Integer.valueOf(staticLayout.getLineTop(staticLayout.getLineForOffset(indexOf)) + i));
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
        xw xwVar = this.d;
        if (xwVar != null) {
            xwVar.k(this);
        }
        jrb jrbVar = this.e;
        int childCount = jrbVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            brb brbVar = jrbVar.e(i).b;
            if (brbVar != null) {
                brbVar.k(this);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw xwVar = this.d;
        if (xwVar != null) {
            xwVar.h(this);
        }
        jrb jrbVar = this.e;
        int childCount = jrbVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            brb brbVar = jrbVar.e(i).b;
            if (brbVar != null) {
                brbVar.h(this);
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.s == null) {
            return;
        }
        xw xwVar = this.d;
        jo5 jo5Var = this.a;
        if (xwVar != null) {
            canvas.save();
            canvas.translate(this.n, 0.0f);
            o.s(jo5Var, canvas, this, 0);
            this.d.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, jo5Var, this.s, getMeasuredHeight());
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(jh6.M0(2131754850, null));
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
        pw pwVar = this.c;
        pwVar.layout(i5, i6, pwVar.getMeasuredWidth() + i5, pwVar.getMeasuredHeight() + this.h);
        if (this.r) {
            zx zxVar = this.b;
            if (zxVar != null && zxVar.H) {
                pwVar.setScrollX(am.M(36.0f) + (this.e.getMeasuredWidth() - pwVar.getMeasuredWidth()));
            } else {
                pwVar.setScrollX(0);
            }
            this.r = false;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        qw qwVar;
        int i3;
        int M;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockTable pageblocktable = this.s;
        if (pageblocktable != null) {
            int i5 = pageblocktable.level;
            jo5 jo5Var = this.a;
            if (i5 > 0) {
                int M2 = am.M(i5 * 14);
                this.f = M2;
                M = zr8.C(jo5Var, 18.0f, M2);
                this.n = M;
            } else {
                this.f = 0;
                jo5Var.getClass();
                this.n = am.M(18.0f);
                M = am.M(36.0f);
            }
            int i6 = size - M;
            TL_iv.pageBlockTable pageblocktable2 = this.s;
            qwVar = this;
            xw n = o.n(this.a, qwVar, null, pageblocktable2.title, i6, 0, pageblocktable2, Layout.Alignment.ALIGN_CENTER, 0, this.b);
            qwVar.d = n;
            if (n != null) {
                i4 = am.M(8.0f) + n.d.getHeight();
                qwVar.h = i4;
                xw xwVar = qwVar.d;
                xwVar.s = qwVar.n;
                xwVar.w = 0;
            } else {
                qwVar.h = am.M(8.0f);
                i4 = 0;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - qwVar.f, 1073741824);
            pw pwVar = qwVar.c;
            pwVar.measure(makeMeasureSpec, 0);
            i3 = gp9.w(8.0f, pwVar.getMeasuredHeight(), i4);
            TL_iv.pageBlockTable pageblocktable3 = qwVar.s;
            if (pageblocktable3.level > 0 && !pageblocktable3.bottom) {
                i3 += am.M(8.0f);
            }
        } else {
            qwVar = this;
            i3 = 1;
        }
        qwVar.setMeasuredDimension(size, i3);
        qwVar.a();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        qw qwVar;
        MotionEvent motionEvent2;
        jrb jrbVar = this.e;
        int childCount = jrbVar.getChildCount();
        int i = 0;
        while (i < childCount) {
            crb e = jrbVar.e(i);
            brb brbVar = e.b;
            if (brbVar instanceof xw) {
                xw xwVar = (xw) brbVar;
                pw pwVar = this.c;
                qw qwVar2 = this;
                MotionEvent motionEvent3 = motionEvent;
                motionEvent2 = motionEvent3;
                qwVar = qwVar2;
                if (o.i(this.a, this.b, motionEvent3, qwVar2, xwVar, e.b() + (pwVar.getPaddingLeft() - pwVar.getScrollX()) + this.f, e.c() + this.h)) {
                    return true;
                }
            } else {
                qwVar = this;
                motionEvent2 = motionEvent;
            }
            i++;
            motionEvent = motionEvent2;
            this = qwVar;
        }
        qw qwVar3 = this;
        MotionEvent motionEvent4 = motionEvent;
        if (!o.i(qwVar3.a, qwVar3.b, motionEvent4, qwVar3, qwVar3.d, qwVar3.n, 0) && !super.onTouchEvent(motionEvent4)) {
            return false;
        }
        return true;
    }

    public void setBlock(TL_iv.pageBlockTable pageblocktable) {
        boolean z;
        int i;
        this.s = pageblocktable;
        int i2 = jwb.d6;
        ((o) this.a).getClass();
        am.w3(this.c, jwb.x0(null, i2, false));
        jrb jrbVar = this.e;
        jrbVar.R.clear();
        jrbVar.L.clear();
        jrbVar.i();
        jrbVar.setDrawLines(this.s.bordered);
        jrbVar.setStriped(this.s.striped);
        zx zxVar = this.b;
        if (zxVar != null && zxVar.H) {
            z = true;
        } else {
            z = false;
        }
        jrbVar.setRtl(z);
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
                    jrbVar.c(pagetablecell, i6, i5, i8);
                } else {
                    jrbVar.b(i6, i5, i8, i9);
                }
                i6 += i8;
            }
        }
        jrbVar.setColumnCount(i);
        this.r = true;
        requestLayout();
    }
}
