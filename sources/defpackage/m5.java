package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class m5 implements eb9 {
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
                if (view instanceof jc8) {
                    jc8 jc8Var = (jc8) view;
                    jc8Var.y.d(jc8Var);
                    return;
                }
                return;
        }
    }

    private final void a(int i, View view) {
    }
}
