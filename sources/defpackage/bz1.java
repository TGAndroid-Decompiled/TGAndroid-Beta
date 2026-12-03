package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class bz1 extends ua7 {
    public final otc E0;
    public final ChatActivityEnterView F0;

    public bz1(ChatActivityEnterView chatActivityEnterView, Context context, stb stbVar, otc otcVar) {
        super(context, stbVar);
        this.F0 = chatActivityEnterView;
        this.E0 = otcVar;
    }

    @Override
    public final void m(long j) {
        this.F0.setEffectId(j);
        otc otcVar = this.E0;
        if (otcVar != null) {
            otcVar.invalidate();
        }
    }
}
