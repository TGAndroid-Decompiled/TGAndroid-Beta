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
public final class hoa extends uqa {
    public final era A3;
    public float w3;
    public float x3;
    public final eoa y3;
    public final foa z3;

    public hoa(era eraVar, Context context, ewb ewbVar, eoa eoaVar, foa foaVar) {
        super(context, ewbVar);
        this.A3 = eraVar;
        this.y3 = eoaVar;
        this.z3 = foaVar;
    }

    @Override
    public final void G1(hra hraVar) {
        float f;
        int messageId = hraVar.getMessageId();
        eoa eoaVar = this.y3;
        if (messageId == eoaVar.J && hraVar.c.B()) {
            if (!eoaVar.K) {
                eoaVar.L = 0.0f;
                eoaVar.K = true;
            }
            float f2 = eoaVar.L;
            if (f2 < 0.3f) {
                f = f2 / 0.3f;
            } else if (f2 > 0.7f) {
                f = (1.0f - f2) / 0.3f;
            } else {
                f = 1.0f;
            }
            hraVar.setHighlightProgress(f);
            return;
        }
        hraVar.setHighlightProgress(0.0f);
    }

    @Override
    public final boolean H1() {
        return this.A3.r1;
    }

    @Override
    public final boolean I1() {
        return era.m0(this.A3.s1);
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
            lf4.g(e, true);
            return null;
        }
    }

    @Override
    public final Integer b1(int i) {
        df9 adapter = getAdapter();
        ppa ppaVar = this.A3.T;
        if (adapter == ppaVar && ppaVar.e > 0 && i == ppaVar.d.size() - 1) {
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
        df9 adapter = getAdapter();
        era eraVar = this.A3;
        e eVar = eraVar.y1;
        mpa mpaVar = eraVar.f0;
        yna ynaVar = eraVar.h0;
        eoa eoaVar = this.y3;
        if ((adapter == ynaVar || getAdapter() == mpaVar) && getChildCount() > 0 && (childAt = getChildAt(0)) != null && RecyclerView.S(childAt) == 0) {
            int top = childAt.getTop();
            if (eraVar.r1) {
                int i3 = eraVar.s1;
                if (getAdapter() == mpaVar) {
                    i2 = 8;
                } else {
                    i2 = 9;
                }
                if (i3 == i2 && eoaVar.n.getChildCount() > 0 && (childAt2 = eoaVar.n.getChildAt(0)) != null) {
                    eoaVar.n.getClass();
                    if (RecyclerView.S(childAt2) == 0) {
                        top = am.X1(eraVar.q1, top, childAt2.getTop());
                    }
                }
            }
            if (getAdapter() != mpaVar && getMeasuredWidth() > am.M(60.0f)) {
                boolean z = true;
                if (this.p3 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    this.p3 = textPaint;
                    textPaint.setTextSize(am.M(14.0f));
                }
                this.p3.setColor(jwb.w0(jwb.z6, this.o2));
                int measuredWidth = getMeasuredWidth() - am.M(60.0f);
                StaticLayout staticLayout = this.q3;
                if (staticLayout == null || staticLayout.getWidth() != measuredWidth) {
                    z = (eVar == null || !ve2.V(eVar.getMessagesController().M0(Long.valueOf(-eraVar.m1)))) ? false : false;
                    if (eraVar.n0()) {
                        if (z) {
                            i = 2131746291;
                        } else {
                            i = 2131746287;
                        }
                    } else {
                        i = 2131746286;
                    }
                    this.q3 = new StaticLayout(jh6.M0(i, null), this.p3, measuredWidth, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                    this.r3 = 0.0f;
                    this.s3 = measuredWidth;
                    for (int i4 = 0; i4 < this.q3.getLineCount(); i4++) {
                        this.r3 = Math.max(this.r3, this.q3.getLineWidth(i4));
                        this.s3 = Math.min(this.s3, this.q3.getLineLeft(i4));
                    }
                }
                canvas.save();
                gp9.n(this.q3.getHeight() + am.M(64.0f), 2.0f, top, ((getWidth() - this.r3) / 2.0f) - this.s3, canvas);
                this.q3.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
        if (eoaVar.K) {
            float f = eoaVar.L + 0.010666667f;
            eoaVar.L = f;
            if (f >= 1.0f) {
                eoaVar.L = 0.0f;
                eoaVar.K = false;
                eoaVar.J = 0;
            }
            invalidate();
        }
        ojc ojcVar = this.t3;
        if (ojcVar == null) {
            int currentAccount = eVar.getCurrentAccount();
            ojc[] ojcVarArr = ojc.f;
            if (ojcVarArr[currentAccount] == null) {
                ojcVarArr[currentAccount] = new ojc(currentAccount);
            }
            ojcVar = ojcVarArr[currentAccount];
            this.t3 = ojcVar;
        }
        ojcVar.a(this);
        if (!eraVar.r1) {
            eraVar.s1 = -1;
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
        era eraVar = this.A3;
        boolean m0 = era.m0(eraVar.s1);
        int[] iArr = eraVar.p1;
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
    public final ge9 getMovingAdapter() {
        era eraVar = this.A3;
        if (era.m0(eraVar.s1)) {
            return eraVar.A1(eraVar.s1);
        }
        return eraVar.K;
    }

    @Override
    public final ge9 getSupportingAdapter() {
        era eraVar = this.A3;
        if (era.m0(eraVar.s1)) {
            return eraVar.B1(eraVar.s1);
        }
        return eraVar.L;
    }

    @Override
    public final xpa getSupportingListView() {
        return this.y3.n;
    }

    @Override
    public final void o0(int i) {
        e eVar;
        boolean z = this.J1;
        era eraVar = this.A3;
        if (z && eraVar.getSelectedTab() == 11 && (eVar = eraVar.y1) != null) {
            am.w1(eVar.getParentActivity().getCurrentFocus());
        }
        eraVar.D();
        df9 adapter = getAdapter();
        nqa nqaVar = eraVar.Q;
        if (adapter == nqaVar) {
            ArrayList arrayList = nqaVar.h;
            arrayList.clear();
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof td2) {
                    arrayList.add(((td2) childAt).getMessageObject());
                }
            }
            li7.s1(nqaVar.d).i(arrayList, nqaVar.s.m1);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        eoa eoaVar = this.y3;
        this.A3.A(eoaVar, eoaVar.h, this.z3);
        if (eoaVar.F == 0) {
            PhotoViewer.r0().s();
        }
    }

    @Override
    public final boolean performAccessibilityAction(int r4, android.os.Bundle r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hoa.performAccessibilityAction(int, android.os.Bundle):boolean");
    }
}
