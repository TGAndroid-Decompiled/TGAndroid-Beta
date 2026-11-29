package defpackage;

import java.lang.ref.WeakReference;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class v62 implements qv4 {
    public final WeakReference a;

    public v62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = new WeakReference(chatAttachAlertPhotoLayout);
    }

    @Override
    public final void a(nv4 nv4Var, int[] iArr) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a.get();
        if (chatAttachAlertPhotoLayout == null) {
            rv4.a().c(this);
            return;
        }
        boolean z = ChatAttachAlertPhotoLayout.x1;
        if (chatAttachAlertPhotoLayout.H != null) {
            if (nv4Var == chatAttachAlertPhotoLayout.X0 && chatAttachAlertPhotoLayout.Y0 == null) {
                return;
            }
            chatAttachAlertPhotoLayout.Y0 = nv4Var;
            hm.r(chatAttachAlertPhotoLayout.Z0);
            chatAttachAlertPhotoLayout.S();
        }
    }
}
