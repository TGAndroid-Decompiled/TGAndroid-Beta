package defpackage;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class sl4 implements OnSuccessListener, OnFailureListener {
    public final wl3 a;

    public sl4(wl3 wl3Var) {
        this.a = wl3Var;
    }

    @Override
    public final void onFailure(Exception exc) {
        ue4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (vjc vjcVar : (List) obj) {
            if (vjcVar.c == 1) {
                arrayList.add(vjcVar);
            }
        }
        this.a.a(arrayList);
    }
}
