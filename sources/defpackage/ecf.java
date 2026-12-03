package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class ecf implements wbf {
    public final ArrayList a;

    public ecf(Context context, sbf sbfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        sbfVar.getClass();
        arrayList.add(new bdf(context, sbfVar));
    }

    @Override
    public final void a(qib qibVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((wbf) obj).a(qibVar);
        }
    }
}
