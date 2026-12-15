package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class gjf implements qjf {
    public final ArrayList a;

    public gjf(Context context, zif zifVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        zifVar.getClass();
        arrayList.add(new ikf(context, zifVar));
    }

    @Override
    public final void a(oy oyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((qjf) obj).a(oyVar);
        }
    }
}
