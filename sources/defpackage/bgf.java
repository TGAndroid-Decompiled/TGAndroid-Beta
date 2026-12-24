package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class bgf implements rgf {
    public final ArrayList a;

    public bgf(Context context, jff jffVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        jffVar.getClass();
        arrayList.add(new vhf(context, jffVar));
    }

    @Override
    public final void a(oy oyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((rgf) obj).a(oyVar);
        }
    }
}
