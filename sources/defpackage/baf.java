package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class baf implements saf {
    public final ArrayList a;

    public baf(Context context, j9f j9fVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        j9fVar.getClass();
        arrayList.add(new wbf(context, j9fVar));
    }

    @Override
    public final void a(jy jyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((saf) obj).a(jyVar);
        }
    }
}
