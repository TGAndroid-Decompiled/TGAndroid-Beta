package defpackage;

import android.view.View;
import android.widget.Toast;
public final class psa implements View.OnClickListener {
    public final byte a;
    public final ata b;

    public psa(ata ataVar, byte b) {
        this.a = b;
        this.b = ataVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ata ataVar = this.b;
        switch (b) {
            case 0:
                l21.u(ataVar.getParentActivity(), ataVar.getMessagesController().q4.y2.f);
                ataVar.getMessagesController().w4(0L, "PREMIUM_GRACE");
                return;
            case 1:
                ataVar.getClass();
                ataVar.presentFragment(new x8(3));
                return;
            case 2:
                ataVar.getMessagesController().w4(0L, "VALIDATE_PHONE_NUMBER");
                return;
            case 3:
                ataVar.getClass();
                ataVar.presentFragment(new mqc(8, null));
                return;
            case 4:
                ataVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                return;
            case 5:
                ataVar.k0();
                return;
            default:
                int i = ataVar.U + 1;
                ataVar.U = i;
                if (i < 2) {
                    boolean z = g31.a;
                    try {
                        Toast.makeText(ataVar.getParentActivity(), on6.M0(2131751584, null), 0).show();
                        return;
                    } catch (Exception e) {
                        pj4.g(e, true);
                        return;
                    }
                }
                ataVar.presentFragment(new msc());
                return;
        }
    }
}
