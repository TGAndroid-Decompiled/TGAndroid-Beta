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
public final class hna extends rpa {
    public float v3;
    public float w3;
    public final ena x3;
    public final fna y3;
    public final bqa z3;

    public hna(bqa bqaVar, Context context, hvb hvbVar, ena enaVar, fna fnaVar) {
        super(context, hvbVar);
        this.z3 = bqaVar;
        this.x3 = enaVar;
        this.y3 = fnaVar;
    }

    @Override
    public final void F1(fqa fqaVar) {
        float f;
        int messageId = fqaVar.getMessageId();
        ena enaVar = this.x3;
        if (messageId == enaVar.J && fqaVar.c.B()) {
            if (!enaVar.K) {
                enaVar.L = 0.0f;
                enaVar.K = true;
            }
            float f2 = enaVar.L;
            if (f2 < 0.3f) {
                f = f2 / 0.3f;
            } else if (f2 > 0.7f) {
                f = (1.0f - f2) / 0.3f;
            } else {
                f = 1.0f;
            }
            fqaVar.setHighlightProgress(f);
            return;
        }
        fqaVar.setHighlightProgress(0.0f);
    }

    @Override
    public final boolean G1() {
        return this.z3.r1;
    }

    @Override
    public final boolean H1() {
        return bqa.m0(this.z3.s1);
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
            ef4.g(e, true);
            return null;
        }
    }

    @Override
    public final Integer a1(int i) {
        yd9 adapter = getAdapter();
        ooa ooaVar = this.z3.T;
        if (adapter == ooaVar && ooaVar.e > 0 && i == ooaVar.d.size() - 1) {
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
        yd9 adapter = getAdapter();
        bqa bqaVar = this.z3;
        e eVar = bqaVar.y1;
        moa moaVar = bqaVar.f0;
        xma xmaVar = bqaVar.h0;
        ena enaVar = this.x3;
        if ((adapter == xmaVar || getAdapter() == moaVar) && getChildCount() > 0 && (childAt = getChildAt(0)) != null && RecyclerView.S(childAt) == 0) {
            int top = childAt.getTop();
            if (bqaVar.r1) {
                int i3 = bqaVar.s1;
                if (getAdapter() == moaVar) {
                    i2 = 8;
                } else {
                    i2 = 9;
                }
                if (i3 == i2 && enaVar.n.getChildCount() > 0 && (childAt2 = enaVar.n.getChildAt(0)) != null) {
                    enaVar.n.getClass();
                    if (RecyclerView.S(childAt2) == 0) {
                        top = pl.W1(bqaVar.q1, top, childAt2.getTop());
                    }
                }
            }
            if (getAdapter() != moaVar && getMeasuredWidth() > pl.M(60.0f)) {
                boolean z = true;
                if (this.o3 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    this.o3 = textPaint;
                    textPaint.setTextSize(pl.M(14.0f));
                    this.o3.setColor(lvb.v0(lvb.z6, this.o2));
                }
                int measuredWidth = getMeasuredWidth() - pl.M(60.0f);
                StaticLayout staticLayout = this.p3;
                if (staticLayout == null || staticLayout.getWidth() != measuredWidth) {
                    z = (eVar == null || !ne2.V(eVar.getMessagesController().M0(Long.valueOf(-bqaVar.m1)))) ? false : false;
                    if (bqaVar.n0()) {
                        if (z) {
                            i = 2131746307;
                        } else {
                            i = 2131746303;
                        }
                    } else {
                        i = 2131746302;
                    }
                    this.p3 = new StaticLayout(ag6.M0(i, null), this.o3, measuredWidth, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                    this.q3 = 0.0f;
                    this.r3 = measuredWidth;
                    for (int i4 = 0; i4 < this.p3.getLineCount(); i4++) {
                        this.q3 = Math.max(this.q3, this.p3.getLineWidth(i4));
                        this.r3 = Math.min(this.r3, this.p3.getLineLeft(i4));
                    }
                }
                canvas.save();
                io9.m(this.p3.getHeight() + pl.M(64.0f), 2.0f, top, ((getWidth() - this.q3) / 2.0f) - this.r3, canvas);
                this.p3.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
        if (enaVar.K) {
            float f = enaVar.L + 0.010666667f;
            enaVar.L = f;
            if (f >= 1.0f) {
                enaVar.L = 0.0f;
                enaVar.K = false;
                enaVar.J = 0;
            }
            invalidate();
        }
        xic xicVar = this.s3;
        if (xicVar == null) {
            int currentAccount = eVar.getCurrentAccount();
            xic[] xicVarArr = xic.f;
            if (xicVarArr[currentAccount] == null) {
                xicVarArr[currentAccount] = new xic(currentAccount);
            }
            xicVar = xicVarArr[currentAccount];
            this.s3 = xicVar;
        }
        xicVar.a(this);
        if (!bqaVar.r1) {
            bqaVar.s1 = -1;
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
        bqa bqaVar = this.z3;
        boolean m0 = bqa.m0(bqaVar.s1);
        int[] iArr = bqaVar.p1;
        if (m0) {
            return iArr[1];
        }
        return iArr[0];
    }

    @Override
    public final SparseArray getMessageAlphaEnter() {
        return this.z3.U1;
    }

    @Override
    public final bd9 getMovingAdapter() {
        bqa bqaVar = this.z3;
        if (bqa.m0(bqaVar.s1)) {
            return bqaVar.A1(bqaVar.s1);
        }
        return bqaVar.K;
    }

    @Override
    public final bd9 getSupportingAdapter() {
        bqa bqaVar = this.z3;
        if (bqa.m0(bqaVar.s1)) {
            return bqaVar.B1(bqaVar.s1);
        }
        return bqaVar.L;
    }

    @Override
    public final woa getSupportingListView() {
        return this.x3.n;
    }

    @Override
    public final void o0(int i) {
        e eVar;
        boolean z = this.J1;
        bqa bqaVar = this.z3;
        if (z && bqaVar.getSelectedTab() == 11 && (eVar = bqaVar.y1) != null) {
            pl.v1(eVar.getParentActivity().getCurrentFocus());
        }
        bqaVar.D();
        yd9 adapter = getAdapter();
        kpa kpaVar = bqaVar.Q;
        if (adapter == kpaVar) {
            ArrayList arrayList = kpaVar.h;
            arrayList.clear();
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof ld2) {
                    arrayList.add(((ld2) childAt).getMessageObject());
                }
            }
            kh7.s1(kpaVar.d).i(arrayList, kpaVar.s.m1);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ena enaVar = this.x3;
        this.z3.A(enaVar, enaVar.h, this.y3);
        if (enaVar.F == 0) {
            PhotoViewer.r0().s();
        }
    }

    @Override
    public final boolean performAccessibilityAction(int r4, android.os.Bundle r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hna.performAccessibilityAction(int, android.os.Bundle):boolean");
    }
}
