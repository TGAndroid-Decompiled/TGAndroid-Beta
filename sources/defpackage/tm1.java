package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PremiumPreviewFragment;
public final class tm1 implements Runnable {
    public final byte a;
    public final hw1 b;
    public final boolean c;

    public tm1(hw1 hw1Var, int i) {
        this.a = (byte) 4;
        this.b = hw1Var;
        this.c = i;
    }

    @Override
    public final void run() {
        int i;
        String str;
        int i2;
        int i3;
        td2 td2Var;
        ca7 messageObject;
        byte b = this.a;
        boolean z = this.c;
        hw1 hw1Var = this.b;
        switch (b) {
            case 0:
                hw1Var.e = hw1Var.getMessagesController().M0(Long.valueOf(hw1Var.e.id));
                if (hw1Var.Z7()) {
                    TLRPC.Chat chat = hw1Var.e;
                    if (chat.in_news || !ve2.r0(chat)) {
                        hw1Var.yb = false;
                        if (z && !hw1Var.e.in_news) {
                            hw1Var.Q4(true, false, true);
                            return;
                        }
                        if (hw1Var.e.in_news) {
                            i = 2131752490;
                        } else {
                            i = 2131752492;
                        }
                        hw1Var.ac(i);
                        if (z && hw1Var.e.in_news) {
                            pn1 pn1Var = hw1Var.Db;
                            if (hw1Var.Z7() && !hw1Var.isFinishing()) {
                                hw1Var.zb = true;
                                am.r(pn1Var);
                                am.g3(pn1Var, 3000L);
                            }
                        }
                    }
                }
                hw1Var.Rc(hw1Var.zb);
                return;
            case 1:
                if (z) {
                    str = "upload_speed";
                } else {
                    str = "download_speed";
                }
                hw1Var.presentFragment(new PremiumPreviewFragment(0, str));
                return;
            case 2:
                hw1Var.getNotificationsController().G(hw1Var.l6, 0L, !z ? 1 : 0);
                hw1Var.Rc(false);
                if (z) {
                    i2 = 2131752304;
                } else {
                    i2 = 2131752382;
                }
                hw1Var.ac(i2);
                return;
            case 3:
                hw1Var.getMessagesController().b(!z ? 1 : 0, 0, hw1Var.l6);
                if (z) {
                    i3 = 2131752234;
                } else {
                    i3 = 2131752427;
                }
                hw1Var.ac(i3);
                return;
            case 4:
                fs1 fs1Var = hw1Var.A0;
                if (fs1Var != null) {
                    int childCount = fs1Var.getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = hw1Var.A0.getChildAt(i4);
                        if ((childAt instanceof td2) && (messageObject = (td2Var = (td2) childAt).getMessageObject()) != null && messageObject.T(hw1Var.V3)) {
                            td2Var.L3(z ? 1 : 0, true, true);
                        }
                    }
                }
                hw1Var.V3 = null;
                return;
            default:
                hw1Var.jd(0, z);
                return;
        }
    }

    public tm1(hw1 hw1Var, boolean z, byte b) {
        this.a = b;
        this.b = hw1Var;
        this.c = z;
    }
}
