package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class ucf implements ddf {
    public final ArrayList a;

    public ucf(Context context, ncf ncfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        ncfVar.getClass();
        arrayList.add(new wdf(context, ncfVar));
    }

    @Override
    public final void a(qx qxVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ddf) obj).a(qxVar);
        }
    }
}
