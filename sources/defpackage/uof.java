package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class uof implements tof {
    public final ArrayList a;

    public uof(Context context, nof nofVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        nofVar.getClass();
        arrayList.add(new epf(context, nofVar));
    }

    @Override
    public final void a(px pxVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((tof) obj).a(pxVar);
        }
    }
}
