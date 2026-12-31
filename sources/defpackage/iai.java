package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class iai implements xai {
    public final ArrayList a;

    public iai(Context context, q9i q9iVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        q9iVar.getClass();
        arrayList.add(new cci(context, q9iVar));
    }

    @Override
    public final void a(yy yyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((xai) obj).a(yyVar);
        }
    }
}
