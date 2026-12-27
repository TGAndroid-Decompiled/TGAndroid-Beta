package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class bw7 implements View.OnClickListener {
    public final byte a;
    public final gw7 b;

    public bw7(gw7 gw7Var, byte b) {
        this.a = b;
        this.b = gw7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        gw7 gw7Var = this.b;
        switch (b) {
            case 0:
                fw7 fw7Var = gw7Var.k2;
                HashSet hashSet = gw7Var.X1;
                if (hashSet.size() != 0 && fw7Var != null) {
                    ArrayList arrayList = new ArrayList();
                    for (TLRPC.User user : gw7Var.c2.values()) {
                        if (hashSet.contains(Long.valueOf(user.id))) {
                            arrayList.add(Long.valueOf(user.id));
                        }
                    }
                    fw7Var.a(arrayList);
                    gw7Var.dismiss();
                    return;
                }
                return;
            default:
                gw7Var.X1.clear();
                gw7Var.S1.d.b(true);
                gw7Var.X0(true, false);
                return;
        }
    }
}
