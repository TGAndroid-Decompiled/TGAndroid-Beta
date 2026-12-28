package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class q5i implements a6i {
    public final ArrayList a;

    public q5i(Context context, j5i j5iVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        j5iVar.getClass();
        arrayList.add(new s6i(context, j5iVar));
    }

    @Override
    public final void a(cz czVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((a6i) obj).a(czVar);
        }
    }
}
