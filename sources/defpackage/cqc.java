package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class cqc implements View.OnAttachStateChangeListener {
    @Override
    public final void onViewAttachedToWindow(View view) {
        bqc a;
        dqc dqcVar = (dqc) view.getTag(2131296699);
        if (dqcVar != null && (a = ubf.a(view, dqcVar)) != null) {
            ArrayList arrayList = dqcVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((lg9) a.a.b).add((p35) obj);
            }
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        bqc bqcVar;
        dqc dqcVar = (dqc) view.getTag(2131296699);
        if (dqcVar != null && (bqcVar = dqcVar.b) != null) {
            ArrayList arrayList = dqcVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((lg9) bqcVar.a.b).remove((p35) obj);
            }
            dqcVar.b = null;
        }
    }
}
