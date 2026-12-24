package defpackage;

import android.view.View;
import android.widget.Toast;
public final class pma implements View.OnClickListener {
    public final byte a;
    public final bna b;

    public pma(bna bnaVar, byte b) {
        this.a = b;
        this.b = bnaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        bna bnaVar = this.b;
        switch (b) {
            case 0:
                s11.u(bnaVar.getParentActivity(), bnaVar.getMessagesController().n4.D2.f);
                bnaVar.getMessagesController().y4(0L, "PREMIUM_GRACE");
                return;
            case 1:
                bnaVar.getClass();
                bnaVar.presentFragment(new x8(3));
                return;
            case 2:
                bnaVar.getMessagesController().y4(0L, "VALIDATE_PHONE_NUMBER");
                return;
            case 3:
                bnaVar.getClass();
                bnaVar.presentFragment(new lkc(8, null));
                return;
            case 4:
                bnaVar.getMessagesController().y4(0L, "VALIDATE_PASSWORD");
                return;
            case 5:
                bnaVar.d0();
                return;
            default:
                int i = bnaVar.R + 1;
                bnaVar.R = i;
                if (i < 2) {
                    boolean z = l21.a;
                    try {
                        Toast.makeText(bnaVar.getParentActivity(), wi6.M0(2131751581, null), 0).show();
                        return;
                    } catch (Exception e) {
                        zf4.g(e, true);
                        return;
                    }
                }
                bnaVar.presentFragment(new lmc());
                return;
        }
    }
}
