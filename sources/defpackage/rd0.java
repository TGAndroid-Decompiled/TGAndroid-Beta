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
public final class rd0 extends FrameLayout {
    public final q4b a;
    public final yg0 b;
    public final Switch c;
    public final dl2 d;
    public final View e;
    public TLRPC.TL_availableReaction f;
    public final boolean h;
    public boolean n;

    public rd0(Context context, boolean z, boolean z2) {
        super(context);
        this.h = z2;
        q4b q4bVar = new q4b(context);
        this.a = q4bVar;
        v28.i(q4bVar);
        f8c.W(q4bVar, d7c.A6, null);
        q4bVar.setTextSize(16);
        q4bVar.setTypeface(cn.o());
        q4bVar.setMaxLines(1);
        q4bVar.setMaxLines(1);
        q4bVar.setGravity(eff.y() | 16);
        addView(q4bVar, eff.i(-2.0f, -2.0f, 8388627, 81.0f, 0.0f, 61.0f, 0.0f));
        yg0 yg0Var = new yg0(context);
        this.b = yg0Var;
        yg0Var.setAspectFit(true);
        yg0Var.setLayerNum(1);
        addView(yg0Var, eff.i(32.0f, 32.0f, 8388627, 23.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            dl2 dl2Var = new dl2(26, null, context);
            this.d = dl2Var;
            dl2Var.setDrawUnchecked(false);
            dl2Var.b(-1, -1, d7c.b7);
            dl2Var.setDrawBackgroundAsArc(-1);
            addView(dl2Var, eff.i(26.0f, 26.0f, 8388629, 0.0f, 0.0f, 22.0f, 0.0f));
        } else {
            Switch r14 = new Switch(context, null);
            this.c = r14;
            r14.d(d7c.G6, d7c.H6, d7c.K6, d7c.L6);
            addView(r14, eff.i(37.0f, 20.0f, 8388629, 0.0f, 0.0f, 22.0f, 0.0f));
        }
        View view = new View(context);
        this.e = view;
        view.setBackground(d7c.L0(false));
        addView(view, eff.c(-1.0f, -1));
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
        q4b q4bVar = this.a;
        q4bVar.l(y50.f(q4bVar, str, false, null, 0), false);
        this.b.o(tz5.b(tL_availableReaction.activate_animation), "30_30_pcache", "tgs", fw3.f(tL_availableReaction.static_icon, d7c.U6, 1.0f, null), tL_availableReaction);
        if (!this.h || !tL_availableReaction.premium || yuc.h(i).p()) {
            z3 = false;
        }
        this.n = z3;
        if (z3) {
            Drawable drawable = getContext().getDrawable(2131232505);
            f8c.x(this, drawable, d7c.Di, null, PorterDuff.Mode.MULTIPLY);
            q4bVar.i(drawable);
        } else {
            q4bVar.i(null);
        }
        Switch r1 = this.c;
        if (r1 != null) {
            r1.c(z, z2);
        }
        dl2 dl2Var = this.d;
        if (dl2Var != null) {
            dl2Var.a(z, z2);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float strokeWidth = d7c.h0.getStrokeWidth();
        int M = cn.M(81.0f);
        int i = 0;
        if (uo6.a0) {
            i = M;
            M = 0;
        }
        canvas.drawLine(getPaddingLeft() + M, getHeight() - strokeWidth, (getWidth() - getPaddingRight()) - i, getHeight() - strokeWidth, d7c.h0);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(true);
        boolean z = false;
        dl2 dl2Var = this.d;
        Switch r3 = this.c;
        if (r3 != null) {
            accessibilityNodeInfo.setCheckable(true);
            if (r3 != null) {
                z = r3.h;
            } else if (dl2Var != null) {
                z = dl2Var.a.q;
            }
            accessibilityNodeInfo.setChecked(z);
            accessibilityNodeInfo.setClassName("android.widget.Switch");
        } else {
            if (r3 != null) {
                z = r3.h;
            } else if (dl2Var != null) {
                z = dl2Var.a.q;
            }
            if (z) {
                accessibilityNodeInfo.setSelected(true);
            }
        }
        accessibilityNodeInfo.setContentDescription(this.a.getText());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec((int) (d7c.h0.getStrokeWidth() + cn.M(58.0f)), 1073741824));
    }

    public void setChecked(boolean z) {
        Switch r1 = this.c;
        if (r1 != null) {
            r1.c(z, false);
        }
        dl2 dl2Var = this.d;
        if (dl2Var != null) {
            dl2Var.a(z, false);
        }
    }
}
