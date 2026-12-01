package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class ona extends tg3 {
    public final pna b5;

    public ona(pna pnaVar, Context context) {
        super(context, true);
        this.b5 = pnaVar;
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final boolean getIsPinned() {
        pna pnaVar = this.b5;
        ArrayList arrayList = pnaVar.f;
        jla jlaVar = pnaVar.s;
        if (jlaVar != null && jlaVar.getAdapter() == pnaVar) {
            pnaVar.s.getClass();
            int S = RecyclerView.S(this);
            if (S >= 0 && S < arrayList.size()) {
                return ((fy9) arrayList.get(S)).b;
            }
            return false;
        }
        return false;
    }
}
