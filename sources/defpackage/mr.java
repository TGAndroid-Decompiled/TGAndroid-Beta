package defpackage;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;
public final class mr implements AdapterView.OnItemClickListener {
    public final byte a;
    public final Object b;

    public mr(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                or orVar = (or) obj;
                rr rrVar = orVar.a0;
                rrVar.setSelection(i);
                if (rrVar.getOnItemClickListener() != null) {
                    rrVar.performItemClick(view, i, orVar.X.getItemId(i));
                }
                orVar.dismiss();
                return;
            default:
                ((SearchView) obj).m(i);
                return;
        }
    }
}
