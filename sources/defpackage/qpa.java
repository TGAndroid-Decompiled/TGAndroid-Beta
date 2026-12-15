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
public final class qpa extends dsa {
    public final nsa A3;
    public float w3;
    public float x3;
    public final npa y3;
    public final opa z3;

    public qpa(nsa nsaVar, Context context, rxb rxbVar, npa npaVar, opa opaVar) {
        super(context, rxbVar);
        this.A3 = nsaVar;
        this.y3 = npaVar;
        this.z3 = opaVar;
    }

    @Override
    public final void G1(qsa qsaVar) {
        float f;
        int messageId = qsaVar.getMessageId();
        npa npaVar = this.y3;
        if (messageId == npaVar.J && qsaVar.c.B()) {
            if (!npaVar.K) {
                npaVar.L = 0.0f;
                npaVar.K = true;
            }
            float f2 = npaVar.L;
            if (f2 < 0.3f) {
                f = f2 / 0.3f;
            } else if (f2 > 0.7f) {
                f = (1.0f - f2) / 0.3f;
            } else {
                f = 1.0f;
            }
            qsaVar.setHighlightProgress(f);
            return;
        }
        qsaVar.setHighlightProgress(0.0f);
    }

    @Override
    public final boolean H1() {
        return this.A3.r1;
    }

    @Override
    public final boolean I1() {
        return nsa.m0(this.A3.s1);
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
            zf4.g(e, true);
            return null;
        }
    }

    @Override
    public final Integer c1(int i) {
        fg9 adapter = getAdapter();
        xqa xqaVar = this.A3.T;
        if (adapter == xqaVar && xqaVar.e > 0 && i == xqaVar.d.size() - 1) {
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
        fg9 adapter = getAdapter();
        nsa nsaVar = this.A3;
        e eVar = nsaVar.y1;
        vqa vqaVar = nsaVar.f0;
        gpa gpaVar = nsaVar.h0;
        npa npaVar = this.y3;
        if ((adapter == gpaVar || getAdapter() == vqaVar) && getChildCount() > 0 && (childAt = getChildAt(0)) != null && RecyclerView.T(childAt) == 0) {
            int top = childAt.getTop();
            if (nsaVar.r1) {
                int i3 = nsaVar.s1;
                if (getAdapter() == vqaVar) {
                    i2 = 8;
                } else {
                    i2 = 9;
                }
                if (i3 == i2 && npaVar.n.getChildCount() > 0 && (childAt2 = npaVar.n.getChildAt(0)) != null) {
                    npaVar.n.getClass();
                    if (RecyclerView.T(childAt2) == 0) {
                        top = bm.X1(nsaVar.q1, top, childAt2.getTop());
                    }
                }
            }
            if (getAdapter() != vqaVar && getMeasuredWidth() > bm.M(60.0f)) {
                boolean z = true;
                if (this.p3 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    this.p3 = textPaint;
                    textPaint.setTextSize(bm.M(14.0f));
                }
                this.p3.setColor(vxb.u0(vxb.t6, this.o2));
                int measuredWidth = getMeasuredWidth() - bm.M(60.0f);
                StaticLayout staticLayout = this.q3;
                if (staticLayout == null || staticLayout.getWidth() != measuredWidth) {
                    z = (eVar == null || !bf2.V(eVar.getMessagesController().M0(Long.valueOf(-nsaVar.m1)))) ? false : false;
                    if (nsaVar.n0()) {
                        if (z) {
                            i = 2131746275;
                        } else {
                            i = 2131746271;
                        }
                    } else {
                        i = 2131746270;
                    }
                    this.q3 = new StaticLayout(fi6.M0(i, null), this.p3, measuredWidth, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                    this.r3 = 0.0f;
                    this.s3 = measuredWidth;
                    for (int i4 = 0; i4 < this.q3.getLineCount(); i4++) {
                        this.r3 = Math.max(this.r3, this.q3.getLineWidth(i4));
                        this.s3 = Math.min(this.s3, this.q3.getLineLeft(i4));
                    }
                }
                canvas.save();
                ms9.m(this.q3.getHeight() + bm.M(64.0f), 2.0f, top, ((getWidth() - this.r3) / 2.0f) - this.s3, canvas);
                this.q3.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
        if (npaVar.K) {
            float f = npaVar.L + 0.010666667f;
            npaVar.L = f;
            if (f >= 1.0f) {
                npaVar.L = 0.0f;
                npaVar.K = false;
                npaVar.J = 0;
            }
            invalidate();
        }
        hlc hlcVar = this.t3;
        if (hlcVar == null) {
            int currentAccount = eVar.getCurrentAccount();
            hlc[] hlcVarArr = hlc.f;
            if (hlcVarArr[currentAccount] == null) {
                hlcVarArr[currentAccount] = new hlc(currentAccount);
            }
            hlcVar = hlcVarArr[currentAccount];
            this.t3 = hlcVar;
        }
        hlcVar.a(this);
        if (!nsaVar.r1) {
            nsaVar.s1 = -1;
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
        nsa nsaVar = this.A3;
        boolean m0 = nsa.m0(nsaVar.s1);
        int[] iArr = nsaVar.p1;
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
    public final if9 getMovingAdapter() {
        nsa nsaVar = this.A3;
        if (nsa.m0(nsaVar.s1)) {
            return nsaVar.A1(nsaVar.s1);
        }
        return nsaVar.K;
    }

    @Override
    public final if9 getSupportingAdapter() {
        nsa nsaVar = this.A3;
        if (nsa.m0(nsaVar.s1)) {
            return nsaVar.B1(nsaVar.s1);
        }
        return nsaVar.L;
    }

    @Override
    public final fra getSupportingListView() {
        return this.y3.n;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        npa npaVar = this.y3;
        this.A3.A(npaVar, npaVar.h, this.z3);
        if (npaVar.F == 0) {
            PhotoViewer.r0().r();
        }
    }

    @Override
    public final void p0(int i) {
        e eVar;
        boolean z = this.J1;
        nsa nsaVar = this.A3;
        if (z && nsaVar.getSelectedTab() == 11 && (eVar = nsaVar.y1) != null) {
            bm.w1(eVar.getParentActivity().getCurrentFocus());
        }
        nsaVar.D();
        fg9 adapter = getAdapter();
        wra wraVar = nsaVar.Q;
        if (adapter == wraVar) {
            ArrayList arrayList = wraVar.h;
            arrayList.clear();
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof yd2) {
                    arrayList.add(((yd2) childAt).getMessageObject());
                }
            }
            ij7.s1(wraVar.d).i(arrayList, wraVar.s.m1);
        }
    }

    @Override
    public final boolean performAccessibilityAction(int r4, android.os.Bundle r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qpa.performAccessibilityAction(int, android.os.Bundle):boolean");
    }
}
