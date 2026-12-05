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
    public final gta a;
    public final bf0 b;
    public final Switch c;
    public final di2 d;
    public final View e;
    public TLRPC.TL_availableReaction f;
    public final boolean h;
    public boolean n;

    public vb0(Context context, boolean z, boolean z2) {
        super(context);
        this.h = z2;
        gta gtaVar = new gta(context);
        this.a = gtaVar;
        rt7.i(gtaVar);
        jwb.W(gtaVar, lvb.G6, null);
        gtaVar.setTextSize(16);
        gtaVar.setTypeface(pl.o());
        gtaVar.setMaxLines(1);
        gtaVar.setMaxLines(1);
        gtaVar.setGravity(j0f.y() | 16);
        addView(gtaVar, j0f.i(-2.0f, -2.0f, 8388627, 81.0f, 0.0f, 61.0f, 0.0f));
        bf0 bf0Var = new bf0(context);
        this.b = bf0Var;
        bf0Var.setAspectFit(true);
        bf0Var.setLayerNum(1);
        addView(bf0Var, j0f.i(32.0f, 32.0f, 8388627, 23.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            di2 di2Var = new di2(26, null, context);
            this.d = di2Var;
            di2Var.setDrawUnchecked(false);
            di2Var.b(-1, -1, lvb.h7);
            di2Var.setDrawBackgroundAsArc(-1);
            addView(di2Var, j0f.i(26.0f, 26.0f, 8388629, 0.0f, 0.0f, 22.0f, 0.0f));
        } else {
            Switch r14 = new Switch(context, null);
            this.c = r14;
            r14.d(lvb.M6, lvb.N6, lvb.Q6, lvb.R6);
            addView(r14, j0f.i(37.0f, 20.0f, 8388629, 0.0f, 0.0f, 22.0f, 0.0f));
        }
        View view = new View(context);
        this.e = view;
        view.setBackground(lvb.L0(false));
        addView(view, j0f.c(-1.0f, -1));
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
        gta gtaVar = this.a;
        gtaVar.l(a10.f(gtaVar, str, false, null, 0), false);
        this.b.o(lr5.b(tL_availableReaction.activate_animation), "30_30_pcache", "tgs", nr3.f(tL_availableReaction.static_icon, lvb.a7, 1.0f, null), tL_availableReaction);
        if (!this.h || !tL_availableReaction.premium || nic.h(i).p()) {
            z3 = false;
        }
        this.n = z3;
        if (z3) {
            Drawable drawable = getContext().getDrawable(2131232498);
            jwb.x(this, drawable, lvb.Li, null, PorterDuff.Mode.MULTIPLY);
            gtaVar.i(drawable);
        } else {
            gtaVar.i(null);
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
        float strokeWidth = lvb.j0.getStrokeWidth();
        int M = pl.M(81.0f);
        int i = 0;
        if (ag6.a0) {
            i = M;
            M = 0;
        }
        canvas.drawLine(getPaddingLeft() + M, getHeight() - strokeWidth, (getWidth() - getPaddingRight()) - i, getHeight() - strokeWidth, lvb.j0);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec((int) (lvb.j0.getStrokeWidth() + pl.M(58.0f)), 1073741824));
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
