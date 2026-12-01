package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class rof implements qof {
    public final ArrayList a;

    public rof(Context context, kof kofVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        kofVar.getClass();
        arrayList.add(new bpf(context, kofVar));
    }

    @Override
    public final void a(px pxVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((qof) obj).a(pxVar);
        }
    }
}
