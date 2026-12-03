package defpackage;

import java.lang.ref.WeakReference;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class e72 implements gx4 {
    public final WeakReference a;

    public e72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = new WeakReference(chatAttachAlertPhotoLayout);
    }

    @Override
    public final void a(dx4 dx4Var, int[] iArr) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a.get();
        if (chatAttachAlertPhotoLayout == null) {
            hx4.a().c(this);
            return;
        }
        boolean z = ChatAttachAlertPhotoLayout.J1;
        if (chatAttachAlertPhotoLayout.S != null) {
            if (dx4Var == chatAttachAlertPhotoLayout.i1 && chatAttachAlertPhotoLayout.j1 == null) {
                return;
            }
            chatAttachAlertPhotoLayout.j1 = dx4Var;
            ol.r(chatAttachAlertPhotoLayout.k1);
            chatAttachAlertPhotoLayout.g0();
        }
    }
}
