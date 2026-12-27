package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class u02 extends vj7 {
    public final bue H0;
    public final ChatActivityEnterView I0;

    public u02(ChatActivityEnterView chatActivityEnterView, Context context, krd krdVar, bue bueVar) {
        super(context, krdVar);
        this.I0 = chatActivityEnterView;
        this.H0 = bueVar;
    }

    @Override
    public final void m(long j) {
        this.I0.setEffectId(j);
        bue bueVar = this.H0;
        if (bueVar != null) {
            bueVar.invalidate();
        }
    }
}
