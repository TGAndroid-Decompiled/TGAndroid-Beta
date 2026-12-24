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
public final class tra extends aua {
    public float r3;
    public float s3;
    public final qra t3;
    public final rra u3;
    public final kua v3;

    public tra(kua kuaVar, Context context, k0c k0cVar, qra qraVar, rra rraVar) {
        super(context, k0cVar);
        this.v3 = kuaVar;
        this.t3 = qraVar;
        this.u3 = rraVar;
    }

    @Override
    public final void H1(nua nuaVar) {
        float f;
        int messageId = nuaVar.getMessageId();
        qra qraVar = this.t3;
        if (messageId == qraVar.H && nuaVar.c.A()) {
            if (!qraVar.I) {
                qraVar.J = 0.0f;
                qraVar.I = true;
            }
            float f2 = qraVar.J;
            if (f2 < 0.3f) {
                f = f2 / 0.3f;
            } else if (f2 > 0.7f) {
                f = (1.0f - f2) / 0.3f;
            } else {
                f = 1.0f;
            }
            nuaVar.setHighlightProgress(f);
            return;
        }
        nuaVar.setHighlightProgress(0.0f);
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
    public final Integer d1(int i) {
        gi9 adapter = getAdapter();
        xsa xsaVar = this.v3.G;
        if (adapter == xsaVar && xsaVar.e > 0 && i == xsaVar.d.size() - 1) {
            return 0;
        }
        return super.d1(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        gi9 adapter = getAdapter();
        kua kuaVar = this.v3;
        e eVar = kuaVar.h1;
        vsa vsaVar = kuaVar.Q;
        qra qraVar = this.t3;
        if (adapter == vsaVar && getChildCount() > 0) {
            int i2 = gta.Q;
            float d = qraVar.d();
            if (!Float.isNaN(d) && getMeasuredWidth() > bm.M(60.0f)) {
                boolean z = true;
                if (this.k3 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    this.k3 = textPaint;
                    textPaint.setTextSize(bm.M(14.0f));
                }
                this.k3.setColor(p0c.u0(p0c.t6, this.o2));
                int measuredWidth = getMeasuredWidth() - bm.M(60.0f);
                StaticLayout staticLayout = this.l3;
                if (staticLayout == null || staticLayout.getWidth() != measuredWidth) {
                    z = (eVar == null || !bf2.V(eVar.getMessagesController().M0(Long.valueOf(-kuaVar.Z0)))) ? false : false;
                    if (kuaVar.n0()) {
                        if (z) {
                            i = 2131746225;
                        } else {
                            i = 2131746221;
                        }
                    } else {
                        i = 2131746220;
                    }
                    this.l3 = new StaticLayout(wi6.M0(i, null), this.k3, measuredWidth, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                    this.m3 = 0.0f;
                    this.n3 = measuredWidth;
                    for (int i3 = 0; i3 < this.l3.getLineCount(); i3++) {
                        this.m3 = Math.max(this.m3, this.l3.getLineWidth(i3));
                        this.n3 = Math.min(this.n3, this.l3.getLineLeft(i3));
                    }
                }
                canvas.save();
                nu9.n(this.l3.getHeight() + bm.M(64.0f), 2.0f, d, ((getWidth() - this.m3) / 2.0f) - this.n3, canvas);
                this.l3.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
        if (qraVar.I) {
            float f = qraVar.J + 0.010666667f;
            qraVar.J = f;
            if (f >= 1.0f) {
                qraVar.J = 0.0f;
                qraVar.I = false;
                qraVar.H = 0;
            }
            invalidate();
        }
        joc jocVar = this.o3;
        if (jocVar == null) {
            int currentAccount = eVar.getCurrentAccount();
            joc[] jocVarArr = joc.f;
            if (jocVarArr[currentAccount] == null) {
                jocVarArr[currentAccount] = new joc(currentAccount);
            }
            jocVar = jocVarArr[currentAccount];
            this.o3 = jocVar;
        }
        jocVar.a(this);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        e eVar = this.v3.h1;
        if (eVar != null && eVar.isInPreviewMode()) {
            this.r3 = motionEvent.getY();
            if (motionEvent.getAction() == 1) {
                eVar.finishPreviewFragment();
                return true;
            }
            if (motionEvent.getAction() == 2) {
                float f = this.s3 - this.r3;
                eVar.movePreviewFragment(f);
                if (f < 0.0f) {
                    this.s3 = this.r3;
                }
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final SparseArray getMessageAlphaEnter() {
        return this.v3.C1;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        qra qraVar = this.t3;
        this.v3.A(qraVar, qraVar.h, this.u3);
        if (qraVar.y == 0) {
            PhotoViewer.s0().s();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        pc5 pc5Var;
        int measuredWidth = getMeasuredWidth();
        qra qraVar = this.t3;
        if (measuredWidth > 0 && View.MeasureSpec.getSize(i) != getMeasuredWidth() && (pc5Var = qraVar.L) != null) {
            pc5Var.c();
        }
        kua.K1(qraVar, View.MeasureSpec.getSize(i));
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean performAccessibilityAction(int r4, android.os.Bundle r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tra.performAccessibilityAction(int, android.os.Bundle):boolean");
    }

    @Override
    public final void q0(int i) {
        e eVar;
        boolean z = this.J1;
        kua kuaVar = this.v3;
        if (z && kuaVar.getSelectedTab() == 11 && (eVar = kuaVar.h1) != null) {
            bm.x1(eVar.getParentActivity().getCurrentFocus());
        }
        kuaVar.C();
        gi9 adapter = getAdapter();
        tta ttaVar = kuaVar.y;
        if (adapter == ttaVar) {
            ArrayList arrayList = ttaVar.h;
            arrayList.clear();
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof yd2) {
                    arrayList.add(((yd2) childAt).getMessageObject());
                }
            }
            pk7.u1(ttaVar.d).i(arrayList, ttaVar.s.Z0);
        }
    }
}
