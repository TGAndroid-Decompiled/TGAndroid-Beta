package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class uif implements ejf {
    public final ArrayList a;

    public uif(Context context, nif nifVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        nifVar.getClass();
        arrayList.add(new wjf(context, nifVar));
    }

    @Override
    public final void a(oy oyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ejf) obj).a(oyVar);
        }
    }
}
