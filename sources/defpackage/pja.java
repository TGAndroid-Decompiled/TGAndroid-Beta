package defpackage;

import android.view.View;
import android.widget.Toast;
public final class pja implements View.OnClickListener {
    public final byte a;
    public final zja b;

    public pja(zja zjaVar, byte b) {
        this.a = b;
        this.b = zjaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        zja zjaVar = this.b;
        switch (b) {
            case 0:
                e21.u(zjaVar.getParentActivity(), (String) zjaVar.getMessagesController().r4.E2.g);
                zjaVar.getMessagesController().C4(0L, "PREMIUM_GRACE");
                return;
            case 1:
                zjaVar.getClass();
                zjaVar.presentFragment(new v8(3));
                return;
            case 2:
                zjaVar.getMessagesController().C4(0L, "VALIDATE_PHONE_NUMBER");
                return;
            case 3:
                zjaVar.getClass();
                zjaVar.presentFragment(new q2f(8, null));
                return;
            case 4:
                zjaVar.getMessagesController().C4(0L, "VALIDATE_PASSWORD");
                return;
            case 5:
                zjaVar.l0();
                return;
            default:
                int i = zjaVar.U + 1;
                zjaVar.U = i;
                if (i < 2) {
                    boolean z = y21.a;
                    try {
                        Toast.makeText(zjaVar.getParentActivity(), ki6.M0(2131751548, null), 0).show();
                        return;
                    } catch (Exception e) {
                        tg4.g(e, true);
                        return;
                    }
                }
                zjaVar.presentFragment(new q4f());
                return;
        }
    }
}
