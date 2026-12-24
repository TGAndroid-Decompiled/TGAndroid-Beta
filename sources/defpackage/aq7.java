package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class aq7 implements View.OnClickListener {
    public final byte a;
    public final gq7 b;

    public aq7(gq7 gq7Var, byte b) {
        this.a = b;
        this.b = gq7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        gq7 gq7Var = this.b;
        switch (b) {
            case 0:
                fq7 fq7Var = gq7Var.h2;
                HashSet hashSet = gq7Var.U1;
                if (hashSet.size() != 0 && fq7Var != null) {
                    ArrayList arrayList = new ArrayList();
                    for (TLRPC.User user : gq7Var.Z1.values()) {
                        if (hashSet.contains(Long.valueOf(user.id))) {
                            arrayList.add(Long.valueOf(user.id));
                        }
                    }
                    fq7Var.a(arrayList);
                    gq7Var.dismiss();
                    return;
                }
                return;
            default:
                gq7Var.U1.clear();
                gq7Var.P1.d.b(true);
                gq7Var.X0(true, false);
                return;
        }
    }
}
