package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class hfh implements rfh {
    public final ArrayList a;

    public hfh(Context context, afh afhVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        afhVar.getClass();
        arrayList.add(new kgh(context, afhVar));
    }

    @Override
    public final void a(rz rzVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((rfh) obj).a(rzVar);
        }
    }
}
