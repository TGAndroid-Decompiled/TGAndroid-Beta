package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class ge2 implements RequestDelegate {
    public final byte a;
    public final le2 b;

    public ge2(le2 le2Var, byte b) {
        this.a = b;
        this.b = le2Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final le2 le2Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                le2 le2Var2 = le2Var;
                                le2Var2.N = elapsedRealtime;
                                le2Var2.O = false;
                                if (tLObject2 != null) {
                                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                                    yg7.s1(le2Var2.C.a).i4(groupparticipants.users, false);
                                    yg7.s1(le2Var2.C.a).b4(groupparticipants.chats, false);
                                    TLRPC.GroupCall groupCall = le2Var2.b;
                                    int i = groupCall.participants_count;
                                    int i2 = groupparticipants.count;
                                    if (i != i2) {
                                        groupCall.participants_count = i2;
                                        if (d21.a) {
                                            z00.q(le2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        ds7.f(le2Var2.C.a).k(166, Long.valueOf(le2Var2.c), Long.valueOf(le2Var2.b.id), Boolean.FALSE);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                boolean z = tLObject2 instanceof TL_phone.groupCall;
                                le2 le2Var3 = le2Var;
                                if (z) {
                                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                                    le2Var3.b = groupcall.call;
                                    yg7.s1(le2Var3.C.a).i4(groupcall.users, false);
                                    yg7.s1(le2Var3.C.a).b4(groupcall.chats, false);
                                    ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
                                    String str = groupcall.participants_next_offset;
                                    TLRPC.GroupCall groupCall2 = groupcall.call;
                                    le2Var3.n(arrayList, true, "", str, groupCall2.version, groupCall2.participants_count);
                                    return;
                                }
                                le2Var3.getClass();
                                return;
                        }
                    }
                });
                return;
            case 1:
                le2Var.getClass();
                if (tLObject != null) {
                    yg7.s1(le2Var.C.a).X3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 2:
                le2Var.getClass();
                if (tLObject != null) {
                    yg7.s1(le2Var.C.a).X3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            default:
                le2Var.getClass();
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                le2 le2Var2 = le2Var;
                                le2Var2.N = elapsedRealtime;
                                le2Var2.O = false;
                                if (tLObject2 != null) {
                                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                                    yg7.s1(le2Var2.C.a).i4(groupparticipants.users, false);
                                    yg7.s1(le2Var2.C.a).b4(groupparticipants.chats, false);
                                    TLRPC.GroupCall groupCall = le2Var2.b;
                                    int i = groupCall.participants_count;
                                    int i2 = groupparticipants.count;
                                    if (i != i2) {
                                        groupCall.participants_count = i2;
                                        if (d21.a) {
                                            z00.q(le2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        ds7.f(le2Var2.C.a).k(166, Long.valueOf(le2Var2.c), Long.valueOf(le2Var2.b.id), Boolean.FALSE);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                boolean z = tLObject2 instanceof TL_phone.groupCall;
                                le2 le2Var3 = le2Var;
                                if (z) {
                                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                                    le2Var3.b = groupcall.call;
                                    yg7.s1(le2Var3.C.a).i4(groupcall.users, false);
                                    yg7.s1(le2Var3.C.a).b4(groupcall.chats, false);
                                    ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
                                    String str = groupcall.participants_next_offset;
                                    TLRPC.GroupCall groupCall2 = groupcall.call;
                                    le2Var3.n(arrayList, true, "", str, groupCall2.version, groupCall2.participants_count);
                                    return;
                                }
                                le2Var3.getClass();
                                return;
                        }
                    }
                });
                return;
        }
    }
}
