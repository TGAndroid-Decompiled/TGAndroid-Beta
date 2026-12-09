package defpackage;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;
public final class ad implements AdapterView.OnItemClickListener {
    public final ed a;
    public final bd b;

    public ad(bd bdVar, ed edVar) {
        this.b = bdVar;
        this.a = edVar;
    }

    @Override
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        bd bdVar = this.b;
        DialogInterface.OnClickListener onClickListener = bdVar.j;
        ed edVar = this.a;
        onClickListener.onClick(edVar.b, i);
        if (!bdVar.l) {
            edVar.b.dismiss();
        }
    }
}
