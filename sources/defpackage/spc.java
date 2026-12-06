package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class spc implements View.OnAttachStateChangeListener {
    @Override
    public final void onViewAttachedToWindow(View view) {
        rpc a;
        tpc tpcVar = (tpc) view.getTag(2131296699);
        if (tpcVar != null && (a = hbf.a(view, tpcVar)) != null) {
            ArrayList arrayList = tpcVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((qf9) a.a.b).add((k25) obj);
            }
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        rpc rpcVar;
        tpc tpcVar = (tpc) view.getTag(2131296699);
        if (tpcVar != null && (rpcVar = tpcVar.b) != null) {
            ArrayList arrayList = tpcVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((qf9) rpcVar.a.b).remove((k25) obj);
            }
            tpcVar.b = null;
        }
    }
}
