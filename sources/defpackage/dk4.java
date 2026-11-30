package defpackage;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class dk4 implements OnSuccessListener, OnFailureListener {
    public final lk3 a;

    public dk4(lk3 lk3Var) {
        this.a = lk3Var;
    }

    @Override
    public final void onFailure(Exception exc) {
        ed4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (uhc uhcVar : (List) obj) {
            if (uhcVar.c == 1) {
                arrayList.add(uhcVar);
            }
        }
        this.a.a(arrayList);
    }
}
