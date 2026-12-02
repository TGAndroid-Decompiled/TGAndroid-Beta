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
public final class ub0 extends FrameLayout {
    public final ura a;
    public final af0 b;
    public final Switch c;
    public final di2 d;
    public final View e;
    public TLRPC.TL_availableReaction f;
    public final boolean h;
    public boolean n;

    public ub0(Context context, boolean z, boolean z2) {
        super(context);
        this.h = z2;
        ura uraVar = new ura(context);
        this.a = uraVar;
        es7.i(uraVar);
        vub.W(uraVar, xtb.G6, null);
        uraVar.setTextSize(16);
        uraVar.setTypeface(ol.o());
        uraVar.setMaxLines(1);
        uraVar.setMaxLines(1);
        uraVar.setGravity(tye.y() | 16);
        addView(uraVar, tye.i(-2.0f, -2.0f, 8388627, 81.0f, 0.0f, 61.0f, 0.0f));
        af0 af0Var = new af0(context);
        this.b = af0Var;
        af0Var.setAspectFit(true);
        af0Var.setLayerNum(1);
        addView(af0Var, tye.i(32.0f, 32.0f, 8388627, 23.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            di2 di2Var = new di2(26, null, context);
            this.d = di2Var;
            di2Var.setDrawUnchecked(false);
            di2Var.b(-1, -1, xtb.h7);
            di2Var.setDrawBackgroundAsArc(-1);
            addView(di2Var, tye.i(26.0f, 26.0f, 8388629, 0.0f, 0.0f, 22.0f, 0.0f));
        } else {
            Switch r14 = new Switch(context, null);
            this.c = r14;
            r14.d(xtb.M6, xtb.N6, xtb.Q6, xtb.R6);
            addView(r14, tye.i(37.0f, 20.0f, 8388629, 0.0f, 0.0f, 22.0f, 0.0f));
        }
        View view = new View(context);
        this.e = view;
        view.setBackground(xtb.L0(false));
        addView(view, tye.c(-1.0f, -1));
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
        ura uraVar = this.a;
        uraVar.l(z00.f(uraVar, str, false, null, 0), false);
        this.b.o(dr5.b(tL_availableReaction.activate_animation), "30_30_pcache", "tgs", mr3.f(tL_availableReaction.static_icon, xtb.a7, 1.0f, null), tL_availableReaction);
        if (!this.h || !tL_availableReaction.premium || ygc.h(i).p()) {
            z3 = false;
        }
        this.n = z3;
        if (z3) {
            Drawable drawable = getContext().getDrawable(2131232494);
            vub.x(this, drawable, xtb.Li, null, PorterDuff.Mode.MULTIPLY);
            uraVar.i(drawable);
        } else {
            uraVar.i(null);
        }
        Switch r1 = this.c;
        if (r1 != null) {
            r1.c(z, z2);
        }
        di2 di2Var = this.d;
        if (di2Var != null) {
            di2Var.a(z, z2);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float strokeWidth = xtb.j0.getStrokeWidth();
        int M = ol.M(81.0f);
        int i = 0;
        if (pf6.a0) {
            i = M;
            M = 0;
        }
        canvas.drawLine(getPaddingLeft() + M, getHeight() - strokeWidth, (getWidth() - getPaddingRight()) - i, getHeight() - strokeWidth, xtb.j0);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(true);
        boolean z = false;
        di2 di2Var = this.d;
        Switch r3 = this.c;
        if (r3 != null) {
            accessibilityNodeInfo.setCheckable(true);
            if (r3 != null) {
                z = r3.h;
            } else if (di2Var != null) {
                z = di2Var.a.q;
            }
            accessibilityNodeInfo.setChecked(z);
            accessibilityNodeInfo.setClassName("android.widget.Switch");
        } else {
            if (r3 != null) {
                z = r3.h;
            } else if (di2Var != null) {
                z = di2Var.a.q;
            }
            if (z) {
                accessibilityNodeInfo.setSelected(true);
            }
        }
        accessibilityNodeInfo.setContentDescription(this.a.getText());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec((int) (xtb.j0.getStrokeWidth() + ol.M(58.0f)), 1073741824));
    }

    public void setChecked(boolean z) {
        Switch r1 = this.c;
        if (r1 != null) {
            r1.c(z, false);
        }
        di2 di2Var = this.d;
        if (di2Var != null) {
            di2Var.a(z, false);
        }
    }
}
