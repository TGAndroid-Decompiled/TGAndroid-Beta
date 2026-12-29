package defpackage;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class vn4 implements OnSuccessListener, OnFailureListener {
    public final fn3 a;

    public vn4(fn3 fn3Var) {
        this.a = fn3Var;
    }

    @Override
    public final void onFailure(Exception exc) {
        ug4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (ddf ddfVar : (List) obj) {
            if (ddfVar.c == 1) {
                arrayList.add(ddfVar);
            }
        }
        this.a.a(arrayList);
    }
}
