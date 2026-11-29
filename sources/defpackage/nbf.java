package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class nbf implements xbf {
    public final ArrayList a;

    public nbf(Context context, hbf hbfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        hbfVar.getClass();
        arrayList.add(new qcf(context, hbfVar));
    }

    @Override
    public final void a(ry ryVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((xbf) obj).a(ryVar);
        }
    }
}
