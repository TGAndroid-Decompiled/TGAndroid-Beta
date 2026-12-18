package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PremiumPreviewFragment;
public final class nn1 implements Runnable {
    public final byte a;
    public final zw1 b;
    public final boolean c;

    public nn1(zw1 zw1Var, int i) {
        this.a = (byte) 4;
        this.b = zw1Var;
        this.c = i;
    }

    @Override
    public final void run() {
        int i;
        String str;
        int i2;
        int i3;
        bf2 bf2Var;
        ug7 messageObject;
        byte b = this.a;
        boolean z = this.c;
        zw1 zw1Var = this.b;
        switch (b) {
            case 0:
                zw1Var.e = zw1Var.getMessagesController().M0(Long.valueOf(zw1Var.e.id));
                if (zw1Var.c8()) {
                    TLRPC.Chat chat = zw1Var.e;
                    if (chat.in_news || !dg2.r0(chat)) {
                        zw1Var.Bb = false;
                        if (z && !zw1Var.e.in_news) {
                            zw1Var.V4(true, false, true);
                            return;
                        }
                        if (zw1Var.e.in_news) {
                            i = 2131752490;
                        } else {
                            i = 2131752492;
                        }
                        zw1Var.fc(i);
                        if (z && zw1Var.e.in_news) {
                            ko1 ko1Var = zw1Var.Gb;
                            if (zw1Var.c8() && !zw1Var.isFinishing()) {
                                zw1Var.Cb = true;
                                cm.r(ko1Var);
                                cm.g3(ko1Var, 3000L);
                            }
                        }
                    }
                }
                zw1Var.Vc(zw1Var.Cb);
                return;
            case 1:
                if (z) {
                    str = "upload_speed";
                } else {
                    str = "download_speed";
                }
                zw1Var.presentFragment(new PremiumPreviewFragment(0, str));
                return;
            case 2:
                zw1Var.getNotificationsController().G(zw1Var.o6, 0L, !z ? 1 : 0);
                zw1Var.Vc(false);
                if (z) {
                    i2 = 2131752304;
                } else {
                    i2 = 2131752382;
                }
                zw1Var.fc(i2);
                return;
            case 3:
                zw1Var.getMessagesController().b(!z ? 1 : 0, 0, zw1Var.o6);
                if (z) {
                    i3 = 2131752234;
                } else {
                    i3 = 2131752427;
                }
                zw1Var.fc(i3);
                return;
            case 4:
                xs1 xs1Var = zw1Var.D0;
                if (xs1Var != null) {
                    int childCount = xs1Var.getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = zw1Var.D0.getChildAt(i4);
                        if ((childAt instanceof bf2) && (messageObject = (bf2Var = (bf2) childAt).getMessageObject()) != null && messageObject.T(zw1Var.Y3)) {
                            bf2Var.Q3(z ? 1 : 0, true, true);
                        }
                    }
                }
                zw1Var.Y3 = null;
                return;
            default:
                zw1Var.od(0, z);
                return;
        }
    }

    public nn1(zw1 zw1Var, boolean z, byte b) {
        this.a = b;
        this.b = zw1Var;
        this.c = z;
    }
}
