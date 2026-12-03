package defpackage;

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class p0d implements on3, md {
    public final r0d a;

    public p0d(r0d r0dVar) {
        this.a = r0dVar;
    }

    @Override
    public final void a(zl6 zl6Var, ArrayList arrayList) {
        r0d r0dVar = this.a;
        ArrayList arrayList2 = r0dVar.s;
        if (!r0dVar.r) {
            arrayList2.clear();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                pn3 pn3Var = (pn3) obj;
                TLObject tLObject = pn3Var.a;
                if ((tLObject instanceof TLRPC.User) && r0d.e0((TLRPC.User) tLObject)) {
                    arrayList2.add((TLRPC.User) pn3Var.a);
                }
            }
            wa waVar = r0dVar.a;
            if (waVar != null) {
                waVar.g3.O(true);
            }
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
        r0d r0dVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            r0dVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}
