package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class isf implements hsf {
    public final ArrayList a;

    public isf(Context context, bsf bsfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        bsfVar.getClass();
        arrayList.add(new ssf(context, bsfVar));
    }

    @Override
    public final void a(oy oyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((hsf) obj).a(oyVar);
        }
    }
}
