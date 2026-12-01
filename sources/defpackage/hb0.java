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
public final class hb0 extends FrameLayout {
    public final era a;
    public final ne0 b;
    public final Switch c;
    public final qh2 d;
    public final View e;
    public TLRPC.TL_availableReaction f;
    public final boolean h;
    public boolean n;

    public hb0(Context context, boolean z, boolean z2) {
        super(context);
        this.h = z2;
        era eraVar = new era(context);
        this.a = eraVar;
        or7.i(eraVar);
        cub.W(eraVar, etb.G6, null);
        eraVar.setTextSize(16);
        eraVar.setTypeface(gl.o());
        eraVar.setMaxLines(1);
        eraVar.setMaxLines(1);
        eraVar.setGravity(vxe.y() | 16);
        addView(eraVar, vxe.i(-2.0f, -2.0f, 8388627, 81.0f, 0.0f, 61.0f, 0.0f));
        ne0 ne0Var = new ne0(context);
        this.b = ne0Var;
        ne0Var.setAspectFit(true);
        ne0Var.setLayerNum(1);
        addView(ne0Var, vxe.i(32.0f, 32.0f, 8388627, 23.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            qh2 qh2Var = new qh2(26, null, context);
            this.d = qh2Var;
            qh2Var.setDrawUnchecked(false);
            qh2Var.b(-1, -1, etb.h7);
            qh2Var.setDrawBackgroundAsArc(-1);
            addView(qh2Var, vxe.i(26.0f, 26.0f, 8388629, 0.0f, 0.0f, 22.0f, 0.0f));
        } else {
            Switch r14 = new Switch(context, null);
            this.c = r14;
            r14.d(etb.M6, etb.N6, etb.Q6, etb.R6);
            addView(r14, vxe.i(37.0f, 20.0f, 8388629, 0.0f, 0.0f, 22.0f, 0.0f));
        }
        View view = new View(context);
        this.e = view;
        view.setBackground(etb.L0(false));
        addView(view, vxe.c(-1.0f, -1));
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
        era eraVar = this.a;
        eraVar.l(m00.f(eraVar, str, false, null, 0), false);
        this.b.o(iq5.b(tL_availableReaction.activate_animation), "30_30_pcache", "tgs", rq3.f(tL_availableReaction.static_icon, etb.a7, 1.0f, null), tL_availableReaction);
        if (!this.h || !tL_availableReaction.premium || dgc.h(i).p()) {
            z3 = false;
        }
        this.n = z3;
        if (z3) {
            Drawable drawable = getContext().getDrawable(2131232494);
            cub.x(this, drawable, etb.Li, null, PorterDuff.Mode.MULTIPLY);
            eraVar.i(drawable);
        } else {
            eraVar.i(null);
        }
        Switch r1 = this.c;
        if (r1 != null) {
            r1.c(z, z2);
        }
        qh2 qh2Var = this.d;
        if (qh2Var != null) {
            qh2Var.a(z, z2);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float strokeWidth = etb.j0.getStrokeWidth();
        int M = gl.M(81.0f);
        int i = 0;
        if (ue6.a0) {
            i = M;
            M = 0;
        }
        canvas.drawLine(getPaddingLeft() + M, getHeight() - strokeWidth, (getWidth() - getPaddingRight()) - i, getHeight() - strokeWidth, etb.j0);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(true);
        boolean z = false;
        qh2 qh2Var = this.d;
        Switch r3 = this.c;
        if (r3 != null) {
            accessibilityNodeInfo.setCheckable(true);
            if (r3 != null) {
                z = r3.h;
            } else if (qh2Var != null) {
                z = qh2Var.a.q;
            }
            accessibilityNodeInfo.setChecked(z);
            accessibilityNodeInfo.setClassName("android.widget.Switch");
        } else {
            if (r3 != null) {
                z = r3.h;
            } else if (qh2Var != null) {
                z = qh2Var.a.q;
            }
            if (z) {
                accessibilityNodeInfo.setSelected(true);
            }
        }
        accessibilityNodeInfo.setContentDescription(this.a.getText());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec((int) (etb.j0.getStrokeWidth() + gl.M(58.0f)), 1073741824));
    }

    public void setChecked(boolean z) {
        Switch r1 = this.c;
        if (r1 != null) {
            r1.c(z, false);
        }
        qh2 qh2Var = this.d;
        if (qh2Var != null) {
            qh2Var.a(z, false);
        }
    }
}
