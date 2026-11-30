package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PremiumPreviewFragment;
public final class kl1 implements Runnable {
    public final byte a;
    public final cv1 b;
    public final boolean c;

    public kl1(cv1 cv1Var, int i) {
        this.a = (byte) 4;
        this.b = cv1Var;
        this.c = i;
    }

    @Override
    public final void run() {
        int i;
        String str;
        int i2;
        int i3;
        fc2 fc2Var;
        a77 messageObject;
        byte b = this.a;
        boolean z = this.c;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                cv1Var.e = cv1Var.getMessagesController().M0(Long.valueOf(cv1Var.e.id));
                if (cv1Var.X7()) {
                    TLRPC.Chat chat = cv1Var.e;
                    if (chat.in_news || !gd2.r0(chat)) {
                        cv1Var.ub = false;
                        if (z && !cv1Var.e.in_news) {
                            cv1Var.O4(true, false, true);
                            return;
                        }
                        if (cv1Var.e.in_news) {
                            i = 2131752488;
                        } else {
                            i = 2131752490;
                        }
                        cv1Var.Xb(i);
                    }
                }
                cv1Var.Oc(false);
                return;
            case 1:
                if (z) {
                    str = "upload_speed";
                } else {
                    str = "download_speed";
                }
                cv1Var.presentFragment(new PremiumPreviewFragment(0, str));
                return;
            case 2:
                cv1Var.getNotificationsController().G(cv1Var.l6, 0L, !z ? 1 : 0);
                cv1Var.Oc(false);
                if (z) {
                    i2 = 2131752302;
                } else {
                    i2 = 2131752380;
                }
                cv1Var.Xb(i2);
                return;
            case 3:
                cv1Var.getMessagesController().b(!z ? 1 : 0, 0, cv1Var.l6);
                if (z) {
                    i3 = 2131752232;
                } else {
                    i3 = 2131752425;
                }
                cv1Var.Xb(i3);
                return;
            case 4:
                yq1 yq1Var = cv1Var.A0;
                if (yq1Var != null) {
                    int childCount = yq1Var.getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = cv1Var.A0.getChildAt(i4);
                        if ((childAt instanceof fc2) && (messageObject = (fc2Var = (fc2) childAt).getMessageObject()) != null && messageObject.T(cv1Var.V3)) {
                            fc2Var.J3(z ? 1 : 0, true, true);
                        }
                    }
                }
                cv1Var.V3 = null;
                return;
            default:
                cv1Var.fd(0, z);
                return;
        }
    }

    public kl1(cv1 cv1Var, boolean z, byte b) {
        this.a = b;
        this.b = cv1Var;
        this.c = z;
    }
}
