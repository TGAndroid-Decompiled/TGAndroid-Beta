package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class qch implements ich {
    public final ArrayList a;

    public qch(Context context, dch dchVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        dchVar.getClass();
        arrayList.add(new mdh(context, dchVar));
    }

    @Override
    public final void a(l8b l8bVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ich) obj).a(l8bVar);
        }
    }
}
