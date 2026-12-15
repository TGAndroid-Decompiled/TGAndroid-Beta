package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class rcf implements hdf {
    public final ArrayList a;

    public rcf(Context context, zbf zbfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        zbfVar.getClass();
        arrayList.add(new lef(context, zbfVar));
    }

    @Override
    public final void a(oy oyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((hdf) obj).a(oyVar);
        }
    }
}
