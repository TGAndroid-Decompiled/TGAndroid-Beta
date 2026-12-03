package defpackage;

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class q0d implements pn3, nd {
    public final s0d a;

    public q0d(s0d s0dVar) {
        this.a = s0dVar;
    }

    @Override
    public final void a(bm6 bm6Var, ArrayList arrayList) {
        s0d s0dVar = this.a;
        ArrayList arrayList2 = s0dVar.s;
        if (!s0dVar.r) {
            arrayList2.clear();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                qn3 qn3Var = (qn3) obj;
                TLObject tLObject = qn3Var.a;
                if ((tLObject instanceof TLRPC.User) && s0d.e0((TLRPC.User) tLObject)) {
                    arrayList2.add((TLRPC.User) qn3Var.a);
                }
            }
            wa waVar = s0dVar.a;
            if (waVar != null) {
                waVar.g3.O(true);
            }
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        s0d s0dVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            s0dVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
