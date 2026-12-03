package defpackage;

import android.view.View;
import android.widget.Toast;
public final class vga implements View.OnClickListener {
    public final byte a;
    public final fha b;

    public vga(fha fhaVar, byte b) {
        this.a = b;
        this.b = fhaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        fha fhaVar = this.b;
        switch (b) {
            case 0:
                k11.u(fhaVar.getParentActivity(), fhaVar.getMessagesController().l4.y2.f);
                fhaVar.getMessagesController().u4(0L, "PREMIUM_GRACE");
                return;
            case 1:
                fhaVar.getClass();
                fhaVar.presentFragment(new u8(3));
                return;
            case 2:
                fhaVar.getMessagesController().u4(0L, "VALIDATE_PHONE_NUMBER");
                return;
            case 3:
                fhaVar.getClass();
                fhaVar.presentFragment(new odc(8, null));
                return;
            case 4:
                fhaVar.getMessagesController().u4(0L, "VALIDATE_PASSWORD");
                return;
            case 5:
                fhaVar.d0();
                return;
            default:
                int i = fhaVar.R + 1;
                fhaVar.R = i;
                if (i < 2) {
                    boolean z = d21.a;
                    try {
                        Toast.makeText(fhaVar.getParentActivity(), of6.M0(2131751582, null), 0).show();
                        return;
                    } catch (Exception e) {
                        ue4.g(e, true);
                        return;
                    }
                }
                fhaVar.presentFragment(new mfc());
                return;
        }
    }
}
