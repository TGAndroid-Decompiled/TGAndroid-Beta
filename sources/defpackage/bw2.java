package defpackage;

import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import org.telegram.ui.ContactsActivity;
public final class bw2 implements Runnable {
    public final byte a;
    public final ContactsActivity b;

    public bw2(ContactsActivity contactsActivity, byte b) {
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
                ua4 ua4Var = contactsActivity.a;
                if (contactsActivity.r) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                ua4Var.c(f);
                gw2 gw2Var = contactsActivity.b;
                float f2 = ua4Var.f;
                ArrayList arrayList = gw2Var.O;
                gw2Var.M = f2;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((r66) arrayList.get(i2)).setLetterProgress(f2);
                }
                gw2 gw2Var2 = contactsActivity.b;
                if (contactsActivity.r) {
                    i = 1;
                } else {
                    i = 2;
                }
                gw2Var2.Y(i, false);
                contactsActivity.d.z0(0);
                ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(1.0f).setDuration(220L).setInterpolator(k63.h).withEndAction(new bw2(contactsActivity, (byte) 0));
                contactsActivity.f0 = withEndAction;
                withEndAction.start();
                if (contactsActivity.r) {
                    ua4Var.e = (byte) 80;
                    ua4Var.a(1.0f);
                    return;
                }
                return;
        }
    }
}
