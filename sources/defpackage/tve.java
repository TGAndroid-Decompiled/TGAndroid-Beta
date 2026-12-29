package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class tve implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public tve(Object obj, byte b) {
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
                ((uve) obj).b.getImageReceiver().u0(false);
                return;
            case 1:
                ((h2f) obj).dismiss();
                return;
            case 2:
                yv1 yv1Var = ((et1) obj).H;
                if (!yv1Var.getMessagesController().o4.s(yv1Var.a())) {
                    i = ((e) yv1Var).currentAccount;
                    SharedPreferences.Editor edit = mk7.w1(i).c4.edit();
                    edit.putInt("dialog_show_translate_count" + yv1Var.a(), 14).commit();
                    yv1Var.showDialog(new dv8((e) yv1Var, 13, false));
                } else {
                    x3f x3fVar = yv1Var.getMessagesController().o4;
                    long a = yv1Var.a();
                    x3fVar.U(a, !x3fVar.F(a));
                }
                yv1Var.Ud(true);
                return;
            case 3:
                ((r8f) obj).dismiss();
                return;
            case 4:
                ((fk8) ((odf) obj).g).a(null);
                return;
            case 5:
                f21.w((Activity) obj, "https://fragment.com/", false);
                return;
            case 6:
                ((tqf) obj).dismiss();
                return;
            case 7:
                btf btfVar = (btf) obj;
                if (!btfVar.y && btfVar.r && !btfVar.h.b()) {
                    btfVar.h.setProgress(0.0f);
                    btfVar.h.d();
                    return;
                }
                return;
            case 8:
                quf qufVar = (quf) obj;
                qufVar.b(!qufVar.H);
                return;
            case 9:
                bvf bvfVar = ((fvf) obj).c;
                bvfVar.requestFocus();
                nm.J3(bvfVar);
                return;
            case 10:
                ((eqf) obj).run();
                return;
            default:
                cc7 cc7Var = (cc7) obj;
                oi2 oi2Var = (oi2) cc7Var.b;
                oi2Var.c(!oi2Var.b(), true);
                ((TextView) cc7Var.d).setEnabled(((oi2) cc7Var.b).b());
                ViewPropertyAnimator animate = ((TextView) cc7Var.d).animate();
                if (((oi2) cc7Var.b).b()) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                animate.alpha(f).start();
                return;
        }
    }
}
