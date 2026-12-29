package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ke2 implements RequestDelegate {
    public final byte a;
    public final oe2 b;

    public ke2(oe2 oe2Var, byte b) {
        this.a = b;
        this.b = oe2Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final oe2 oe2Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                oe2 oe2Var2 = oe2Var;
                                oe2Var2.N = elapsedRealtime;
                                oe2Var2.O = false;
                                if (tLObject2 != null) {
                                    mjd mjdVar = (mjd) tLObject2;
                                    mk7.w1(oe2Var2.C.a).o4(mjdVar.users, false);
                                    mk7.w1(oe2Var2.C.a).h4(mjdVar.chats, false);
                                    r3c r3cVar = oe2Var2.b;
                                    int i = r3cVar.participants_count;
                                    int i2 = mjdVar.count;
                                    if (i != i2) {
                                        r3cVar.participants_count = i2;
                                        if (z21.a) {
                                            h50.q(oe2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        ex7.f(oe2Var2.C.a).k(168, Long.valueOf(oe2Var2.c), Long.valueOf(oe2Var2.b.id), Boolean.FALSE);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                boolean z = tLObject2 instanceof ijd;
                                oe2 oe2Var3 = oe2Var;
                                if (z) {
                                    ijd ijdVar = (ijd) tLObject2;
                                    oe2Var3.b = ijdVar.call;
                                    mk7.w1(oe2Var3.C.a).o4(ijdVar.users, false);
                                    mk7.w1(oe2Var3.C.a).h4(ijdVar.chats, false);
                                    ArrayList<u3c> arrayList = ijdVar.participants;
                                    String str = ijdVar.participants_next_offset;
                                    r3c r3cVar2 = ijdVar.call;
                                    oe2Var3.n(arrayList, true, "", str, r3cVar2.version, r3cVar2.participants_count);
                                    return;
                                }
                                oe2Var3.getClass();
                                return;
                        }
                    }
                });
                return;
            case 1:
                oe2Var.getClass();
                if (tLObject != null) {
                    mk7.w1(oe2Var.C.a).d4((y1d) tLObject, false);
                    return;
                }
                return;
            case 2:
                oe2Var.getClass();
                if (tLObject != null) {
                    mk7.w1(oe2Var.C.a).d4((y1d) tLObject, false);
                    return;
                }
                return;
            default:
                oe2Var.getClass();
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                oe2 oe2Var2 = oe2Var;
                                oe2Var2.N = elapsedRealtime;
                                oe2Var2.O = false;
                                if (tLObject2 != null) {
                                    mjd mjdVar = (mjd) tLObject2;
                                    mk7.w1(oe2Var2.C.a).o4(mjdVar.users, false);
                                    mk7.w1(oe2Var2.C.a).h4(mjdVar.chats, false);
                                    r3c r3cVar = oe2Var2.b;
                                    int i = r3cVar.participants_count;
                                    int i2 = mjdVar.count;
                                    if (i != i2) {
                                        r3cVar.participants_count = i2;
                                        if (z21.a) {
                                            h50.q(oe2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        ex7.f(oe2Var2.C.a).k(168, Long.valueOf(oe2Var2.c), Long.valueOf(oe2Var2.b.id), Boolean.FALSE);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                boolean z = tLObject2 instanceof ijd;
                                oe2 oe2Var3 = oe2Var;
                                if (z) {
                                    ijd ijdVar = (ijd) tLObject2;
                                    oe2Var3.b = ijdVar.call;
                                    mk7.w1(oe2Var3.C.a).o4(ijdVar.users, false);
                                    mk7.w1(oe2Var3.C.a).h4(ijdVar.chats, false);
                                    ArrayList<u3c> arrayList = ijdVar.participants;
                                    String str = ijdVar.participants_next_offset;
                                    r3c r3cVar2 = ijdVar.call;
                                    oe2Var3.n(arrayList, true, "", str, r3cVar2.version, r3cVar2.participants_count);
                                    return;
                                }
                                oe2Var3.getClass();
                                return;
                        }
                    }
                });
                return;
        }
    }
}
