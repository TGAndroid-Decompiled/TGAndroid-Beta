package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class az1 extends eb7 {
    public final dvc E0;
    public final ChatActivityEnterView F0;

    public az1(ChatActivityEnterView chatActivityEnterView, Context context, hvb hvbVar, dvc dvcVar) {
        super(context, hvbVar);
        this.F0 = chatActivityEnterView;
        this.E0 = dvcVar;
    }

    @Override
    public final void m(long j) {
        this.F0.setEffectId(j);
        dvc dvcVar = this.E0;
        if (dvcVar != null) {
            dvcVar.invalidate();
        }
    }
}
