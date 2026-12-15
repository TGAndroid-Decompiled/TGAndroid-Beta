package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class ttf implements stf {
    public final ArrayList a;

    public ttf(Context context, mtf mtfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        mtfVar.getClass();
        arrayList.add(new duf(context, mtfVar));
    }

    @Override
    public final void a(oy oyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((stf) obj).a(oyVar);
        }
    }
}
