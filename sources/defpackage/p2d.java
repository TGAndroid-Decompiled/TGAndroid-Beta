package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class p2d implements View.OnAttachStateChangeListener {
    @Override
    public final void onViewAttachedToWindow(View view) {
        o2d a;
        q2d q2dVar = (q2d) view.getTag(2131296699);
        if (q2dVar != null && (a = yof.a(view, q2dVar)) != null) {
            ArrayList arrayList = q2dVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((oo9) a.a.b).add((t85) obj);
            }
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        o2d o2dVar;
        q2d q2dVar = (q2d) view.getTag(2131296699);
        if (q2dVar != null && (o2dVar = q2dVar.b) != null) {
            ArrayList arrayList = q2dVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((oo9) o2dVar.a.b).remove((t85) obj);
            }
            q2dVar.b = null;
        }
    }
}
