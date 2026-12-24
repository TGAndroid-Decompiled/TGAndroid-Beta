package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class lo1 implements Runnable {
    public final byte a;
    public final yx1 b;
    public final boolean c;

    public lo1(yx1 yx1Var, int i) {
        this.a = (byte) 3;
        this.b = yx1Var;
        this.c = i;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        int i3;
        eg2 eg2Var;
        fi7 messageObject;
        byte b = this.a;
        boolean z = this.c;
        yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                yx1Var.e = yx1Var.getMessagesController().N0(Long.valueOf(yx1Var.e.id));
                if (yx1Var.d8()) {
                    TLRPC.Chat chat = yx1Var.e;
                    if (chat.in_news || !hh2.r0(chat)) {
                        yx1Var.Db = false;
                        if (z && !yx1Var.e.in_news) {
                            yx1Var.V4(true, false, true);
                            return;
                        }
                        if (yx1Var.e.in_news) {
                            i = 2131752458;
                        } else {
                            i = 2131752460;
                        }
                        yx1Var.jc(i);
                        if (z && yx1Var.e.in_news) {
                            xo1 xo1Var = yx1Var.Ib;
                            if (yx1Var.d8() && !yx1Var.isFinishing()) {
                                yx1Var.Eb = true;
                                cn.r(xo1Var);
                                cn.h3(xo1Var, 3000L);
                            }
                        }
                    }
                }
                yx1Var.bd(yx1Var.Eb);
                return;
            case 1:
                yx1Var.getNotificationsController().G(yx1Var.p6, 0L, !z ? 1 : 0);
                yx1Var.bd(false);
                if (z) {
                    i2 = 2131752269;
                } else {
                    i2 = 2131752347;
                }
                yx1Var.jc(i2);
                return;
            case 2:
                yx1Var.getMessagesController().b(!z ? 1 : 0, 0, yx1Var.p6);
                if (z) {
                    i3 = 2131752199;
                } else {
                    i3 = 2131752395;
                }
                yx1Var.jc(i3);
                return;
            case 3:
                vt1 vt1Var = yx1Var.E0;
                if (vt1Var != null) {
                    int childCount = vt1Var.getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = yx1Var.E0.getChildAt(i4);
                        if ((childAt instanceof eg2) && (messageObject = (eg2Var = (eg2) childAt).getMessageObject()) != null && messageObject.U(yx1Var.Z3)) {
                            eg2Var.Z3(z ? 1 : 0, true, true);
                        }
                    }
                }
                yx1Var.Z3 = null;
                return;
            default:
                yx1Var.ud(0, z);
                return;
        }
    }

    public lo1(yx1 yx1Var, boolean z, byte b) {
        this.a = b;
        this.b = yx1Var;
        this.c = z;
    }
}
