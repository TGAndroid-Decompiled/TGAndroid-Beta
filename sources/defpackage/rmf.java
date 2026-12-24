package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class rmf implements bnf {
    public final ArrayList a;

    public rmf(Context context, kmf kmfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        kmfVar.getClass();
        arrayList.add(new tnf(context, kmfVar));
    }

    @Override
    public final void a(oy oyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((bnf) obj).a(oyVar);
        }
    }
}
