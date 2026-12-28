package defpackage;

import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import org.telegram.ui.ContactsActivity;
public final class dw2 implements Runnable {
    public final byte a;
    public final ContactsActivity b;

    public dw2(ContactsActivity contactsActivity, byte b) {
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
                contactsActivity.i0 = null;
                return;
            default:
                lc4 lc4Var = contactsActivity.a;
                if (contactsActivity.r) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                lc4Var.c(f);
                hw2 hw2Var = contactsActivity.b;
                float f2 = lc4Var.f;
                ArrayList arrayList = hw2Var.R;
                hw2Var.P = f2;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((o96) arrayList.get(i2)).setLetterProgress(f2);
                }
                hw2 hw2Var2 = contactsActivity.b;
                if (contactsActivity.r) {
                    i = 1;
                } else {
                    i = 2;
                }
                hw2Var2.Y(i, false);
                contactsActivity.d.B0(0);
                ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(1.0f).setDuration(220L).setInterpolator(h63.h).withEndAction(new dw2(contactsActivity, (byte) 0));
                contactsActivity.i0 = withEndAction;
                withEndAction.start();
                if (contactsActivity.r) {
                    lc4Var.e = (byte) 80;
                    lc4Var.a(1.0f);
                    return;
                }
                return;
        }
    }
}
