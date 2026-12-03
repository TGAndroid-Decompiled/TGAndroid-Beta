package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class eoa extends nh3 {
    public final foa b5;

    public eoa(foa foaVar, Context context) {
        super(context, true);
        this.b5 = foaVar;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final boolean getIsPinned() {
        foa foaVar = this.b5;
        ArrayList arrayList = foaVar.f;
        zla zlaVar = foaVar.s;
        if (zlaVar != null && zlaVar.getAdapter() == foaVar) {
            foaVar.s.getClass();
            int S = RecyclerView.S(this);
            if (S >= 0 && S < arrayList.size()) {
                return ((wy9) arrayList.get(S)).b;
            }
            return false;
        }
        return false;
    }
}
