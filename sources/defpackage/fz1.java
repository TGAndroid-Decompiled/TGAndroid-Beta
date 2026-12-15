package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class fz1 extends bd7 {
    public final vxc E0;
    public final ChatActivityEnterView F0;

    public fz1(ChatActivityEnterView chatActivityEnterView, Context context, yxb yxbVar, vxc vxcVar) {
        super(context, yxbVar);
        this.F0 = chatActivityEnterView;
        this.E0 = vxcVar;
    }

    @Override
    public final void m(long j) {
        this.F0.setEffectId(j);
        vxc vxcVar = this.E0;
        if (vxcVar != null) {
            vxcVar.invalidate();
        }
    }
}
