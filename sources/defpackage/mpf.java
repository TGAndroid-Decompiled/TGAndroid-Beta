package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class mpf implements cqf {
    public final ArrayList a;

    public mpf(Context context, uof uofVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        uofVar.getClass();
        arrayList.add(new grf(context, uofVar));
    }

    @Override
    public final void a(tz tzVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((cqf) obj).a(tzVar);
        }
    }
}
