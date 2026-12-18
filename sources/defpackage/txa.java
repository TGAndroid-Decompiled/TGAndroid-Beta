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
public final class txa extends c0b {
    public float v3;
    public float w3;
    public final qxa x3;
    public final rxa y3;
    public final m0b z3;

    public txa(m0b m0bVar, Context context, f6c f6cVar, qxa qxaVar, rxa rxaVar) {
        super(context, f6cVar);
        this.z3 = m0bVar;
        this.x3 = qxaVar;
        this.y3 = rxaVar;
    }

    @Override
    public final void G1(p0b p0bVar) {
        float f;
        int messageId = p0bVar.getMessageId();
        qxa qxaVar = this.x3;
        if (messageId == qxaVar.K && p0bVar.c.A()) {
            if (!qxaVar.L) {
                qxaVar.M = 0.0f;
                qxaVar.L = true;
            }
            float f2 = qxaVar.M;
            if (f2 < 0.3f) {
                f = f2 / 0.3f;
            } else if (f2 > 0.7f) {
                f = (1.0f - f2) / 0.3f;
            } else {
                f = 1.0f;
            }
            p0bVar.setHighlightProgress(f);
            return;
        }
        p0bVar.setHighlightProgress(0.0f);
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
            pj4.g(e, true);
            return null;
        }
    }

    @Override
    public final Integer c1(int i) {
        gn9 adapter = getAdapter();
        xya xyaVar = this.z3.J;
        if (adapter == xyaVar && xyaVar.e > 0 && i == xyaVar.d.size() - 1) {
            return 0;
        }
        return super.c1(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        gn9 adapter = getAdapter();
        m0b m0bVar = this.z3;
        e eVar = m0bVar.i1;
        vya vyaVar = m0bVar.T;
        qxa qxaVar = this.x3;
        if (adapter == vyaVar && getChildCount() > 0) {
            int i2 = hza.T;
            float d = qxaVar.d();
            if (!Float.isNaN(d) && getMeasuredWidth() > cm.M(60.0f)) {
                boolean z = true;
                if (this.o3 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    this.o3 = textPaint;
                    textPaint.setTextSize(cm.M(14.0f));
                }
                this.o3.setColor(j6c.u0(j6c.t6, this.r2));
                int measuredWidth = getMeasuredWidth() - cm.M(60.0f);
                StaticLayout staticLayout = this.p3;
                if (staticLayout == null || staticLayout.getWidth() != measuredWidth) {
                    z = (eVar == null || !dg2.V(eVar.getMessagesController().M0(Long.valueOf(-m0bVar.a1)))) ? false : false;
                    if (m0bVar.m0()) {
                        if (z) {
                            i = 2131746239;
                        } else {
                            i = 2131746235;
                        }
                    } else {
                        i = 2131746234;
                    }
                    this.p3 = new StaticLayout(on6.M0(i, null), this.o3, measuredWidth, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                    this.q3 = 0.0f;
                    this.r3 = measuredWidth;
                    for (int i3 = 0; i3 < this.p3.getLineCount(); i3++) {
                        this.q3 = Math.max(this.q3, this.p3.getLineWidth(i3));
                        this.r3 = Math.min(this.r3, this.p3.getLineLeft(i3));
                    }
                }
                canvas.save();
                le9.n(this.p3.getHeight() + cm.M(64.0f), 2.0f, d, ((getWidth() - this.q3) / 2.0f) - this.r3, canvas);
                this.p3.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
        if (qxaVar.L) {
            float f = qxaVar.M + 0.010666667f;
            qxaVar.M = f;
            if (f >= 1.0f) {
                qxaVar.M = 0.0f;
                qxaVar.L = false;
                qxaVar.K = 0;
            }
            invalidate();
        }
        juc jucVar = this.s3;
        if (jucVar == null) {
            int currentAccount = eVar.getCurrentAccount();
            juc[] jucVarArr = juc.f;
            if (jucVarArr[currentAccount] == null) {
                jucVarArr[currentAccount] = new juc(currentAccount);
            }
            jucVar = jucVarArr[currentAccount];
            this.s3 = jucVar;
        }
        jucVar.a(this);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        e eVar = this.z3.i1;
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
    public final SparseArray getMessageAlphaEnter() {
        return this.z3.D1;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        qxa qxaVar = this.x3;
        this.z3.A(qxaVar, qxaVar.h, this.y3);
        if (qxaVar.y == 0) {
            PhotoViewer.q0().r();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        zg5 zg5Var;
        int measuredWidth = getMeasuredWidth();
        qxa qxaVar = this.x3;
        if (measuredWidth > 0 && View.MeasureSpec.getSize(i) != getMeasuredWidth() && (zg5Var = qxaVar.O) != null) {
            zg5Var.c();
        }
        m0b.J1(qxaVar, View.MeasureSpec.getSize(i));
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean performAccessibilityAction(int r4, android.os.Bundle r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.txa.performAccessibilityAction(int, android.os.Bundle):boolean");
    }

    @Override
    public final void q0(int i) {
        e eVar;
        boolean z = this.M1;
        m0b m0bVar = this.z3;
        if (z && m0bVar.getSelectedTab() == 11 && (eVar = m0bVar.i1) != null) {
            cm.w1(eVar.getParentActivity().getCurrentFocus());
        }
        m0bVar.C();
        gn9 adapter = getAdapter();
        vza vzaVar = m0bVar.y;
        if (adapter == vzaVar) {
            ArrayList arrayList = vzaVar.h;
            arrayList.clear();
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof bf2) {
                    arrayList.add(((bf2) childAt).getMessageObject());
                }
            }
            ep7.s1(vzaVar.d).i(arrayList, vzaVar.s.a1);
        }
    }
}
