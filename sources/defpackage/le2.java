package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class le2 implements RequestDelegate {
    public final byte a;
    public final qe2 b;

    public le2(qe2 qe2Var, byte b) {
        this.a = b;
        this.b = qe2Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final qe2 qe2Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                qe2 qe2Var2 = qe2Var;
                                qe2Var2.N = elapsedRealtime;
                                qe2Var2.O = false;
                                if (tLObject2 != null) {
                                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                                    qh7.s1(qe2Var2.C.a).k4(groupparticipants.users, false);
                                    qh7.s1(qe2Var2.C.a).d4(groupparticipants.chats, false);
                                    TLRPC.GroupCall groupCall = qe2Var2.b;
                                    int i = groupCall.participants_count;
                                    int i2 = groupparticipants.count;
                                    if (i != i2) {
                                        groupCall.participants_count = i2;
                                        if (j21.a) {
                                            f10.q(qe2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        yt7.f(qe2Var2.C.a).k(168, Long.valueOf(qe2Var2.c), Long.valueOf(qe2Var2.b.id), Boolean.FALSE);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                boolean z = tLObject2 instanceof TL_phone.groupCall;
                                qe2 qe2Var3 = qe2Var;
                                if (z) {
                                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                                    qe2Var3.b = groupcall.call;
                                    qh7.s1(qe2Var3.C.a).k4(groupcall.users, false);
                                    qh7.s1(qe2Var3.C.a).d4(groupcall.chats, false);
                                    ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
                                    String str = groupcall.participants_next_offset;
                                    TLRPC.GroupCall groupCall2 = groupcall.call;
                                    qe2Var3.n(arrayList, true, "", str, groupCall2.version, groupCall2.participants_count);
                                    return;
                                }
                                qe2Var3.getClass();
                                return;
                        }
                    }
                });
                return;
            case 1:
                qe2Var.getClass();
                if (tLObject != null) {
                    qh7.s1(qe2Var.C.a).Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 2:
                qe2Var.getClass();
                if (tLObject != null) {
                    qh7.s1(qe2Var.C.a).Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            default:
                qe2Var.getClass();
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                qe2 qe2Var2 = qe2Var;
                                qe2Var2.N = elapsedRealtime;
                                qe2Var2.O = false;
                                if (tLObject2 != null) {
                                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                                    qh7.s1(qe2Var2.C.a).k4(groupparticipants.users, false);
                                    qh7.s1(qe2Var2.C.a).d4(groupparticipants.chats, false);
                                    TLRPC.GroupCall groupCall = qe2Var2.b;
                                    int i = groupCall.participants_count;
                                    int i2 = groupparticipants.count;
                                    if (i != i2) {
                                        groupCall.participants_count = i2;
                                        if (j21.a) {
                                            f10.q(qe2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        yt7.f(qe2Var2.C.a).k(168, Long.valueOf(qe2Var2.c), Long.valueOf(qe2Var2.b.id), Boolean.FALSE);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                boolean z = tLObject2 instanceof TL_phone.groupCall;
                                qe2 qe2Var3 = qe2Var;
                                if (z) {
                                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                                    qe2Var3.b = groupcall.call;
                                    qh7.s1(qe2Var3.C.a).k4(groupcall.users, false);
                                    qh7.s1(qe2Var3.C.a).d4(groupcall.chats, false);
                                    ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
                                    String str = groupcall.participants_next_offset;
                                    TLRPC.GroupCall groupCall2 = groupcall.call;
                                    qe2Var3.n(arrayList, true, "", str, groupCall2.version, groupCall2.participants_count);
                                    return;
                                }
                                qe2Var3.getClass();
                                return;
                        }
                    }
                });
                return;
        }
    }
}
