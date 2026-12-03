package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class az1 extends sa7 {
    public final ntc E0;
    public final ChatActivityEnterView F0;

    public az1(ChatActivityEnterView chatActivityEnterView, Context context, rtb rtbVar, ntc ntcVar) {
        super(context, rtbVar);
        this.F0 = chatActivityEnterView;
        this.E0 = ntcVar;
    }

    @Override
    public final void m(long j) {
        this.F0.setEffectId(j);
        ntc ntcVar = this.E0;
        if (ntcVar != null) {
            ntcVar.invalidate();
        }
    }
}
