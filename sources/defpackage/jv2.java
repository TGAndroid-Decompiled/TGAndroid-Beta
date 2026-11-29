package defpackage;

import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import org.telegram.ui.ContactsActivity;
public final class jv2 implements Runnable {
    public final byte a;
    public final ContactsActivity b;

    public jv2(ContactsActivity contactsActivity, byte b) {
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
                w94 w94Var = contactsActivity.a;
                if (contactsActivity.r) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                w94Var.c(f);
                ov2 ov2Var = contactsActivity.b;
                float f2 = w94Var.f;
                ArrayList arrayList = ov2Var.O;
                ov2Var.M = f2;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((q46) arrayList.get(i2)).setLetterProgress(f2);
                }
                ov2 ov2Var2 = contactsActivity.b;
                if (contactsActivity.r) {
                    i = 1;
                } else {
                    i = 2;
                }
                ov2Var2.Y(i, false);
                contactsActivity.d.x0(0);
                ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(1.0f).setDuration(220L).setInterpolator(r53.h).withEndAction(new jv2(contactsActivity, (byte) 0));
                contactsActivity.f0 = withEndAction;
                withEndAction.start();
                if (contactsActivity.r) {
                    w94Var.e = (byte) 80;
                    w94Var.a(1.0f);
                    return;
                }
                return;
        }
    }
}
