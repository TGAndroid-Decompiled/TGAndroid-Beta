package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.ui.ActionBar.e;
public final class h82 extends de0 {
    public final g82 H;
    public final e I;
    public final boolean J;
    public final kqb K;
    public final l82 L;

    public h82(l82 l82Var, Context context, e eVar, boolean z, kqb kqbVar) {
        super(context);
        this.L = l82Var;
        this.I = eVar;
        this.J = z;
        this.K = kqbVar;
        this.H = new g82(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        long j;
        l82 l82Var = this.L;
        if (l82Var.b && this.e == null) {
            g82 g82Var = this.H;
            g82Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            g82Var.a = true;
            g82Var.v = true;
            g82Var.J = this.K;
            Integer num = l82Var.c;
            if (num != null) {
                g82Var.z = num.intValue();
            }
            cv1 cv1Var = l82Var.H;
            if (cv1Var != null) {
                j = cv1Var.a();
            } else {
                e eVar = this.I;
                if (eVar instanceof k2c) {
                    j = -((k2c) eVar).a;
                } else {
                    j = 0;
                }
            }
            i9b.h(j, canvas, this.a, g82Var);
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.J && getImageReceiver().E()) {
            accessibilityNodeInfo.setText(sc6.M0(2131754793, null));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, sc6.M0(2131747536, null)));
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
