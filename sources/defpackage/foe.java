package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class foe implements View.OnAttachStateChangeListener {
    @Override
    public final void onViewAttachedToWindow(View view) {
        eoe a;
        goe goeVar = (goe) view.getTag(2131296699);
        if (goeVar != null && (a = xah.a(view, goeVar)) != null) {
            ArrayList arrayList = goeVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((bq9) a.a.c).add((w95) obj);
            }
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        eoe eoeVar;
        goe goeVar = (goe) view.getTag(2131296699);
        if (goeVar != null && (eoeVar = goeVar.b) != null) {
            ArrayList arrayList = goeVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((bq9) eoeVar.a.c).remove((w95) obj);
            }
            goeVar.b = null;
        }
    }
}
