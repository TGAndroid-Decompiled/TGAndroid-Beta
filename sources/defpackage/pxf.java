package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class pxf implements oxf {
    public final ArrayList a;

    public pxf(Context context, ixf ixfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        ixfVar.getClass();
        arrayList.add(new zxf(context, ixfVar));
    }

    @Override
    public final void a(oy oyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((oxf) obj).a(oyVar);
        }
    }
}
