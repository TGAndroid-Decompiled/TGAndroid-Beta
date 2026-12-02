package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class doa extends mh3 {
    public final eoa b5;

    public doa(eoa eoaVar, Context context) {
        super(context, true);
        this.b5 = eoaVar;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final boolean getIsPinned() {
        eoa eoaVar = this.b5;
        ArrayList arrayList = eoaVar.f;
        yla ylaVar = eoaVar.s;
        if (ylaVar != null && ylaVar.getAdapter() == eoaVar) {
            eoaVar.s.getClass();
            int S = RecyclerView.S(this);
            if (S >= 0 && S < arrayList.size()) {
                return ((wy9) arrayList.get(S)).b;
            }
            return false;
        }
        return false;
    }
}
