package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class bwf implements lwf {
    public final ArrayList a;

    public bwf(Context context, uvf uvfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        uvfVar.getClass();
        arrayList.add(new exf(context, uvfVar));
    }

    @Override
    public final void a(tz tzVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((lwf) obj).a(tzVar);
        }
    }
}
