package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class dsc implements View.OnAttachStateChangeListener {
    @Override
    public final void onViewAttachedToWindow(View view) {
        csc a;
        esc escVar = (esc) view.getTag(2131296699);
        if (escVar != null && (a = xdf.a(view, escVar)) != null) {
            ArrayList arrayList = escVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((qh9) a.a.b).add((d45) obj);
            }
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        csc cscVar;
        esc escVar = (esc) view.getTag(2131296699);
        if (escVar != null && (cscVar = escVar.b) != null) {
            ArrayList arrayList = escVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((qh9) cscVar.a.b).remove((d45) obj);
            }
            escVar.b = null;
        }
    }
}
