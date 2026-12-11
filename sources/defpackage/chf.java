package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class chf implements mhf {
    public final ArrayList a;

    public chf(Context context, vgf vgfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        vgfVar.getClass();
        arrayList.add(new eif(context, vgfVar));
    }

    @Override
    public final void a(ny nyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((mhf) obj).a(nyVar);
        }
    }
}
