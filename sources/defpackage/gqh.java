package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class gqh implements eqh {
    public final ArrayList a;

    public gqh(Context context, yph yphVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        yphVar.getClass();
        arrayList.add(new qqh(context, yphVar));
    }

    @Override
    public final void a(rz rzVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((eqh) obj).a(rzVar);
        }
    }
}
