package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class ima extends ag3 {
    public final jma b5;

    public ima(jma jmaVar, Context context) {
        super(context, true);
        this.b5 = jmaVar;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final boolean getIsPinned() {
        jma jmaVar = this.b5;
        ArrayList arrayList = jmaVar.f;
        dka dkaVar = jmaVar.s;
        if (dkaVar != null && dkaVar.getAdapter() == jmaVar) {
            jmaVar.s.getClass();
            int S = RecyclerView.S(this);
            if (S >= 0 && S < arrayList.size()) {
                return ((dx9) arrayList.get(S)).b;
            }
            return false;
        }
        return false;
    }
}
