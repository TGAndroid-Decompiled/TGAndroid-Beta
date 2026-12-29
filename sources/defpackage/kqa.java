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
public final class kqa extends esa {
    public float u3;
    public float v3;
    public final hqa w3;
    public final iqa x3;
    public final nsa y3;

    public kqa(nsa nsaVar, Context context, ule uleVar, hqa hqaVar, iqa iqaVar) {
        super(context, uleVar);
        this.y3 = nsaVar;
        this.w3 = hqaVar;
        this.x3 = iqaVar;
    }

    @Override
    public final void I1(qsa qsaVar) {
        float f;
        int messageId = qsaVar.getMessageId();
        hqa hqaVar = this.w3;
        if (messageId == hqaVar.K && qsaVar.c.A()) {
            if (!hqaVar.L) {
                hqaVar.M = 0.0f;
                hqaVar.L = true;
            }
            float f2 = hqaVar.M;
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

    public final View L1() {
        try {
            for (ViewParent parent = getParent(); parent instanceof View; parent = ((View) parent).getParent()) {
                if (parent != this && (parent instanceof RecyclerView)) {
                    return (View) parent;
                }
            }
            return null;
        } catch (Exception e) {
            ug4.g(e, true);
            return null;
        }
    }

    @Override
    public final Integer d1(int i) {
        gh9 adapter = getAdapter();
        bra braVar = this.y3.J;
        if (adapter == braVar && braVar.e > 0 && i == braVar.d.size() - 1) {
            return 0;
        }
        return super.d1(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        gh9 adapter = getAdapter();
        nsa nsaVar = this.y3;
        e eVar = nsaVar.k1;
        ara araVar = nsaVar.T;
        hqa hqaVar = this.w3;
        if (adapter == araVar && getChildCount() > 0) {
            int i2 = lra.T;
            float d = hqaVar.d();
            if (!Float.isNaN(d) && getMeasuredWidth() > nm.M(60.0f)) {
                boolean z = true;
                if (this.n3 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    this.n3 = textPaint;
                    textPaint.setTextSize(nm.M(14.0f));
                }
                this.n3.setColor(yle.u0(yle.t6, this.r2));
                int measuredWidth = getMeasuredWidth() - nm.M(60.0f);
                StaticLayout staticLayout = this.o3;
                if (staticLayout == null || staticLayout.getWidth() != measuredWidth) {
                    z = (eVar == null || !qe2.V(eVar.getMessagesController().O0(Long.valueOf(-nsaVar.c1)))) ? false : false;
                    if (nsaVar.o0()) {
                        if (z) {
                            i = 2131746164;
                        } else {
                            i = 2131746160;
                        }
                    } else {
                        i = 2131746159;
                    }
                    this.o3 = new StaticLayout(fj6.M0(i, null), this.n3, measuredWidth, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                    this.p3 = 0.0f;
                    this.q3 = measuredWidth;
                    for (int i3 = 0; i3 < this.o3.getLineCount(); i3++) {
                        this.p3 = Math.max(this.p3, this.o3.getLineWidth(i3));
                        this.q3 = Math.min(this.q3, this.o3.getLineLeft(i3));
                    }
                }
                canvas.save();
                y69.m(this.o3.getHeight() + nm.M(64.0f), 2.0f, d, ((getWidth() - this.p3) / 2.0f) - this.q3, canvas);
                this.o3.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
        if (hqaVar.L) {
            float f = hqaVar.M + 0.010666667f;
            hqaVar.M = f;
            if (f >= 1.0f) {
                hqaVar.M = 0.0f;
                hqaVar.L = false;
                hqaVar.K = 0;
            }
            invalidate();
        }
        fs6 fs6Var = this.r3;
        if (fs6Var == null) {
            int currentAccount = eVar.getCurrentAccount();
            fs6[] fs6VarArr = fs6.n;
            if (fs6VarArr[currentAccount] == null) {
                fs6VarArr[currentAccount] = new fs6(currentAccount, (byte) 2);
            }
            fs6Var = fs6VarArr[currentAccount];
            this.r3 = fs6Var;
        }
        fs6Var.d(this);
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
        hqa hqaVar = this.w3;
        this.y3.A(hqaVar, hqaVar.h, this.x3);
        if (hqaVar.y == 0) {
            PhotoViewer.s0().s();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        vd5 vd5Var;
        int measuredWidth = getMeasuredWidth();
        hqa hqaVar = this.w3;
        if (measuredWidth > 0 && View.MeasureSpec.getSize(i) != getMeasuredWidth() && (vd5Var = hqaVar.O) != null) {
            vd5Var.c();
        }
        nsa.L1(hqaVar, View.MeasureSpec.getSize(i));
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean performAccessibilityAction(int r4, android.os.Bundle r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kqa.performAccessibilityAction(int, android.os.Bundle):boolean");
    }

    @Override
    public final void q0(int i) {
        e eVar;
        boolean z = this.M1;
        nsa nsaVar = this.y3;
        if (z && nsaVar.getSelectedTab() == 11 && (eVar = nsaVar.k1) != null) {
            nm.x1(eVar.getParentActivity().getCurrentFocus());
        }
        nsaVar.C();
        gh9 adapter = getAdapter();
        xra xraVar = nsaVar.y;
        if (adapter == xraVar) {
            ArrayList arrayList = xraVar.h;
            arrayList.clear();
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof pd2) {
                    arrayList.add(((pd2) childAt).getMessageObject());
                }
            }
            mk7.w1(xraVar.d).i(arrayList, xraVar.s.c1);
        }
    }
}
