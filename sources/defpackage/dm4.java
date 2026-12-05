package defpackage;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class dm4 implements OnSuccessListener, OnFailureListener {
    public final wl3 a;

    public dm4(wl3 wl3Var) {
        this.a = wl3Var;
    }

    @Override
    public final void onFailure(Exception exc) {
        ef4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (llc llcVar : (List) obj) {
            if (llcVar.c == 1) {
                arrayList.add(llcVar);
            }
        }
        this.a.a(arrayList);
    }
}
