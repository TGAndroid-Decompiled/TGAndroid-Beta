package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class kza extends q1b {
    public float u3;
    public float v3;
    public final hza w3;
    public final iza x3;
    public final a2b y3;

    public kza(a2b a2bVar, Context context, h8c h8cVar, hza hzaVar, iza izaVar) {
        super(context, h8cVar);
        this.y3 = a2bVar;
        this.w3 = hzaVar;
        this.x3 = izaVar;
    }

    @Override
    public final void H1(d2b d2bVar) {
        float f;
        int messageId = d2bVar.getMessageId();
        hza hzaVar = this.w3;
        if (messageId == hzaVar.K && d2bVar.c.A()) {
            if (!hzaVar.L) {
                hzaVar.M = 0.0f;
                hzaVar.L = true;
            }
            float f2 = hzaVar.M;
            if (f2 < 0.3f) {
                f = f2 / 0.3f;
            } else if (f2 > 0.7f) {
                f = (1.0f - f2) / 0.3f;
            } else {
                f = 1.0f;
            }
            d2bVar.setHighlightProgress(f);
            return;
        }
        d2bVar.setHighlightProgress(0.0f);
    }

    public final View K1() {
        try {
            for (ViewParent parent = getParent(); parent instanceof View; parent = ((View) parent).getParent()) {
                if (parent != this && (parent instanceof RecyclerView)) {
                    return (View) parent;
                }
            }
            return null;
        } catch (Exception e) {
            tk4.g(e, true);
            return null;
        }
    }

    @Override
    public final Integer d1(int i) {
        zo9 adapter = getAdapter();
        n0b n0bVar = this.y3.J;
        if (adapter == n0bVar && n0bVar.e > 0 && i == n0bVar.d.size() - 1) {
            return 0;
        }
        return super.d1(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        zo9 adapter = getAdapter();
        a2b a2bVar = this.y3;
        e eVar = a2bVar.k1;
        m0b m0bVar = a2bVar.T;
        hza hzaVar = this.w3;
        if (adapter == m0bVar && getChildCount() > 0) {
            int i2 = w0b.T;
            float d = hzaVar.d();
            if (!Float.isNaN(d) && getMeasuredWidth() > cn.M(60.0f)) {
                boolean z = true;
                if (this.n3 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    this.n3 = textPaint;
                    textPaint.setTextSize(cn.M(14.0f));
                }
                this.n3.setColor(l8c.u0(l8c.t6, this.r2));
                int measuredWidth = getMeasuredWidth() - cn.M(60.0f);
                StaticLayout staticLayout = this.o3;
                if (staticLayout == null || staticLayout.getWidth() != measuredWidth) {
                    z = (eVar == null || !hh2.V(eVar.getMessagesController().N0(Long.valueOf(-a2bVar.c1)))) ? false : false;
                    if (a2bVar.n0()) {
                        if (z) {
                            i = 2131746194;
                        } else {
                            i = 2131746190;
                        }
                    } else {
                        i = 2131746189;
                    }
                    this.o3 = new StaticLayout(xo6.M0(i, null), this.n3, measuredWidth, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                    this.p3 = 0.0f;
                    this.q3 = measuredWidth;
                    for (int i3 = 0; i3 < this.o3.getLineCount(); i3++) {
                        this.p3 = Math.max(this.p3, this.o3.getLineWidth(i3));
                        this.q3 = Math.min(this.q3, this.o3.getLineLeft(i3));
                    }
                }
                canvas.save();
                dg9.n(this.o3.getHeight() + cn.M(64.0f), 2.0f, d, ((getWidth() - this.p3) / 2.0f) - this.q3, canvas);
                this.o3.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
        if (hzaVar.L) {
            float f = hzaVar.M + 0.010666667f;
            hzaVar.M = f;
            if (f >= 1.0f) {
                hzaVar.M = 0.0f;
                hzaVar.L = false;
                hzaVar.K = 0;
            }
            invalidate();
        }
        rwc rwcVar = this.r3;
        if (rwcVar == null) {
            int currentAccount = eVar.getCurrentAccount();
            rwc[] rwcVarArr = rwc.f;
            if (rwcVarArr[currentAccount] == null) {
                rwcVarArr[currentAccount] = new rwc(currentAccount);
            }
            rwcVar = rwcVarArr[currentAccount];
            this.r3 = rwcVar;
        }
        rwcVar.a(this);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        e eVar = this.y3.k1;
        if (eVar != null && eVar.isInPreviewMode()) {
            this.u3 = motionEvent.getY();
            if (motionEvent.getAction() == 1) {
                eVar.finishPreviewFragment();
                return true;
            }
            if (motionEvent.getAction() == 2) {
                float f = this.v3 - this.u3;
                eVar.movePreviewFragment(f);
                if (f < 0.0f) {
                    this.v3 = this.u3;
                }
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final SparseArray getMessageAlphaEnter() {
        return this.y3.F1;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        hza hzaVar = this.w3;
        this.y3.A(hzaVar, hzaVar.h, this.x3);
        if (hzaVar.y == 0) {
            PhotoViewer.r0().t();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        gi5 gi5Var;
        int measuredWidth = getMeasuredWidth();
        hza hzaVar = this.w3;
        if (measuredWidth > 0 && View.MeasureSpec.getSize(i) != getMeasuredWidth() && (gi5Var = hzaVar.O) != null) {
            gi5Var.c();
        }
        a2b.K1(hzaVar, View.MeasureSpec.getSize(i));
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean performAccessibilityAction(int r4, android.os.Bundle r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kza.performAccessibilityAction(int, android.os.Bundle):boolean");
    }

    @Override
    public final void q0(int i) {
        e eVar;
        boolean z = this.M1;
        a2b a2bVar = this.y3;
        if (z && a2bVar.getSelectedTab() == 11 && (eVar = a2bVar.k1) != null) {
            cn.x1(eVar.getParentActivity().getCurrentFocus());
        }
        a2bVar.C();
        zo9 adapter = getAdapter();
        j1b j1bVar = a2bVar.y;
        if (adapter == j1bVar) {
            ArrayList arrayList = j1bVar.h;
            arrayList.clear();
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof eg2) {
                    arrayList.add(((eg2) childAt).getMessageObject());
                }
            }
            pq7.v1(j1bVar.d).i(arrayList, j1bVar.s.c1);
        }
    }
}
