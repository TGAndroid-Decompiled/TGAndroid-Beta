package defpackage;

import android.view.View;
import android.widget.Toast;
public final class oia implements View.OnClickListener {
    public final byte a;
    public final yia b;

    public oia(yia yiaVar, byte b) {
        this.a = b;
        this.b = yiaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        yia yiaVar = this.b;
        switch (b) {
            case 0:
                q11.u(yiaVar.getParentActivity(), yiaVar.getMessagesController().n4.z2.f);
                yiaVar.getMessagesController().w4(0L, "PREMIUM_GRACE");
                return;
            case 1:
                yiaVar.getClass();
                yiaVar.presentFragment(new w8(3));
                return;
            case 2:
                yiaVar.getMessagesController().w4(0L, "VALIDATE_PHONE_NUMBER");
                return;
            case 3:
                yiaVar.getClass();
                yiaVar.presentFragment(new lfc(8, null));
                return;
            case 4:
                yiaVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                return;
            case 5:
                yiaVar.d0();
                return;
            default:
                int i = yiaVar.R + 1;
                yiaVar.R = i;
                if (i < 2) {
                    boolean z = j21.a;
                    try {
                        Toast.makeText(yiaVar.getParentActivity(), fg6.M0(2131751583, null), 0).show();
                        return;
                    } catch (Exception e) {
                        if4.g(e, true);
                        return;
                    }
                }
                yiaVar.presentFragment(new jhc());
                return;
        }
    }
}
