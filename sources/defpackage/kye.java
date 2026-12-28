package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class kye implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public kye(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        int i;
        float f;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((yye) obj).dismiss();
                return;
            case 1:
                yv1 yv1Var = ((ct1) obj).H;
                if (!yv1Var.getMessagesController().o4.p(yv1Var.a())) {
                    i = ((e) yv1Var).currentAccount;
                    SharedPreferences.Editor edit = gj7.w1(i).c4.edit();
                    edit.putInt("dialog_show_translate_count" + yv1Var.a(), 14).commit();
                    yv1Var.showDialog(new lt8((e) yv1Var, 13, false));
                } else {
                    i0f i0fVar = yv1Var.getMessagesController().o4;
                    long a = yv1Var.a();
                    i0fVar.M(a, !i0fVar.C(a));
                }
                yv1Var.Sd(true);
                return;
            case 2:
                ((a5f) obj).dismiss();
                return;
            case 3:
                e21.w((Activity) obj, "https://fragment.com/", false);
                return;
            case 4:
                ((zmf) obj).dismiss();
                return;
            case 5:
                hpf hpfVar = (hpf) obj;
                if (!hpfVar.y && hpfVar.r && !hpfVar.h.b()) {
                    hpfVar.h.setProgress(0.0f);
                    hpfVar.h.d();
                    return;
                }
                return;
            case 6:
                xqf xqfVar = (xqf) obj;
                xqfVar.b(!xqfVar.H);
                return;
            case 7:
                irf irfVar = ((mrf) obj).c;
                irfVar.requestFocus();
                nm.J3(irfVar);
                return;
            case 8:
                ((kmf) obj).run();
                return;
            default:
                wa7 wa7Var = (wa7) obj;
                ni2 ni2Var = (ni2) wa7Var.b;
                ni2Var.c(!ni2Var.b(), true);
                ((TextView) wa7Var.d).setEnabled(((ni2) wa7Var.b).b());
                ViewPropertyAnimator animate = ((TextView) wa7Var.d).animate();
                if (((ni2) wa7Var.b).b()) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                animate.alpha(f).start();
                return;
        }
    }
}
