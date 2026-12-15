package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class vo7 implements View.OnClickListener {
    public final byte a;
    public final bp7 b;

    public vo7(bp7 bp7Var, byte b) {
        this.a = b;
        this.b = bp7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        bp7 bp7Var = this.b;
        switch (b) {
            case 0:
                ap7 ap7Var = bp7Var.h2;
                HashSet hashSet = bp7Var.U1;
                if (hashSet.size() != 0 && ap7Var != null) {
                    ArrayList arrayList = new ArrayList();
                    for (TLRPC.User user : bp7Var.Z1.values()) {
                        if (hashSet.contains(Long.valueOf(user.id))) {
                            arrayList.add(Long.valueOf(user.id));
                        }
                    }
                    ap7Var.a(arrayList);
                    bp7Var.dismiss();
                    return;
                }
                return;
            default:
                bp7Var.U1.clear();
                bp7Var.P1.d.b(true);
                bp7Var.W0(true, false);
                return;
        }
    }
}
