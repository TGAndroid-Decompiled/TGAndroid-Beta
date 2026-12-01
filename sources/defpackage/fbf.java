package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class fbf implements xaf {
    public final ArrayList a;

    public fbf(Context context, taf tafVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        tafVar.getClass();
        arrayList.add(new ccf(context, tafVar));
    }

    @Override
    public final void a(qob qobVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((xaf) obj).a(qobVar);
        }
    }
}
