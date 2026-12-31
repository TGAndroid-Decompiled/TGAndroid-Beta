package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class vgi implements fhi {
    public final ArrayList a;

    public vgi(Context context, pgi pgiVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        pgiVar.getClass();
        arrayList.add(new yhi(context, pgiVar));
    }

    @Override
    public final void a(yy yyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((fhi) obj).a(yyVar);
        }
    }
}
