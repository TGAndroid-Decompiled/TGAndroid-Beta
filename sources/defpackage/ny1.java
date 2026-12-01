package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ny1 extends z97 {
    public final tsc E0;
    public final ChatActivityEnterView F0;

    public ny1(ChatActivityEnterView chatActivityEnterView, Context context, atb atbVar, tsc tscVar) {
        super(context, atbVar);
        this.F0 = chatActivityEnterView;
        this.E0 = tscVar;
    }

    @Override
    public final void m(long j) {
        this.F0.setEffectId(j);
        tsc tscVar = this.E0;
        if (tscVar != null) {
            tscVar.invalidate();
        }
    }
}
