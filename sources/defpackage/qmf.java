package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class qmf implements anf {
    public final ArrayList a;

    public qmf(Context context, jmf jmfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        jmfVar.getClass();
        arrayList.add(new snf(context, jmfVar));
    }

    @Override
    public final void a(oy oyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((anf) obj).a(oyVar);
        }
    }
}
