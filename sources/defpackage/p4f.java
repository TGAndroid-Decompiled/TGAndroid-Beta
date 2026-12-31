package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class p4f implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public p4f(Object obj, byte b) {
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
                ((q4f) obj).b.getImageReceiver().u0(false);
                return;
            case 1:
                ((paf) obj).dismiss();
                return;
            case 2:
                wu1 wu1Var = ((hs1) obj).H;
                if (!wu1Var.getMessagesController().o4.s(wu1Var.a())) {
                    i = ((e) wu1Var).currentAccount;
                    SharedPreferences.Editor edit = gg7.w1(i).c4.edit();
                    edit.putInt("dialog_show_translate_count" + wu1Var.a(), 14).commit();
                    wu1Var.showDialog(new gq8((e) wu1Var, 13, false));
                } else {
                    ecf ecfVar = wu1Var.getMessagesController().o4;
                    long a = wu1Var.a();
                    ecfVar.U(a, !ecfVar.F(a));
                }
                wu1Var.Ud(true);
                return;
            case 3:
                ((ugf) obj).dismiss();
                return;
            case 4:
                ((kf8) ((rlf) obj).g).a(null);
                return;
            case 5:
                j4h.w((Activity) obj, "https://fragment.com/", false);
                return;
            case 6:
                ((x71) obj).dismiss();
                return;
            case 7:
                b1g b1gVar = (b1g) obj;
                if (!b1gVar.y && b1gVar.r && !b1gVar.h.b()) {
                    b1gVar.h.setProgress(0.0f);
                    b1gVar.h.d();
                    return;
                }
                return;
            case 8:
                o2g o2gVar = (o2g) obj;
                o2gVar.b(!o2gVar.H);
                return;
            case 9:
                z2g z2gVar = ((d3g) obj).c;
                z2gVar.requestFocus();
                pm.J3(z2gVar);
                return;
            case 10:
                ((hyf) obj).run();
                return;
            default:
                qqf qqfVar = (qqf) obj;
                bh2 bh2Var = (bh2) qqfVar.b;
                bh2Var.c(!bh2Var.b(), true);
                ((TextView) qqfVar.d).setEnabled(((bh2) qqfVar.b).b());
                ViewPropertyAnimator animate = ((TextView) qqfVar.d).animate();
                if (((bh2) qqfVar.b).b()) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                animate.alpha(f).start();
                return;
        }
    }
}
