package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class l5 implements qg9 {
    public final byte a;

    public l5(byte b) {
        this.a = b;
    }

    @Override
    public final void f(int i, View view) {
        switch (this.a) {
            case 0:
                return;
            case 1:
                if (view instanceof k40) {
                    ((k40) view).a();
                    return;
                }
                return;
            default:
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (view instanceof ei8) {
                    ei8 ei8Var = (ei8) view;
                    ei8Var.y.h(ei8Var);
                    return;
                }
                return;
        }
    }

    private final void a(int i, View view) {
    }
}
