package defpackage;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class pr4 implements OnSuccessListener, OnFailureListener {
    public final eq3 a;

    public pr4(eq3 eq3Var) {
        this.a = eq3Var;
    }

    @Override
    public final void onFailure(Exception exc) {
        mk4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (zie zieVar : (List) obj) {
            if (zieVar.c == 1) {
                arrayList.add(zieVar);
            }
        }
        this.a.a(arrayList);
    }
}
