package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.ui.ActionBar.e;
public final class p92 extends bf0 {
    public final o92 H;
    public final e I;
    public final boolean J;
    public final hvb K;
    public final t92 L;

    public p92(t92 t92Var, Context context, e eVar, boolean z, hvb hvbVar) {
        super(context);
        this.L = t92Var;
        this.I = eVar;
        this.J = z;
        this.K = hvbVar;
        this.H = new o92(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        long j;
        t92 t92Var = this.L;
        if (t92Var.b && this.e == null) {
            o92 o92Var = this.H;
            o92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            o92Var.a = true;
            o92Var.v = true;
            o92Var.J = this.K;
            Integer num = t92Var.c;
            if (num != null) {
                o92Var.z = num.intValue();
            }
            bw1 bw1Var = t92Var.H;
            if (bw1Var != null) {
                j = bw1Var.a();
            } else {
                e eVar = this.I;
                if (eVar instanceof f7c) {
                    j = -((f7c) eVar).a;
                } else {
                    j = 0;
                }
            }
            deb.h(j, canvas, this.a, o92Var);
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.J && getImageReceiver().E()) {
            accessibilityNodeInfo.setText(ag6.M0(2131754793, null));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, ag6.M0(2131747491, null)));
            return;
        }
        accessibilityNodeInfo.setVisibleToUser(false);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.L.b && this.H.a(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }
}
