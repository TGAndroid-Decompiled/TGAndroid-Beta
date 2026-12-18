package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class otf implements ytf {
    public final ArrayList a;

    public otf(Context context, htf htfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        htfVar.getClass();
        arrayList.add(new ruf(context, htfVar));
    }

    @Override
    public final void a(ty tyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ytf) obj).a(tyVar);
        }
    }
}
