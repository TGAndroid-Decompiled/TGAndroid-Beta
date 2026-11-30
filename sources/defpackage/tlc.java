package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class tlc implements View.OnAttachStateChangeListener {
    @Override
    public final void onViewAttachedToWindow(View view) {
        slc a;
        ulc ulcVar = (ulc) view.getTag(2131296699);
        if (ulcVar != null && (a = g7f.a(view, ulcVar)) != null) {
            ArrayList arrayList = ulcVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((gc9) a.a.b).add((e05) obj);
            }
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        slc slcVar;
        ulc ulcVar = (ulc) view.getTag(2131296699);
        if (ulcVar != null && (slcVar = ulcVar.b) != null) {
            ArrayList arrayList = ulcVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((gc9) slcVar.a.b).remove((e05) obj);
            }
            ulcVar.b = null;
        }
    }
}
