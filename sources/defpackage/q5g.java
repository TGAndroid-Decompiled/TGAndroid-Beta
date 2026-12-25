package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class q5g implements p5g {
    public final ArrayList a;

    public q5g(Context context, j5g j5gVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        j5gVar.getClass();
        arrayList.add(new a6g(context, j5gVar));
    }

    @Override
    public final void a(tz tzVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((p5g) obj).a(tzVar);
        }
    }
}
