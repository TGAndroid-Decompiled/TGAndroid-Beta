package defpackage;

import android.view.View;
import android.widget.Toast;
public final class kla implements View.OnClickListener {
    public final byte a;
    public final ula b;

    public kla(ula ulaVar, byte b) {
        this.a = b;
        this.b = ulaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ula ulaVar = this.b;
        switch (b) {
            case 0:
                f21.u(ulaVar.getParentActivity(), (String) ulaVar.getMessagesController().r4.G2.g);
                ulaVar.getMessagesController().A4(0L, "PREMIUM_GRACE");
                return;
            case 1:
                ulaVar.getClass();
                ulaVar.presentFragment(new v8(3));
                return;
            case 2:
                ulaVar.getMessagesController().A4(0L, "VALIDATE_PHONE_NUMBER");
                return;
            case 3:
                ulaVar.getClass();
                ulaVar.presentFragment(new i6f(8, null));
                return;
            case 4:
                ulaVar.getMessagesController().A4(0L, "VALIDATE_PASSWORD");
                return;
            case 5:
                ulaVar.l0();
                return;
            default:
                int i = ulaVar.U + 1;
                ulaVar.U = i;
                if (i < 2) {
                    boolean z = z21.a;
                    try {
                        Toast.makeText(ulaVar.getParentActivity(), fj6.M0(2131751548, null), 0).show();
                        return;
                    } catch (Exception e) {
                        ug4.g(e, true);
                        return;
                    }
                }
                ulaVar.presentFragment(new i8f());
                return;
        }
    }
}
