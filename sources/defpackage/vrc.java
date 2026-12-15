package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class vrc implements View.OnAttachStateChangeListener {
    @Override
    public final void onViewAttachedToWindow(View view) {
        urc a;
        wrc wrcVar = (wrc) view.getTag(2131296699);
        if (wrcVar != null && (a = ndf.a(view, wrcVar)) != null) {
            ArrayList arrayList = wrcVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((nh9) a.a.b).add((b45) obj);
            }
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        urc urcVar;
        wrc wrcVar = (wrc) view.getTag(2131296699);
        if (wrcVar != null && (urcVar = wrcVar.b) != null) {
            ArrayList arrayList = wrcVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((nh9) urcVar.a.b).remove((b45) obj);
            }
            wrcVar.b = null;
        }
    }
}
