package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class ijf implements sjf {
    public final ArrayList a;

    public ijf(Context context, bjf bjfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        bjfVar.getClass();
        arrayList.add(new kkf(context, bjfVar));
    }

    @Override
    public final void a(oy oyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((sjf) obj).a(oyVar);
        }
    }
}
