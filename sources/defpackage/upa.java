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
public final class upa extends hsa {
    public final rsa A3;
    public float w3;
    public float x3;
    public final rpa y3;
    public final spa z3;

    public upa(rsa rsaVar, Context context, ayb aybVar, rpa rpaVar, spa spaVar) {
        super(context, aybVar);
        this.A3 = rsaVar;
        this.y3 = rpaVar;
        this.z3 = spaVar;
    }

    @Override
    public final void G1(usa usaVar) {
        float f;
        int messageId = usaVar.getMessageId();
        rpa rpaVar = this.y3;
        if (messageId == rpaVar.J && usaVar.c.B()) {
            if (!rpaVar.K) {
                rpaVar.L = 0.0f;
                rpaVar.K = true;
            }
            float f2 = rpaVar.L;
            if (f2 < 0.3f) {
                f = f2 / 0.3f;
            } else if (f2 > 0.7f) {
                f = (1.0f - f2) / 0.3f;
            } else {
                f = 1.0f;
            }
            usaVar.setHighlightProgress(f);
            return;
        }
        usaVar.setHighlightProgress(0.0f);
    }

    @Override
    public final boolean H1() {
        return this.A3.r1;
    }

    @Override
    public final boolean I1() {
        return rsa.m0(this.A3.s1);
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
            cg4.g(e, true);
            return null;
        }
    }

    @Override
    public final Integer c1(int i) {
        jg9 adapter = getAdapter();
        cra craVar = this.A3.T;
        if (adapter == craVar && craVar.e > 0 && i == craVar.d.size() - 1) {
            return 0;
        }
        return super.c1(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        View childAt;
        int i;
        int i2;
        View childAt2;
        jg9 adapter = getAdapter();
        rsa rsaVar = this.A3;
        e eVar = rsaVar.y1;
        zqa zqaVar = rsaVar.f0;
        kpa kpaVar = rsaVar.h0;
        rpa rpaVar = this.y3;
        if ((adapter == kpaVar || getAdapter() == zqaVar) && getChildCount() > 0 && (childAt = getChildAt(0)) != null && RecyclerView.T(childAt) == 0) {
            int top = childAt.getTop();
            if (rsaVar.r1) {
                int i3 = rsaVar.s1;
                if (getAdapter() == zqaVar) {
                    i2 = 8;
                } else {
                    i2 = 9;
                }
                if (i3 == i2 && rpaVar.n.getChildCount() > 0 && (childAt2 = rpaVar.n.getChildAt(0)) != null) {
                    rpaVar.n.getClass();
                    if (RecyclerView.T(childAt2) == 0) {
                        top = bm.X1(rsaVar.q1, top, childAt2.getTop());
                    }
                }
            }
            if (getAdapter() != zqaVar && getMeasuredWidth() > bm.M(60.0f)) {
                boolean z = true;
                if (this.p3 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    this.p3 = textPaint;
                    textPaint.setTextSize(bm.M(14.0f));
                }
                this.p3.setColor(eyb.u0(eyb.t6, this.o2));
                int measuredWidth = getMeasuredWidth() - bm.M(60.0f);
                StaticLayout staticLayout = this.q3;
                if (staticLayout == null || staticLayout.getWidth() != measuredWidth) {
                    z = (eVar == null || !bf2.V(eVar.getMessagesController().M0(Long.valueOf(-rsaVar.m1)))) ? false : false;
                    if (rsaVar.n0()) {
                        if (z) {
                            i = 2131746275;
                        } else {
                            i = 2131746271;
                        }
                    } else {
                        i = 2131746270;
                    }
                    this.q3 = new StaticLayout(ii6.M0(i, null), this.p3, measuredWidth, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                    this.r3 = 0.0f;
                    this.s3 = measuredWidth;
                    for (int i4 = 0; i4 < this.q3.getLineCount(); i4++) {
                        this.r3 = Math.max(this.r3, this.q3.getLineWidth(i4));
                        this.s3 = Math.min(this.s3, this.q3.getLineLeft(i4));
                    }
                }
                canvas.save();
                qs9.m(this.q3.getHeight() + bm.M(64.0f), 2.0f, top, ((getWidth() - this.r3) / 2.0f) - this.s3, canvas);
                this.q3.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
        if (rpaVar.K) {
            float f = rpaVar.L + 0.010666667f;
            rpaVar.L = f;
            if (f >= 1.0f) {
                rpaVar.L = 0.0f;
                rpaVar.K = false;
                rpaVar.J = 0;
            }
            invalidate();
        }
        qlc qlcVar = this.t3;
        if (qlcVar == null) {
            int currentAccount = eVar.getCurrentAccount();
            qlc[] qlcVarArr = qlc.f;
            if (qlcVarArr[currentAccount] == null) {
                qlcVarArr[currentAccount] = new qlc(currentAccount);
            }
            qlcVar = qlcVarArr[currentAccount];
            this.t3 = qlcVar;
        }
        qlcVar.a(this);
        if (!rsaVar.r1) {
            rsaVar.s1 = -1;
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
        rsa rsaVar = this.A3;
        boolean m0 = rsa.m0(rsaVar.s1);
        int[] iArr = rsaVar.p1;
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
    public final mf9 getMovingAdapter() {
        rsa rsaVar = this.A3;
        if (rsa.m0(rsaVar.s1)) {
            return rsaVar.A1(rsaVar.s1);
        }
        return rsaVar.K;
    }

    @Override
    public final mf9 getSupportingAdapter() {
        rsa rsaVar = this.A3;
        if (rsa.m0(rsaVar.s1)) {
            return rsaVar.B1(rsaVar.s1);
        }
        return rsaVar.L;
    }

    @Override
    public final kra getSupportingListView() {
        return this.y3.n;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        rpa rpaVar = this.y3;
        this.A3.A(rpaVar, rpaVar.h, this.z3);
        if (rpaVar.F == 0) {
            PhotoViewer.r0().r();
        }
    }

    @Override
    public final void p0(int i) {
        e eVar;
        boolean z = this.J1;
        rsa rsaVar = this.A3;
        if (z && rsaVar.getSelectedTab() == 11 && (eVar = rsaVar.y1) != null) {
            bm.w1(eVar.getParentActivity().getCurrentFocus());
        }
        rsaVar.D();
        jg9 adapter = getAdapter();
        asa asaVar = rsaVar.Q;
        if (adapter == asaVar) {
            ArrayList arrayList = asaVar.h;
            arrayList.clear();
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof yd2) {
                    arrayList.add(((yd2) childAt).getMessageObject());
                }
            }
            mj7.s1(asaVar.d).i(arrayList, asaVar.s.m1);
        }
    }

    @Override
    public final boolean performAccessibilityAction(int r4, android.os.Bundle r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.upa.performAccessibilityAction(int, android.os.Bundle):boolean");
    }
}
