package defpackage;

import android.view.View;
import android.widget.Toast;
public final class cja implements View.OnClickListener {
    public final byte a;
    public final mja b;

    public cja(mja mjaVar, byte b) {
        this.a = b;
        this.b = mjaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        mja mjaVar = this.b;
        switch (b) {
            case 0:
                v11.u(mjaVar.getParentActivity(), mjaVar.getMessagesController().n4.y2.f);
                mjaVar.getMessagesController().w4(0L, "PREMIUM_GRACE");
                return;
            case 1:
                mjaVar.getClass();
                mjaVar.presentFragment(new w8(3));
                return;
            case 2:
                mjaVar.getMessagesController().w4(0L, "VALIDATE_PHONE_NUMBER");
                return;
            case 3:
                mjaVar.getClass();
                mjaVar.presentFragment(new tfc(8, null));
                return;
            case 4:
                mjaVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                return;
            case 5:
                mjaVar.e0();
                return;
            default:
                int i = mjaVar.R + 1;
                mjaVar.R = i;
                if (i < 2) {
                    boolean z = o21.a;
                    try {
                        Toast.makeText(mjaVar.getParentActivity(), jh6.M0(2131751584, null), 0).show();
                        return;
                    } catch (Exception e) {
                        lf4.g(e, true);
                        return;
                    }
                }
                mjaVar.presentFragment(new thc());
                return;
        }
    }
}
