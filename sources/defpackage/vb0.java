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
public final class vb0 extends FrameLayout {
    public final ura a;
    public final bf0 b;
    public final Switch c;
    public final ei2 d;
    public final View e;
    public TLRPC.TL_availableReaction f;
    public final boolean h;
    public boolean n;

    public vb0(Context context, boolean z, boolean z2) {
        super(context);
        this.h = z2;
        ura uraVar = new ura(context);
        this.a = uraVar;
        es7.i(uraVar);
        uub.W(uraVar, wtb.G6, null);
        uraVar.setTextSize(16);
        uraVar.setTypeface(pl.o());
        uraVar.setMaxLines(1);
        uraVar.setMaxLines(1);
        uraVar.setGravity(sye.y() | 16);
        addView(uraVar, sye.i(-2.0f, -2.0f, 8388627, 81.0f, 0.0f, 61.0f, 0.0f));
        bf0 bf0Var = new bf0(context);
        this.b = bf0Var;
        bf0Var.setAspectFit(true);
        bf0Var.setLayerNum(1);
        addView(bf0Var, sye.i(32.0f, 32.0f, 8388627, 23.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            ei2 ei2Var = new ei2(26, null, context);
            this.d = ei2Var;
            ei2Var.setDrawUnchecked(false);
            ei2Var.b(-1, -1, wtb.h7);
            ei2Var.setDrawBackgroundAsArc(-1);
            addView(ei2Var, sye.i(26.0f, 26.0f, 8388629, 0.0f, 0.0f, 22.0f, 0.0f));
        } else {
            Switch r14 = new Switch(context, null);
            this.c = r14;
            r14.d(wtb.M6, wtb.N6, wtb.Q6, wtb.R6);
            addView(r14, sye.i(37.0f, 20.0f, 8388629, 0.0f, 0.0f, 22.0f, 0.0f));
        }
        View view = new View(context);
        this.e = view;
        view.setBackground(wtb.L0(false));
        addView(view, sye.c(-1.0f, -1));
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
        uraVar.l(a10.f(uraVar, str, false, null, 0), false);
        this.b.o(er5.b(tL_availableReaction.activate_animation), "30_30_pcache", "tgs", nr3.f(tL_availableReaction.static_icon, wtb.a7, 1.0f, null), tL_availableReaction);
        if (!this.h || !tL_availableReaction.premium || ygc.h(i).p()) {
            z3 = false;
        }
        this.n = z3;
        if (z3) {
            Drawable drawable = getContext().getDrawable(2131232494);
            uub.x(this, drawable, wtb.Li, null, PorterDuff.Mode.MULTIPLY);
            uraVar.i(drawable);
        } else {
            uraVar.i(null);
        }
        Switch r1 = this.c;
        if (r1 != null) {
            r1.c(z, z2);
        }
        ei2 ei2Var = this.d;
        if (ei2Var != null) {
            ei2Var.a(z, z2);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float strokeWidth = wtb.j0.getStrokeWidth();
        int M = pl.M(81.0f);
        int i = 0;
        if (qf6.a0) {
            i = M;
            M = 0;
        }
        canvas.drawLine(getPaddingLeft() + M, getHeight() - strokeWidth, (getWidth() - getPaddingRight()) - i, getHeight() - strokeWidth, wtb.j0);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(true);
        boolean z = false;
        ei2 ei2Var = this.d;
        Switch r3 = this.c;
        if (r3 != null) {
            accessibilityNodeInfo.setCheckable(true);
            if (r3 != null) {
                z = r3.h;
            } else if (ei2Var != null) {
                z = ei2Var.a.q;
            }
            accessibilityNodeInfo.setChecked(z);
            accessibilityNodeInfo.setClassName("android.widget.Switch");
        } else {
            if (r3 != null) {
                z = r3.h;
            } else if (ei2Var != null) {
                z = ei2Var.a.q;
            }
            if (z) {
                accessibilityNodeInfo.setSelected(true);
            }
        }
        accessibilityNodeInfo.setContentDescription(this.a.getText());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec((int) (wtb.j0.getStrokeWidth() + pl.M(58.0f)), 1073741824));
    }

    public void setChecked(boolean z) {
        Switch r1 = this.c;
        if (r1 != null) {
            r1.c(z, false);
        }
        ei2 ei2Var = this.d;
        if (ei2Var != null) {
            ei2Var.a(z, false);
        }
    }
}
