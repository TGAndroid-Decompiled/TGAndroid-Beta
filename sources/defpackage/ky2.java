package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ky2 implements RequestDelegate {
    public final byte a;
    public final gz2 b;

    public ky2(gz2 gz2Var, byte b) {
        this.a = b;
        this.b = gz2Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final gz2 gz2Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        gz2 gz2Var2 = gz2Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    gz2Var2.L = ((TLRPC.TL_accountDaysTTL) tLObject2).days;
                                    gz2Var2.K = (byte) 2;
                                } else {
                                    gz2Var2.K = (byte) 0;
                                }
                                gz2Var2.getNotificationCenter().k(50, new Object[0]);
                                return;
                            default:
                                if (tL_error2 == null) {
                                    gz2Var2.b0 = (TLRPC.GlobalPrivacySettings) tLObject2;
                                    gz2Var2.J = (byte) 2;
                                } else {
                                    gz2Var2.J = (byte) 0;
                                }
                                gz2Var2.getNotificationCenter().k(50, new Object[0]);
                                return;
                        }
                    }
                });
                return;
            case 1:
                if (tLObject != null) {
                    TLRPC.TL_help_inviteText tL_help_inviteText = (TLRPC.TL_help_inviteText) tLObject;
                    if (tL_help_inviteText.message.length() != 0) {
                        cm.f3(new fi2(gz2Var, tL_help_inviteText, (byte) 1));
                        return;
                    }
                    return;
                }
                return;
            default:
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        gz2 gz2Var2 = gz2Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    gz2Var2.L = ((TLRPC.TL_accountDaysTTL) tLObject2).days;
                                    gz2Var2.K = (byte) 2;
                                } else {
                                    gz2Var2.K = (byte) 0;
                                }
                                gz2Var2.getNotificationCenter().k(50, new Object[0]);
                                return;
                            default:
                                if (tL_error2 == null) {
                                    gz2Var2.b0 = (TLRPC.GlobalPrivacySettings) tLObject2;
                                    gz2Var2.J = (byte) 2;
                                } else {
                                    gz2Var2.J = (byte) 0;
                                }
                                gz2Var2.getNotificationCenter().k(50, new Object[0]);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
