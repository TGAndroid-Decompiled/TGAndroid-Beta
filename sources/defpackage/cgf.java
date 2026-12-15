package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class cgf implements vff {
    public final ArrayList a;

    public cgf(Context context, qff qffVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        qffVar.getClass();
        arrayList.add(new zgf(context, qffVar));
    }

    @Override
    public final void a(bza bzaVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((vff) obj).a(bzaVar);
        }
    }
}
