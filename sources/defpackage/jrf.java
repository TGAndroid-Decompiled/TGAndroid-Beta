package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class jrf implements irf {
    public final ArrayList a;

    public jrf(Context context, crf crfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        crfVar.getClass();
        arrayList.add(new trf(context, crfVar));
    }

    @Override
    public final void a(ey eyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((irf) obj).a(eyVar);
        }
    }
}
