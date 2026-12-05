package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class tdf implements mdf {
    public final ArrayList a;

    public tdf(Context context, hdf hdfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        hdfVar.getClass();
        arrayList.add(new qef(context, hdfVar));
    }

    @Override
    public final void a(dkb dkbVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((mdf) obj).a(dkbVar);
        }
    }
}
