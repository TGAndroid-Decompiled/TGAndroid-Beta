package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class rgf implements bhf {
    public final ArrayList a;

    public rgf(Context context, kgf kgfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        kgfVar.getClass();
        arrayList.add(new thf(context, kgfVar));
    }

    @Override
    public final void a(jy jyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((bhf) obj).a(jyVar);
        }
    }
}
