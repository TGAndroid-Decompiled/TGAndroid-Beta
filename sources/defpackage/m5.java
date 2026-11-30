package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class m5 implements z89 {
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
                if (view instanceof j20) {
                    ((j20) view).a();
                    return;
                }
                return;
            default:
                boolean z = ChatAttachAlertPhotoLayout.t1;
                if (view instanceof ba8) {
                    ba8 ba8Var = (ba8) view;
                    ba8Var.y.c(ba8Var);
                    return;
                }
                return;
        }
    }

    private final void a(int i, View view) {
    }
}
