package defpackage;

import android.view.View;
import android.widget.Toast;
public final class gta implements View.OnClickListener {
    public final byte a;
    public final rta b;

    public gta(rta rtaVar, byte b) {
        this.a = b;
        this.b = rtaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        rta rtaVar = this.b;
        switch (b) {
            case 0:
                k31.u(rtaVar.getParentActivity(), rtaVar.getMessagesController().r4.D2.f);
                rtaVar.getMessagesController().B4(0L, "PREMIUM_GRACE");
                return;
            case 1:
                rtaVar.getClass();
                rtaVar.presentFragment(new x8(3));
                return;
            case 2:
                rtaVar.getMessagesController().B4(0L, "VALIDATE_PHONE_NUMBER");
                return;
            case 3:
                rtaVar.getClass();
                rtaVar.presentFragment(new lrc(8, null));
                return;
            case 4:
                rtaVar.getMessagesController().B4(0L, "VALIDATE_PASSWORD");
                return;
            case 5:
                rtaVar.k0();
                return;
            default:
                int i = rtaVar.U + 1;
                rtaVar.U = i;
                if (i < 2) {
                    boolean z = e41.a;
                    try {
                        Toast.makeText(rtaVar.getParentActivity(), uo6.M0(2131751548, null), 0).show();
                        return;
                    } catch (Exception e) {
                        rk4.g(e, true);
                        return;
                    }
                }
                rtaVar.presentFragment(new ltc());
                return;
        }
    }
}
