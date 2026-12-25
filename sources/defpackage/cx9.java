package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class cx9 implements u62 {
    public final y42 a;
    public final kx9 b;

    public cx9(kx9 kx9Var, y42 y42Var) {
        this.b = kx9Var;
        this.a = y42Var;
    }

    @Override
    public final void E() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.b.startActivityForResult(intent, 21);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        String str2;
        boolean isEmpty = arrayList.isEmpty();
        kx9 kx9Var = this.b;
        if (!isEmpty) {
            kx9Var.T.g2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            az9 az9Var = kx9Var.T;
            qh7 qh7Var = (qh7) arrayList3.get(0);
            az9Var.getClass();
            if (qh7Var != null && qh7Var.I0() != null) {
                TLRPC.Document I0 = qh7Var.I0();
                TLRPC.Message message = qh7Var.k;
                if (message != null) {
                    str2 = message.attachPath;
                } else {
                    str2 = null;
                }
                az9Var.h2(I0, str2);
            }
        }
        this.a.V(true);
    }

    @Override
    public final void Y() {
    }

    @Override
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
    }
}
