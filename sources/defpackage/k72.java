package defpackage;

import java.lang.ref.WeakReference;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class k72 implements ry4 {
    public final WeakReference a;

    public k72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = new WeakReference(chatAttachAlertPhotoLayout);
    }

    @Override
    public final void a(oy4 oy4Var, int[] iArr) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a.get();
        if (chatAttachAlertPhotoLayout == null) {
            sy4.a().c(this);
            return;
        }
        boolean z = ChatAttachAlertPhotoLayout.W1;
        if (chatAttachAlertPhotoLayout.S != null) {
            if (oy4Var == chatAttachAlertPhotoLayout.u1 && chatAttachAlertPhotoLayout.v1 == null) {
                return;
            }
            chatAttachAlertPhotoLayout.v1 = oy4Var;
            bm.r(chatAttachAlertPhotoLayout.w1);
            chatAttachAlertPhotoLayout.i0();
        }
    }
}
