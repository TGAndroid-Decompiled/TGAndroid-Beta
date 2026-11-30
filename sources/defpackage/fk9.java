package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class fk9 implements p32 {
    public final s12 a;
    public final nk9 b;

    public fk9(nk9 nk9Var, s12 s12Var) {
        this.b = nk9Var;
        this.a = s12Var;
    }

    @Override
    public final void k(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        String str2;
        boolean isEmpty = arrayList.isEmpty();
        nk9 nk9Var = this.b;
        if (!isEmpty) {
            nk9Var.Q.a2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            em9 em9Var = nk9Var.Q;
            a77 a77Var = (a77) arrayList3.get(0);
            em9Var.getClass();
            if (a77Var != null && a77Var.F0() != null) {
                TLRPC.Document F0 = a77Var.F0();
                TLRPC.Message message = a77Var.k;
                if (message != null) {
                    str2 = message.attachPath;
                } else {
                    str2 = null;
                }
                em9Var.b2(F0, str2);
            }
        }
        this.a.a(true);
    }

    @Override
    public final void y() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.b.startActivityForResult(intent, 21);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void R() {
    }

    @Override
    public final void m(ArrayList arrayList, boolean z, int i, long j) {
    }
}
