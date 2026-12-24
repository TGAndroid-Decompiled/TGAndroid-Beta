package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.ui.ActionBar.e;
public final class v92 extends mf0 {
    public final u92 H;
    public final e I;
    public final boolean J;
    public final k0c K;
    public final z92 L;

    public v92(z92 z92Var, Context context, e eVar, boolean z, k0c k0cVar) {
        super(context);
        this.L = z92Var;
        this.I = eVar;
        this.J = z;
        this.K = k0cVar;
        this.H = new u92(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        long j;
        z92 z92Var = this.L;
        if (z92Var.b && this.e == null) {
            u92 u92Var = this.H;
            u92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            u92Var.a = true;
            u92Var.v = true;
            u92Var.J = this.K;
            Integer num = z92Var.c;
            if (num != null) {
                u92Var.z = num.intValue();
            }
            zv1 zv1Var = z92Var.H;
            if (zv1Var != null) {
                j = zv1Var.a();
            } else {
                e eVar = this.I;
                if (eVar instanceof scc) {
                    j = -((scc) eVar).a;
                } else {
                    j = 0;
                }
            }
            oib.h(j, canvas, this.a, u92Var);
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.J && getImageReceiver().D()) {
            accessibilityNodeInfo.setText(wi6.M0(2131754793, null));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, wi6.M0(2131747410, null)));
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
