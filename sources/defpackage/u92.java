package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.ui.ActionBar.e;
public final class u92 extends gf0 {
    public final t92 H;
    public final e I;
    public final boolean J;
    public final nvb K;
    public final y92 L;

    public u92(y92 y92Var, Context context, e eVar, boolean z, nvb nvbVar) {
        super(context);
        this.L = y92Var;
        this.I = eVar;
        this.J = z;
        this.K = nvbVar;
        this.H = new t92(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        long j;
        y92 y92Var = this.L;
        if (y92Var.b && this.e == null) {
            t92 t92Var = this.H;
            t92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            t92Var.a = true;
            t92Var.v = true;
            t92Var.J = this.K;
            Integer num = y92Var.c;
            if (num != null) {
                t92Var.z = num.intValue();
            }
            gw1 gw1Var = y92Var.H;
            if (gw1Var != null) {
                j = gw1Var.a();
            } else {
                e eVar = this.I;
                if (eVar instanceof l7c) {
                    j = -((l7c) eVar).a;
                } else {
                    j = 0;
                }
            }
            meb.h(j, canvas, this.a, t92Var);
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.J && getImageReceiver().E()) {
            accessibilityNodeInfo.setText(fg6.M0(2131754793, null));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, fg6.M0(2131747492, null)));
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
