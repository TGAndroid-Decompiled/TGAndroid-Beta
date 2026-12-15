package defpackage;

import android.view.View;
import android.widget.Toast;
public final class pka implements View.OnClickListener {
    public final byte a;
    public final zka b;

    public pka(zka zkaVar, byte b) {
        this.a = b;
        this.b = zkaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        zka zkaVar = this.b;
        switch (b) {
            case 0:
                v11.u(zkaVar.getParentActivity(), zkaVar.getMessagesController().n4.x2.f);
                zkaVar.getMessagesController().w4(0L, "PREMIUM_GRACE");
                return;
            case 1:
                zkaVar.getClass();
                zkaVar.presentFragment(new x8(3));
                return;
            case 2:
                zkaVar.getMessagesController().w4(0L, "VALIDATE_PHONE_NUMBER");
                return;
            case 3:
                zkaVar.getClass();
                zkaVar.presentFragment(new thc(8, null));
                return;
            case 4:
                zkaVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                return;
            case 5:
                zkaVar.e0();
                return;
            default:
                int i = zkaVar.R + 1;
                zkaVar.R = i;
                if (i < 2) {
                    boolean z = o21.a;
                    try {
                        Toast.makeText(zkaVar.getParentActivity(), hi6.M0(2131751584, null), 0).show();
                        return;
                    } catch (Exception e) {
                        bg4.g(e, true);
                        return;
                    }
                }
                zkaVar.presentFragment(new tjc());
                return;
        }
    }
}
