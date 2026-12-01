package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class bbf implements taf {
    public final ArrayList a;

    public bbf(Context context, paf pafVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        pafVar.getClass();
        arrayList.add(new ybf(context, pafVar));
    }

    @Override
    public final void a(mob mobVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((taf) obj).a(mobVar);
        }
    }
}
