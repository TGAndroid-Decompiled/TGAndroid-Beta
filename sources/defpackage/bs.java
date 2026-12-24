package defpackage;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;
public final class bs implements AdapterView.OnItemClickListener {
    public final byte a;
    public final Object b;

    public bs(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ds dsVar = (ds) obj;
                gs gsVar = dsVar.a0;
                gsVar.setSelection(i);
                if (gsVar.getOnItemClickListener() != null) {
                    gsVar.performItemClick(view, i, dsVar.X.getItemId(i));
                }
                dsVar.dismiss();
                return;
            default:
                ((SearchView) obj).m(i);
                return;
        }
    }
}
