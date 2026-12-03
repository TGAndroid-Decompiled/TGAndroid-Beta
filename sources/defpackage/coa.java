package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class coa extends mh3 {
    public final doa b5;

    public coa(doa doaVar, Context context) {
        super(context, true);
        this.b5 = doaVar;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final boolean getIsPinned() {
        doa doaVar = this.b5;
        ArrayList arrayList = doaVar.f;
        xla xlaVar = doaVar.s;
        if (xlaVar != null && xlaVar.getAdapter() == doaVar) {
            doaVar.s.getClass();
            int S = RecyclerView.S(this);
            if (S >= 0 && S < arrayList.size()) {
                return ((vy9) arrayList.get(S)).b;
            }
            return false;
        }
        return false;
    }
}
