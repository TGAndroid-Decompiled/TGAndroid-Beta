package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class vnc implements View.OnAttachStateChangeListener {
    @Override
    public final void onViewAttachedToWindow(View view) {
        unc a;
        wnc wncVar = (wnc) view.getTag(2131296699);
        if (wncVar != null && (a = j9f.a(view, wncVar)) != null) {
            ArrayList arrayList = wncVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((ae9) a.a.b).add((u15) obj);
            }
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        unc uncVar;
        wnc wncVar = (wnc) view.getTag(2131296699);
        if (wncVar != null && (uncVar = wncVar.b) != null) {
            ArrayList arrayList = wncVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((ae9) uncVar.a.b).remove((u15) obj);
            }
            wncVar.b = null;
        }
    }
}
