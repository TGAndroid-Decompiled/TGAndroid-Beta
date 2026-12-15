package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class ejf implements ojf {
    public final ArrayList a;

    public ejf(Context context, xif xifVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        xifVar.getClass();
        arrayList.add(new gkf(context, xifVar));
    }

    @Override
    public final void a(oy oyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ojf) obj).a(oyVar);
        }
    }
}
