package defpackage;

import java.lang.ref.WeakReference;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class r62 implements mw4 {
    public final WeakReference a;

    public r62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = new WeakReference(chatAttachAlertPhotoLayout);
    }

    @Override
    public final void a(jw4 jw4Var, int[] iArr) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a.get();
        if (chatAttachAlertPhotoLayout == null) {
            nw4.a().c(this);
            return;
        }
        boolean z = ChatAttachAlertPhotoLayout.J1;
        if (chatAttachAlertPhotoLayout.S != null) {
            if (jw4Var == chatAttachAlertPhotoLayout.i1 && chatAttachAlertPhotoLayout.j1 == null) {
                return;
            }
            chatAttachAlertPhotoLayout.j1 = jw4Var;
            gl.r(chatAttachAlertPhotoLayout.k1);
            chatAttachAlertPhotoLayout.g0();
        }
    }
}
