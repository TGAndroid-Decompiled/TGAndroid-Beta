package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewPropertyAnimator;
import org.telegram.ui.ActionBar.e;
public final class i7e implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public i7e(Object obj, byte b) {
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
                ((a8e) obj).dismiss();
                return;
            case 1:
                rx1 rx1Var = ((qu1) obj).H;
                if (!rx1Var.getMessagesController().o4.p(rx1Var.a())) {
                    i = ((e) rx1Var).currentAccount;
                    SharedPreferences.Editor edit = kq7.w1(i).c4.edit();
                    edit.putInt("dialog_show_translate_count" + rx1Var.a(), 14).commit();
                    rx1Var.showDialog(new w19((e) rx1Var, 13, false));
                } else {
                    l9e l9eVar = rx1Var.getMessagesController().o4;
                    long a = rx1Var.a();
                    l9eVar.M(a, !l9eVar.C(a));
                }
                rx1Var.Sd(true);
                return;
            case 2:
                ((iee) obj).dismiss();
                return;
            case 3:
                g31.w((Activity) obj, "https://fragment.com/", false);
                return;
            case 4:
                ((mwe) obj).dismiss();
                return;
            case 5:
                vye vyeVar = (vye) obj;
                if (!vyeVar.y && vyeVar.r && !vyeVar.h.b()) {
                    vyeVar.h.setProgress(0.0f);
                    vyeVar.h.d();
                    return;
                }
                return;
            case 6:
                k0f k0fVar = (k0f) obj;
                k0fVar.b(!k0fVar.H);
                return;
            case 7:
                x0f x0fVar = ((b1f) obj).c;
                x0fVar.requestFocus();
                an.J3(x0fVar);
                return;
            case 8:
                ((xve) obj).run();
                return;
            default:
                m4f m4fVar = (m4f) obj;
                al2 al2Var = m4fVar.a;
                al2Var.c(!al2Var.b(), true);
                m4fVar.c.setEnabled(m4fVar.a.b());
                ViewPropertyAnimator animate = m4fVar.c.animate();
                if (m4fVar.a.b()) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                animate.alpha(f).start();
                return;
        }
    }
}
