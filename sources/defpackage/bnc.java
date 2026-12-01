package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class bnc implements View.OnAttachStateChangeListener {
    @Override
    public final void onViewAttachedToWindow(View view) {
        anc a;
        cnc cncVar = (cnc) view.getTag(2131296699);
        if (cncVar != null && (a = k8f.a(view, cncVar)) != null) {
            ArrayList arrayList = cncVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((ld9) a.a.b).add((a15) obj);
            }
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        anc ancVar;
        cnc cncVar = (cnc) view.getTag(2131296699);
        if (cncVar != null && (ancVar = cncVar.b) != null) {
            ArrayList arrayList = cncVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((ld9) ancVar.a.b).remove((a15) obj);
            }
            cncVar.b = null;
        }
    }
}
