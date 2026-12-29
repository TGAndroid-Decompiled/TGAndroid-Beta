package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class qif implements View.OnAttachStateChangeListener {
    @Override
    public final void onViewAttachedToWindow(View view) {
        pif a;
        rif rifVar = (rif) view.getTag(2131296699);
        if (rifVar != null && (a = m5i.a(view, rifVar)) != null) {
            ArrayList arrayList = rifVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((oi9) a.a.c).add((v55) obj);
            }
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        pif pifVar;
        rif rifVar = (rif) view.getTag(2131296699);
        if (rifVar != null && (pifVar = rifVar.b) != null) {
            ArrayList arrayList = rifVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((oi9) pifVar.a.c).remove((v55) obj);
            }
            rifVar.b = null;
        }
    }
}
