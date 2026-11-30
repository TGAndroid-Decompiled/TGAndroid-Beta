package defpackage;

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qyc implements dm3, fd {
    public final syc a;

    public qyc(syc sycVar) {
        this.a = sycVar;
    }

    @Override
    public final void a(ik6 ik6Var, ArrayList arrayList) {
        syc sycVar = this.a;
        ArrayList arrayList2 = sycVar.s;
        if (!sycVar.r) {
            arrayList2.clear();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                em3 em3Var = (em3) obj;
                TLObject tLObject = em3Var.a;
                if ((tLObject instanceof TLRPC.User) && syc.d0((TLRPC.User) tLObject)) {
                    arrayList2.add((TLRPC.User) em3Var.a);
                }
            }
            wa waVar = sycVar.a;
            if (waVar != null) {
                waVar.g3.O(true);
            }
        }
    }

    @Override
    public final void u(id idVar, int i) {
        syc sycVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            sycVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
