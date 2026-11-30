package defpackage;

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fxc implements bm3, ed {
    public final hxc a;

    public fxc(hxc hxcVar) {
        this.a = hxcVar;
    }

    @Override
    public final void a(ej6 ej6Var, ArrayList arrayList) {
        hxc hxcVar = this.a;
        ArrayList arrayList2 = hxcVar.s;
        if (!hxcVar.r) {
            arrayList2.clear();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                cm3 cm3Var = (cm3) obj;
                TLObject tLObject = cm3Var.a;
                if ((tLObject instanceof TLRPC.User) && hxc.c0((TLRPC.User) tLObject)) {
                    arrayList2.add((TLRPC.User) cm3Var.a);
                }
            }
            va vaVar = hxcVar.a;
            if (vaVar != null) {
                vaVar.g3.O(true);
            }
        }
    }

    @Override
    public final void w(hd hdVar, int i) {
        hxc hxcVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            hxcVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
