package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class bzh implements rzh {
    public final ArrayList a;

    public bzh(Context context, iyh iyhVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        iyhVar.getClass();
        arrayList.add(new v0i(context, iyhVar));
    }

    @Override
    public final void a(cz czVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((rzh) obj).a(czVar);
        }
    }
}
