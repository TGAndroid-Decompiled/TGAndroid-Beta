package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class ebf implements waf {
    public final ArrayList a;

    public ebf(Context context, saf safVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        safVar.getClass();
        arrayList.add(new bcf(context, safVar));
    }

    @Override
    public final void a(pob pobVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((waf) obj).a(pobVar);
        }
    }
}
