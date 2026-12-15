package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class hsc implements View.OnAttachStateChangeListener {
    @Override
    public final void onViewAttachedToWindow(View view) {
        gsc a;
        isc iscVar = (isc) view.getTag(2131296699);
        if (iscVar != null && (a = bef.a(view, iscVar)) != null) {
            ArrayList arrayList = iscVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((th9) a.a.b).add((g45) obj);
            }
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        gsc gscVar;
        isc iscVar = (isc) view.getTag(2131296699);
        if (iscVar != null && (gscVar = iscVar.b) != null) {
            ArrayList arrayList = iscVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((th9) gscVar.a.b).remove((g45) obj);
            }
            iscVar.b = null;
        }
    }
}
