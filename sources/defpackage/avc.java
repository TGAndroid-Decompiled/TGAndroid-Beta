package defpackage;

import android.app.Activity;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class avc implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public avc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        float f;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((pd4) obj).dismiss();
                return;
            case 1:
                l21.w((Activity) obj, "https://fragment.com/", false);
                return;
            case 2:
                ((tad) obj).dismiss();
                return;
            case 3:
                add addVar = (add) obj;
                if (!addVar.y && addVar.r && !addVar.h.b()) {
                    addVar.h.setProgress(0.0f);
                    addVar.h.d();
                    return;
                }
                return;
            case 4:
                ped pedVar = (ped) obj;
                pedVar.b(!pedVar.H);
                return;
            case 5:
                afd afdVar = ((efd) obj).c;
                afdVar.requestFocus();
                cm.H3(afdVar);
                return;
            case 6:
                ((dad) obj).run();
                return;
            default:
                qid qidVar = (qid) obj;
                gk2 gk2Var = qidVar.a;
                gk2Var.c(!gk2Var.b(), true);
                qidVar.c.setEnabled(qidVar.a.b());
                ViewPropertyAnimator animate = qidVar.c.animate();
                if (qidVar.a.b()) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                animate.alpha(f).start();
                return;
        }
    }
}
