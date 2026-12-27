package defpackage;

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class i1f implements wr3, ve {
    public final k1f a;

    public i1f(k1f k1fVar) {
        this.a = k1fVar;
    }

    @Override
    public final void a(fv6 fv6Var, ArrayList arrayList) {
        k1f k1fVar = this.a;
        ArrayList arrayList2 = k1fVar.s;
        if (!k1fVar.r) {
            arrayList2.clear();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                xr3 xr3Var = (xr3) obj;
                TLObject tLObject = xr3Var.a;
                if ((tLObject instanceof TLRPC.User) && k1f.m0((TLRPC.User) tLObject)) {
                    arrayList2.add((TLRPC.User) xr3Var.a);
                }
            }
            za zaVar = k1fVar.a;
            if (zaVar != null) {
                zaVar.j3.O(true);
            }
        }
    }

    @Override
    public final void o(df dfVar, int i) {
        k1f k1fVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            k1fVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
