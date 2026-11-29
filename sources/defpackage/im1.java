package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PremiumPreviewFragment;
public final class im1 implements Runnable {
    public final byte a;
    public final zv1 b;
    public final boolean c;

    public im1(zv1 zv1Var, int i) {
        this.a = (byte) 4;
        this.b = zv1Var;
        this.c = i;
    }

    @Override
    public final void run() {
        int i;
        String str;
        int i2;
        int i3;
        bd2 bd2Var;
        s67 messageObject;
        byte b = this.a;
        boolean z = this.c;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.e = zv1Var.getMessagesController().N0(Long.valueOf(zv1Var.e.id));
                if (zv1Var.Z7()) {
                    TLRPC.Chat chat = zv1Var.e;
                    if (chat.in_news || !de2.r0(chat)) {
                        zv1Var.tb = false;
                        if (z && !zv1Var.e.in_news) {
                            zv1Var.P4(true, false, true);
                            return;
                        }
                        if (zv1Var.e.in_news) {
                            i = 2131752464;
                        } else {
                            i = 2131752466;
                        }
                        zv1Var.Zb(i);
                    }
                }
                zv1Var.Qc(false);
                return;
            case 1:
                if (z) {
                    str = "upload_speed";
                } else {
                    str = "download_speed";
                }
                zv1Var.presentFragment(new PremiumPreviewFragment(0, str));
                return;
            case 2:
                zv1Var.getNotificationsController().G(zv1Var.l6, 0L, !z ? 1 : 0);
                zv1Var.Qc(false);
                if (z) {
                    i2 = 2131752278;
                } else {
                    i2 = 2131752356;
                }
                zv1Var.Zb(i2);
                return;
            case 3:
                zv1Var.getMessagesController().b(!z ? 1 : 0, 0, zv1Var.l6);
                if (z) {
                    i3 = 2131752208;
                } else {
                    i3 = 2131752401;
                }
                zv1Var.Zb(i3);
                return;
            case 4:
                wr1 wr1Var = zv1Var.A0;
                if (wr1Var != null) {
                    int childCount = wr1Var.getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = zv1Var.A0.getChildAt(i4);
                        if ((childAt instanceof bd2) && (messageObject = (bd2Var = (bd2) childAt).getMessageObject()) != null && messageObject.T(zv1Var.V3)) {
                            bd2Var.J3(z ? 1 : 0, true, true);
                        }
                    }
                }
                zv1Var.V3 = null;
                return;
            default:
                zv1Var.hd(0, z);
                return;
        }
    }

    public im1(zv1 zv1Var, boolean z, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = z;
    }
}
