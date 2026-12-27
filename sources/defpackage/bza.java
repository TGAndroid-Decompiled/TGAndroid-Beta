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
public final class bza extends i1b {
    public float u3;
    public float v3;
    public final yya w3;
    public final zya x3;
    public final s1b y3;

    public bza(s1b s1bVar, Context context, krd krdVar, yya yyaVar, zya zyaVar) {
        super(context, krdVar);
        this.y3 = s1bVar;
        this.w3 = yyaVar;
        this.x3 = zyaVar;
    }

    @Override
    public final void I1(v1b v1bVar) {
        float f;
        int messageId = v1bVar.getMessageId();
        yya yyaVar = this.w3;
        if (messageId == yyaVar.K && v1bVar.c.A()) {
            if (!yyaVar.L) {
                yyaVar.M = 0.0f;
                yyaVar.L = true;
            }
            float f2 = yyaVar.M;
            if (f2 < 0.3f) {
                f = f2 / 0.3f;
            } else if (f2 > 0.7f) {
                f = (1.0f - f2) / 0.3f;
            } else {
                f = 1.0f;
            }
            v1bVar.setHighlightProgress(f);
            return;
        }
        v1bVar.setHighlightProgress(0.0f);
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
            mk4.g(e, true);
            return null;
        }
    }

    @Override
    public final Integer d1(int i) {
        to9 adapter = getAdapter();
        f0b f0bVar = this.y3.J;
        if (adapter == f0bVar && f0bVar.e > 0 && i == f0bVar.d.size() - 1) {
            return 0;
        }
        return super.d1(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        to9 adapter = getAdapter();
        s1b s1bVar = this.y3;
        e eVar = s1bVar.k1;
        e0b e0bVar = s1bVar.T;
        yya yyaVar = this.w3;
        if (adapter == e0bVar && getChildCount() > 0) {
            int i2 = o0b.T;
            float d = yyaVar.d();
            if (!Float.isNaN(d) && getMeasuredWidth() > an.M(60.0f)) {
                boolean z = true;
                if (this.n3 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    this.n3 = textPaint;
                    textPaint.setTextSize(an.M(14.0f));
                }
                this.n3.setColor(ord.u0(ord.t6, this.r2));
                int measuredWidth = getMeasuredWidth() - an.M(60.0f);
                StaticLayout staticLayout = this.o3;
                if (staticLayout == null || staticLayout.getWidth() != measuredWidth) {
                    z = (eVar == null || !yg2.V(eVar.getMessagesController().O0(Long.valueOf(-s1bVar.c1)))) ? false : false;
                    if (s1bVar.n0()) {
                        if (z) {
                            i = 2131746197;
                        } else {
                            i = 2131746193;
                        }
                    } else {
                        i = 2131746192;
                    }
                    this.o3 = new StaticLayout(qo6.M0(i, null), this.n3, measuredWidth, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                    this.p3 = 0.0f;
                    this.q3 = measuredWidth;
                    for (int i3 = 0; i3 < this.o3.getLineCount(); i3++) {
                        this.p3 = Math.max(this.p3, this.o3.getLineWidth(i3));
                        this.q3 = Math.min(this.q3, this.o3.getLineLeft(i3));
                    }
                }
                canvas.save();
                de9.m(this.o3.getHeight() + an.M(64.0f), 2.0f, d, ((getWidth() - this.p3) / 2.0f) - this.q3, canvas);
                this.o3.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
        if (yyaVar.L) {
            float f = yyaVar.M + 0.010666667f;
            yyaVar.M = f;
            if (f >= 1.0f) {
                yyaVar.M = 0.0f;
                yyaVar.L = false;
                yyaVar.K = 0;
            }
            invalidate();
        }
        wfe wfeVar = this.r3;
        if (wfeVar == null) {
            int currentAccount = eVar.getCurrentAccount();
            wfe[] wfeVarArr = wfe.f;
            if (wfeVarArr[currentAccount] == null) {
                wfeVarArr[currentAccount] = new wfe(currentAccount);
            }
            wfeVar = wfeVarArr[currentAccount];
            this.r3 = wfeVar;
        }
        wfeVar.a(this);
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
        yya yyaVar = this.w3;
        this.y3.A(yyaVar, yyaVar.h, this.x3);
        if (yyaVar.y == 0) {
            PhotoViewer.s0().s();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        xh5 xh5Var;
        int measuredWidth = getMeasuredWidth();
        yya yyaVar = this.w3;
        if (measuredWidth > 0 && View.MeasureSpec.getSize(i) != getMeasuredWidth() && (xh5Var = yyaVar.O) != null) {
            xh5Var.c();
        }
        s1b.K1(yyaVar, View.MeasureSpec.getSize(i));
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean performAccessibilityAction(int r4, android.os.Bundle r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bza.performAccessibilityAction(int, android.os.Bundle):boolean");
    }

    @Override
    public final void q0(int i) {
        e eVar;
        boolean z = this.M1;
        s1b s1bVar = this.y3;
        if (z && s1bVar.getSelectedTab() == 11 && (eVar = s1bVar.k1) != null) {
            an.x1(eVar.getParentActivity().getCurrentFocus());
        }
        s1bVar.C();
        to9 adapter = getAdapter();
        b1b b1bVar = s1bVar.y;
        if (adapter == b1bVar) {
            ArrayList arrayList = b1bVar.h;
            arrayList.clear();
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof wf2) {
                    arrayList.add(((wf2) childAt).getMessageObject());
                }
            }
            kq7.w1(b1bVar.d).i(arrayList, b1bVar.s.c1);
        }
    }
}
