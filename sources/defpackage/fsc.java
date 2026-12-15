package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class fsc implements View.OnAttachStateChangeListener {
    @Override
    public final void onViewAttachedToWindow(View view) {
        esc a;
        gsc gscVar = (gsc) view.getTag(2131296699);
        if (gscVar != null && (a = zdf.a(view, gscVar)) != null) {
            ArrayList arrayList = gscVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((rh9) a.a.b).add((e45) obj);
            }
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        esc escVar;
        gsc gscVar = (gsc) view.getTag(2131296699);
        if (gscVar != null && (escVar = gscVar.b) != null) {
            ArrayList arrayList = gscVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((rh9) escVar.a.b).remove((e45) obj);
            }
            gscVar.b = null;
        }
    }
}
