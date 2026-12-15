package defpackage;

import android.view.View;
import android.widget.Toast;
public final class mka implements View.OnClickListener {
    public final byte a;
    public final wka b;

    public mka(wka wkaVar, byte b) {
        this.a = b;
        this.b = wkaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        wka wkaVar = this.b;
        switch (b) {
            case 0:
                v11.u(wkaVar.getParentActivity(), wkaVar.getMessagesController().n4.x2.f);
                wkaVar.getMessagesController().w4(0L, "PREMIUM_GRACE");
                return;
            case 1:
                wkaVar.getClass();
                wkaVar.presentFragment(new x8(3));
                return;
            case 2:
                wkaVar.getMessagesController().w4(0L, "VALIDATE_PHONE_NUMBER");
                return;
            case 3:
                wkaVar.getClass();
                wkaVar.presentFragment(new mhc(8, null));
                return;
            case 4:
                wkaVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                return;
            case 5:
                wkaVar.e0();
                return;
            default:
                int i = wkaVar.R + 1;
                wkaVar.R = i;
                if (i < 2) {
                    boolean z = o21.a;
                    try {
                        Toast.makeText(wkaVar.getParentActivity(), fi6.M0(2131751584, null), 0).show();
                        return;
                    } catch (Exception e) {
                        zf4.g(e, true);
                        return;
                    }
                }
                wkaVar.presentFragment(new mjc());
                return;
        }
    }
}
