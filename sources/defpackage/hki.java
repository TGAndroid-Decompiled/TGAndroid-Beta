package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class hki implements gki {
    public final ArrayList a;

    public hki(Context context, aki akiVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        akiVar.getClass();
        arrayList.add(new rki(context, akiVar));
    }

    @Override
    public final void a(cz czVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((gki) obj).a(czVar);
        }
    }
}
