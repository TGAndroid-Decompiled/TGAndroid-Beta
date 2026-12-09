package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class mqc implements View.OnAttachStateChangeListener {
    @Override
    public final void onViewAttachedToWindow(View view) {
        lqc a;
        nqc nqcVar = (nqc) view.getTag(2131296699);
        if (nqcVar != null && (a = ccf.a(view, nqcVar)) != null) {
            ArrayList arrayList = nqcVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((ug9) a.a.b).add((p35) obj);
            }
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        lqc lqcVar;
        nqc nqcVar = (nqc) view.getTag(2131296699);
        if (nqcVar != null && (lqcVar = nqcVar.b) != null) {
            ArrayList arrayList = nqcVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((ug9) lqcVar.a.b).remove((p35) obj);
            }
            nqcVar.b = null;
        }
    }
}
