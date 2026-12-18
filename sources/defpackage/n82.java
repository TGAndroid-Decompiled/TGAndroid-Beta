package defpackage;

import java.lang.ref.WeakReference;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class n82 implements s25 {
    public final WeakReference a;

    public n82(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = new WeakReference(chatAttachAlertPhotoLayout);
    }

    @Override
    public final void a(p25 p25Var, int[] iArr) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a.get();
        if (chatAttachAlertPhotoLayout == null) {
            t25.a().c(this);
            return;
        }
        boolean z = ChatAttachAlertPhotoLayout.T1;
        if (chatAttachAlertPhotoLayout.V != null) {
            if (p25Var == chatAttachAlertPhotoLayout.r1 && chatAttachAlertPhotoLayout.s1 == null) {
                return;
            }
            chatAttachAlertPhotoLayout.s1 = p25Var;
            cm.r(chatAttachAlertPhotoLayout.t1);
            chatAttachAlertPhotoLayout.h0();
        }
    }
}
