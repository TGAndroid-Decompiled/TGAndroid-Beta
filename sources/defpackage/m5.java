package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class m5 implements uf9 {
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
                if (view instanceof wg8) {
                    wg8 wg8Var = (wg8) view;
                    wg8Var.y.d(wg8Var);
                    return;
                }
                return;
        }
    }

    private final void a(int i, View view) {
    }
}
