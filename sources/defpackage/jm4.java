package defpackage;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class jm4 implements OnSuccessListener, OnFailureListener {
    public final fm3 a;

    public jm4(fm3 fm3Var) {
        this.a = fm3Var;
    }

    @Override
    public final void onFailure(Exception exc) {
        lf4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (dmc dmcVar : (List) obj) {
            if (dmcVar.c == 1) {
                arrayList.add(dmcVar);
            }
        }
        this.a.a(arrayList);
    }
}
