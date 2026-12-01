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
public final class gla extends sna {
    public float v3;
    public float w3;
    public final dla x3;
    public final ela y3;
    public final coa z3;

    public gla(coa coaVar, Context context, vsb vsbVar, dla dlaVar, ela elaVar) {
        super(context, vsbVar);
        this.z3 = coaVar;
        this.x3 = dlaVar;
        this.y3 = elaVar;
    }

    @Override
    public final void F1(foa foaVar) {
        float f;
        int messageId = foaVar.getMessageId();
        dla dlaVar = this.x3;
        if (messageId == dlaVar.J && foaVar.c.B()) {
            if (!dlaVar.K) {
                dlaVar.L = 0.0f;
                dlaVar.K = true;
            }
            float f2 = dlaVar.L;
            if (f2 < 0.3f) {
                f = f2 / 0.3f;
            } else if (f2 > 0.7f) {
                f = (1.0f - f2) / 0.3f;
            } else {
                f = 1.0f;
            }
            foaVar.setHighlightProgress(f);
            return;
        }
        foaVar.setHighlightProgress(0.0f);
    }

    @Override
    public final boolean G1() {
        return this.z3.r1;
    }

    @Override
    public final boolean H1() {
        return coa.j0(this.z3.s1);
    }

    @Override
    public final boolean I1() {
        if (this == this.x3.h) {
            return true;
        }
        return false;
    }

    public final View J1() {
        try {
            for (ViewParent parent = getParent(); parent instanceof View; parent = ((View) parent).getParent()) {
                if (parent != this && (parent instanceof RecyclerView)) {
                    return (View) parent;
                }
            }
            return null;
        } catch (Exception e) {
            zd4.g(e, true);
            return null;
        }
    }

    @Override
    public final Integer a1(int i) {
        yb9 adapter = getAdapter();
        nma nmaVar = this.z3.T;
        if (adapter == nmaVar && nmaVar.e > 0 && i == nmaVar.d.size() - 1) {
            return 0;
        }
        return super.a1(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        View childAt;
        int i;
        int i2;
        View childAt2;
        yb9 adapter = getAdapter();
        coa coaVar = this.z3;
        e eVar = coaVar.y1;
        lma lmaVar = coaVar.f0;
        wka wkaVar = coaVar.h0;
        dla dlaVar = this.x3;
        if ((adapter == wkaVar || getAdapter() == lmaVar) && getChildCount() > 0 && (childAt = getChildAt(0)) != null && RecyclerView.S(childAt) == 0) {
            int top = childAt.getTop();
            if (coaVar.r1) {
                int i3 = coaVar.s1;
                if (getAdapter() == lmaVar) {
                    i2 = 8;
                } else {
                    i2 = 9;
                }
                if (i3 == i2 && dlaVar.n.getChildCount() > 0 && (childAt2 = dlaVar.n.getChildAt(0)) != null) {
                    dlaVar.n.getClass();
                    if (RecyclerView.S(childAt2) == 0) {
                        top = gl.V1(coaVar.q1, top, childAt2.getTop());
                    }
                }
            }
            if (getAdapter() != lmaVar && getMeasuredWidth() > gl.M(60.0f)) {
                boolean z = true;
                if (this.o3 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    this.o3 = textPaint;
                    textPaint.setTextSize(gl.M(14.0f));
                    this.o3.setColor(zsb.v0(zsb.z6, this.o2));
                }
                int measuredWidth = getMeasuredWidth() - gl.M(60.0f);
                StaticLayout staticLayout = this.p3;
                if (staticLayout == null || staticLayout.getWidth() != measuredWidth) {
                    z = (eVar == null || !ae2.V(eVar.getMessagesController().M0(Long.valueOf(-coaVar.m1)))) ? false : false;
                    if (coaVar.k0()) {
                        if (z) {
                            i = 2131746352;
                        } else {
                            i = 2131746348;
                        }
                    } else {
                        i = 2131746347;
                    }
                    this.p3 = new StaticLayout(ue6.M0(i, null), this.o3, measuredWidth, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                    this.q3 = 0.0f;
                    this.r3 = measuredWidth;
                    for (int i4 = 0; i4 < this.p3.getLineCount(); i4++) {
                        this.q3 = Math.max(this.q3, this.p3.getLineWidth(i4));
                        this.r3 = Math.min(this.r3, this.p3.getLineLeft(i4));
                    }
                }
                canvas.save();
                jm9.m(this.p3.getHeight() + gl.M(64.0f), 2.0f, top, ((getWidth() - this.q3) / 2.0f) - this.r3, canvas);
                this.p3.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
        if (dlaVar.K) {
            float f = dlaVar.L + 0.010666667f;
            dlaVar.L = f;
            if (f >= 1.0f) {
                dlaVar.L = 0.0f;
                dlaVar.K = false;
                dlaVar.J = 0;
            }
            invalidate();
        }
        igc igcVar = this.s3;
        if (igcVar == null) {
            int currentAccount = eVar.getCurrentAccount();
            igc[] igcVarArr = igc.f;
            if (igcVarArr[currentAccount] == null) {
                igcVarArr[currentAccount] = new igc(currentAccount);
            }
            igcVar = igcVarArr[currentAccount];
            this.s3 = igcVar;
        }
        igcVar.a(this);
        if (!coaVar.r1) {
            coaVar.s1 = -1;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        e eVar = this.z3.y1;
        if (eVar != null && eVar.isInPreviewMode()) {
            this.v3 = motionEvent.getY();
            if (motionEvent.getAction() == 1) {
                eVar.finishPreviewFragment();
                return true;
            }
            if (motionEvent.getAction() == 2) {
                float f = this.w3 - this.v3;
                eVar.movePreviewFragment(f);
                if (f < 0.0f) {
                    this.w3 = this.v3;
                }
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final int getAnimateToColumnsCount() {
        return this.z3.t1;
    }

    @Override
    public final float getChangeColumnsProgress() {
        return this.z3.q1;
    }

    @Override
    public final int getColumnsCount() {
        coa coaVar = this.z3;
        boolean j0 = coa.j0(coaVar.s1);
        int[] iArr = coaVar.p1;
        if (j0) {
            return iArr[1];
        }
        return iArr[0];
    }

    @Override
    public final SparseArray getMessageAlphaEnter() {
        return this.z3.S1;
    }

    @Override
    public final ya9 getMovingAdapter() {
        coa coaVar = this.z3;
        if (coa.j0(coaVar.s1)) {
            return coaVar.v1(coaVar.s1);
        }
        return coaVar.K;
    }

    @Override
    public final ya9 getSupportingAdapter() {
        coa coaVar = this.z3;
        if (coa.j0(coaVar.s1)) {
            return coaVar.w1(coaVar.s1);
        }
        return coaVar.L;
    }

    @Override
    public final vma getSupportingListView() {
        return this.x3.n;
    }

    @Override
    public final void o0(int i) {
        e eVar;
        boolean z = this.J1;
        coa coaVar = this.z3;
        if (z && coaVar.getSelectedTab() == 11 && (eVar = coaVar.y1) != null) {
            gl.u1(eVar.getParentActivity().getCurrentFocus());
        }
        coaVar.C();
        yb9 adapter = getAdapter();
        kna knaVar = coaVar.Q;
        if (adapter == knaVar) {
            ArrayList arrayList = knaVar.h;
            arrayList.clear();
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof yc2) {
                    arrayList.add(((yc2) childAt).getMessageObject());
                }
            }
            fg7.s1(knaVar.d).i(arrayList, knaVar.s.m1);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        dla dlaVar = this.x3;
        this.z3.z(dlaVar, dlaVar.h, this.y3);
        if (dlaVar.F == 0) {
            PhotoViewer.r0().r();
        }
    }

    @Override
    public final boolean performAccessibilityAction(int r4, android.os.Bundle r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gla.performAccessibilityAction(int, android.os.Bundle):boolean");
    }
}
