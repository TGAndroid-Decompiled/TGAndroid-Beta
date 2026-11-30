package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class m5 implements fa9 {
    public final byte a;

    public m5(byte b) {
        this.a = b;
    }

    @Override
    public final void d(int i, View view) {
        switch (this.a) {
            case 0:
                return;
            case 1:
                if (view instanceof j20) {
                    ((j20) view).a();
                    return;
                }
                return;
            default:
                boolean z = ChatAttachAlertPhotoLayout.x1;
                if (view instanceof ib8) {
                    ib8 ib8Var = (ib8) view;
                    ib8Var.y.c(ib8Var);
                    return;
                }
                return;
        }
    }

    private final void a(int i, View view) {
    }
}
