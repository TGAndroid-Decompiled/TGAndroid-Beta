package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class h8f implements y8f {
    public final ArrayList a;

    public h8f(Context context, p7f p7fVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        p7fVar.getClass();
        arrayList.add(new caf(context, p7fVar));
    }

    @Override
    public final void a(dy dyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((y8f) obj).a(dyVar);
        }
    }
}
