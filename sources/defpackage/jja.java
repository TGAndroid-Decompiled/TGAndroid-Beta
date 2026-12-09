package defpackage;

import android.view.View;
import android.widget.Toast;
public final class jja implements View.OnClickListener {
    public final byte a;
    public final tja b;

    public jja(tja tjaVar, byte b) {
        this.a = b;
        this.b = tjaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        tja tjaVar = this.b;
        switch (b) {
            case 0:
                v11.u(tjaVar.getParentActivity(), tjaVar.getMessagesController().n4.z2.f);
                tjaVar.getMessagesController().w4(0L, "PREMIUM_GRACE");
                return;
            case 1:
                tjaVar.getClass();
                tjaVar.presentFragment(new w8(3));
                return;
            case 2:
                tjaVar.getMessagesController().w4(0L, "VALIDATE_PHONE_NUMBER");
                return;
            case 3:
                tjaVar.getClass();
                tjaVar.presentFragment(new fgc(8, null));
                return;
            case 4:
                tjaVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                return;
            case 5:
                tjaVar.d0();
                return;
            default:
                int i = tjaVar.R + 1;
                tjaVar.R = i;
                if (i < 2) {
                    boolean z = o21.a;
                    try {
                        Toast.makeText(tjaVar.getParentActivity(), kh6.M0(2131751583, null), 0).show();
                        return;
                    } catch (Exception e) {
                        mf4.g(e, true);
                        return;
                    }
                }
                tjaVar.presentFragment(new dic());
                return;
        }
    }
}
