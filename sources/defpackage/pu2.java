package defpackage;

import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import org.telegram.ui.ContactsActivity;
public final class pu2 implements Runnable {
    public final byte a;
    public final ContactsActivity b;

    public pu2(ContactsActivity contactsActivity, byte b) {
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
                la4 la4Var = contactsActivity.a;
                if (contactsActivity.r) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                la4Var.c(f);
                tu2 tu2Var = contactsActivity.b;
                float f2 = la4Var.f;
                ArrayList arrayList = tu2Var.R;
                tu2Var.P = f2;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((h66) arrayList.get(i2)).setLetterProgress(f2);
                }
                tu2 tu2Var2 = contactsActivity.b;
                if (contactsActivity.r) {
                    i = 1;
                } else {
                    i = 2;
                }
                tu2Var2.Y(i, false);
                contactsActivity.d.B0(0);
                ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(1.0f).setDuration(220L).setInterpolator(t43.h).withEndAction(new pu2(contactsActivity, (byte) 0));
                contactsActivity.i0 = withEndAction;
                withEndAction.start();
                if (contactsActivity.r) {
                    la4Var.e = (byte) 80;
                    la4Var.a(1.0f);
                    return;
                }
                return;
        }
    }
}
