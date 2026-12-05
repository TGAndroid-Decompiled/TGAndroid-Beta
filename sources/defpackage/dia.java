package defpackage;

import android.view.View;
import android.widget.Toast;
public final class dia implements View.OnClickListener {
    public final byte a;
    public final nia b;

    public dia(nia niaVar, byte b) {
        this.a = b;
        this.b = niaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        nia niaVar = this.b;
        switch (b) {
            case 0:
                l11.u(niaVar.getParentActivity(), niaVar.getMessagesController().n4.z2.f);
                niaVar.getMessagesController().w4(0L, "PREMIUM_GRACE");
                return;
            case 1:
                niaVar.getClass();
                niaVar.presentFragment(new v8(3));
                return;
            case 2:
                niaVar.getMessagesController().w4(0L, "VALIDATE_PHONE_NUMBER");
                return;
            case 3:
                niaVar.getClass();
                niaVar.presentFragment(new efc(8, null));
                return;
            case 4:
                niaVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                return;
            case 5:
                niaVar.d0();
                return;
            default:
                int i = niaVar.R + 1;
                niaVar.R = i;
                if (i < 2) {
                    boolean z = e21.a;
                    try {
                        Toast.makeText(niaVar.getParentActivity(), ag6.M0(2131751582, null), 0).show();
                        return;
                    } catch (Exception e) {
                        ef4.g(e, true);
                        return;
                    }
                }
                niaVar.presentFragment(new chc());
                return;
        }
    }
}
