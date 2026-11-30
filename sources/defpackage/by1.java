package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class by1 extends x77 {
    public final eqc E0;
    public final ChatActivityEnterView F0;

    public by1(ChatActivityEnterView chatActivityEnterView, Context context, kqb kqbVar, eqc eqcVar) {
        super(context, kqbVar);
        this.F0 = chatActivityEnterView;
        this.E0 = eqcVar;
    }

    @Override
    public final void m(long j) {
        this.F0.setEffectId(j);
        eqc eqcVar = this.E0;
        if (eqcVar != null) {
            eqcVar.invalidate();
        }
    }
}
