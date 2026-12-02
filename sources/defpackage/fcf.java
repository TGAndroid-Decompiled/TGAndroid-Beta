package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class fcf implements xbf {
    public final ArrayList a;

    public fcf(Context context, tbf tbfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        tbfVar.getClass();
        arrayList.add(new cdf(context, tbfVar));
    }

    @Override
    public final void a(qib qibVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((xbf) obj).a(qibVar);
        }
    }
}
