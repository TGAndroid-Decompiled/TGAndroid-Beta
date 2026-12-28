package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class tef implements View.OnAttachStateChangeListener {
    @Override
    public final void onViewAttachedToWindow(View view) {
        sef a;
        uef uefVar = (uef) view.getTag(2131296699);
        if (uefVar != null && (a = u1i.a(view, uefVar)) != null) {
            ArrayList arrayList = uefVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((wg9) a.a.c).add((u55) obj);
            }
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        sef sefVar;
        uef uefVar = (uef) view.getTag(2131296699);
        if (uefVar != null && (sefVar = uefVar.b) != null) {
            ArrayList arrayList = uefVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((wg9) sefVar.a.c).remove((u55) obj);
            }
            uefVar.b = null;
        }
    }
}
