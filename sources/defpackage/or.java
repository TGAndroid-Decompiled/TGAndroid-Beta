package defpackage;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;
public final class or implements AdapterView.OnItemClickListener {
    public final byte a;
    public final Object b;

    public or(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                qr qrVar = (qr) obj;
                tr trVar = qrVar.a0;
                trVar.setSelection(i);
                if (trVar.getOnItemClickListener() != null) {
                    trVar.performItemClick(view, i, qrVar.X.getItemId(i));
                }
                qrVar.dismiss();
                return;
            default:
                ((SearchView) obj).m(i);
                return;
        }
    }
}
