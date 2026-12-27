package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class aq0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public aq0(kq7 kq7Var, bx0 bx0Var, jp0 jp0Var) {
        this.a = (byte) 3;
        this.b = kq7Var;
        this.c = bx0Var;
        this.d = jp0Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                an.h3(new yn7(tL_error, (qhe) obj3, tLObject, (kq7) obj, (qhe) obj2, (byte) 3));
                return;
            case 1:
                an.h3(new yn7(tL_error, (qhe) ((x0) obj3), tLObject, (kq7) obj, (qhe) ((vo7) obj2), (byte) 2));
                return;
            case 2:
                oq0 oq0Var = (oq0) obj3;
                kq7 kq7Var = (kq7) obj;
                rq0 rq0Var = (rq0) obj2;
                if (tL_error != null) {
                    an.h3(new y20(oq0Var, tL_error, (byte) 13));
                    return;
                } else if (tLObject != null) {
                    kq7Var.f4((TLRPC.Updates) tLObject, false);
                    an.h3(new f00(rq0Var, (byte) 20));
                    return;
                } else {
                    return;
                }
            case 3:
                an.h3(new yn7(tLObject, (kq7) obj, (bx0) obj3, (jp0) obj2, tL_error));
                return;
            case 4:
                an.h3(new dm7((fr0) obj3, (CountDownLatch) obj2, tLObject, (wq0) obj, (byte) 11));
                return;
            case 5:
                an.h3(new dm7((fr0) obj3, (CountDownLatch) obj2, tLObject, (wq0) obj, (byte) 10));
                return;
            case 6:
                an.h3(new dm7((z71) obj3, tLObject, (d01) obj2, (hw0) obj, (byte) 14));
                return;
            case 7:
                an.h3(new yn7((hy0) obj3, tL_error, (String) obj2, (TLRPC.TL_inputInvoiceSlug) obj, tLObject, (byte) 5));
                return;
            case 8:
                an.h3(new yn7((hy0) obj3, tLObject, (String[]) obj2, tL_error, (df) obj));
                return;
            case 9:
                an.h3(new dm7((l71) obj3, tLObject, (TL_account.TL_businessChatLink) obj2, (bz1) obj, (byte) 16));
                return;
            case 10:
                final uh1 uh1Var = (uh1) obj3;
                final df dfVar = (df) obj2;
                ivc ivcVar = (ivc) obj;
                uh1Var.getClass();
                if (tL_error == null) {
                    an.h3(new fy0(uh1Var, dfVar, (TLRPC.User) tLObject, (byte) 14));
                    return;
                } else if ("USERNAME_NOT_MODIFIED".equals(tL_error.text)) {
                    an.h3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            df dfVar2 = dfVar;
                            uh1 uh1Var2 = uh1Var;
                            uh1Var2.getClass();
                            switch (b2) {
                                case 0:
                                    try {
                                        dfVar2.dismiss();
                                    } catch (Exception e) {
                                        mk4.g(e, true);
                                    }
                                    uh1Var2.finishFragment();
                                    return;
                                default:
                                    try {
                                        dfVar2.dismiss();
                                    } catch (Exception e2) {
                                        mk4.g(e2, true);
                                    }
                                    uh1Var2.u0();
                                    return;
                            }
                        }
                    });
                    return;
                } else if (!"USERNAME_PURCHASE_AVAILABLE".equals(tL_error.text) && !"USERNAME_INVALID".equals(tL_error.text)) {
                    an.h3(new dm7(uh1Var, dfVar, tL_error, ivcVar, (byte) 22));
                    return;
                } else {
                    an.h3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            df dfVar2 = dfVar;
                            uh1 uh1Var2 = uh1Var;
                            uh1Var2.getClass();
                            switch (b2) {
                                case 0:
                                    try {
                                        dfVar2.dismiss();
                                    } catch (Exception e) {
                                        mk4.g(e, true);
                                    }
                                    uh1Var2.finishFragment();
                                    return;
                                default:
                                    try {
                                        dfVar2.dismiss();
                                    } catch (Exception e2) {
                                        mk4.g(e2, true);
                                    }
                                    uh1Var2.u0();
                                    return;
                            }
                        }
                    });
                    return;
                }
            case 11:
                an.h3(new yn7((e) ((uh1) obj3), (String) obj2, tL_error, tLObject, (TLMethod) ((jrc) obj), (byte) 13));
                return;
            case 12:
                an.h3(new dm7((rj1) obj3, (CountDownLatch) obj2, tLObject, (oj1) obj, (byte) 26));
                return;
            case 13:
                an.h3(new dm7((rj1) obj3, (CountDownLatch) obj2, tLObject, (oj1) obj, (byte) 25));
                return;
            case 14:
                an.h3(new yn7((e) ((fl1) obj3), (String) obj2, tL_error, tLObject, (TLMethod) ((yxc) obj), (byte) 16));
                return;
            case 15:
                an.h3(new dm7((rx1) obj3, (ws1) obj2, tLObject, (yw0) obj, (byte) 28));
                return;
            case 16:
                rx1 rx1Var = (rx1) obj3;
                a5d a5dVar = (a5d) obj;
                an.h3(new pk0((df[]) obj2, (byte) 3));
                if (tL_error == null) {
                    rx1Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    an.h3(new dr1(rx1Var, tL_error, a5dVar, (byte) 0));
                    return;
                }
            case 17:
                rx1 rx1Var2 = (rx1) obj3;
                long[] jArr = (long[]) obj;
                an.r((xq1) obj2);
                rx1Var2.A5.k.voiceTranscriptionRated = true;
                rx1Var2.getMessagesStorage().i2(vh7.E0(rx1Var2.A5.k), rx1Var2.A5.i1(), rx1Var2.A5.k);
                bq1 bq1Var = new bq1(rx1Var2, (byte) 24);
                long j = 0;
                if (jArr[0] > 0) {
                    j = Math.max(0L, 300 - (SystemClock.elapsedRealtime() - jArr[0]));
                }
                an.i3(bq1Var, j);
                return;
            case 18:
                an.h3(new yn7((e) ((qd2) obj3), (String) obj2, tL_error, tLObject, (TLMethod) ((yxc) obj), (byte) 22));
                return;
            case 19:
                an.h3(new dr1((lk2) obj3, (TL_account.TL_connectedBot) obj2, (TL_account.TL_businessBotRecipients) obj, (byte) 22));
                return;
            case 20:
                an.h3(new yn7((h13) obj3, tL_error, tLObject, (ArrayList) obj2, (f7d) obj, (byte) 26));
                return;
            case 21:
                zp3 zp3Var = (zp3) obj3;
                zp3Var.getClass();
                an.h3(new yn7((a38) zp3Var, (Object) tLObject, (Object) ((TLRPC.UserFull) obj2), (Object) ((TL_account.TL_birthday) obj), tL_error, (byte) 27));
                return;
            case 22:
                an.h3(new dn3((zp3) obj3, (TLRPC.TL_attachMenuBot) obj2, (LaunchActivity) obj, (byte) 1));
                return;
            case 23:
                an.h3(new xq1((g84) obj3, (df[]) obj2, tLObject, (mgf) obj, (byte) 13));
                return;
            case 24:
                an.h3(new xq1((d94) obj3, (k8d) obj2, tLObject, (Runnable) obj, (byte) 14));
                return;
            case 25:
                an.h3(new jn4((xp4) obj3, (df) obj2, (qp7) obj, (byte) 3));
                return;
            case 26:
                an.h3(new jn4((hw4) obj3, (e) obj2, (ArrayList) obj, (byte) 4));
                return;
            case 27:
                an.h3(new j75((b85) obj3, tLObject, (TLRPC.UserFull) obj2, (TL_account.TL_birthday) obj, tL_error, (byte) 1));
                return;
            case 28:
                pl5 pl5Var = (pl5) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i = 0;
                    while (true) {
                        if (i < updates.updates.size()) {
                            x9c x9cVar = updates.updates.get(i);
                            if (x9cVar instanceof fcc) {
                                an.h3(new xq1(pl5Var, chat, inputPeer, (fcc) x9cVar, (byte) 29));
                            } else {
                                i++;
                            }
                        }
                    }
                    kq7.w1(pl5Var.m1.a).f4(updates, false);
                    return;
                }
                an.h3(new xe5(pl5Var, tL_error, (byte) 4));
                return;
            default:
                an.h3(new j75((pl5) obj3, (df) obj2, tLObject, (zfd) obj, tL_error));
                return;
        }
    }

    public aq0(qhe qheVar, kq7 kq7Var, qhe qheVar2, byte b) {
        this.a = b;
        this.c = qheVar;
        this.b = kq7Var;
        this.d = qheVar2;
    }

    public aq0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }
}
