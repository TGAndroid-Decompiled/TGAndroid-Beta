package defpackage;

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class d2d implements on3, nd {
    public final f2d a;

    public d2d(f2d f2dVar) {
        this.a = f2dVar;
    }

    @Override
    public final void a(lm6 lm6Var, ArrayList arrayList) {
        f2d f2dVar = this.a;
        ArrayList arrayList2 = f2dVar.s;
        if (!f2dVar.r) {
            arrayList2.clear();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                pn3 pn3Var = (pn3) obj;
                TLObject tLObject = pn3Var.a;
                if ((tLObject instanceof TLRPC.User) && f2d.e0((TLRPC.User) tLObject)) {
                    arrayList2.add((TLRPC.User) pn3Var.a);
                }
            }
            wa waVar = f2dVar.a;
            if (waVar != null) {
                waVar.g3.O(true);
            }
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        f2d f2dVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            f2dVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}
