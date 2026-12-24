package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class ovc implements View.OnAttachStateChangeListener {
    @Override
    public final void onViewAttachedToWindow(View view) {
        nvc a;
        pvc pvcVar = (pvc) view.getTag(2131296699);
        if (pvcVar != null && (a = hhf.a(view, pvcVar)) != null) {
            ArrayList arrayList = pvcVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((oj9) a.a.b).add((p45) obj);
            }
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        nvc nvcVar;
        pvc pvcVar = (pvc) view.getTag(2131296699);
        if (pvcVar != null && (nvcVar = pvcVar.b) != null) {
            ArrayList arrayList = pvcVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((oj9) nvcVar.a.b).remove((p45) obj);
            }
            pvcVar.b = null;
        }
    }
}
