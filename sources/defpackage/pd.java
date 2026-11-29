package defpackage;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;
public final class pd implements AdapterView.OnItemClickListener {
    public final td a;
    public final qd b;

    public pd(qd qdVar, td tdVar) {
        this.b = qdVar;
        this.a = tdVar;
    }

    @Override
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        qd qdVar = this.b;
        DialogInterface.OnClickListener onClickListener = qdVar.j;
        td tdVar = this.a;
        onClickListener.onClick(tdVar.b, i);
        if (!qdVar.l) {
            tdVar.b.dismiss();
        }
    }
}
