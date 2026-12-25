package defpackage;

import java.lang.ref.WeakReference;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class i92 implements u35 {
    public final WeakReference a;

    public i92(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = new WeakReference(chatAttachAlertPhotoLayout);
    }

    @Override
    public final void a(r35 r35Var, int[] iArr) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a.get();
        if (chatAttachAlertPhotoLayout == null) {
            v35.a().c(this);
            return;
        }
        boolean z = ChatAttachAlertPhotoLayout.T1;
        if (chatAttachAlertPhotoLayout.V != null) {
            if (r35Var == chatAttachAlertPhotoLayout.r1 && chatAttachAlertPhotoLayout.s1 == null) {
                return;
            }
            chatAttachAlertPhotoLayout.s1 = r35Var;
            cn.r(chatAttachAlertPhotoLayout.t1);
            chatAttachAlertPhotoLayout.h0();
        }
    }
}
