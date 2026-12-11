package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class maf implements dbf {
    public final ArrayList a;

    public maf(Context context, u9f u9fVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        u9fVar.getClass();
        arrayList.add(new hcf(context, u9fVar));
    }

    @Override
    public final void a(ny nyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((dbf) obj).a(nyVar);
        }
    }
}
