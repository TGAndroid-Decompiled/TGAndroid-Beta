package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class m5 implements hb9 {
    public final byte a;

    public m5(byte b) {
        this.a = b;
    }

    @Override
    public final void c(int i, View view) {
        switch (this.a) {
            case 0:
                return;
            case 1:
                if (view instanceof t20) {
                    ((t20) view).a();
                    return;
                }
                return;
            default:
                boolean z = ChatAttachAlertPhotoLayout.J1;
                if (view instanceof mc8) {
                    mc8 mc8Var = (mc8) view;
                    mc8Var.y.d(mc8Var);
                    return;
                }
                return;
        }
    }

    private final void a(int i, View view) {
    }
}
