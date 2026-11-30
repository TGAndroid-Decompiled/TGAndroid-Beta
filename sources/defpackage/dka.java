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
public final class dka extends oma {
    public float v3;
    public float w3;
    public final aka x3;
    public final bka y3;
    public final yma z3;

    public dka(yma ymaVar, Context context, trb trbVar, aka akaVar, bka bkaVar) {
        super(context, trbVar);
        this.z3 = ymaVar;
        this.x3 = akaVar;
        this.y3 = bkaVar;
    }

    @Override
    public final void C1(cna cnaVar) {
        float f;
        int messageId = cnaVar.getMessageId();
        aka akaVar = this.x3;
        if (messageId == akaVar.J && cnaVar.c.B()) {
            if (!akaVar.K) {
                akaVar.L = 0.0f;
                akaVar.K = true;
            }
            float f2 = akaVar.L;
            if (f2 < 0.3f) {
                f = f2 / 0.3f;
            } else if (f2 > 0.7f) {
                f = (1.0f - f2) / 0.3f;
            } else {
                f = 1.0f;
            }
            cnaVar.setHighlightProgress(f);
            return;
        }
        cnaVar.setHighlightProgress(0.0f);
    }

    @Override
    public final boolean D1() {
        return this.z3.r1;
    }

    @Override
    public final boolean E1() {
        return yma.j0(this.z3.s1);
    }

    @Override
    public final boolean F1() {
        if (this == this.x3.h) {
            return true;
        }
        return false;
    }

    public final View G1() {
        try {
            for (ViewParent parent = getParent(); parent instanceof View; parent = ((View) parent).getParent()) {
                if (parent != this && (parent instanceof RecyclerView)) {
                    return (View) parent;
                }
            }
            return null;
        } catch (Exception e) {
            ed4.g(e, true);
            return null;
        }
    }

    @Override
    public final Integer Z0(int i) {
        xa9 adapter = getAdapter();
        kla klaVar = this.z3.T;
        if (adapter == klaVar && klaVar.e > 0 && i == klaVar.d.size() - 1) {
            return 0;
        }
        return super.Z0(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        View childAt;
        int i;
        int i2;
        View childAt2;
        xa9 adapter = getAdapter();
        yma ymaVar = this.z3;
        e eVar = ymaVar.y1;
        ila ilaVar = ymaVar.f0;
        uja ujaVar = ymaVar.h0;
        aka akaVar = this.x3;
        if ((adapter == ujaVar || getAdapter() == ilaVar) && getChildCount() > 0 && (childAt = getChildAt(0)) != null && RecyclerView.S(childAt) == 0) {
            int top = childAt.getTop();
            if (ymaVar.r1) {
                int i3 = ymaVar.s1;
                if (getAdapter() == ilaVar) {
                    i2 = 8;
                } else {
                    i2 = 9;
                }
                if (i3 == i2 && akaVar.n.getChildCount() > 0 && (childAt2 = akaVar.n.getChildAt(0)) != null) {
                    akaVar.n.getClass();
                    if (RecyclerView.S(childAt2) == 0) {
                        top = hl.V1(ymaVar.q1, top, childAt2.getTop());
                    }
                }
            }
            if (getAdapter() != ilaVar && getMeasuredWidth() > hl.M(60.0f)) {
                boolean z = true;
                if (this.o3 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    this.o3 = textPaint;
                    textPaint.setTextSize(hl.M(14.0f));
                    this.o3.setColor(xrb.v0(xrb.z6, this.o2));
                }
                int measuredWidth = getMeasuredWidth() - hl.M(60.0f);
                StaticLayout staticLayout = this.p3;
                if (staticLayout == null || staticLayout.getWidth() != measuredWidth) {
                    z = (eVar == null || !gd2.V(eVar.getMessagesController().M0(Long.valueOf(-ymaVar.m1)))) ? false : false;
                    if (ymaVar.k0()) {
                        if (z) {
                            i = 2131746352;
                        } else {
                            i = 2131746348;
                        }
                    } else {
                        i = 2131746347;
                    }
                    this.p3 = new StaticLayout(xd6.M0(i, null), this.o3, measuredWidth, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                    this.q3 = 0.0f;
                    this.r3 = measuredWidth;
                    for (int i4 = 0; i4 < this.p3.getLineCount(); i4++) {
                        this.q3 = Math.max(this.q3, this.p3.getLineWidth(i4));
                        this.r3 = Math.min(this.r3, this.p3.getLineLeft(i4));
                    }
                }
                canvas.save();
                jl9.m(this.p3.getHeight() + hl.M(64.0f), 2.0f, top, ((getWidth() - this.q3) / 2.0f) - this.r3, canvas);
                this.p3.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
        if (akaVar.K) {
            float f = akaVar.L + 0.010666667f;
            akaVar.L = f;
            if (f >= 1.0f) {
                akaVar.L = 0.0f;
                akaVar.K = false;
                akaVar.J = 0;
            }
            invalidate();
        }
        gfc gfcVar = this.s3;
        if (gfcVar == null) {
            int currentAccount = eVar.getCurrentAccount();
            gfc[] gfcVarArr = gfc.f;
            if (gfcVarArr[currentAccount] == null) {
                gfcVarArr[currentAccount] = new gfc(currentAccount);
            }
            gfcVar = gfcVarArr[currentAccount];
            this.s3 = gfcVar;
        }
        gfcVar.a(this);
        if (!ymaVar.r1) {
            ymaVar.s1 = -1;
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
        yma ymaVar = this.z3;
        boolean j0 = yma.j0(ymaVar.s1);
        int[] iArr = ymaVar.p1;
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
    public final z99 getMovingAdapter() {
        yma ymaVar = this.z3;
        if (yma.j0(ymaVar.s1)) {
            return ymaVar.v1(ymaVar.s1);
        }
        return ymaVar.K;
    }

    @Override
    public final z99 getSupportingAdapter() {
        yma ymaVar = this.z3;
        if (yma.j0(ymaVar.s1)) {
            return ymaVar.w1(ymaVar.s1);
        }
        return ymaVar.L;
    }

    @Override
    public final sla getSupportingListView() {
        return this.x3.n;
    }

    @Override
    public final void o0(int i) {
        e eVar;
        boolean z = this.J1;
        yma ymaVar = this.z3;
        if (z && ymaVar.getSelectedTab() == 11 && (eVar = ymaVar.y1) != null) {
            hl.u1(eVar.getParentActivity().getCurrentFocus());
        }
        ymaVar.C();
        xa9 adapter = getAdapter();
        hma hmaVar = ymaVar.Q;
        if (adapter == hmaVar) {
            ArrayList arrayList = hmaVar.h;
            arrayList.clear();
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof fc2) {
                    arrayList.add(((fc2) childAt).getMessageObject());
                }
            }
            ef7.s1(hmaVar.d).i(arrayList, hmaVar.s.m1);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        aka akaVar = this.x3;
        this.z3.z(akaVar, akaVar.h, this.y3);
        if (akaVar.F == 0) {
            PhotoViewer.r0().r();
        }
    }

    @Override
    public final boolean performAccessibilityAction(int r4, android.os.Bundle r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dka.performAccessibilityAction(int, android.os.Bundle):boolean");
    }
}
