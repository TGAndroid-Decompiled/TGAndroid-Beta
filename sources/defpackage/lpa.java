package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class lpa extends mh3 {
    public final mpa b5;

    public lpa(mpa mpaVar, Context context) {
        super(context, true);
        this.b5 = mpaVar;
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final boolean getIsPinned() {
        mpa mpaVar = this.b5;
        ArrayList arrayList = mpaVar.f;
        hna hnaVar = mpaVar.s;
        if (hnaVar != null && hnaVar.getAdapter() == mpaVar) {
            mpaVar.s.getClass();
            int S = RecyclerView.S(this);
            if (S >= 0 && S < arrayList.size()) {
                return ((d0a) arrayList.get(S)).b;
            }
            return false;
        }
        return false;
    }
}
