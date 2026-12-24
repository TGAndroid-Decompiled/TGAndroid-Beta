package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class m5 implements io9 {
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
                if (view instanceof b50) {
                    ((b50) view).a();
                    return;
                }
                return;
            default:
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (view instanceof yo8) {
                    yo8 yo8Var = (yo8) view;
                    yo8Var.y.c(yo8Var);
                    return;
                }
                return;
        }
    }

    private final void a(int i, View view) {
    }
}
