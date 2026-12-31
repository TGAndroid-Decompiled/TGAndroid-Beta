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
                ikb ikbVar = e0Var.R1;
                if (ikbVar instanceof kkb) {
                    int i = e0Var.b2 + 1;
                    e0Var.b2 = i;
                    jkb[] jkbVarArr = e0Var.c2;
                    if (i >= jkbVarArr.length) {
                        e0Var.b2 = 0;
                        i = 0;
                    }
                    if (jkbVarArr[i] == null) {
                        ?? tLMethod = new TLMethod();
                        tLMethod.tone = kbi.b(ikbVar);
                        tLMethod.num = i;
                        ConnectionsManager.getInstance(e0Var.a).sendRequestTyped(tLMethod, new mc((byte) 0), new c0(e0Var, i, (byte) 0));
                    }
                    e0Var.a2.O(true);
                    return;
                }
                return;
        }
    }
}
