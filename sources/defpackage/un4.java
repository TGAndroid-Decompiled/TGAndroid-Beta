package defpackage;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class un4 implements OnSuccessListener, OnFailureListener {
    public final en3 a;

    public un4(en3 en3Var) {
        this.a = en3Var;
    }

    @Override
    public final void onFailure(Exception exc) {
        tg4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (j9f j9fVar : (List) obj) {
            if (j9fVar.c == 1) {
                arrayList.add(j9fVar);
            }
        }
        this.a.a(arrayList);
    }
}
