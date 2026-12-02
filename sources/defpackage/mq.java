package defpackage;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;
public final class mq implements AdapterView.OnItemClickListener {
    public final byte a;
    public final Object b;

    public mq(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                oq oqVar = (oq) obj;
                rq rqVar = oqVar.X;
                rqVar.setSelection(i);
                if (rqVar.getOnItemClickListener() != null) {
                    rqVar.performItemClick(view, i, oqVar.U.getItemId(i));
                }
                oqVar.dismiss();
                return;
            default:
                ((SearchView) obj).m(i);
                return;
        }
    }
}
