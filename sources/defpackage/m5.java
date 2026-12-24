package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class m5 implements ph9 {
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
                if (view instanceof q30) {
                    ((q30) view).a();
                    return;
                }
                return;
            default:
                boolean z = ChatAttachAlertPhotoLayout.Q1;
                if (view instanceof li8) {
                    li8 li8Var = (li8) view;
                    li8Var.y.c(li8Var);
                    return;
                }
                return;
        }
    }

    private final void a(int i, View view) {
    }
}
