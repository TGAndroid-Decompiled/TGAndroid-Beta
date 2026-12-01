package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class td2 implements RequestDelegate {
    public final byte a;
    public final yd2 b;

    public td2(yd2 yd2Var, byte b) {
        this.a = b;
        this.b = yd2Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final yd2 yd2Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                yd2 yd2Var2 = yd2Var;
                                yd2Var2.N = elapsedRealtime;
                                yd2Var2.O = false;
                                if (tLObject2 != null) {
                                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                                    fg7.s1(yd2Var2.C.a).j4(groupparticipants.users, false);
                                    fg7.s1(yd2Var2.C.a).c4(groupparticipants.chats, false);
                                    TLRPC.GroupCall groupCall = yd2Var2.b;
                                    int i = groupCall.participants_count;
                                    int i2 = groupparticipants.count;
                                    if (i != i2) {
                                        groupCall.participants_count = i2;
                                        if (r11.a) {
                                            m00.q(yd2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        nr7.f(yd2Var2.C.a).k(166, Long.valueOf(yd2Var2.c), Long.valueOf(yd2Var2.b.id), Boolean.FALSE);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                boolean z = tLObject2 instanceof TL_phone.groupCall;
                                yd2 yd2Var3 = yd2Var;
                                if (z) {
                                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                                    yd2Var3.b = groupcall.call;
                                    fg7.s1(yd2Var3.C.a).j4(groupcall.users, false);
                                    fg7.s1(yd2Var3.C.a).c4(groupcall.chats, false);
                                    ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
                                    String str = groupcall.participants_next_offset;
                                    TLRPC.GroupCall groupCall2 = groupcall.call;
                                    yd2Var3.n(arrayList, true, "", str, groupCall2.version, groupCall2.participants_count);
                                    return;
                                }
                                yd2Var3.getClass();
                                return;
                        }
                    }
                });
                return;
            case 1:
                yd2Var.getClass();
                if (tLObject != null) {
                    fg7.s1(yd2Var.C.a).Y3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 2:
                yd2Var.getClass();
                if (tLObject != null) {
                    fg7.s1(yd2Var.C.a).Y3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            default:
                yd2Var.getClass();
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                yd2 yd2Var2 = yd2Var;
                                yd2Var2.N = elapsedRealtime;
                                yd2Var2.O = false;
                                if (tLObject2 != null) {
                                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                                    fg7.s1(yd2Var2.C.a).j4(groupparticipants.users, false);
                                    fg7.s1(yd2Var2.C.a).c4(groupparticipants.chats, false);
                                    TLRPC.GroupCall groupCall = yd2Var2.b;
                                    int i = groupCall.participants_count;
                                    int i2 = groupparticipants.count;
                                    if (i != i2) {
                                        groupCall.participants_count = i2;
                                        if (r11.a) {
                                            m00.q(yd2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        nr7.f(yd2Var2.C.a).k(166, Long.valueOf(yd2Var2.c), Long.valueOf(yd2Var2.b.id), Boolean.FALSE);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                boolean z = tLObject2 instanceof TL_phone.groupCall;
                                yd2 yd2Var3 = yd2Var;
                                if (z) {
                                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                                    yd2Var3.b = groupcall.call;
                                    fg7.s1(yd2Var3.C.a).j4(groupcall.users, false);
                                    fg7.s1(yd2Var3.C.a).c4(groupcall.chats, false);
                                    ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
                                    String str = groupcall.participants_next_offset;
                                    TLRPC.GroupCall groupCall2 = groupcall.call;
                                    yd2Var3.n(arrayList, true, "", str, groupCall2.version, groupCall2.participants_count);
                                    return;
                                }
                                yd2Var3.getClass();
                                return;
                        }
                    }
                });
                return;
        }
    }
}
