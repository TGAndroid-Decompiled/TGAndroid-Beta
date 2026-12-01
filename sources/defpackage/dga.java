package defpackage;

import android.view.View;
import android.widget.Toast;
public final class dga implements View.OnClickListener {
    public final byte a;
    public final nga b;

    public dga(nga ngaVar, byte b) {
        this.a = b;
        this.b = ngaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        nga ngaVar = this.b;
        switch (b) {
            case 0:
                y01.u(ngaVar.getParentActivity(), ngaVar.getMessagesController().l4.x2.f);
                ngaVar.getMessagesController().v4(0L, "PREMIUM_GRACE");
                return;
            case 1:
                ngaVar.getClass();
                ngaVar.presentFragment(new u8(3));
                return;
            case 2:
                ngaVar.getMessagesController().v4(0L, "VALIDATE_PHONE_NUMBER");
                return;
            case 3:
                ngaVar.getClass();
                ngaVar.presentFragment(new pcc(8, null));
                return;
            case 4:
                ngaVar.getMessagesController().v4(0L, "VALIDATE_PASSWORD");
                return;
            case 5:
                ngaVar.c0();
                return;
            default:
                int i = ngaVar.R + 1;
                ngaVar.R = i;
                if (i < 2) {
                    boolean z = r11.a;
                    try {
                        Toast.makeText(ngaVar.getParentActivity(), ue6.M0(2131751582, null), 0).show();
                        return;
                    } catch (Exception e) {
                        zd4.g(e, true);
                        return;
                    }
                }
                ngaVar.presentFragment(new nec());
                return;
        }
    }
}
