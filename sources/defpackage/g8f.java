package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class g8f implements x8f {
    public final ArrayList a;

    public g8f(Context context, o7f o7fVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        o7fVar.getClass();
        arrayList.add(new baf(context, o7fVar));
    }

    @Override
    public final void a(ey eyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((x8f) obj).a(eyVar);
        }
    }
}
