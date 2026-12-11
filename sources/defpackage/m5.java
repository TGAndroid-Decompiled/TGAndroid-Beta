package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class m5 implements me9 {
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
                if (view instanceof q30) {
                    ((q30) view).a();
                    return;
                }
                return;
            default:
                boolean z = ChatAttachAlertPhotoLayout.J1;
                if (view instanceof of8) {
                    of8 of8Var = (of8) view;
                    of8Var.y.c(of8Var);
                    return;
                }
                return;
        }
    }

    private final void a(int i, View view) {
    }
}
