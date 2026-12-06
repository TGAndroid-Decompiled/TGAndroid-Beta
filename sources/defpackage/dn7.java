package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class dn7 implements View.OnClickListener {
    public final byte a;
    public final in7 b;

    public dn7(in7 in7Var, byte b) {
        this.a = b;
        this.b = in7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        in7 in7Var = this.b;
        switch (b) {
            case 0:
                hn7 hn7Var = in7Var.h2;
                HashSet hashSet = in7Var.U1;
                if (hashSet.size() != 0 && hn7Var != null) {
                    ArrayList arrayList = new ArrayList();
                    for (TLRPC.User user : in7Var.Z1.values()) {
                        if (hashSet.contains(Long.valueOf(user.id))) {
                            arrayList.add(Long.valueOf(user.id));
                        }
                    }
                    hn7Var.a(arrayList);
                    in7Var.dismiss();
                    return;
                }
                return;
            default:
                in7Var.U1.clear();
                in7Var.P1.d.b(true);
                in7Var.W0(true, false);
                return;
        }
    }
}
