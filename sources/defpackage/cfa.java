package defpackage;

import android.view.View;
import android.widget.Toast;
public final class cfa implements View.OnClickListener {
    public final byte a;
    public final mfa b;

    public cfa(mfa mfaVar, byte b) {
        this.a = b;
        this.b = mfaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        mfa mfaVar = this.b;
        switch (b) {
            case 0:
                n01.u(mfaVar.getParentActivity(), mfaVar.getMessagesController().l4.x2.f);
                mfaVar.getMessagesController().v4(0L, "PREMIUM_GRACE");
                return;
            case 1:
                mfaVar.getClass();
                mfaVar.presentFragment(new u8(3));
                return;
            case 2:
                mfaVar.getMessagesController().v4(0L, "VALIDATE_PHONE_NUMBER");
                return;
            case 3:
                mfaVar.getClass();
                mfaVar.presentFragment(new nbc(8, null));
                return;
            case 4:
                mfaVar.getMessagesController().v4(0L, "VALIDATE_PASSWORD");
                return;
            case 5:
                mfaVar.c0();
                return;
            default:
                int i = mfaVar.R + 1;
                mfaVar.R = i;
                if (i < 2) {
                    boolean z = g11.a;
                    try {
                        Toast.makeText(mfaVar.getParentActivity(), xd6.M0(2131751582, null), 0).show();
                        return;
                    } catch (Exception e) {
                        ed4.g(e, true);
                        return;
                    }
                }
                mfaVar.presentFragment(new ldc());
                return;
        }
    }
}
