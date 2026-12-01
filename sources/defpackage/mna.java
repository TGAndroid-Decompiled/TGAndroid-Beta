package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class mna extends tg3 {
    public final nna b5;

    public mna(nna nnaVar, Context context) {
        super(context, true);
        this.b5 = nnaVar;
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final boolean getIsPinned() {
        nna nnaVar = this.b5;
        ArrayList arrayList = nnaVar.f;
        gla glaVar = nnaVar.s;
        if (glaVar != null && glaVar.getAdapter() == nnaVar) {
            nnaVar.s.getClass();
            int S = RecyclerView.S(this);
            if (S >= 0 && S < arrayList.size()) {
                return ((cy9) arrayList.get(S)).b;
            }
            return false;
        }
        return false;
    }
}
