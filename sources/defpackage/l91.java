package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class l91 implements View.OnClickListener {
    public final byte a;
    public final ja1 b;

    public l91(ja1 ja1Var, byte b) {
        this.a = b;
        this.b = ja1Var;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                Long l = (Long) view.getTag();
                ja1 ja1Var = this.b;
                me2 g1 = ja1Var.getMessagesController().g1(l.longValue(), false, null);
                TLRPC.Chat M0 = ja1Var.getMessagesController().M0(l);
                ja1Var.M = M0;
                if (g1 != null) {
                    brc.l(M0, null, false, null, ja1Var.getParentActivity(), ja1Var, ja1Var.getAccountInstance());
                    return;
                }
                ja1Var.N = l;
                ja1Var.getMessagesController().e3(0, l.longValue(), true);
                return;
            default:
                ja1.k0(this.b);
                return;
        }
    }
}
