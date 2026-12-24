package defpackage;

import android.view.View;
import android.widget.Toast;
public final class gua implements View.OnClickListener {
    public final byte a;
    public final rua b;

    public gua(rua ruaVar, byte b) {
        this.a = b;
        this.b = ruaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        rua ruaVar = this.b;
        switch (b) {
            case 0:
                m31.u(ruaVar.getParentActivity(), ruaVar.getMessagesController().r4.D2.f);
                ruaVar.getMessagesController().A4(0L, "PREMIUM_GRACE");
                return;
            case 1:
                ruaVar.getClass();
                ruaVar.presentFragment(new x8(3));
                return;
            case 2:
                ruaVar.getMessagesController().A4(0L, "VALIDATE_PHONE_NUMBER");
                return;
            case 3:
                ruaVar.getClass();
                ruaVar.presentFragment(new usc(8, null));
                return;
            case 4:
                ruaVar.getMessagesController().A4(0L, "VALIDATE_PASSWORD");
                return;
            case 5:
                ruaVar.k0();
                return;
            default:
                int i = ruaVar.U + 1;
                ruaVar.U = i;
                if (i < 2) {
                    boolean z = g41.a;
                    try {
                        Toast.makeText(ruaVar.getParentActivity(), xo6.M0(2131751548, null), 0).show();
                        return;
                    } catch (Exception e) {
                        tk4.g(e, true);
                        return;
                    }
                }
                ruaVar.presentFragment(new uuc());
                return;
        }
    }
}
