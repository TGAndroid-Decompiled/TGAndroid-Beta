package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class m5 implements ve9 {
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
                if (view instanceof r30) {
                    ((r30) view).a();
                    return;
                }
                return;
            default:
                boolean z = ChatAttachAlertPhotoLayout.J1;
                if (view instanceof xf8) {
                    xf8 xf8Var = (xf8) view;
                    xf8Var.y.c(xf8Var);
                    return;
                }
                return;
        }
    }

    private final void a(int i, View view) {
    }
}
