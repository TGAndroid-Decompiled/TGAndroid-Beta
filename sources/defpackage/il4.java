package defpackage;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class il4 implements OnSuccessListener, OnFailureListener {
    public final ol3 a;

    public il4(ol3 ol3Var) {
        this.a = ol3Var;
    }

    @Override
    public final void onFailure(Exception exc) {
        qe4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (glf glfVar : (List) obj) {
            if (glfVar.c == 1) {
                arrayList.add(glfVar);
            }
        }
        this.a.a(arrayList);
    }
}
