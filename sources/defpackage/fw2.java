package defpackage;

import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import org.telegram.ui.ContactsActivity;
public final class fw2 implements Runnable {
    public final byte a;
    public final ContactsActivity b;

    public fw2(ContactsActivity contactsActivity, byte b) {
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
                xa4 xa4Var = contactsActivity.a;
                if (contactsActivity.r) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                xa4Var.c(f);
                kw2 kw2Var = contactsActivity.b;
                float f2 = xa4Var.f;
                ArrayList arrayList = kw2Var.O;
                kw2Var.M = f2;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((f76) arrayList.get(i2)).setLetterProgress(f2);
                }
                kw2 kw2Var2 = contactsActivity.b;
                if (contactsActivity.r) {
                    i = 1;
                } else {
                    i = 2;
                }
                kw2Var2.Y(i, false);
                contactsActivity.d.z0(0);
                ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(1.0f).setDuration(220L).setInterpolator(n63.h).withEndAction(new fw2(contactsActivity, (byte) 0));
                contactsActivity.f0 = withEndAction;
                withEndAction.start();
                if (contactsActivity.r) {
                    xa4Var.e = (byte) 80;
                    xa4Var.a(1.0f);
                    return;
                }
                return;
        }
    }
}
