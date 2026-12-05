package defpackage;

import android.view.View;
public final class l6c implements View.OnClickListener {
    public final f7c a;

    public l6c(f7c f7cVar) {
        this.a = f7cVar;
    }

    @Override
    public final void onClick(View view) {
        f7c f7cVar = this.a;
        if (f7cVar.N) {
            rj.g0(f7cVar, -f7cVar.a, null, f7cVar.f(), null, false, f7cVar.K, new ag1(this, (byte) 7), f7cVar.getResourceProvider());
            return;
        }
        f7cVar.getMessagesController().k(f7cVar.a, f7cVar.getUserConfig().f(), null, f7cVar, false, new rr4(f7cVar, (byte) 3), new g6c(f7cVar));
        rt7.e().k(rt7.N4, new Object[0]);
        f7cVar.S0(false);
    }
}
