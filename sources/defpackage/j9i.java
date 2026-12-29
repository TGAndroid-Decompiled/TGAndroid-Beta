package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class j9i implements t9i {
    public final ArrayList a;

    public j9i(Context context, c9i c9iVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        c9iVar.getClass();
        arrayList.add(new lai(context, c9iVar));
    }

    @Override
    public final void a(cz czVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((t9i) obj).a(czVar);
        }
    }
}
