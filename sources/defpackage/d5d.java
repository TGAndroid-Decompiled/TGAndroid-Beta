package defpackage;

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class d5d implements jo3, vd {
    public final f5d a;

    public d5d(f5d f5dVar) {
        this.a = f5dVar;
    }

    @Override
    public final void a(wo6 wo6Var, ArrayList arrayList) {
        f5d f5dVar = this.a;
        ArrayList arrayList2 = f5dVar.s;
        if (!f5dVar.r) {
            arrayList2.clear();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ko3 ko3Var = (ko3) obj;
                TLObject tLObject = ko3Var.a;
                if ((tLObject instanceof TLRPC.User) && f5d.f0((TLRPC.User) tLObject)) {
                    arrayList2.add((TLRPC.User) ko3Var.a);
                }
            }
            za zaVar = f5dVar.a;
            if (zaVar != null) {
                zaVar.h3.O(true);
            }
        }
    }

    @Override
    public final void o(de deVar, int i) {
        f5d f5dVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            f5dVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
