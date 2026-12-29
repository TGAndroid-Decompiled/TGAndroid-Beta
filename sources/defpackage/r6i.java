package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class r6i implements j6i {
    public final ArrayList a;

    public r6i(Context context, e6i e6iVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        e6iVar.getClass();
        arrayList.add(new o7i(context, e6iVar));
    }

    @Override
    public final void a(ul9 ul9Var) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((j6i) obj).a(ul9Var);
        }
    }
}
