package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class vl7 implements View.OnClickListener {
    public final byte a;
    public final am7 b;

    public vl7(am7 am7Var, byte b) {
        this.a = b;
        this.b = am7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        am7 am7Var = this.b;
        switch (b) {
            case 0:
                zl7 zl7Var = am7Var.h2;
                HashSet hashSet = am7Var.U1;
                if (hashSet.size() != 0 && zl7Var != null) {
                    ArrayList arrayList = new ArrayList();
                    for (TLRPC.User user : am7Var.Z1.values()) {
                        if (hashSet.contains(Long.valueOf(user.id))) {
                            arrayList.add(Long.valueOf(user.id));
                        }
                    }
                    zl7Var.a(arrayList);
                    am7Var.dismiss();
                    return;
                }
                return;
            default:
                am7Var.U1.clear();
                am7Var.P1.d.b(true);
                am7Var.W0(true, false);
                return;
        }
    }
}
