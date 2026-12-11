package defpackage;

import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import org.telegram.ui.ContactsActivity;
public final class iw2 implements Runnable {
    public final byte a;
    public final ContactsActivity b;

    public iw2(ContactsActivity contactsActivity, byte b) {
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
                ab4 ab4Var = contactsActivity.a;
                if (contactsActivity.r) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                ab4Var.c(f);
                nw2 nw2Var = contactsActivity.b;
                float f2 = ab4Var.f;
                ArrayList arrayList = nw2Var.O;
                nw2Var.M = f2;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((k86) arrayList.get(i2)).setLetterProgress(f2);
                }
                nw2 nw2Var2 = contactsActivity.b;
                if (contactsActivity.r) {
                    i = 1;
                } else {
                    i = 2;
                }
                nw2Var2.Y(i, false);
                contactsActivity.d.z0(0);
                ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(1.0f).setDuration(220L).setInterpolator(r63.h).withEndAction(new iw2(contactsActivity, (byte) 0));
                contactsActivity.f0 = withEndAction;
                withEndAction.start();
                if (contactsActivity.r) {
                    ab4Var.e = (byte) 80;
                    ab4Var.a(1.0f);
                    return;
                }
                return;
        }
    }
}
