package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class bbf implements lbf {
    public final ArrayList a;

    public bbf(Context context, vaf vafVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        vafVar.getClass();
        arrayList.add(new ecf(context, vafVar));
    }

    @Override
    public final void a(qx qxVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((lbf) obj).a(qxVar);
        }
    }
}
