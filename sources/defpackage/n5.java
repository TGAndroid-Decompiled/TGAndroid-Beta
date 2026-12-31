package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class n5 implements fb9 {
    public final byte a;

    public n5(byte b) {
        this.a = b;
    }

    @Override
    public final void f(int i, View view) {
        switch (this.a) {
            case 0:
                return;
            case 1:
                if (view instanceof f40) {
                    ((f40) view).a();
                    return;
                }
                return;
            default:
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (view instanceof id8) {
                    id8 id8Var = (id8) view;
                    id8Var.y.C(id8Var);
                    return;
                }
                return;
        }
    }

    private final void a(int i, View view) {
    }
}
