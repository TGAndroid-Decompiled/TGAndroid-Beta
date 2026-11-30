package defpackage;

import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import org.telegram.ui.ContactsActivity;
public final class nu2 implements Runnable {
    public final byte a;
    public final ContactsActivity b;

    public nu2(ContactsActivity contactsActivity, byte b) {
        this.a = b;
        this.b = contactsActivity;
    }

    @Override
    public final void run() {
        float f;
        int i;
        byte b = this.a;
        ContactsActivity contactsActivity = this.b;
        switch (b) {
            case 0:
                contactsActivity.f0 = null;
                return;
            default:
                c94 c94Var = contactsActivity.a;
                if (contactsActivity.r) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                c94Var.c(f);
                ru2 ru2Var = contactsActivity.b;
                float f2 = c94Var.f;
                ArrayList arrayList = ru2Var.O;
                ru2Var.M = f2;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((v36) arrayList.get(i2)).setLetterProgress(f2);
                }
                ru2 ru2Var2 = contactsActivity.b;
                if (contactsActivity.r) {
                    i = 1;
                } else {
                    i = 2;
                }
                ru2Var2.Y(i, false);
                contactsActivity.d.y0(0);
                ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(1.0f).setDuration(220L).setInterpolator(t43.h).withEndAction(new nu2(contactsActivity, (byte) 0));
                contactsActivity.f0 = withEndAction;
                withEndAction.start();
                if (contactsActivity.r) {
                    c94Var.e = (byte) 80;
                    c94Var.a(1.0f);
                    return;
                }
                return;
        }
    }
}
