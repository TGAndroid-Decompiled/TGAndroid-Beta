package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class ogf implements hgf {
    public final ArrayList a;

    public ogf(Context context, cgf cgfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        cgfVar.getClass();
        arrayList.add(new lhf(context, cgfVar));
    }

    @Override
    public final void a(sgc sgcVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((hgf) obj).a(sgcVar);
        }
    }
}
