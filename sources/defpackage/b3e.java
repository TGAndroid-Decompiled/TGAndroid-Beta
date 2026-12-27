package defpackage;

import android.view.View;
public final class b3e implements View.OnClickListener {
    public final u3e a;

    public b3e(u3e u3eVar) {
        this.a = u3eVar;
    }

    @Override
    public final void onClick(View view) {
        u3e u3eVar = this.a;
        if (u3eVar.Q) {
            dl.g0(u3eVar, -u3eVar.a, null, u3eVar.e(), null, false, u3eVar.N, new yh1(this, (byte) 7), u3eVar.getResourceProvider());
            return;
        }
        u3eVar.getMessagesController().k(u3eVar.a, u3eVar.getUserConfig().f(), null, u3eVar, false, new hx4(u3eVar, (byte) 3), new w2e(u3eVar));
        e38.e().k(e38.R4, new Object[0]);
        u3eVar.a1(false);
    }
}
