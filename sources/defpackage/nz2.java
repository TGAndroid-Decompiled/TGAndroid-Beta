package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class nz2 implements RequestDelegate {
    public final byte a;
    public final j03 b;

    public nz2(j03 j03Var, byte b) {
        this.a = b;
        this.b = j03Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final j03 j03Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        j03 j03Var2 = j03Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    j03Var2.L = ((TLRPC.TL_accountDaysTTL) tLObject2).days;
                                    j03Var2.K = (byte) 2;
                                } else {
                                    j03Var2.K = (byte) 0;
                                }
                                j03Var2.getNotificationCenter().k(50, new Object[0]);
                                return;
                            default:
                                if (tL_error2 == null) {
                                    j03Var2.b0 = (TLRPC.GlobalPrivacySettings) tLObject2;
                                    j03Var2.J = (byte) 2;
                                } else {
                                    j03Var2.J = (byte) 0;
                                }
                                j03Var2.getNotificationCenter().k(50, new Object[0]);
                                return;
                        }
                    }
                });
                return;
            case 1:
                if (tLObject != null) {
                    TLRPC.TL_help_inviteText tL_help_inviteText = (TLRPC.TL_help_inviteText) tLObject;
                    if (tL_help_inviteText.message.length() != 0) {
                        cn.g3(new jj2(j03Var, tL_help_inviteText, (byte) 1));
                        return;
                    }
                    return;
                }
                return;
            default:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        j03 j03Var2 = j03Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    j03Var2.L = ((TLRPC.TL_accountDaysTTL) tLObject2).days;
                                    j03Var2.K = (byte) 2;
                                } else {
                                    j03Var2.K = (byte) 0;
                                }
                                j03Var2.getNotificationCenter().k(50, new Object[0]);
                                return;
                            default:
                                if (tL_error2 == null) {
                                    j03Var2.b0 = (TLRPC.GlobalPrivacySettings) tLObject2;
                                    j03Var2.J = (byte) 2;
                                } else {
                                    j03Var2.J = (byte) 0;
                                }
                                j03Var2.getNotificationCenter().k(50, new Object[0]);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
