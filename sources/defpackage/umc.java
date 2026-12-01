package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class umc implements View.OnAttachStateChangeListener {
    @Override
    public final void onViewAttachedToWindow(View view) {
        tmc a;
        vmc vmcVar = (vmc) view.getTag(2131296699);
        if (vmcVar != null && (a = g8f.a(view, vmcVar)) != null) {
            ArrayList arrayList = vmcVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((hd9) a.a.b).add((a15) obj);
            }
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        tmc tmcVar;
        vmc vmcVar = (vmc) view.getTag(2131296699);
        if (vmcVar != null && (tmcVar = vmcVar.b) != null) {
            ArrayList arrayList = vmcVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((hd9) tmcVar.a.b).remove((a15) obj);
            }
            vmcVar.b = null;
        }
    }
}
