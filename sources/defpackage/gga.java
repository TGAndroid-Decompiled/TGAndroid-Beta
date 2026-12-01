package defpackage;

import android.view.View;
import android.widget.Toast;
public final class gga implements View.OnClickListener {
    public final byte a;
    public final qga b;

    public gga(qga qgaVar, byte b) {
        this.a = b;
        this.b = qgaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        qga qgaVar = this.b;
        switch (b) {
            case 0:
                y01.u(qgaVar.getParentActivity(), qgaVar.getMessagesController().l4.x2.f);
                qgaVar.getMessagesController().v4(0L, "PREMIUM_GRACE");
                return;
            case 1:
                qgaVar.getClass();
                qgaVar.presentFragment(new u8(3));
                return;
            case 2:
                qgaVar.getMessagesController().v4(0L, "VALIDATE_PHONE_NUMBER");
                return;
            case 3:
                qgaVar.getClass();
                qgaVar.presentFragment(new scc(8, null));
                return;
            case 4:
                qgaVar.getMessagesController().v4(0L, "VALIDATE_PASSWORD");
                return;
            case 5:
                qgaVar.c0();
                return;
            default:
                int i = qgaVar.R + 1;
                qgaVar.R = i;
                if (i < 2) {
                    boolean z = r11.a;
                    try {
                        Toast.makeText(qgaVar.getParentActivity(), ve6.M0(2131751582, null), 0).show();
                        return;
                    } catch (Exception e) {
                        ae4.g(e, true);
                        return;
                    }
                }
                qgaVar.presentFragment(new qec());
                return;
        }
    }
}
