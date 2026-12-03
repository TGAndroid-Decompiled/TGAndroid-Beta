package defpackage;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;
public final class nq implements AdapterView.OnItemClickListener {
    public final byte a;
    public final Object b;

    public nq(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                pq pqVar = (pq) obj;
                sq sqVar = pqVar.X;
                sqVar.setSelection(i);
                if (sqVar.getOnItemClickListener() != null) {
                    sqVar.performItemClick(view, i, pqVar.U.getItemId(i));
                }
                pqVar.dismiss();
                return;
            default:
                ((SearchView) obj).m(i);
                return;
        }
    }
}
