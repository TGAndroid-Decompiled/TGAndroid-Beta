package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.Switch;
public final class fc0 extends FrameLayout {
    public final qua a;
    public final lf0 b;
    public final Switch c;
    public final mi2 d;
    public final View e;
    public TLRPC.TL_availableReaction f;
    public final boolean h;
    public boolean n;

    public fc0(Context context, boolean z, boolean z2) {
        super(context);
        this.h = z2;
        qua quaVar = new qua(context);
        this.a = quaVar;
        dv7.i(quaVar);
        lxb.W(quaVar, nwb.G6, null);
        quaVar.setTextSize(16);
        quaVar.setTypeface(bm.o());
        quaVar.setMaxLines(1);
        quaVar.setMaxLines(1);
        quaVar.setGravity(k1f.y() | 16);
        addView(quaVar, k1f.i(-2.0f, -2.0f, 8388627, 81.0f, 0.0f, 61.0f, 0.0f));
        lf0 lf0Var = new lf0(context);
        this.b = lf0Var;
        lf0Var.setAspectFit(true);
        lf0Var.setLayerNum(1);
        addView(lf0Var, k1f.i(32.0f, 32.0f, 8388627, 23.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            mi2 mi2Var = new mi2(26, null, context);
            this.d = mi2Var;
            mi2Var.setDrawUnchecked(false);
            mi2Var.b(-1, -1, nwb.h7);
            mi2Var.setDrawBackgroundAsArc(-1);
            addView(mi2Var, k1f.i(26.0f, 26.0f, 8388629, 0.0f, 0.0f, 22.0f, 0.0f));
        } else {
            Switch r14 = new Switch(context, null);
            this.c = r14;
            r14.d(nwb.M6, nwb.N6, nwb.Q6, nwb.R6);
            addView(r14, k1f.i(37.0f, 20.0f, 8388629, 0.0f, 0.0f, 22.0f, 0.0f));
        }
        View view = new View(context);
        this.e = view;
        view.setBackground(nwb.M0(false));
        addView(view, k1f.c(-1.0f, -1));
        setWillNotDraw(false);
    }

    public final void a(TLRPC.TL_availableReaction tL_availableReaction, boolean z, int i) {
        boolean z2;
        TLRPC.TL_availableReaction tL_availableReaction2 = this.f;
        boolean z3 = true;
        if (tL_availableReaction2 != null && tL_availableReaction.reaction.equals(tL_availableReaction2.reaction)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.f = tL_availableReaction;
        String str = tL_availableReaction.title;
        qua quaVar = this.a;
        quaVar.l(k10.f(quaVar, str, false, null, 0), false);
        this.b.o(ws5.b(tL_availableReaction.activate_animation), "30_30_pcache", "tgs", vr3.f(tL_availableReaction.static_icon, nwb.a7, 1.0f, null), tL_availableReaction);
        if (!this.h || !tL_availableReaction.premium || njc.h(i).p()) {
            z3 = false;
        }
        this.n = z3;
        if (z3) {
            Drawable drawable = getContext().getDrawable(2131232500);
            lxb.x(this, drawable, nwb.Ji, null, PorterDuff.Mode.MULTIPLY);
            quaVar.i(drawable);
        } else {
            quaVar.i(null);
        }
        Switch r1 = this.c;
        if (r1 != null) {
            r1.c(z, z2);
        }
        mi2 mi2Var = this.d;
        if (mi2Var != null) {
            mi2Var.a(z, z2);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float strokeWidth = nwb.j0.getStrokeWidth();
        int M = bm.M(81.0f);
        int i = 0;
        if (kh6.a0) {
            i = M;
            M = 0;
        }
        canvas.drawLine(getPaddingLeft() + M, getHeight() - strokeWidth, (getWidth() - getPaddingRight()) - i, getHeight() - strokeWidth, nwb.j0);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(true);
        boolean z = false;
        mi2 mi2Var = this.d;
        Switch r3 = this.c;
        if (r3 != null) {
            accessibilityNodeInfo.setCheckable(true);
            if (r3 != null) {
                z = r3.h;
            } else if (mi2Var != null) {
                z = mi2Var.a.q;
            }
            accessibilityNodeInfo.setChecked(z);
            accessibilityNodeInfo.setClassName("android.widget.Switch");
        } else {
            if (r3 != null) {
                z = r3.h;
            } else if (mi2Var != null) {
                z = mi2Var.a.q;
            }
            if (z) {
                accessibilityNodeInfo.setSelected(true);
            }
        }
        accessibilityNodeInfo.setContentDescription(this.a.getText());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec((int) (nwb.j0.getStrokeWidth() + bm.M(58.0f)), 1073741824));
    }

    public void setChecked(boolean z) {
        Switch r1 = this.c;
        if (r1 != null) {
            r1.c(z, false);
        }
        mi2 mi2Var = this.d;
        if (mi2Var != null) {
            mi2Var.a(z, false);
        }
    }
}
