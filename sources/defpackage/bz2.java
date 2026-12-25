package defpackage;

import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import org.telegram.ui.ContactsActivity;
public final class bz2 implements Runnable {
    public final byte a;
    public final ContactsActivity b;

    public bz2(ContactsActivity contactsActivity, byte b) {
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
                gg4 gg4Var = contactsActivity.a;
                if (contactsActivity.r) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                gg4Var.c(f);
                fz2 fz2Var = contactsActivity.b;
                float f2 = gg4Var.f;
                ArrayList arrayList = fz2Var.R;
                fz2Var.P = f2;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((vf6) arrayList.get(i2)).setLetterProgress(f2);
                }
                fz2 fz2Var2 = contactsActivity.b;
                if (contactsActivity.r) {
                    i = 1;
                } else {
                    i = 2;
                }
                fz2Var2.Y(i, false);
                contactsActivity.d.B0(0);
                ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(1.0f).setDuration(220L).setInterpolator(k93.h).withEndAction(new bz2(contactsActivity, (byte) 0));
                contactsActivity.i0 = withEndAction;
                withEndAction.start();
                if (contactsActivity.r) {
                    gg4Var.e = (byte) 80;
                    gg4Var.a(1.0f);
                    return;
                }
                return;
        }
    }
}
