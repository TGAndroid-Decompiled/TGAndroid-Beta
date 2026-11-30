package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class lkc implements View.OnAttachStateChangeListener {
    @Override
    public final void onViewAttachedToWindow(View view) {
        kkc a;
        mkc mkcVar = (mkc) view.getTag(2131296699);
        if (mkcVar != null && (a = l5f.a(view, mkcVar)) != null) {
            ArrayList arrayList = mkcVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((za9) a.a.b).add((jz4) obj);
            }
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        kkc kkcVar;
        mkc mkcVar = (mkc) view.getTag(2131296699);
        if (mkcVar != null && (kkcVar = mkcVar.b) != null) {
            ArrayList arrayList = mkcVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((za9) kkcVar.a.b).remove((jz4) obj);
            }
            mkcVar.b = null;
        }
    }
}
