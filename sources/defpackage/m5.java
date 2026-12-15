package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class m5 implements of9 {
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
                if (view instanceof q30) {
                    ((q30) view).a();
                    return;
                }
                return;
            default:
                boolean z = ChatAttachAlertPhotoLayout.W1;
                if (view instanceof qg8) {
                    qg8 qg8Var = (qg8) view;
                    qg8Var.y.d(qg8Var);
                    return;
                }
                return;
        }
    }

    private final void a(int i, View view) {
    }
}
