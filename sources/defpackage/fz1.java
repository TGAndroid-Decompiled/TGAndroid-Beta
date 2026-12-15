package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class fz1 extends cd7 {
    public final yxc E0;
    public final ChatActivityEnterView F0;

    public fz1(ChatActivityEnterView chatActivityEnterView, Context context, ayb aybVar, yxc yxcVar) {
        super(context, aybVar);
        this.F0 = chatActivityEnterView;
        this.E0 = yxcVar;
    }

    @Override
    public final void m(long j) {
        this.F0.setEffectId(j);
        yxc yxcVar = this.E0;
        if (yxcVar != null) {
            yxcVar.invalidate();
        }
    }
}
