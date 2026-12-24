package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class cgf implements sgf {
    public final ArrayList a;

    public cgf(Context context, kff kffVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        kffVar.getClass();
        arrayList.add(new whf(context, kffVar));
    }

    @Override
    public final void a(oy oyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((sgf) obj).a(oyVar);
        }
    }
}
