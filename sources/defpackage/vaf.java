package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class vaf implements lbf {
    public final ArrayList a;

    public vaf(Context context, daf dafVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        dafVar.getClass();
        arrayList.add(new pcf(context, dafVar));
    }

    @Override
    public final void a(oy oyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((lbf) obj).a(oyVar);
        }
    }
}
