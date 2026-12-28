package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class ngi implements mgi {
    public final ArrayList a;

    public ngi(Context context, ggi ggiVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        ggiVar.getClass();
        arrayList.add(new xgi(context, ggiVar));
    }

    @Override
    public final void a(cz czVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((mgi) obj).a(czVar);
        }
    }
}
