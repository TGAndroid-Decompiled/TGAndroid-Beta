package defpackage;

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class lfd implements yq3, wd {
    public final nfd a;

    public lfd(nfd nfdVar) {
        this.a = nfdVar;
    }

    @Override
    public final void a(cu6 cu6Var, ArrayList arrayList) {
        nfd nfdVar = this.a;
        ArrayList arrayList2 = nfdVar.s;
        if (!nfdVar.r) {
            arrayList2.clear();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                zq3 zq3Var = (zq3) obj;
                TLObject tLObject = zq3Var.a;
                if ((tLObject instanceof TLRPC.User) && nfd.l0((TLRPC.User) tLObject)) {
                    arrayList2.add((TLRPC.User) zq3Var.a);
                }
            }
            za zaVar = nfdVar.a;
            if (zaVar != null) {
                zaVar.k3.O(true);
            }
        }
    }

    @Override
    public final void p(ee eeVar, int i) {
        nfd nfdVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            nfdVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
