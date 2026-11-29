package defpackage;

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class pxc implements ym3, fe {
    public final rxc a;

    public pxc(rxc rxcVar) {
        this.a = rxcVar;
    }

    @Override
    public final void a(zj6 zj6Var, ArrayList arrayList) {
        rxc rxcVar = this.a;
        ArrayList arrayList2 = rxcVar.s;
        if (!rxcVar.r) {
            arrayList2.clear();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                zm3 zm3Var = (zm3) obj;
                TLObject tLObject = zm3Var.a;
                if ((tLObject instanceof TLRPC.User) && rxc.e0((TLRPC.User) tLObject)) {
                    arrayList2.add((TLRPC.User) zm3Var.a);
                }
            }
            wa waVar = rxcVar.a;
            if (waVar != null) {
                waVar.g3.O(true);
            }
        }
    }

    @Override
    public final void v(ie ieVar, int i) {
        rxc rxcVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            rxcVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
