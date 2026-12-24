package defpackage;

import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import org.telegram.ui.ContactsActivity;
public final class sw2 implements Runnable {
    public final byte a;
    public final ContactsActivity b;

    public sw2(ContactsActivity contactsActivity, byte b) {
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
                ob4 ob4Var = contactsActivity.a;
                if (contactsActivity.r) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                ob4Var.c(f);
                xw2 xw2Var = contactsActivity.b;
                float f2 = ob4Var.f;
                ArrayList arrayList = xw2Var.O;
                xw2Var.M = f2;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((x96) arrayList.get(i2)).setLetterProgress(f2);
                }
                xw2 xw2Var2 = contactsActivity.b;
                if (contactsActivity.r) {
                    i = 1;
                } else {
                    i = 2;
                }
                xw2Var2.Y(i, false);
                contactsActivity.d.B0(0);
                ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(1.0f).setDuration(220L).setInterpolator(a73.h).withEndAction(new sw2(contactsActivity, (byte) 0));
                contactsActivity.f0 = withEndAction;
                withEndAction.start();
                if (contactsActivity.r) {
                    ob4Var.e = (byte) 80;
                    ob4Var.a(1.0f);
                    return;
                }
                return;
        }
    }
}
