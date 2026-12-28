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
public final class roa extends lqa {
    public float u3;
    public float v3;
    public final ooa w3;
    public final poa x3;
    public final uqa y3;

    public roa(uqa uqaVar, Context context, wie wieVar, ooa ooaVar, poa poaVar) {
        super(context, wieVar);
        this.y3 = uqaVar;
        this.w3 = ooaVar;
        this.x3 = poaVar;
    }

    @Override
    public final void I1(xqa xqaVar) {
        float f;
        int messageId = xqaVar.getMessageId();
        ooa ooaVar = this.w3;
        if (messageId == ooaVar.K && xqaVar.c.A()) {
            if (!ooaVar.L) {
                ooaVar.M = 0.0f;
                ooaVar.L = true;
            }
            float f2 = ooaVar.M;
            if (f2 < 0.3f) {
                f = f2 / 0.3f;
            } else if (f2 > 0.7f) {
                f = (1.0f - f2) / 0.3f;
            } else {
                f = 1.0f;
            }
            xqaVar.setHighlightProgress(f);
            return;
        }
        xqaVar.setHighlightProgress(0.0f);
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
            tg4.g(e, true);
            return null;
        }
    }

    @Override
    public final Integer d1(int i) {
        of9 adapter = getAdapter();
        ipa ipaVar = this.y3.J;
        if (adapter == ipaVar && ipaVar.e > 0 && i == ipaVar.d.size() - 1) {
            return 0;
        }
        return super.d1(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        int i;
        of9 adapter = getAdapter();
        uqa uqaVar = this.y3;
        e eVar = uqaVar.k1;
        hpa hpaVar = uqaVar.T;
        ooa ooaVar = this.w3;
        if (adapter == hpaVar && getChildCount() > 0) {
            int i2 = spa.T;
            float d = ooaVar.d();
            if (!Float.isNaN(d) && getMeasuredWidth() > nm.M(60.0f)) {
                if (this.n3 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    this.n3 = textPaint;
                    textPaint.setTextSize(nm.M(14.0f));
                }
                this.n3.setColor(aje.u0(aje.t6, this.r2));
                int measuredWidth = getMeasuredWidth() - nm.M(60.0f);
                StaticLayout staticLayout = this.o3;
                if (staticLayout == null || staticLayout.getWidth() != measuredWidth) {
                    if (eVar != null && pe2.V(eVar.getMessagesController().O0(Long.valueOf(-uqaVar.c1)))) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (uqaVar.o0()) {
                        if (z) {
                            i = 2131746197;
                        } else {
                            i = 2131746193;
                        }
                    } else {
                        i = 2131746192;
                    }
                    this.o3 = new StaticLayout(ki6.M0(i, null), this.n3, measuredWidth, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                    this.p3 = 0.0f;
                    this.q3 = measuredWidth;
                    for (int i3 = 0; i3 < this.o3.getLineCount(); i3++) {
                        this.p3 = Math.max(this.p3, this.o3.getLineWidth(i3));
                        this.q3 = Math.min(this.q3, this.o3.getLineLeft(i3));
                    }
                }
                canvas.save();
                g59.m(this.o3.getHeight() + nm.M(64.0f), 2.0f, d, ((getWidth() - this.p3) / 2.0f) - this.q3, canvas);
                this.o3.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
        if (ooaVar.L) {
            float f = ooaVar.M + 0.010666667f;
            ooaVar.M = f;
            if (f >= 1.0f) {
                ooaVar.M = 0.0f;
                ooaVar.L = false;
                ooaVar.K = 0;
            }
            invalidate();
        }
        gxe gxeVar = this.r3;
        if (gxeVar == null) {
            int currentAccount = eVar.getCurrentAccount();
            gxe[] gxeVarArr = gxe.h;
            if (gxeVarArr[currentAccount] == null) {
                gxeVarArr[currentAccount] = new gxe(currentAccount, (byte) 1);
            }
            gxeVar = gxeVarArr[currentAccount];
            this.r3 = gxeVar;
        }
        gxeVar.d(this);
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
        ooa ooaVar = this.w3;
        this.y3.A(ooaVar, ooaVar.h, this.x3);
        if (ooaVar.y == 0) {
            PhotoViewer.s0().s();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        td5 td5Var;
        int measuredWidth = getMeasuredWidth();
        ooa ooaVar = this.w3;
        if (measuredWidth > 0 && View.MeasureSpec.getSize(i) != getMeasuredWidth() && (td5Var = ooaVar.O) != null) {
            td5Var.c();
        }
        uqa.L1(ooaVar, View.MeasureSpec.getSize(i));
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean performAccessibilityAction(int r4, android.os.Bundle r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.roa.performAccessibilityAction(int, android.os.Bundle):boolean");
    }

    @Override
    public final void q0(int i) {
        e eVar;
        boolean z = this.M1;
        uqa uqaVar = this.y3;
        if (z && uqaVar.getSelectedTab() == 11 && (eVar = uqaVar.k1) != null) {
            nm.x1(eVar.getParentActivity().getCurrentFocus());
        }
        uqaVar.C();
        of9 adapter = getAdapter();
        eqa eqaVar = uqaVar.y;
        if (adapter == eqaVar) {
            ArrayList arrayList = eqaVar.h;
            arrayList.clear();
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof od2) {
                    arrayList.add(((od2) childAt).getMessageObject());
                }
            }
            gj7.w1(eqaVar.d).i(arrayList, eqaVar.s.c1);
        }
    }
}
