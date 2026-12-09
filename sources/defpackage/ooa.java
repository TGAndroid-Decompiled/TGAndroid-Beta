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
public final class ooa extends ara {
    public final kra A3;
    public float w3;
    public float x3;
    public final loa y3;
    public final moa z3;

    public ooa(kra kraVar, Context context, iwb iwbVar, loa loaVar, moa moaVar) {
        super(context, iwbVar);
        this.A3 = kraVar;
        this.y3 = loaVar;
        this.z3 = moaVar;
    }

    @Override
    public final void G1(ora oraVar) {
        float f;
        int messageId = oraVar.getMessageId();
        loa loaVar = this.y3;
        if (messageId == loaVar.J && oraVar.c.B()) {
            if (!loaVar.K) {
                loaVar.L = 0.0f;
                loaVar.K = true;
            }
            float f2 = loaVar.L;
            if (f2 < 0.3f) {
                f = f2 / 0.3f;
            } else if (f2 > 0.7f) {
                f = (1.0f - f2) / 0.3f;
            } else {
                f = 1.0f;
            }
            oraVar.setHighlightProgress(f);
            return;
        }
        oraVar.setHighlightProgress(0.0f);
    }

    @Override
    public final boolean H1() {
        return this.A3.r1;
    }

    @Override
    public final boolean I1() {
        return kra.m0(this.A3.s1);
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
            mf4.g(e, true);
            return null;
        }
    }

    @Override
    public final Integer b1(int i) {
        mf9 adapter = getAdapter();
        vpa vpaVar = this.A3.T;
        if (adapter == vpaVar && vpaVar.e > 0 && i == vpaVar.d.size() - 1) {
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
        mf9 adapter = getAdapter();
        kra kraVar = this.A3;
        e eVar = kraVar.y1;
        tpa tpaVar = kraVar.f0;
        eoa eoaVar = kraVar.h0;
        loa loaVar = this.y3;
        if ((adapter == eoaVar || getAdapter() == tpaVar) && getChildCount() > 0 && (childAt = getChildAt(0)) != null && RecyclerView.S(childAt) == 0) {
            int top = childAt.getTop();
            if (kraVar.r1) {
                int i3 = kraVar.s1;
                if (getAdapter() == tpaVar) {
                    i2 = 8;
                } else {
                    i2 = 9;
                }
                if (i3 == i2 && loaVar.n.getChildCount() > 0 && (childAt2 = loaVar.n.getChildAt(0)) != null) {
                    loaVar.n.getClass();
                    if (RecyclerView.S(childAt2) == 0) {
                        top = bm.X1(kraVar.q1, top, childAt2.getTop());
                    }
                }
            }
            if (getAdapter() != tpaVar && getMeasuredWidth() > bm.M(60.0f)) {
                boolean z = true;
                if (this.p3 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    this.p3 = textPaint;
                    textPaint.setTextSize(bm.M(14.0f));
                }
                this.p3.setColor(nwb.w0(nwb.z6, this.o2));
                int measuredWidth = getMeasuredWidth() - bm.M(60.0f);
                StaticLayout staticLayout = this.q3;
                if (staticLayout == null || staticLayout.getWidth() != measuredWidth) {
                    z = (eVar == null || !we2.V(eVar.getMessagesController().M0(Long.valueOf(-kraVar.m1)))) ? false : false;
                    if (kraVar.n0()) {
                        if (z) {
                            i = 2131746299;
                        } else {
                            i = 2131746295;
                        }
                    } else {
                        i = 2131746294;
                    }
                    this.q3 = new StaticLayout(kh6.M0(i, null), this.p3, measuredWidth, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                    this.r3 = 0.0f;
                    this.s3 = measuredWidth;
                    for (int i4 = 0; i4 < this.q3.getLineCount(); i4++) {
                        this.r3 = Math.max(this.r3, this.q3.getLineWidth(i4));
                        this.s3 = Math.min(this.s3, this.q3.getLineLeft(i4));
                    }
                }
                canvas.save();
                op9.n(this.q3.getHeight() + bm.M(64.0f), 2.0f, top, ((getWidth() - this.r3) / 2.0f) - this.s3, canvas);
                this.q3.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
        if (loaVar.K) {
            float f = loaVar.L + 0.010666667f;
            loaVar.L = f;
            if (f >= 1.0f) {
                loaVar.L = 0.0f;
                loaVar.K = false;
                loaVar.J = 0;
            }
            invalidate();
        }
        yjc yjcVar = this.t3;
        if (yjcVar == null) {
            int currentAccount = eVar.getCurrentAccount();
            yjc[] yjcVarArr = yjc.f;
            if (yjcVarArr[currentAccount] == null) {
                yjcVarArr[currentAccount] = new yjc(currentAccount);
            }
            yjcVar = yjcVarArr[currentAccount];
            this.t3 = yjcVar;
        }
        yjcVar.a(this);
        if (!kraVar.r1) {
            kraVar.s1 = -1;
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
        kra kraVar = this.A3;
        boolean m0 = kra.m0(kraVar.s1);
        int[] iArr = kraVar.p1;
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
    public final pe9 getMovingAdapter() {
        kra kraVar = this.A3;
        if (kra.m0(kraVar.s1)) {
            return kraVar.A1(kraVar.s1);
        }
        return kraVar.K;
    }

    @Override
    public final pe9 getSupportingAdapter() {
        kra kraVar = this.A3;
        if (kra.m0(kraVar.s1)) {
            return kraVar.B1(kraVar.s1);
        }
        return kraVar.L;
    }

    @Override
    public final dqa getSupportingListView() {
        return this.y3.n;
    }

    @Override
    public final void o0(int i) {
        e eVar;
        boolean z = this.J1;
        kra kraVar = this.A3;
        if (z && kraVar.getSelectedTab() == 11 && (eVar = kraVar.y1) != null) {
            bm.w1(eVar.getParentActivity().getCurrentFocus());
        }
        kraVar.D();
        mf9 adapter = getAdapter();
        tqa tqaVar = kraVar.Q;
        if (adapter == tqaVar) {
            ArrayList arrayList = tqaVar.h;
            arrayList.clear();
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof vd2) {
                    arrayList.add(((vd2) childAt).getMessageObject());
                }
            }
            xi7.s1(tqaVar.d).i(arrayList, tqaVar.s.m1);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        loa loaVar = this.y3;
        this.A3.A(loaVar, loaVar.h, this.z3);
        if (loaVar.F == 0) {
            PhotoViewer.r0().s();
        }
    }

    @Override
    public final boolean performAccessibilityAction(int r4, android.os.Bundle r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ooa.performAccessibilityAction(int, android.os.Bundle):boolean");
    }
}
