package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class je2 implements RequestDelegate {
    public final byte a;
    public final ne2 b;

    public je2(ne2 ne2Var, byte b) {
        this.a = b;
        this.b = ne2Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ne2 ne2Var = this.b;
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
                                ne2 ne2Var2 = ne2Var;
                                ne2Var2.N = elapsedRealtime;
                                ne2Var2.O = false;
                                if (tLObject2 != null) {
                                    sgd sgdVar = (sgd) tLObject2;
                                    gj7.w1(ne2Var2.C.a).q4(sgdVar.users, false);
                                    gj7.w1(ne2Var2.C.a).j4(sgdVar.chats, false);
                                    a1c a1cVar = ne2Var2.b;
                                    int i = a1cVar.participants_count;
                                    int i2 = sgdVar.count;
                                    if (i != i2) {
                                        a1cVar.participants_count = i2;
                                        if (y21.a) {
                                            h50.q(ne2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        yv7.f(ne2Var2.C.a).k(168, Long.valueOf(ne2Var2.c), Long.valueOf(ne2Var2.b.id), Boolean.FALSE);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                boolean z = tLObject2 instanceof ogd;
                                ne2 ne2Var3 = ne2Var;
                                if (z) {
                                    ogd ogdVar = (ogd) tLObject2;
                                    ne2Var3.b = ogdVar.call;
                                    gj7.w1(ne2Var3.C.a).q4(ogdVar.users, false);
                                    gj7.w1(ne2Var3.C.a).j4(ogdVar.chats, false);
                                    ArrayList<d1c> arrayList = ogdVar.participants;
                                    String str = ogdVar.participants_next_offset;
                                    a1c a1cVar2 = ogdVar.call;
                                    ne2Var3.n(arrayList, true, "", str, a1cVar2.version, a1cVar2.participants_count);
                                    return;
                                }
                                ne2Var3.getClass();
                                return;
                        }
                    }
                });
                return;
            case 1:
                ne2Var.getClass();
                if (tLObject != null) {
                    gj7.w1(ne2Var.C.a).f4((ezc) tLObject, false);
                    return;
                }
                return;
            case 2:
                ne2Var.getClass();
                if (tLObject != null) {
                    gj7.w1(ne2Var.C.a).f4((ezc) tLObject, false);
                    return;
                }
                return;
            default:
                ne2Var.getClass();
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                ne2 ne2Var2 = ne2Var;
                                ne2Var2.N = elapsedRealtime;
                                ne2Var2.O = false;
                                if (tLObject2 != null) {
                                    sgd sgdVar = (sgd) tLObject2;
                                    gj7.w1(ne2Var2.C.a).q4(sgdVar.users, false);
                                    gj7.w1(ne2Var2.C.a).j4(sgdVar.chats, false);
                                    a1c a1cVar = ne2Var2.b;
                                    int i = a1cVar.participants_count;
                                    int i2 = sgdVar.count;
                                    if (i != i2) {
                                        a1cVar.participants_count = i2;
                                        if (y21.a) {
                                            h50.q(ne2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        yv7.f(ne2Var2.C.a).k(168, Long.valueOf(ne2Var2.c), Long.valueOf(ne2Var2.b.id), Boolean.FALSE);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                boolean z = tLObject2 instanceof ogd;
                                ne2 ne2Var3 = ne2Var;
                                if (z) {
                                    ogd ogdVar = (ogd) tLObject2;
                                    ne2Var3.b = ogdVar.call;
                                    gj7.w1(ne2Var3.C.a).q4(ogdVar.users, false);
                                    gj7.w1(ne2Var3.C.a).j4(ogdVar.chats, false);
                                    ArrayList<d1c> arrayList = ogdVar.participants;
                                    String str = ogdVar.participants_next_offset;
                                    a1c a1cVar2 = ogdVar.call;
                                    ne2Var3.n(arrayList, true, "", str, a1cVar2.version, a1cVar2.participants_count);
                                    return;
                                }
                                ne2Var3.getClass();
                                return;
                        }
                    }
                });
                return;
        }
    }
}
