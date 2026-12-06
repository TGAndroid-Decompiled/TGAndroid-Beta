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
public final class ac0 extends FrameLayout {
    public final tta a;
    public final gf0 b;
    public final Switch c;
    public final ii2 d;
    public final View e;
    public TLRPC.TL_availableReaction f;
    public final boolean h;
    public boolean n;

    public ac0(Context context, boolean z, boolean z2) {
        super(context);
        this.h = z2;
        tta ttaVar = new tta(context);
        this.a = ttaVar;
        yt7.i(ttaVar);
        qwb.W(ttaVar, svb.G6, null);
        ttaVar.setTextSize(16);
        ttaVar.setTypeface(ul.o());
        ttaVar.setMaxLines(1);
        ttaVar.setMaxLines(1);
        ttaVar.setGravity(n0f.y() | 16);
        addView(ttaVar, n0f.i(-2.0f, -2.0f, 8388627, 81.0f, 0.0f, 61.0f, 0.0f));
        gf0 gf0Var = new gf0(context);
        this.b = gf0Var;
        gf0Var.setAspectFit(true);
        gf0Var.setLayerNum(1);
        addView(gf0Var, n0f.i(32.0f, 32.0f, 8388627, 23.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            ii2 ii2Var = new ii2(26, null, context);
            this.d = ii2Var;
            ii2Var.setDrawUnchecked(false);
            ii2Var.b(-1, -1, svb.h7);
            ii2Var.setDrawBackgroundAsArc(-1);
            addView(ii2Var, n0f.i(26.0f, 26.0f, 8388629, 0.0f, 0.0f, 22.0f, 0.0f));
        } else {
            Switch r14 = new Switch(context, null);
            this.c = r14;
            r14.d(svb.M6, svb.N6, svb.Q6, svb.R6);
            addView(r14, n0f.i(37.0f, 20.0f, 8388629, 0.0f, 0.0f, 22.0f, 0.0f));
        }
        View view = new View(context);
        this.e = view;
        view.setBackground(svb.M0(false));
        addView(view, n0f.c(-1.0f, -1));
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
        tta ttaVar = this.a;
        ttaVar.l(f10.f(ttaVar, str, false, null, 0), false);
        this.b.o(sr5.b(tL_availableReaction.activate_animation), "30_30_pcache", "tgs", sr3.f(tL_availableReaction.static_icon, svb.a7, 1.0f, null), tL_availableReaction);
        if (!this.h || !tL_availableReaction.premium || uic.h(i).p()) {
            z3 = false;
        }
        this.n = z3;
        if (z3) {
            Drawable drawable = getContext().getDrawable(2131232498);
            qwb.x(this, drawable, svb.Ji, null, PorterDuff.Mode.MULTIPLY);
            ttaVar.i(drawable);
        } else {
            ttaVar.i(null);
        }
        Switch r1 = this.c;
        if (r1 != null) {
            r1.c(z, z2);
        }
        ii2 ii2Var = this.d;
        if (ii2Var != null) {
            ii2Var.a(z, z2);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float strokeWidth = svb.j0.getStrokeWidth();
        int M = ul.M(81.0f);
        int i = 0;
        if (fg6.a0) {
            i = M;
            M = 0;
        }
        canvas.drawLine(getPaddingLeft() + M, getHeight() - strokeWidth, (getWidth() - getPaddingRight()) - i, getHeight() - strokeWidth, svb.j0);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(true);
        boolean z = false;
        ii2 ii2Var = this.d;
        Switch r3 = this.c;
        if (r3 != null) {
            accessibilityNodeInfo.setCheckable(true);
            if (r3 != null) {
                z = r3.h;
            } else if (ii2Var != null) {
                z = ii2Var.a.q;
            }
            accessibilityNodeInfo.setChecked(z);
            accessibilityNodeInfo.setClassName("android.widget.Switch");
        } else {
            if (r3 != null) {
                z = r3.h;
            } else if (ii2Var != null) {
                z = ii2Var.a.q;
            }
            if (z) {
                accessibilityNodeInfo.setSelected(true);
            }
        }
        accessibilityNodeInfo.setContentDescription(this.a.getText());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec((int) (svb.j0.getStrokeWidth() + ul.M(58.0f)), 1073741824));
    }

    public void setChecked(boolean z) {
        Switch r1 = this.c;
        if (r1 != null) {
            r1.c(z, false);
        }
        ii2 ii2Var = this.d;
        if (ii2Var != null) {
            ii2Var.a(z, false);
        }
    }
}
