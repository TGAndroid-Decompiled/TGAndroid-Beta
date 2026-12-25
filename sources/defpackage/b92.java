package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class b92 implements io9 {
    public final byte a;
    public final Object b;

    public b92(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(View view) {
        switch (this.a) {
            case 0:
                return;
            default:
                ((ia5) this.b).i++;
                return;
        }
    }

    @Override
    public final void c(View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                if ((view instanceof yn8) && (view.getTag() instanceof Integer)) {
                    chatAttachAlertPhotoLayout.V.L((yn8) view, ((Integer) view.getTag()).intValue());
                }
                boolean z = ChatAttachAlertPhotoLayout.T1;
                chatAttachAlertPhotoLayout.V0(view, chatAttachAlertPhotoLayout.r0());
                return;
            default:
                ((ia5) obj).i++;
                return;
        }
    }

    private final void a(View view) {
    }
}
