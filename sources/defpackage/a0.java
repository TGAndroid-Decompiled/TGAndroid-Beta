package defpackage;

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class a0 implements View.OnClickListener {
    public final byte a;
    public final e0 b;

    public a0(e0 e0Var, byte b) {
        this.a = b;
        this.b = e0Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        e0 e0Var = this.b;
        switch (b) {
            case 0:
                e0Var.dismiss();
                return;
            default:
                srb srbVar = e0Var.R1;
                if (srbVar instanceof urb) {
                    int i = e0Var.b2 + 1;
                    e0Var.b2 = i;
                    trb[] trbVarArr = e0Var.c2;
                    if (i >= trbVarArr.length) {
                        e0Var.b2 = 0;
                        i = 0;
                    }
                    if (trbVarArr[i] == null) {
                        ?? tLMethod = new TLMethod();
                        tLMethod.tone = e3i.b(srbVar);
                        tLMethod.num = i;
                        ConnectionsManager.getInstance(e0Var.a).sendRequestTyped(tLMethod, new lc((byte) 0), new c0(e0Var, i, (byte) 0));
                    }
                    e0Var.a2.O(true);
                    return;
                }
                return;
        }
    }
}
