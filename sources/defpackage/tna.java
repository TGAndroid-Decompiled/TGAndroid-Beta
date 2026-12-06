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
public final class tna extends eqa {
    public final oqa A3;
    public float w3;
    public float x3;
    public final qna y3;
    public final rna z3;

    public tna(oqa oqaVar, Context context, nvb nvbVar, qna qnaVar, rna rnaVar) {
        super(context, nvbVar);
        this.A3 = oqaVar;
        this.y3 = qnaVar;
        this.z3 = rnaVar;
    }

    @Override
    public final void G1(sqa sqaVar) {
        float f;
        int messageId = sqaVar.getMessageId();
        qna qnaVar = this.y3;
        if (messageId == qnaVar.J && sqaVar.c.B()) {
            if (!qnaVar.K) {
                qnaVar.L = 0.0f;
                qnaVar.K = true;
            }
            float f2 = qnaVar.L;
            if (f2 < 0.3f) {
                f = f2 / 0.3f;
            } else if (f2 > 0.7f) {
                f = (1.0f - f2) / 0.3f;
            } else {
                f = 1.0f;
            }
            sqaVar.setHighlightProgress(f);
            return;
        }
        sqaVar.setHighlightProgress(0.0f);
    }

    @Override
    public final boolean H1() {
        return this.A3.r1;
    }

    @Override
    public final boolean I1() {
        return oqa.m0(this.A3.s1);
    }

    @Override
    public final boolean J1() {
        if (this == this.y3.h) {
            return true;
        }
        return false;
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
            if4.g(e, true);
            return null;
        }
    }

    @Override
    public final Integer b1(int i) {
        ie9 adapter = getAdapter();
        apa apaVar = this.A3.T;
        if (adapter == apaVar && apaVar.e > 0 && i == apaVar.d.size() - 1) {
            return 0;
        }
        return super.b1(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        View childAt;
        int i;
        int i2;
        View childAt2;
        ie9 adapter = getAdapter();
        oqa oqaVar = this.A3;
        e eVar = oqaVar.y1;
        yoa yoaVar = oqaVar.f0;
        jna jnaVar = oqaVar.h0;
        qna qnaVar = this.y3;
        if ((adapter == jnaVar || getAdapter() == yoaVar) && getChildCount() > 0 && (childAt = getChildAt(0)) != null && RecyclerView.S(childAt) == 0) {
            int top = childAt.getTop();
            if (oqaVar.r1) {
                int i3 = oqaVar.s1;
                if (getAdapter() == yoaVar) {
                    i2 = 8;
                } else {
                    i2 = 9;
                }
                if (i3 == i2 && qnaVar.n.getChildCount() > 0 && (childAt2 = qnaVar.n.getChildAt(0)) != null) {
                    qnaVar.n.getClass();
                    if (RecyclerView.S(childAt2) == 0) {
                        top = ul.W1(oqaVar.q1, top, childAt2.getTop());
                    }
                }
            }
            if (getAdapter() != yoaVar && getMeasuredWidth() > ul.M(60.0f)) {
                boolean z = true;
                if (this.p3 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    this.p3 = textPaint;
                    textPaint.setTextSize(ul.M(14.0f));
                }
                this.p3.setColor(svb.w0(svb.z6, this.o2));
                int measuredWidth = getMeasuredWidth() - ul.M(60.0f);
                StaticLayout staticLayout = this.q3;
                if (staticLayout == null || staticLayout.getWidth() != measuredWidth) {
                    z = (eVar == null || !se2.V(eVar.getMessagesController().M0(Long.valueOf(-oqaVar.m1)))) ? false : false;
                    if (oqaVar.n0()) {
                        if (z) {
                            i = 2131746308;
                        } else {
                            i = 2131746304;
                        }
                    } else {
                        i = 2131746303;
                    }
                    this.q3 = new StaticLayout(fg6.M0(i, null), this.p3, measuredWidth, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                    this.r3 = 0.0f;
                    this.s3 = measuredWidth;
                    for (int i4 = 0; i4 < this.q3.getLineCount(); i4++) {
                        this.r3 = Math.max(this.r3, this.q3.getLineWidth(i4));
                        this.s3 = Math.min(this.s3, this.q3.getLineLeft(i4));
                    }
                }
                canvas.save();
                to9.n(this.q3.getHeight() + ul.M(64.0f), 2.0f, top, ((getWidth() - this.r3) / 2.0f) - this.s3, canvas);
                this.q3.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
        if (qnaVar.K) {
            float f = qnaVar.L + 0.010666667f;
            qnaVar.L = f;
            if (f >= 1.0f) {
                qnaVar.L = 0.0f;
                qnaVar.K = false;
                qnaVar.J = 0;
            }
            invalidate();
        }
        ejc ejcVar = this.t3;
        if (ejcVar == null) {
            int currentAccount = eVar.getCurrentAccount();
            ejc[] ejcVarArr = ejc.f;
            if (ejcVarArr[currentAccount] == null) {
                ejcVarArr[currentAccount] = new ejc(currentAccount);
            }
            ejcVar = ejcVarArr[currentAccount];
            this.t3 = ejcVar;
        }
        ejcVar.a(this);
        if (!oqaVar.r1) {
            oqaVar.s1 = -1;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        e eVar = this.A3.y1;
        if (eVar != null && eVar.isInPreviewMode()) {
            this.w3 = motionEvent.getY();
            if (motionEvent.getAction() == 1) {
                eVar.finishPreviewFragment();
                return true;
            }
            if (motionEvent.getAction() == 2) {
                float f = this.x3 - this.w3;
                eVar.movePreviewFragment(f);
                if (f < 0.0f) {
                    this.x3 = this.w3;
                }
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final int getAnimateToColumnsCount() {
        return this.A3.t1;
    }

    @Override
    public final float getChangeColumnsProgress() {
        return this.A3.q1;
    }

    @Override
    public final int getColumnsCount() {
        oqa oqaVar = this.A3;
        boolean m0 = oqa.m0(oqaVar.s1);
        int[] iArr = oqaVar.p1;
        if (m0) {
            return iArr[1];
        }
        return iArr[0];
    }

    @Override
    public final SparseArray getMessageAlphaEnter() {
        return this.A3.U1;
    }

    @Override
    public final kd9 getMovingAdapter() {
        oqa oqaVar = this.A3;
        if (oqa.m0(oqaVar.s1)) {
            return oqaVar.A1(oqaVar.s1);
        }
        return oqaVar.K;
    }

    @Override
    public final kd9 getSupportingAdapter() {
        oqa oqaVar = this.A3;
        if (oqa.m0(oqaVar.s1)) {
            return oqaVar.B1(oqaVar.s1);
        }
        return oqaVar.L;
    }

    @Override
    public final ipa getSupportingListView() {
        return this.y3.n;
    }

    @Override
    public final void o0(int i) {
        e eVar;
        boolean z = this.J1;
        oqa oqaVar = this.A3;
        if (z && oqaVar.getSelectedTab() == 11 && (eVar = oqaVar.y1) != null) {
            ul.v1(eVar.getParentActivity().getCurrentFocus());
        }
        oqaVar.D();
        ie9 adapter = getAdapter();
        xpa xpaVar = oqaVar.Q;
        if (adapter == xpaVar) {
            ArrayList arrayList = xpaVar.h;
            arrayList.clear();
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof qd2) {
                    arrayList.add(((qd2) childAt).getMessageObject());
                }
            }
            qh7.s1(xpaVar.d).i(arrayList, xpaVar.s.m1);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        qna qnaVar = this.y3;
        this.A3.A(qnaVar, qnaVar.h, this.z3);
        if (qnaVar.F == 0) {
            PhotoViewer.r0().s();
        }
    }

    @Override
    public final boolean performAccessibilityAction(int r4, android.os.Bundle r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tna.performAccessibilityAction(int, android.os.Bundle):boolean");
    }
}
