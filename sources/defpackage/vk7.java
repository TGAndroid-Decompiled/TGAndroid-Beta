package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class vk7 implements View.OnClickListener {
    public final byte a;
    public final bl7 b;

    public vk7(bl7 bl7Var, byte b) {
        this.a = b;
        this.b = bl7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        bl7 bl7Var = this.b;
        switch (b) {
            case 0:
                al7 al7Var = bl7Var.l2;
                HashSet hashSet = bl7Var.Y1;
                if (hashSet.size() != 0 && al7Var != null) {
                    ArrayList arrayList = new ArrayList();
                    for (TLRPC.User user : bl7Var.d2.values()) {
                        if (hashSet.contains(Long.valueOf(user.id))) {
                            arrayList.add(Long.valueOf(user.id));
                        }
                    }
                    al7Var.a(arrayList);
                    bl7Var.dismiss();
                    return;
                }
                return;
            default:
                bl7Var.Y1.clear();
                bl7Var.T1.d.b(true);
                bl7Var.c1(true, false);
                return;
        }
    }
}
