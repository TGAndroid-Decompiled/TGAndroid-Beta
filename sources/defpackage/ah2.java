package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class ah2 implements RequestDelegate {
    public final byte a;
    public final fh2 b;

    public ah2(fh2 fh2Var, byte b) {
        this.a = b;
        this.b = fh2Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final fh2 fh2Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                fh2 fh2Var2 = fh2Var;
                                fh2Var2.N = elapsedRealtime;
                                fh2Var2.O = false;
                                if (tLObject2 != null) {
                                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                                    pq7.v1(fh2Var2.C.a).o4(groupparticipants.users, false);
                                    pq7.v1(fh2Var2.C.a).h4(groupparticipants.chats, false);
                                    TLRPC.GroupCall groupCall = fh2Var2.b;
                                    int i = groupCall.participants_count;
                                    int i2 = groupparticipants.count;
                                    if (i != i2) {
                                        groupCall.participants_count = i2;
                                        if (g41.a) {
                                            y50.q(fh2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        j38.f(fh2Var2.C.a).k(168, Long.valueOf(fh2Var2.c), Long.valueOf(fh2Var2.b.id), Boolean.FALSE);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                boolean z = tLObject2 instanceof TL_phone.groupCall;
                                fh2 fh2Var3 = fh2Var;
                                if (z) {
                                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                                    fh2Var3.b = groupcall.call;
                                    pq7.v1(fh2Var3.C.a).o4(groupcall.users, false);
                                    pq7.v1(fh2Var3.C.a).h4(groupcall.chats, false);
                                    ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
                                    String str = groupcall.participants_next_offset;
                                    TLRPC.GroupCall groupCall2 = groupcall.call;
                                    fh2Var3.n(arrayList, true, "", str, groupCall2.version, groupCall2.participants_count);
                                    return;
                                }
                                fh2Var3.getClass();
                                return;
                        }
                    }
                });
                return;
            case 1:
                fh2Var.getClass();
                if (tLObject != null) {
                    pq7.v1(fh2Var.C.a).d4((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 2:
                fh2Var.getClass();
                if (tLObject != null) {
                    pq7.v1(fh2Var.C.a).d4((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            default:
                fh2Var.getClass();
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                fh2 fh2Var2 = fh2Var;
                                fh2Var2.N = elapsedRealtime;
                                fh2Var2.O = false;
                                if (tLObject2 != null) {
                                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                                    pq7.v1(fh2Var2.C.a).o4(groupparticipants.users, false);
                                    pq7.v1(fh2Var2.C.a).h4(groupparticipants.chats, false);
                                    TLRPC.GroupCall groupCall = fh2Var2.b;
                                    int i = groupCall.participants_count;
                                    int i2 = groupparticipants.count;
                                    if (i != i2) {
                                        groupCall.participants_count = i2;
                                        if (g41.a) {
                                            y50.q(fh2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        j38.f(fh2Var2.C.a).k(168, Long.valueOf(fh2Var2.c), Long.valueOf(fh2Var2.b.id), Boolean.FALSE);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                boolean z = tLObject2 instanceof TL_phone.groupCall;
                                fh2 fh2Var3 = fh2Var;
                                if (z) {
                                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                                    fh2Var3.b = groupcall.call;
                                    pq7.v1(fh2Var3.C.a).o4(groupcall.users, false);
                                    pq7.v1(fh2Var3.C.a).h4(groupcall.chats, false);
                                    ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
                                    String str = groupcall.participants_next_offset;
                                    TLRPC.GroupCall groupCall2 = groupcall.call;
                                    fh2Var3.n(arrayList, true, "", str, groupCall2.version, groupCall2.participants_count);
                                    return;
                                }
                                fh2Var3.getClass();
                                return;
                        }
                    }
                });
                return;
        }
    }
}
