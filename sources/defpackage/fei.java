package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class fei implements xdi {
    public final ArrayList a;

    public fei(Context context, sdi sdiVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        sdiVar.getClass();
        arrayList.add(new bfi(context, sdiVar));
    }

    @Override
    public final void a(mqg mqgVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((xdi) obj).a(mqgVar);
        }
    }
}
