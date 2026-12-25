package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class rv7 implements View.OnClickListener {
    public final byte a;
    public final wv7 b;

    public rv7(wv7 wv7Var, byte b) {
        this.a = b;
        this.b = wv7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        wv7 wv7Var = this.b;
        switch (b) {
            case 0:
                vv7 vv7Var = wv7Var.k2;
                HashSet hashSet = wv7Var.X1;
                if (hashSet.size() != 0 && vv7Var != null) {
                    ArrayList arrayList = new ArrayList();
                    for (TLRPC.User user : wv7Var.c2.values()) {
                        if (hashSet.contains(Long.valueOf(user.id))) {
                            arrayList.add(Long.valueOf(user.id));
                        }
                    }
                    vv7Var.a(arrayList);
                    wv7Var.dismiss();
                    return;
                }
                return;
            default:
                wv7Var.X1.clear();
                wv7Var.S1.d.b(true);
                wv7Var.X0(true, false);
                return;
        }
    }
}
