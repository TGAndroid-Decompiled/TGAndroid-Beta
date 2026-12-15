package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class fz1 extends yc7 {
    public final nxc E0;
    public final ChatActivityEnterView F0;

    public fz1(ChatActivityEnterView chatActivityEnterView, Context context, rxb rxbVar, nxc nxcVar) {
        super(context, rxbVar);
        this.F0 = chatActivityEnterView;
        this.E0 = nxcVar;
    }

    @Override
    public final void m(long j) {
        this.F0.setEffectId(j);
        nxc nxcVar = this.E0;
        if (nxcVar != null) {
            nxcVar.invalidate();
        }
    }
}
