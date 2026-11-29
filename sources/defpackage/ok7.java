package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class ok7 implements View.OnClickListener {
    public final byte a;
    public final uk7 b;

    public ok7(uk7 uk7Var, byte b) {
        this.a = b;
        this.b = uk7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        uk7 uk7Var = this.b;
        switch (b) {
            case 0:
                tk7 tk7Var = uk7Var.l2;
                HashSet hashSet = uk7Var.Y1;
                if (hashSet.size() != 0 && tk7Var != null) {
                    ArrayList arrayList = new ArrayList();
                    for (TLRPC.User user : uk7Var.d2.values()) {
                        if (hashSet.contains(Long.valueOf(user.id))) {
                            arrayList.add(Long.valueOf(user.id));
                        }
                    }
                    tk7Var.a(arrayList);
                    uk7Var.dismiss();
                    return;
                }
                return;
            default:
                uk7Var.Y1.clear();
                uk7Var.T1.d.b(true);
                uk7Var.c1(true, false);
                return;
        }
    }
}
