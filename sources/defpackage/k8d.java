package defpackage;

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class k8d implements ko3, vd {
    public final m8d a;

    public k8d(m8d m8dVar) {
        this.a = m8dVar;
    }

    @Override
    public final void a(kp6 kp6Var, ArrayList arrayList) {
        m8d m8dVar = this.a;
        ArrayList arrayList2 = m8dVar.s;
        if (!m8dVar.r) {
            arrayList2.clear();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                lo3 lo3Var = (lo3) obj;
                TLObject tLObject = lo3Var.a;
                if ((tLObject instanceof TLRPC.User) && m8d.e0((TLRPC.User) tLObject)) {
                    arrayList2.add((TLRPC.User) lo3Var.a);
                }
            }
            za zaVar = m8dVar.a;
            if (zaVar != null) {
                zaVar.g3.O(true);
            }
        }
    }

    @Override
    public final void u(de deVar, int i) {
        m8d m8dVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            m8dVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
