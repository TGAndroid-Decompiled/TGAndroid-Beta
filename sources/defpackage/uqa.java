package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class uqa extends yh3 {
    public final vqa a5;

    public uqa(vqa vqaVar, Context context, int i, iwb iwbVar) {
        super(null, context, true, i, iwbVar);
        this.a5 = vqaVar;
    }

    @Override
    public final boolean W() {
        return false;
    }

    @Override
    public final boolean getIsPinned() {
        vqa vqaVar = this.a5;
        ArrayList arrayList = vqaVar.f;
        ooa ooaVar = vqaVar.s;
        if (ooaVar != null && ooaVar.getAdapter() == vqaVar) {
            vqaVar.s.getClass();
            int S = RecyclerView.S(this);
            if (S >= 0 && S < arrayList.size()) {
                return ((j1a) arrayList.get(S)).b;
            }
            return false;
        }
        return false;
    }
}
