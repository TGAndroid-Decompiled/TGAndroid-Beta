package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class lpc implements View.OnAttachStateChangeListener {
    @Override
    public final void onViewAttachedToWindow(View view) {
        kpc a;
        mpc mpcVar = (mpc) view.getTag(2131296699);
        if (mpcVar != null && (a = bbf.a(view, mpcVar)) != null) {
            ArrayList arrayList = mpcVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((gf9) a.a.b).add((e25) obj);
            }
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        kpc kpcVar;
        mpc mpcVar = (mpc) view.getTag(2131296699);
        if (mpcVar != null && (kpcVar = mpcVar.b) != null) {
            ArrayList arrayList = mpcVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((gf9) kpcVar.a.b).remove((e25) obj);
            }
            mpcVar.b = null;
        }
    }
}
