package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class lgf implements vgf {
    public final ArrayList a;

    public lgf(Context context, egf egfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        egfVar.getClass();
        arrayList.add(new nhf(context, egfVar));
    }

    @Override
    public final void a(ey eyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((vgf) obj).a(eyVar);
        }
    }
}
