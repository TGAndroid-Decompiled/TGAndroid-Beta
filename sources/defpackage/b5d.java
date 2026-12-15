package defpackage;

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class b5d implements jo3, vd {
    public final d5d a;

    public b5d(d5d d5dVar) {
        this.a = d5dVar;
    }

    @Override
    public final void a(uo6 uo6Var, ArrayList arrayList) {
        d5d d5dVar = this.a;
        ArrayList arrayList2 = d5dVar.s;
        if (!d5dVar.r) {
            arrayList2.clear();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ko3 ko3Var = (ko3) obj;
                TLObject tLObject = ko3Var.a;
                if ((tLObject instanceof TLRPC.User) && d5d.f0((TLRPC.User) tLObject)) {
                    arrayList2.add((TLRPC.User) ko3Var.a);
                }
            }
            za zaVar = d5dVar.a;
            if (zaVar != null) {
                zaVar.h3.O(true);
            }
        }
    }

    @Override
    public final void o(de deVar, int i) {
        d5d d5dVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            d5dVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
