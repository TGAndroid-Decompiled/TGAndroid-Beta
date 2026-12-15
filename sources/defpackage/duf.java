package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class duf implements cuf {
    public final ArrayList a;

    public duf(Context context, wtf wtfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        wtfVar.getClass();
        arrayList.add(new nuf(context, wtfVar));
    }

    @Override
    public final void a(oy oyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((cuf) obj).a(oyVar);
        }
    }
}
