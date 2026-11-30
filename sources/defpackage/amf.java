package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class amf implements zlf {
    public final ArrayList a;

    public amf(Context context, tlf tlfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        tlfVar.getClass();
        arrayList.add(new kmf(context, tlfVar));
    }

    @Override
    public final void a(qx qxVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((zlf) obj).a(qxVar);
        }
    }
}
