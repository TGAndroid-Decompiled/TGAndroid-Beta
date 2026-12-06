package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class prf implements orf {
    public final ArrayList a;

    public prf(Context context, irf irfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        irfVar.getClass();
        arrayList.add(new zrf(context, irfVar));
    }

    @Override
    public final void a(jy jyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((orf) obj).a(jyVar);
        }
    }
}
