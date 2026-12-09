package defpackage;

import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import org.telegram.ui.ContactsActivity;
public final class kw2 implements Runnable {
    public final byte a;
    public final ContactsActivity b;

    public kw2(ContactsActivity contactsActivity, byte b) {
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
                bb4 bb4Var = contactsActivity.a;
                if (contactsActivity.r) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                bb4Var.c(f);
                pw2 pw2Var = contactsActivity.b;
                float f2 = bb4Var.f;
                ArrayList arrayList = pw2Var.O;
                pw2Var.M = f2;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((m86) arrayList.get(i2)).setLetterProgress(f2);
                }
                pw2 pw2Var2 = contactsActivity.b;
                if (contactsActivity.r) {
                    i = 1;
                } else {
                    i = 2;
                }
                pw2Var2.Y(i, false);
                contactsActivity.d.z0(0);
                ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(1.0f).setDuration(220L).setInterpolator(t63.h).withEndAction(new kw2(contactsActivity, (byte) 0));
                contactsActivity.f0 = withEndAction;
                withEndAction.start();
                if (contactsActivity.r) {
                    bb4Var.e = (byte) 80;
                    bb4Var.a(1.0f);
                    return;
                }
                return;
        }
    }
}
