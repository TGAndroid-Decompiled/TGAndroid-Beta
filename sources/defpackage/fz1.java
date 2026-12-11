package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class fz1 extends dc7 {
    public final uvc E0;
    public final ChatActivityEnterView F0;

    public fz1(ChatActivityEnterView chatActivityEnterView, Context context, ewb ewbVar, uvc uvcVar) {
        super(context, ewbVar);
        this.F0 = chatActivityEnterView;
        this.E0 = uvcVar;
    }

    @Override
    public final void m(long j) {
        this.F0.setEffectId(j);
        uvc uvcVar = this.E0;
        if (uvcVar != null) {
            uvcVar.invalidate();
        }
    }
}
