package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class tu7 implements View.OnClickListener {
    public final byte a;
    public final zu7 b;

    public tu7(zu7 zu7Var, byte b) {
        this.a = b;
        this.b = zu7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        zu7 zu7Var = this.b;
        switch (b) {
            case 0:
                yu7 yu7Var = zu7Var.k2;
                HashSet hashSet = zu7Var.X1;
                if (hashSet.size() != 0 && yu7Var != null) {
                    ArrayList arrayList = new ArrayList();
                    for (TLRPC.User user : zu7Var.c2.values()) {
                        if (hashSet.contains(Long.valueOf(user.id))) {
                            arrayList.add(Long.valueOf(user.id));
                        }
                    }
                    yu7Var.a(arrayList);
                    zu7Var.dismiss();
                    return;
                }
                return;
            default:
                zu7Var.X1.clear();
                zu7Var.S1.d.b(true);
                zu7Var.W0(true, false);
                return;
        }
    }
}
