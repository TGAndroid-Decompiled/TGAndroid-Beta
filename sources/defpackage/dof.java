package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class dof implements tof {
    public final ArrayList a;

    public dof(Context context, lnf lnfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        lnfVar.getClass();
        arrayList.add(new xpf(context, lnfVar));
    }

    @Override
    public final void a(tz tzVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((tof) obj).a(tzVar);
        }
    }
}
