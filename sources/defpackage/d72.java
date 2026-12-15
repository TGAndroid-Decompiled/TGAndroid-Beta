package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class d72 implements sg9 {
    public final byte a;
    public final Object b;

    public d72(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(View view) {
        switch (this.a) {
            case 0:
                return;
            default:
                ((m45) this.b).i++;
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
                if ((view instanceof ug8) && (view.getTag() instanceof Integer)) {
                    chatAttachAlertPhotoLayout.S.L((ug8) view, ((Integer) view.getTag()).intValue());
                }
                boolean z = ChatAttachAlertPhotoLayout.W1;
                chatAttachAlertPhotoLayout.W0(view, chatAttachAlertPhotoLayout.s0());
                return;
            default:
                ((m45) obj).i++;
                return;
        }
    }

    private final void a(View view) {
    }
}
