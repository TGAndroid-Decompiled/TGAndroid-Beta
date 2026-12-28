package defpackage;

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
public final class qrf implements re, vo3 {
    public final wrf a;

    public qrf(wrf wrfVar) {
        this.a = wrfVar;
    }

    @Override
    public final void a(xo6 xo6Var, ArrayList arrayList) {
        wrf wrfVar = this.a;
        ArrayList arrayList2 = wrfVar.s;
        if (!wrfVar.r) {
            arrayList2.clear();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                wo3 wo3Var = (wo3) obj;
                TLObject tLObject = wo3Var.a;
                if ((tLObject instanceof qzc) && wrf.m0((qzc) tLObject)) {
                    arrayList2.add((qzc) wo3Var.a);
                }
            }
            xa xaVar = wrfVar.a;
            if (xaVar != null) {
                xaVar.j3.O(true);
            }
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        wrf wrfVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            wrfVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
