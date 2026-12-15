package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class mgf implements fgf {
    public final ArrayList a;

    public mgf(Context context, agf agfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        agfVar.getClass();
        arrayList.add(new jhf(context, agfVar));
    }

    @Override
    public final void a(qgc qgcVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((fgf) obj).a(qgcVar);
        }
    }
}
