package defpackage;

import android.view.View;
import android.widget.Toast;
public final class hga implements View.OnClickListener {
    public final byte a;
    public final rga b;

    public hga(rga rgaVar, byte b) {
        this.a = b;
        this.b = rgaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        rga rgaVar = this.b;
        switch (b) {
            case 0:
                y01.u(rgaVar.getParentActivity(), rgaVar.getMessagesController().l4.x2.f);
                rgaVar.getMessagesController().v4(0L, "PREMIUM_GRACE");
                return;
            case 1:
                rgaVar.getClass();
                rgaVar.presentFragment(new u8(3));
                return;
            case 2:
                rgaVar.getMessagesController().v4(0L, "VALIDATE_PHONE_NUMBER");
                return;
            case 3:
                rgaVar.getClass();
                rgaVar.presentFragment(new ucc(8, null));
                return;
            case 4:
                rgaVar.getMessagesController().v4(0L, "VALIDATE_PASSWORD");
                return;
            case 5:
                rgaVar.d0();
                return;
            default:
                int i = rgaVar.R + 1;
                rgaVar.R = i;
                if (i < 2) {
                    boolean z = r11.a;
                    try {
                        Toast.makeText(rgaVar.getParentActivity(), ue6.M0(2131751582, null), 0).show();
                        return;
                    } catch (Exception e) {
                        zd4.g(e, true);
                        return;
                    }
                }
                rgaVar.presentFragment(new sec());
                return;
        }
    }
}
