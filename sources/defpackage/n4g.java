package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class n4g implements m4g {
    public final ArrayList a;

    public n4g(Context context, g4g g4gVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        g4gVar.getClass();
        arrayList.add(new x4g(context, g4gVar));
    }

    @Override
    public final void a(ty tyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((m4g) obj).a(tyVar);
        }
    }
}
