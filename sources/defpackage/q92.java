package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.ui.ActionBar.e;
public final class q92 extends bf0 {
    public final p92 H;
    public final e I;
    public final boolean J;
    public final stb K;
    public final u92 L;

    public q92(u92 u92Var, Context context, e eVar, boolean z, stb stbVar) {
        super(context);
        this.L = u92Var;
        this.I = eVar;
        this.J = z;
        this.K = stbVar;
        this.H = new p92(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        long j;
        u92 u92Var = this.L;
        if (u92Var.b && this.e == null) {
            p92 p92Var = this.H;
            p92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            p92Var.a = true;
            p92Var.v = true;
            p92Var.J = this.K;
            Integer num = u92Var.c;
            if (num != null) {
                p92Var.z = num.intValue();
            }
            cw1 cw1Var = u92Var.H;
            if (cw1Var != null) {
                j = cw1Var.a();
            } else {
                e eVar = this.I;
                if (eVar instanceof r5c) {
                    j = -((r5c) eVar).a;
                } else {
                    j = 0;
                }
            }
            ocb.h(j, canvas, this.a, p92Var);
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.J && getImageReceiver().E()) {
            accessibilityNodeInfo.setText(qf6.M0(2131754793, null));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, qf6.M0(2131747531, null)));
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
