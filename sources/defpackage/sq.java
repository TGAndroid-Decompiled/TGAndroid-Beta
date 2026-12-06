package defpackage;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;
public final class sq implements AdapterView.OnItemClickListener {
    public final byte a;
    public final Object b;

    public sq(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                uq uqVar = (uq) obj;
                xq xqVar = uqVar.X;
                xqVar.setSelection(i);
                if (xqVar.getOnItemClickListener() != null) {
                    xqVar.performItemClick(view, i, uqVar.U.getItemId(i));
                }
                uqVar.dismiss();
                return;
            default:
                ((SearchView) obj).m(i);
                return;
        }
    }
}
