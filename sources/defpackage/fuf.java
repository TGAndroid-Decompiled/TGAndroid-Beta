package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class fuf implements euf {
    public final ArrayList a;

    public fuf(Context context, ytf ytfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        ytfVar.getClass();
        arrayList.add(new puf(context, ytfVar));
    }

    @Override
    public final void a(oy oyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((euf) obj).a(oyVar);
        }
    }
}
