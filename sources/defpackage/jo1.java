package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class jo1 implements Runnable {
    public final byte a;
    public final wx1 b;
    public final boolean c;

    public jo1(wx1 wx1Var, int i) {
        this.a = (byte) 3;
        this.b = wx1Var;
        this.c = i;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        int i3;
        dg2 dg2Var;
        qh7 messageObject;
        byte b = this.a;
        boolean z = this.c;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                wx1Var.e = wx1Var.getMessagesController().O0(Long.valueOf(wx1Var.e.id));
                if (wx1Var.e8()) {
                    TLRPC.Chat chat = wx1Var.e;
                    if (chat.in_news || !fh2.r0(chat)) {
                        wx1Var.Db = false;
                        if (z && !wx1Var.e.in_news) {
                            wx1Var.V4(true, false, true);
                            return;
                        }
                        if (wx1Var.e.in_news) {
                            i = 2131752458;
                        } else {
                            i = 2131752460;
                        }
                        wx1Var.kc(i);
                        if (z && wx1Var.e.in_news) {
                            vo1 vo1Var = wx1Var.Ib;
                            if (wx1Var.e8() && !wx1Var.isFinishing()) {
                                wx1Var.Eb = true;
                                cn.r(vo1Var);
                                cn.h3(vo1Var, 3000L);
                            }
                        }
                    }
                }
                wx1Var.cd(wx1Var.Eb);
                return;
            case 1:
                wx1Var.getNotificationsController().G(wx1Var.p6, 0L, !z ? 1 : 0);
                wx1Var.cd(false);
                if (z) {
                    i2 = 2131752269;
                } else {
                    i2 = 2131752347;
                }
                wx1Var.kc(i2);
                return;
            case 2:
                wx1Var.getMessagesController().b(!z ? 1 : 0, 0, wx1Var.p6);
                if (z) {
                    i3 = 2131752199;
                } else {
                    i3 = 2131752395;
                }
                wx1Var.kc(i3);
                return;
            case 3:
                tt1 tt1Var = wx1Var.E0;
                if (tt1Var != null) {
                    int childCount = tt1Var.getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = wx1Var.E0.getChildAt(i4);
                        if ((childAt instanceof dg2) && (messageObject = (dg2Var = (dg2) childAt).getMessageObject()) != null && messageObject.U(wx1Var.Z3)) {
                            dg2Var.Z3(z ? 1 : 0, true, true);
                        }
                    }
                }
                wx1Var.Z3 = null;
                return;
            default:
                wx1Var.vd(0, z);
                return;
        }
    }

    public jo1(wx1 wx1Var, boolean z, byte b) {
        this.a = b;
        this.b = wx1Var;
        this.c = z;
    }
}
