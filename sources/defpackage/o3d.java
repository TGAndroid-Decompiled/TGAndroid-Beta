package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class o3d implements View.OnAttachStateChangeListener {
    @Override
    public final void onViewAttachedToWindow(View view) {
        n3d a;
        p3d p3dVar = (p3d) view.getTag(2131296699);
        if (p3dVar != null && (a = dqf.a(view, p3dVar)) != null) {
            ArrayList arrayList = p3dVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((hp9) a.a.c).add((aa5) obj);
            }
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        n3d n3dVar;
        p3d p3dVar = (p3d) view.getTag(2131296699);
        if (p3dVar != null && (n3dVar = p3dVar.b) != null) {
            ArrayList arrayList = p3dVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((hp9) n3dVar.a.c).remove((aa5) obj);
            }
            p3dVar.b = null;
        }
    }
}
