package defpackage;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class jm4 implements OnSuccessListener, OnFailureListener {
    public final gm3 a;

    public jm4(gm3 gm3Var) {
        this.a = gm3Var;
    }

    @Override
    public final void onFailure(Exception exc) {
        mf4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (mmc mmcVar : (List) obj) {
            if (mmcVar.c == 1) {
                arrayList.add(mmcVar);
            }
        }
        this.a.a(arrayList);
    }
}
