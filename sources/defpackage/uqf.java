package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class uqf implements View.OnAttachStateChangeListener {
    @Override
    public final void onViewAttachedToWindow(View view) {
        tqf a;
        vqf vqfVar = (vqf) view.getTag(2131296699);
        if (vqfVar != null && (a = oei.a(view, vqfVar)) != null) {
            ArrayList arrayList = vqfVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((ed9) a.a.b).add((b35) obj);
            }
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        tqf tqfVar;
        vqf vqfVar = (vqf) view.getTag(2131296699);
        if (vqfVar != null && (tqfVar = vqfVar.b) != null) {
            ArrayList arrayList = vqfVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((ed9) tqfVar.a.b).remove((b35) obj);
            }
            vqfVar.b = null;
        }
    }
}
