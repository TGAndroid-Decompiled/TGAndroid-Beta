package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class e7f implements u7f {
    public final ArrayList a;

    public e7f(Context context, m6f m6fVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        m6fVar.getClass();
        arrayList.add(new y8f(context, m6fVar));
    }

    @Override
    public final void a(px pxVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((u7f) obj).a(pxVar);
        }
    }
}
