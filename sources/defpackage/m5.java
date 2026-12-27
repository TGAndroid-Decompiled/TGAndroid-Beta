package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class m5 implements co9 {
    public final byte a;

    public m5(byte b) {
        this.a = b;
    }

    @Override
    public final void e(int i, View view) {
        switch (this.a) {
            case 0:
                return;
            case 1:
                if (view instanceof z40) {
                    ((z40) view).a();
                    return;
                }
                return;
            default:
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (view instanceof uo8) {
                    uo8 uo8Var = (uo8) view;
                    uo8Var.y.c(uo8Var);
                    return;
                }
                return;
        }
    }

    private final void a(int i, View view) {
    }
}
