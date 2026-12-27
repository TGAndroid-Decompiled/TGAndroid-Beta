package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class rg2 implements RequestDelegate {
    public final byte a;
    public final wg2 b;

    public rg2(wg2 wg2Var, byte b) {
        this.a = b;
        this.b = wg2Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final wg2 wg2Var = this.b;
        switch (b) {
            case 0:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                wg2 wg2Var2 = wg2Var;
                                wg2Var2.N = elapsedRealtime;
                                wg2Var2.O = false;
                                if (tLObject2 != null) {
                                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                                    kq7.w1(wg2Var2.C.a).q4(groupparticipants.users, false);
                                    kq7.w1(wg2Var2.C.a).j4(groupparticipants.chats, false);
                                    TLRPC.GroupCall groupCall = wg2Var2.b;
                                    int i = groupCall.participants_count;
                                    int i2 = groupparticipants.count;
                                    if (i != i2) {
                                        groupCall.participants_count = i2;
                                        if (a41.a) {
                                            w50.q(wg2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        e38.f(wg2Var2.C.a).k(168, Long.valueOf(wg2Var2.c), Long.valueOf(wg2Var2.b.id), Boolean.FALSE);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                boolean z = tLObject2 instanceof TL_phone.groupCall;
                                wg2 wg2Var3 = wg2Var;
                                if (z) {
                                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                                    wg2Var3.b = groupcall.call;
                                    kq7.w1(wg2Var3.C.a).q4(groupcall.users, false);
                                    kq7.w1(wg2Var3.C.a).j4(groupcall.chats, false);
                                    ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
                                    String str = groupcall.participants_next_offset;
                                    TLRPC.GroupCall groupCall2 = groupcall.call;
                                    wg2Var3.n(arrayList, true, "", str, groupCall2.version, groupCall2.participants_count);
                                    return;
                                }
                                wg2Var3.getClass();
                                return;
                        }
                    }
                });
                return;
            case 1:
                wg2Var.getClass();
                if (tLObject != null) {
                    kq7.w1(wg2Var.C.a).f4((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 2:
                wg2Var.getClass();
                if (tLObject != null) {
                    kq7.w1(wg2Var.C.a).f4((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            default:
                wg2Var.getClass();
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                wg2 wg2Var2 = wg2Var;
                                wg2Var2.N = elapsedRealtime;
                                wg2Var2.O = false;
                                if (tLObject2 != null) {
                                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                                    kq7.w1(wg2Var2.C.a).q4(groupparticipants.users, false);
                                    kq7.w1(wg2Var2.C.a).j4(groupparticipants.chats, false);
                                    TLRPC.GroupCall groupCall = wg2Var2.b;
                                    int i = groupCall.participants_count;
                                    int i2 = groupparticipants.count;
                                    if (i != i2) {
                                        groupCall.participants_count = i2;
                                        if (a41.a) {
                                            w50.q(wg2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        e38.f(wg2Var2.C.a).k(168, Long.valueOf(wg2Var2.c), Long.valueOf(wg2Var2.b.id), Boolean.FALSE);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                boolean z = tLObject2 instanceof TL_phone.groupCall;
                                wg2 wg2Var3 = wg2Var;
                                if (z) {
                                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                                    wg2Var3.b = groupcall.call;
                                    kq7.w1(wg2Var3.C.a).q4(groupcall.users, false);
                                    kq7.w1(wg2Var3.C.a).j4(groupcall.chats, false);
                                    ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
                                    String str = groupcall.participants_next_offset;
                                    TLRPC.GroupCall groupCall2 = groupcall.call;
                                    wg2Var3.n(arrayList, true, "", str, groupCall2.version, groupCall2.participants_count);
                                    return;
                                }
                                wg2Var3.getClass();
                                return;
                        }
                    }
                });
                return;
        }
    }
}
