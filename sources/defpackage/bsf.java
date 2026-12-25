package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class bsf implements trf {
    public final ArrayList a;

    public bsf(Context context, orf orfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        orfVar.getClass();
        arrayList.add(new xsf(context, orfVar));
    }

    @Override
    public final void a(t7b t7bVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((trf) obj).a(t7bVar);
        }
    }
}
