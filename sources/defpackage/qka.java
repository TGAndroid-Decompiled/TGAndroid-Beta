package defpackage;

import android.view.View;
import android.widget.Toast;
public final class qka implements View.OnClickListener {
    public final byte a;
    public final ala b;

    public qka(ala alaVar, byte b) {
        this.a = b;
        this.b = alaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ala alaVar = this.b;
        switch (b) {
            case 0:
                v11.u(alaVar.getParentActivity(), alaVar.getMessagesController().n4.x2.f);
                alaVar.getMessagesController().w4(0L, "PREMIUM_GRACE");
                return;
            case 1:
                alaVar.getClass();
                alaVar.presentFragment(new x8(3));
                return;
            case 2:
                alaVar.getMessagesController().w4(0L, "VALIDATE_PHONE_NUMBER");
                return;
            case 3:
                alaVar.getClass();
                alaVar.presentFragment(new vhc(8, null));
                return;
            case 4:
                alaVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                return;
            case 5:
                alaVar.e0();
                return;
            default:
                int i = alaVar.R + 1;
                alaVar.R = i;
                if (i < 2) {
                    boolean z = o21.a;
                    try {
                        Toast.makeText(alaVar.getParentActivity(), ii6.M0(2131751584, null), 0).show();
                        return;
                    } catch (Exception e) {
                        cg4.g(e, true);
                        return;
                    }
                }
                alaVar.presentFragment(new vjc());
                return;
        }
    }
}
