package defpackage;

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class k2d implements un3, td {
    public final m2d a;

    public k2d(m2d m2dVar) {
        this.a = m2dVar;
    }

    @Override
    public final void a(qm6 qm6Var, ArrayList arrayList) {
        m2d m2dVar = this.a;
        ArrayList arrayList2 = m2dVar.s;
        if (!m2dVar.r) {
            arrayList2.clear();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                vn3 vn3Var = (vn3) obj;
                TLObject tLObject = vn3Var.a;
                if ((tLObject instanceof TLRPC.User) && m2d.e0((TLRPC.User) tLObject)) {
                    arrayList2.add((TLRPC.User) vn3Var.a);
                }
            }
            ya yaVar = m2dVar.a;
            if (yaVar != null) {
                yaVar.h3.O(true);
            }
        }
    }

    @Override
    public final void r(wd wdVar, int i) {
        m2d m2dVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            m2dVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
