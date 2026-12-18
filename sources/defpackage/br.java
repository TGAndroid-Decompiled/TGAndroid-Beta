package defpackage;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;
public final class br implements AdapterView.OnItemClickListener {
    public final byte a;
    public final Object b;

    public br(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                dr drVar = (dr) obj;
                gr grVar = drVar.a0;
                grVar.setSelection(i);
                if (grVar.getOnItemClickListener() != null) {
                    grVar.performItemClick(view, i, drVar.X.getItemId(i));
                }
                drVar.dismiss();
                return;
            default:
                ((SearchView) obj).m(i);
                return;
        }
    }
}
