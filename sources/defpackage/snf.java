package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class snf implements rnf {
    public final ArrayList a;

    public snf(Context context, lnf lnfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        lnfVar.getClass();
        arrayList.add(new cof(context, lnfVar));
    }

    @Override
    public final void a(qx qxVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((rnf) obj).a(qxVar);
        }
    }
}
