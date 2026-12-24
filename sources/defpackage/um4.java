package defpackage;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class um4 implements OnSuccessListener, OnFailureListener {
    public final zh3 a;

    public um4(zh3 zh3Var) {
        this.a = zh3Var;
    }

    @Override
    public final void onFailure(Exception exc) {
        zf4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (lrc lrcVar : (List) obj) {
            if (lrcVar.c == 1) {
                arrayList.add(lrcVar);
            }
        }
        this.a.a(arrayList);
    }
}
