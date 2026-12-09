package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class q92 implements b52 {
    public final f32 a;
    public final s92 b;

    public q92(s92 s92Var, f32 f32Var) {
        this.b = s92Var;
        this.a = f32Var;
    }

    @Override
    public final void A() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.b.d.k1.startActivityForResult(intent, 21);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        String str2;
        jq9 jq9Var = this.b.K;
        if (!arrayList.isEmpty()) {
            jq9Var.e2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            pa7 pa7Var = (pa7) arrayList3.get(0);
            jq9Var.getClass();
            if (pa7Var != null && pa7Var.F0() != null) {
                TLRPC.Document F0 = pa7Var.F0();
                TLRPC.Message message = pa7Var.k;
                if (message != null) {
                    str2 = message.attachPath;
                } else {
                    str2 = null;
                }
                jq9Var.f2(F0, str2);
            }
        }
        this.a.W(true);
    }

    @Override
    public final void T() {
    }

    @Override
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
    }
}
