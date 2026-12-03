package defpackage;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class tl4 implements OnSuccessListener, OnFailureListener {
    public final xl3 a;

    public tl4(xl3 xl3Var) {
        this.a = xl3Var;
    }

    @Override
    public final void onFailure(Exception exc) {
        ve4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (wjc wjcVar : (List) obj) {
            if (wjcVar.c == 1) {
                arrayList.add(wjcVar);
            }
        }
        this.a.a(arrayList);
    }
}
