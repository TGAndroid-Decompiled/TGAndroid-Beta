package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class jz1 extends pc7 {
    public final dwc E0;
    public final ChatActivityEnterView F0;

    public jz1(ChatActivityEnterView chatActivityEnterView, Context context, iwb iwbVar, dwc dwcVar) {
        super(context, iwbVar);
        this.F0 = chatActivityEnterView;
        this.E0 = dwcVar;
    }

    @Override
    public final void m(long j) {
        this.F0.setEffectId(j);
        dwc dwcVar = this.E0;
        if (dwcVar != null) {
            dwcVar.invalidate();
        }
    }
}
