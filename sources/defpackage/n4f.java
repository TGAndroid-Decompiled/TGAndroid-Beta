package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class n4f implements d5f {
    public final ArrayList a;

    public n4f(Context context, v3f v3fVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        v3fVar.getClass();
        arrayList.add(new h6f(context, v3fVar));
    }

    @Override
    public final void a(qx qxVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((d5f) obj).a(qxVar);
        }
    }
}
