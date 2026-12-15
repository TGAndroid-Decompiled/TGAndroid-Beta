package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class huf implements guf {
    public final ArrayList a;

    public huf(Context context, auf aufVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        aufVar.getClass();
        arrayList.add(new ruf(context, aufVar));
    }

    @Override
    public final void a(oy oyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((guf) obj).a(oyVar);
        }
    }
}
