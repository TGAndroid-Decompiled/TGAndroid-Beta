package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class sri implements rri {
    public final ArrayList a;

    public sri(Context context, lri lriVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        lriVar.getClass();
        arrayList.add(new csi(context, lriVar));
    }

    @Override
    public final void a(yy yyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((rri) obj).a(yyVar);
        }
    }
}
