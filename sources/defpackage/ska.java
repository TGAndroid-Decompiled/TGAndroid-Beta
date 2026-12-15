package defpackage;

import android.view.View;
import android.widget.Toast;
public final class ska implements View.OnClickListener {
    public final byte a;
    public final cla b;

    public ska(cla claVar, byte b) {
        this.a = b;
        this.b = claVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        cla claVar = this.b;
        switch (b) {
            case 0:
                v11.u(claVar.getParentActivity(), claVar.getMessagesController().n4.x2.f);
                claVar.getMessagesController().w4(0L, "PREMIUM_GRACE");
                return;
            case 1:
                claVar.getClass();
                claVar.presentFragment(new x8(3));
                return;
            case 2:
                claVar.getMessagesController().w4(0L, "VALIDATE_PHONE_NUMBER");
                return;
            case 3:
                claVar.getClass();
                claVar.presentFragment(new xhc(8, null));
                return;
            case 4:
                claVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                return;
            case 5:
                claVar.e0();
                return;
            default:
                int i = claVar.R + 1;
                claVar.R = i;
                if (i < 2) {
                    boolean z = o21.a;
                    try {
                        Toast.makeText(claVar.getParentActivity(), ki6.M0(2131751584, null), 0).show();
                        return;
                    } catch (Exception e) {
                        cg4.g(e, true);
                        return;
                    }
                }
                claVar.presentFragment(new xjc());
                return;
        }
    }
}
