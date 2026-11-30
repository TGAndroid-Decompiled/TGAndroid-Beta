package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class caf implements u9f {
    public final ArrayList a;

    public caf(Context context, q9f q9fVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        q9fVar.getClass();
        arrayList.add(new zaf(context, q9fVar));
    }

    @Override
    public final void a(ylc ylcVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((u9f) obj).a(ylcVar);
        }
    }
}
