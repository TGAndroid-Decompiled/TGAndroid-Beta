package defpackage;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;
public final class be implements AdapterView.OnItemClickListener {
    public final fe a;
    public final ce b;

    public be(ce ceVar, fe feVar) {
        this.b = ceVar;
        this.a = feVar;
    }

    @Override
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        ce ceVar = this.b;
        DialogInterface.OnClickListener onClickListener = ceVar.j;
        fe feVar = this.a;
        onClickListener.onClick(feVar.b, i);
        if (!ceVar.l) {
            feVar.b.dismiss();
        }
    }
}
