package defpackage;

import android.view.View;
public final class bue implements View.OnClickListener {
    public final uue a;

    public bue(uue uueVar) {
        this.a = uueVar;
    }

    @Override
    public final void onClick(View view) {
        uue uueVar = this.a;
        if (uueVar.Q) {
            qk.g0(uueVar, -uueVar.a, null, uueVar.e(), null, false, uueVar.N, new qg1(this, (byte) 7), uueVar.getResourceProvider());
            return;
        }
        uueVar.getMessagesController().k(uueVar.a, uueVar.getUserConfig().f(), null, uueVar, false, new it4(uueVar, (byte) 3), new vte(uueVar));
        yv7.e().k(yv7.R4, new Object[0]);
        uueVar.a1(false);
    }
}
