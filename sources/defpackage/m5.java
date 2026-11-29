package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class m5 implements i99 {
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
                if (view instanceof j30) {
                    ((j30) view).a();
                    return;
                }
                return;
            default:
                boolean z = ChatAttachAlertPhotoLayout.x1;
                if (view instanceof ma8) {
                    ma8 ma8Var = (ma8) view;
                    ma8Var.y.e(ma8Var);
                    return;
                }
                return;
        }
    }

    private final void a(int i, View view) {
    }
}
