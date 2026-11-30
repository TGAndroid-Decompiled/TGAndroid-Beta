package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class tj7 implements View.OnClickListener {
    public final byte a;
    public final zj7 b;

    public tj7(zj7 zj7Var, byte b) {
        this.a = b;
        this.b = zj7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        zj7 zj7Var = this.b;
        switch (b) {
            case 0:
                yj7 yj7Var = zj7Var.l2;
                HashSet hashSet = zj7Var.Y1;
                if (hashSet.size() != 0 && yj7Var != null) {
                    ArrayList arrayList = new ArrayList();
                    for (TLRPC.User user : zj7Var.d2.values()) {
                        if (hashSet.contains(Long.valueOf(user.id))) {
                            arrayList.add(Long.valueOf(user.id));
                        }
                    }
                    yj7Var.a(arrayList);
                    zj7Var.dismiss();
                    return;
                }
                return;
            default:
                zj7Var.Y1.clear();
                zj7Var.T1.d.b(true);
                zj7Var.c1(true, false);
                return;
        }
    }
}
