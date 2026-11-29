package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class jla extends xg3 {
    public final kla b5;

    public jla(kla klaVar, Context context) {
        super(context, true);
        this.b5 = klaVar;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final boolean getIsPinned() {
        kla klaVar = this.b5;
        ArrayList arrayList = klaVar.f;
        eja ejaVar = klaVar.s;
        if (ejaVar != null && ejaVar.getAdapter() == klaVar) {
            klaVar.s.getClass();
            int S = RecyclerView.S(this);
            if (S >= 0 && S < arrayList.size()) {
                return ((fw9) arrayList.get(S)).b;
            }
            return false;
        }
        return false;
    }
}
