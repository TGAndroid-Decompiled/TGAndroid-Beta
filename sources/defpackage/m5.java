package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class m5 implements hd9 {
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
                if (view instanceof h30) {
                    ((h30) view).a();
                    return;
                }
                return;
            default:
                boolean z = ChatAttachAlertPhotoLayout.J1;
                if (view instanceof le8) {
                    le8 le8Var = (le8) view;
                    le8Var.y.d(le8Var);
                    return;
                }
                return;
        }
    }

    private final void a(int i, View view) {
    }
}
