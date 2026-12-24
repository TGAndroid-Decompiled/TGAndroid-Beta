package defpackage;

import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import org.telegram.ui.ContactsActivity;
public final class dz2 implements Runnable {
    public final byte a;
    public final ContactsActivity b;

    public dz2(ContactsActivity contactsActivity, byte b) {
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
                ig4 ig4Var = contactsActivity.a;
                if (contactsActivity.r) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                ig4Var.c(f);
                hz2 hz2Var = contactsActivity.b;
                float f2 = ig4Var.f;
                ArrayList arrayList = hz2Var.R;
                hz2Var.P = f2;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((yf6) arrayList.get(i2)).setLetterProgress(f2);
                }
                hz2 hz2Var2 = contactsActivity.b;
                if (contactsActivity.r) {
                    i = 1;
                } else {
                    i = 2;
                }
                hz2Var2.Y(i, false);
                contactsActivity.d.B0(0);
                ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(1.0f).setDuration(220L).setInterpolator(m93.h).withEndAction(new dz2(contactsActivity, (byte) 0));
                contactsActivity.i0 = withEndAction;
                withEndAction.start();
                if (contactsActivity.r) {
                    ig4Var.e = (byte) 80;
                    ig4Var.a(1.0f);
                    return;
                }
                return;
        }
    }
}
