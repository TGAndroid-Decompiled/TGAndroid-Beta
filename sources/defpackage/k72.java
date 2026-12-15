package defpackage;

import java.lang.ref.WeakReference;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class k72 implements my4 {
    public final WeakReference a;

    public k72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = new WeakReference(chatAttachAlertPhotoLayout);
    }

    @Override
    public final void a(jy4 jy4Var, int[] iArr) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a.get();
        if (chatAttachAlertPhotoLayout == null) {
            ny4.a().c(this);
            return;
        }
        boolean z = ChatAttachAlertPhotoLayout.W1;
        if (chatAttachAlertPhotoLayout.S != null) {
            if (jy4Var == chatAttachAlertPhotoLayout.u1 && chatAttachAlertPhotoLayout.v1 == null) {
                return;
            }
            chatAttachAlertPhotoLayout.v1 = jy4Var;
            bm.r(chatAttachAlertPhotoLayout.w1);
            chatAttachAlertPhotoLayout.i0();
        }
    }
}
