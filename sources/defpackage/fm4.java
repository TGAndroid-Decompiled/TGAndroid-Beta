package defpackage;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class fm4 implements OnSuccessListener, OnFailureListener {
    public final cm3 a;

    public fm4(cm3 cm3Var) {
        this.a = cm3Var;
    }

    @Override
    public final void onFailure(Exception exc) {
        if4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (slc slcVar : (List) obj) {
            if (slcVar.c == 1) {
                arrayList.add(slcVar);
            }
        }
        this.a.a(arrayList);
    }
}
