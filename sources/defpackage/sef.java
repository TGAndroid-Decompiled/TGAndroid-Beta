package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class sef implements lef {
    public final ArrayList a;

    public sef(Context context, gef gefVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        gefVar.getClass();
        arrayList.add(new pff(context, gefVar));
    }

    @Override
    public final void a(vec vecVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((lef) obj).a(vecVar);
        }
    }
}
