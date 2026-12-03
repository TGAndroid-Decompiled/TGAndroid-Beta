package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class i92 implements t42 {
    public final x22 a;
    public final k92 b;

    public i92(k92 k92Var, x22 x22Var) {
        this.b = k92Var;
        this.a = x22Var;
    }

    @Override
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        String str2;
        xn9 xn9Var = this.b.K;
        if (!arrayList.isEmpty()) {
            xn9Var.e2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            u87 u87Var = (u87) arrayList3.get(0);
            xn9Var.getClass();
            if (u87Var != null && u87Var.F0() != null) {
                TLRPC.Document F0 = u87Var.F0();
                TLRPC.Message message = u87Var.k;
                if (message != null) {
                    str2 = message.attachPath;
                } else {
                    str2 = null;
                }
                xn9Var.f2(F0, str2);
            }
        }
        this.a.W(true);
    }

    @Override
    public final void z() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.b.d.k1.startActivityForResult(intent, 21);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void T() {
    }

    @Override
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
    }
}
