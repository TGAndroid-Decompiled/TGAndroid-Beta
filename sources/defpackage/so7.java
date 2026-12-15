package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class so7 implements View.OnClickListener {
    public final byte a;
    public final yo7 b;

    public so7(yo7 yo7Var, byte b) {
        this.a = b;
        this.b = yo7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        yo7 yo7Var = this.b;
        switch (b) {
            case 0:
                xo7 xo7Var = yo7Var.h2;
                HashSet hashSet = yo7Var.U1;
                if (hashSet.size() != 0 && xo7Var != null) {
                    ArrayList arrayList = new ArrayList();
                    for (TLRPC.User user : yo7Var.Z1.values()) {
                        if (hashSet.contains(Long.valueOf(user.id))) {
                            arrayList.add(Long.valueOf(user.id));
                        }
                    }
                    xo7Var.a(arrayList);
                    yo7Var.dismiss();
                    return;
                }
                return;
            default:
                yo7Var.U1.clear();
                yo7Var.P1.d.b(true);
                yo7Var.W0(true, false);
                return;
        }
    }
}
