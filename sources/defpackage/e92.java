package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.ui.ActionBar.e;
public final class e92 extends df0 {
    public final d92 H;
    public final e I;
    public final boolean J;
    public final wqb K;
    public final i92 L;

    public e92(i92 i92Var, Context context, e eVar, boolean z, wqb wqbVar) {
        super(context);
        this.L = i92Var;
        this.I = eVar;
        this.J = z;
        this.K = wqbVar;
        this.H = new d92(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        long j;
        i92 i92Var = this.L;
        if (i92Var.b && this.e == null) {
            d92 d92Var = this.H;
            d92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            d92Var.a = true;
            d92Var.v = true;
            d92Var.J = this.K;
            Integer num = i92Var.c;
            if (num != null) {
                d92Var.z = num.intValue();
            }
            zv1 zv1Var = i92Var.H;
            if (zv1Var != null) {
                j = zv1Var.a();
            } else {
                e eVar = this.I;
                if (eVar instanceof u2c) {
                    j = -((u2c) eVar).a;
                } else {
                    j = 0;
                }
            }
            q9b.h(j, canvas, this.a, d92Var);
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.J && getImageReceiver().E()) {
            accessibilityNodeInfo.setText(nd6.M0(2131754793, null));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, nd6.M0(2131747512, null)));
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
