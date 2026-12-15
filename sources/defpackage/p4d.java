package defpackage;

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class p4d implements jo3, vd {
    public final r4d a;

    public p4d(r4d r4dVar) {
        this.a = r4dVar;
    }

    @Override
    public final void a(ro6 ro6Var, ArrayList arrayList) {
        r4d r4dVar = this.a;
        ArrayList arrayList2 = r4dVar.s;
        if (!r4dVar.r) {
            arrayList2.clear();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ko3 ko3Var = (ko3) obj;
                TLObject tLObject = ko3Var.a;
                if ((tLObject instanceof TLRPC.User) && r4d.f0((TLRPC.User) tLObject)) {
                    arrayList2.add((TLRPC.User) ko3Var.a);
                }
            }
            za zaVar = r4dVar.a;
            if (zaVar != null) {
                zaVar.h3.O(true);
            }
        }
    }

    @Override
    public final void o(de deVar, int i) {
        r4d r4dVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            r4dVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
