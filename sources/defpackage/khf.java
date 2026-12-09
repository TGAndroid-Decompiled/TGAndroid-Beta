package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class khf implements uhf {
    public final ArrayList a;

    public khf(Context context, dhf dhfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        dhfVar.getClass();
        arrayList.add(new mif(context, dhfVar));
    }

    @Override
    public final void a(oy oyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((uhf) obj).a(oyVar);
        }
    }
}
