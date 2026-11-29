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
public final class eja extends pla {
    public float v3;
    public float w3;
    public final bja x3;
    public final cja y3;
    public final zla z3;

    public eja(zla zlaVar, Context context, wqb wqbVar, bja bjaVar, cja cjaVar) {
        super(context, wqbVar);
        this.z3 = zlaVar;
        this.x3 = bjaVar;
        this.y3 = cjaVar;
    }

    @Override
    public final void B1(dma dmaVar) {
        float f;
        int messageId = dmaVar.getMessageId();
        bja bjaVar = this.x3;
        if (messageId == bjaVar.J && dmaVar.c.B()) {
            if (!bjaVar.K) {
                bjaVar.L = 0.0f;
                bjaVar.K = true;
            }
            float f2 = bjaVar.L;
            if (f2 < 0.3f) {
                f = f2 / 0.3f;
            } else if (f2 > 0.7f) {
                f = (1.0f - f2) / 0.3f;
            } else {
                f = 1.0f;
            }
            dmaVar.setHighlightProgress(f);
            return;
        }
        dmaVar.setHighlightProgress(0.0f);
    }

    @Override
    public final boolean C1() {
        return this.z3.r1;
    }

    @Override
    public final boolean D1() {
        return zla.j0(this.z3.s1);
    }

    @Override
    public final boolean E1() {
        if (this == this.x3.h) {
            return true;
        }
        return false;
    }

    public final View F1() {
        try {
            for (ViewParent parent = getParent(); parent instanceof View; parent = ((View) parent).getParent()) {
                if (parent != this && (parent instanceof RecyclerView)) {
                    return (View) parent;
                }
            }
            return null;
        } catch (Exception e) {
            fd4.g(e, true);
            return null;
        }
    }

    @Override
    public final Integer Y0(int i) {
        aa9 adapter = getAdapter();
        lka lkaVar = this.z3.T;
        if (adapter == lkaVar && lkaVar.e > 0 && i == lkaVar.d.size() - 1) {
            return 0;
        }
        return super.Y0(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        View childAt;
        int i;
        int i2;
        View childAt2;
        aa9 adapter = getAdapter();
        zla zlaVar = this.z3;
        e eVar = zlaVar.y1;
        jka jkaVar = zlaVar.f0;
        via viaVar = zlaVar.h0;
        bja bjaVar = this.x3;
        if ((adapter == viaVar || getAdapter() == jkaVar) && getChildCount() > 0 && (childAt = getChildAt(0)) != null && RecyclerView.S(childAt) == 0) {
            int top = childAt.getTop();
            if (zlaVar.r1) {
                int i3 = zlaVar.s1;
                if (getAdapter() == jkaVar) {
                    i2 = 8;
                } else {
                    i2 = 9;
                }
                if (i3 == i2 && bjaVar.n.getChildCount() > 0 && (childAt2 = bjaVar.n.getChildAt(0)) != null) {
                    bjaVar.n.getClass();
                    if (RecyclerView.S(childAt2) == 0) {
                        top = hm.U1(zlaVar.q1, top, childAt2.getTop());
                    }
                }
            }
            if (getAdapter() != jkaVar && getMeasuredWidth() > hm.L(60.0f)) {
                boolean z = true;
                if (this.o3 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    this.o3 = textPaint;
                    textPaint.setTextSize(hm.L(14.0f));
                    this.o3.setColor(brb.v0(brb.z6, this.o2));
                }
                int measuredWidth = getMeasuredWidth() - hm.L(60.0f);
                StaticLayout staticLayout = this.p3;
                if (staticLayout == null || staticLayout.getWidth() != measuredWidth) {
                    z = (eVar == null || !de2.V(eVar.getMessagesController().N0(Long.valueOf(-zlaVar.m1)))) ? false : false;
                    if (zlaVar.k0()) {
                        if (z) {
                            i = 2131746328;
                        } else {
                            i = 2131746324;
                        }
                    } else {
                        i = 2131746323;
                    }
                    this.p3 = new StaticLayout(nd6.M0(i, null), this.o3, measuredWidth, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                    this.q3 = 0.0f;
                    this.r3 = measuredWidth;
                    for (int i4 = 0; i4 < this.p3.getLineCount(); i4++) {
                        this.q3 = Math.max(this.q3, this.p3.getLineWidth(i4));
                        this.r3 = Math.min(this.r3, this.p3.getLineLeft(i4));
                    }
                }
                canvas.save();
                mk9.n(this.p3.getHeight() + hm.L(64.0f), 2.0f, top, ((getWidth() - this.q3) / 2.0f) - this.r3, canvas);
                this.p3.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
        if (bjaVar.K) {
            float f = bjaVar.L + 0.010666667f;
            bjaVar.L = f;
            if (f >= 1.0f) {
                bjaVar.L = 0.0f;
                bjaVar.K = false;
                bjaVar.J = 0;
            }
            invalidate();
        }
        kec kecVar = this.s3;
        if (kecVar == null) {
            int currentAccount = eVar.getCurrentAccount();
            kec[] kecVarArr = kec.f;
            if (kecVarArr[currentAccount] == null) {
                kecVarArr[currentAccount] = new kec(currentAccount);
            }
            kecVar = kecVarArr[currentAccount];
            this.s3 = kecVar;
        }
        kecVar.a(this);
        if (!zlaVar.r1) {
            zlaVar.s1 = -1;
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
        zla zlaVar = this.z3;
        boolean j0 = zla.j0(zlaVar.s1);
        int[] iArr = zlaVar.p1;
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
    public final c99 getMovingAdapter() {
        zla zlaVar = this.z3;
        if (zla.j0(zlaVar.s1)) {
            return zlaVar.v1(zlaVar.s1);
        }
        return zlaVar.K;
    }

    @Override
    public final c99 getSupportingAdapter() {
        zla zlaVar = this.z3;
        if (zla.j0(zlaVar.s1)) {
            return zlaVar.w1(zlaVar.s1);
        }
        return zlaVar.L;
    }

    @Override
    public final tka getSupportingListView() {
        return this.x3.n;
    }

    @Override
    public final void n0(int i) {
        e eVar;
        boolean z = this.J1;
        zla zlaVar = this.z3;
        if (z && zlaVar.getSelectedTab() == 11 && (eVar = zlaVar.y1) != null) {
            hm.t1(eVar.getParentActivity().getCurrentFocus());
        }
        zlaVar.C();
        aa9 adapter = getAdapter();
        ila ilaVar = zlaVar.Q;
        if (adapter == ilaVar) {
            ArrayList arrayList = ilaVar.h;
            arrayList.clear();
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof bd2) {
                    arrayList.add(((bd2) childAt).getMessageObject());
                }
            }
            ye7.t1(ilaVar.d).i(arrayList, ilaVar.s.m1);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        bja bjaVar = this.x3;
        this.z3.z(bjaVar, bjaVar.h, this.y3);
        if (bjaVar.F == 0) {
            PhotoViewer.r0().r();
        }
    }

    @Override
    public final boolean performAccessibilityAction(int r4, android.os.Bundle r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eja.performAccessibilityAction(int, android.os.Bundle):boolean");
    }
}
