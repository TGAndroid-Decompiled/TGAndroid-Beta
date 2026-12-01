package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class tdf implements cef {
    public final ArrayList a;

    public tdf(Context context, mdf mdfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        mdfVar.getClass();
        arrayList.add(new vef(context, mdfVar));
    }

    @Override
    public final void a(px pxVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((cef) obj).a(pxVar);
        }
    }
}
