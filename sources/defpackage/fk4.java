package defpackage;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class fk4 implements OnSuccessListener, OnFailureListener {
    public final gl3 a;

    public fk4(gl3 gl3Var) {
        this.a = gl3Var;
    }

    @Override
    public final void onFailure(Exception exc) {
        fd4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (xgc xgcVar : (List) obj) {
            if (xgcVar.c == 1) {
                arrayList.add(xgcVar);
            }
        }
        this.a.a(arrayList);
    }
}
