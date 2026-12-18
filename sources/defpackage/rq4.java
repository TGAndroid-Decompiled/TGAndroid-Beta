package defpackage;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class rq4 implements OnSuccessListener, OnFailureListener {
    public final gp3 a;

    public rq4(gp3 gp3Var) {
        this.a = gp3Var;
    }

    @Override
    public final void onFailure(Exception exc) {
        pj4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (hxc hxcVar : (List) obj) {
            if (hxcVar.c == 1) {
                arrayList.add(hxcVar);
            }
        }
        this.a.a(arrayList);
    }
}
