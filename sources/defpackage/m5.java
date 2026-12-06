package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class m5 implements qd9 {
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
                if (view instanceof m30) {
                    ((m30) view).a();
                    return;
                }
                return;
            default:
                boolean z = ChatAttachAlertPhotoLayout.J1;
                if (view instanceof se8) {
                    se8 se8Var = (se8) view;
                    se8Var.y.c(se8Var);
                    return;
                }
                return;
        }
    }

    private final void a(int i, View view) {
    }
}
