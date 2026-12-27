package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class s8h implements i9h {
    public final ArrayList a;

    public s8h(Context context, b8h b8hVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        b8hVar.getClass();
        arrayList.add(new nah(context, b8hVar));
    }

    @Override
    public final void a(rz rzVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((i9h) obj).a(rzVar);
        }
    }
}
