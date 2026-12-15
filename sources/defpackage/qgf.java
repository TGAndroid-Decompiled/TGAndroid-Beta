package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class qgf implements jgf {
    public final ArrayList a;

    public qgf(Context context, egf egfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        egfVar.getClass();
        arrayList.add(new nhf(context, egfVar));
    }

    @Override
    public final void a(ugc ugcVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((jgf) obj).a(ugcVar);
        }
    }
}
