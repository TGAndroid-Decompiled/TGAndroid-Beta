package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.TwoStepVerificationActivity;
public final class s5f implements RequestDelegate {
    public final byte a;
    public final TwoStepVerificationActivity b;

    public s5f(TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = twoStepVerificationActivity;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final TwoStepVerificationActivity twoStepVerificationActivity = this.b;
        switch (b) {
            case 0:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        String G;
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b2) {
                            case 0:
                                twoStepVerificationActivity2.B0();
                                if (tLObject2 instanceof r6d) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(twoStepVerificationActivity2.getParentActivity());
                                    alertDialog$Builder.g(fj6.M0(2131747363, null), null);
                                    String M0 = fj6.M0(2131745621, null);
                                    ze zeVar = alertDialog$Builder.a;
                                    zeVar.V = M0;
                                    zeVar.X = fj6.M0(2131745595, null);
                                    twoStepVerificationActivity2.showDialog(zeVar, new jk8(twoStepVerificationActivity2, (byte) 14));
                                    return;
                                } else if (tLObject2 instanceof s6d) {
                                    twoStepVerificationActivity2.H.pending_reset_date = ((s6d) tLObject2).until_date;
                                    twoStepVerificationActivity2.L0();
                                    return;
                                } else if (tLObject2 instanceof q6d) {
                                    int currentTime = ((q6d) tLObject2).retry_date - twoStepVerificationActivity2.getConnectionsManager().getCurrentTime();
                                    if (currentTime > 86400) {
                                        G = fj6.G(currentTime / 86400, "Days", new Object[0]);
                                    } else if (currentTime > 3600) {
                                        G = fj6.G(currentTime / 86400, "Hours", new Object[0]);
                                    } else if (currentTime > 60) {
                                        G = fj6.G(currentTime / 60, "Minutes", new Object[0]);
                                    } else {
                                        G = fj6.G(Math.max(1, currentTime), "Seconds", new Object[0]);
                                    }
                                    twoStepVerificationActivity2.J0(fj6.M0(2131745621, null), fj6.a0("ResetPasswordWait", null, 2131745620, G));
                                    return;
                                } else {
                                    return;
                                }
                            default:
                                if (mob.d(psb.boolTrue, tLObject2)) {
                                    twoStepVerificationActivity2.H.pending_reset_date = 0;
                                    twoStepVerificationActivity2.L0();
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 1:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b2) {
                            case 0:
                                twoStepVerificationActivity2.u0(tLObject2, tL_error2);
                                return;
                            case 1:
                                twoStepVerificationActivity2.q0(tLObject2, tL_error2);
                                return;
                            case 2:
                                twoStepVerificationActivity2.x0(tLObject2, tL_error2);
                                return;
                            case 3:
                                twoStepVerificationActivity2.o0(tLObject2, tL_error2);
                                return;
                            default:
                                twoStepVerificationActivity2.p0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 2:
                twoStepVerificationActivity.getClass();
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b2) {
                            case 0:
                                twoStepVerificationActivity2.u0(tLObject2, tL_error2);
                                return;
                            case 1:
                                twoStepVerificationActivity2.q0(tLObject2, tL_error2);
                                return;
                            case 2:
                                twoStepVerificationActivity2.x0(tLObject2, tL_error2);
                                return;
                            case 3:
                                twoStepVerificationActivity2.o0(tLObject2, tL_error2);
                                return;
                            default:
                                twoStepVerificationActivity2.p0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 3:
                twoStepVerificationActivity.getClass();
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b2) {
                            case 0:
                                twoStepVerificationActivity2.u0(tLObject2, tL_error2);
                                return;
                            case 1:
                                twoStepVerificationActivity2.q0(tLObject2, tL_error2);
                                return;
                            case 2:
                                twoStepVerificationActivity2.x0(tLObject2, tL_error2);
                                return;
                            case 3:
                                twoStepVerificationActivity2.o0(tLObject2, tL_error2);
                                return;
                            default:
                                twoStepVerificationActivity2.p0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 4:
                twoStepVerificationActivity.getClass();
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b2) {
                            case 0:
                                twoStepVerificationActivity2.u0(tLObject2, tL_error2);
                                return;
                            case 1:
                                twoStepVerificationActivity2.q0(tLObject2, tL_error2);
                                return;
                            case 2:
                                twoStepVerificationActivity2.x0(tLObject2, tL_error2);
                                return;
                            case 3:
                                twoStepVerificationActivity2.o0(tLObject2, tL_error2);
                                return;
                            default:
                                twoStepVerificationActivity2.p0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 5:
                twoStepVerificationActivity.getClass();
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b2) {
                            case 0:
                                twoStepVerificationActivity2.u0(tLObject2, tL_error2);
                                return;
                            case 1:
                                twoStepVerificationActivity2.q0(tLObject2, tL_error2);
                                return;
                            case 2:
                                twoStepVerificationActivity2.x0(tLObject2, tL_error2);
                                return;
                            case 3:
                                twoStepVerificationActivity2.o0(tLObject2, tL_error2);
                                return;
                            default:
                                twoStepVerificationActivity2.p0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            default:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        String G;
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b2) {
                            case 0:
                                twoStepVerificationActivity2.B0();
                                if (tLObject2 instanceof r6d) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(twoStepVerificationActivity2.getParentActivity());
                                    alertDialog$Builder.g(fj6.M0(2131747363, null), null);
                                    String M0 = fj6.M0(2131745621, null);
                                    ze zeVar = alertDialog$Builder.a;
                                    zeVar.V = M0;
                                    zeVar.X = fj6.M0(2131745595, null);
                                    twoStepVerificationActivity2.showDialog(zeVar, new jk8(twoStepVerificationActivity2, (byte) 14));
                                    return;
                                } else if (tLObject2 instanceof s6d) {
                                    twoStepVerificationActivity2.H.pending_reset_date = ((s6d) tLObject2).until_date;
                                    twoStepVerificationActivity2.L0();
                                    return;
                                } else if (tLObject2 instanceof q6d) {
                                    int currentTime = ((q6d) tLObject2).retry_date - twoStepVerificationActivity2.getConnectionsManager().getCurrentTime();
                                    if (currentTime > 86400) {
                                        G = fj6.G(currentTime / 86400, "Days", new Object[0]);
                                    } else if (currentTime > 3600) {
                                        G = fj6.G(currentTime / 86400, "Hours", new Object[0]);
                                    } else if (currentTime > 60) {
                                        G = fj6.G(currentTime / 60, "Minutes", new Object[0]);
                                    } else {
                                        G = fj6.G(Math.max(1, currentTime), "Seconds", new Object[0]);
                                    }
                                    twoStepVerificationActivity2.J0(fj6.M0(2131745621, null), fj6.a0("ResetPasswordWait", null, 2131745620, G));
                                    return;
                                } else {
                                    return;
                                }
                            default:
                                if (mob.d(psb.boolTrue, tLObject2)) {
                                    twoStepVerificationActivity2.H.pending_reset_date = 0;
                                    twoStepVerificationActivity2.L0();
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
        }
    }
}
