package defpackage;

import android.view.View;
import android.widget.Toast;
public final class cea implements View.OnClickListener {
    public final byte a;
    public final mea b;

    public cea(mea meaVar, byte b) {
        this.a = b;
        this.b = meaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        mea meaVar = this.b;
        switch (b) {
            case 0:
                m11.u(meaVar.getParentActivity(), meaVar.getMessagesController().m4.w2.f);
                meaVar.getMessagesController().w4(0L, "PREMIUM_GRACE");
                return;
            case 1:
                meaVar.getClass();
                meaVar.presentFragment(new u8(3));
                return;
            case 2:
                meaVar.getMessagesController().w4(0L, "VALIDATE_PHONE_NUMBER");
                return;
            case 3:
                meaVar.getClass();
                meaVar.presentFragment(new rac(8, null));
                return;
            case 4:
                meaVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                return;
            case 5:
                meaVar.d0();
                return;
            default:
                int i = meaVar.R + 1;
                meaVar.R = i;
                if (i < 2) {
                    boolean z = f21.a;
                    try {
                        Toast.makeText(meaVar.getParentActivity(), nd6.M0(2131751558, null), 0).show();
                        return;
                    } catch (Exception e) {
                        fd4.g(e, true);
                        return;
                    }
                }
                meaVar.presentFragment(new pcc());
                return;
        }
    }
}
