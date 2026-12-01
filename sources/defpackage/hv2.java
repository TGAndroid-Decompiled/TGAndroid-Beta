package defpackage;

import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import org.telegram.ui.ContactsActivity;
public final class hv2 implements Runnable {
    public final byte a;
    public final ContactsActivity b;

    public hv2(ContactsActivity contactsActivity, byte b) {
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
                z94 z94Var = contactsActivity.a;
                if (contactsActivity.r) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                z94Var.c(f);
                mv2 mv2Var = contactsActivity.b;
                float f2 = z94Var.f;
                ArrayList arrayList = mv2Var.O;
                mv2Var.M = f2;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((v56) arrayList.get(i2)).setLetterProgress(f2);
                }
                mv2 mv2Var2 = contactsActivity.b;
                if (contactsActivity.r) {
                    i = 1;
                } else {
                    i = 2;
                }
                mv2Var2.Y(i, false);
                contactsActivity.d.z0(0);
                ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(1.0f).setDuration(220L).setInterpolator(q53.h).withEndAction(new hv2(contactsActivity, (byte) 0));
                contactsActivity.f0 = withEndAction;
                withEndAction.start();
                if (contactsActivity.r) {
                    z94Var.e = (byte) 80;
                    z94Var.a(1.0f);
                    return;
                }
                return;
        }
    }
}
