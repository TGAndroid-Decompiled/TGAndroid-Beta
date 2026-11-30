package defpackage;

import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import org.telegram.ui.ContactsActivity;
public final class ou2 implements Runnable {
    public final byte a;
    public final ContactsActivity b;

    public ou2(ContactsActivity contactsActivity, byte b) {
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
                e94 e94Var = contactsActivity.a;
                if (contactsActivity.r) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                e94Var.c(f);
                tu2 tu2Var = contactsActivity.b;
                float f2 = e94Var.f;
                ArrayList arrayList = tu2Var.O;
                tu2Var.M = f2;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((y46) arrayList.get(i2)).setLetterProgress(f2);
                }
                tu2 tu2Var2 = contactsActivity.b;
                if (contactsActivity.r) {
                    i = 1;
                } else {
                    i = 2;
                }
                tu2Var2.Y(i, false);
                contactsActivity.d.y0(0);
                ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(1.0f).setDuration(220L).setInterpolator(v43.h).withEndAction(new ou2(contactsActivity, (byte) 0));
                contactsActivity.f0 = withEndAction;
                withEndAction.start();
                if (contactsActivity.r) {
                    e94Var.e = (byte) 80;
                    e94Var.a(1.0f);
                    return;
                }
                return;
        }
    }
}
