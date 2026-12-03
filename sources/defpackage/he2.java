package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class he2 implements RequestDelegate {
    public final byte a;
    public final me2 b;

    public he2(me2 me2Var, byte b) {
        this.a = b;
        this.b = me2Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final me2 me2Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                me2 me2Var2 = me2Var;
                                me2Var2.N = elapsedRealtime;
                                me2Var2.O = false;
                                if (tLObject2 != null) {
                                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                                    ah7.s1(me2Var2.C.a).k4(groupparticipants.users, false);
                                    ah7.s1(me2Var2.C.a).d4(groupparticipants.chats, false);
                                    TLRPC.GroupCall groupCall = me2Var2.b;
                                    int i = groupCall.participants_count;
                                    int i2 = groupparticipants.count;
                                    if (i != i2) {
                                        groupCall.participants_count = i2;
                                        if (e21.a) {
                                            a10.q(me2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        es7.f(me2Var2.C.a).k(166, Long.valueOf(me2Var2.c), Long.valueOf(me2Var2.b.id), Boolean.FALSE);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                boolean z = tLObject2 instanceof TL_phone.groupCall;
                                me2 me2Var3 = me2Var;
                                if (z) {
                                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                                    me2Var3.b = groupcall.call;
                                    ah7.s1(me2Var3.C.a).k4(groupcall.users, false);
                                    ah7.s1(me2Var3.C.a).d4(groupcall.chats, false);
                                    ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
                                    String str = groupcall.participants_next_offset;
                                    TLRPC.GroupCall groupCall2 = groupcall.call;
                                    me2Var3.n(arrayList, true, "", str, groupCall2.version, groupCall2.participants_count);
                                    return;
                                }
                                me2Var3.getClass();
                                return;
                        }
                    }
                });
                return;
            case 1:
                me2Var.getClass();
                if (tLObject != null) {
                    ah7.s1(me2Var.C.a).Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 2:
                me2Var.getClass();
                if (tLObject != null) {
                    ah7.s1(me2Var.C.a).Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            default:
                me2Var.getClass();
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                me2 me2Var2 = me2Var;
                                me2Var2.N = elapsedRealtime;
                                me2Var2.O = false;
                                if (tLObject2 != null) {
                                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                                    ah7.s1(me2Var2.C.a).k4(groupparticipants.users, false);
                                    ah7.s1(me2Var2.C.a).d4(groupparticipants.chats, false);
                                    TLRPC.GroupCall groupCall = me2Var2.b;
                                    int i = groupCall.participants_count;
                                    int i2 = groupparticipants.count;
                                    if (i != i2) {
                                        groupCall.participants_count = i2;
                                        if (e21.a) {
                                            a10.q(me2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        es7.f(me2Var2.C.a).k(166, Long.valueOf(me2Var2.c), Long.valueOf(me2Var2.b.id), Boolean.FALSE);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                boolean z = tLObject2 instanceof TL_phone.groupCall;
                                me2 me2Var3 = me2Var;
                                if (z) {
                                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                                    me2Var3.b = groupcall.call;
                                    ah7.s1(me2Var3.C.a).k4(groupcall.users, false);
                                    ah7.s1(me2Var3.C.a).d4(groupcall.chats, false);
                                    ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
                                    String str = groupcall.participants_next_offset;
                                    TLRPC.GroupCall groupCall2 = groupcall.call;
                                    me2Var3.n(arrayList, true, "", str, groupCall2.version, groupCall2.participants_count);
                                    return;
                                }
                                me2Var3.getClass();
                                return;
                        }
                    }
                });
                return;
        }
    }
}
