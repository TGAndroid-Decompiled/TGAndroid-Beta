package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class upf implements tpf {
    public final ArrayList a;

    public upf(Context context, npf npfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        npfVar.getClass();
        arrayList.add(new eqf(context, npfVar));
    }

    @Override
    public final void a(ey eyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((tpf) obj).a(eyVar);
        }
    }
}
