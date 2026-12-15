package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class pcf implements fdf {
    public final ArrayList a;

    public pcf(Context context, xbf xbfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        xbfVar.getClass();
        arrayList.add(new jef(context, xbfVar));
    }

    @Override
    public final void a(oy oyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((fdf) obj).a(oyVar);
        }
    }
}
