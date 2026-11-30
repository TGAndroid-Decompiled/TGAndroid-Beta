package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class k8f implements c8f {
    public final ArrayList a;

    public k8f(Context context, y7f y7fVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        y7fVar.getClass();
        arrayList.add(new h9f(context, y7fVar));
    }

    @Override
    public final void a(qkc qkcVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((c8f) obj).a(qkcVar);
        }
    }
}
