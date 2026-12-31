package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class ad2 implements RequestDelegate {
    public final byte a;
    public final ed2 b;

    public ad2(ed2 ed2Var, byte b) {
        this.a = b;
        this.b = ed2Var;
    }

    @Override
    public final void run(final TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        final ed2 ed2Var = this.b;
        switch (b) {
            case 0:
                ed2Var.getClass();
                if (tLObject != null) {
                    gg7.w1(ed2Var.C.a).d4((g8d) tLObject, false);
                    return;
                }
                return;
            case 1:
                ed2Var.getClass();
                if (tLObject != null) {
                    gg7.w1(ed2Var.C.a).d4((g8d) tLObject, false);
                    return;
                }
                return;
            case 2:
                ed2Var.getClass();
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                ed2 ed2Var2 = ed2Var;
                                ed2Var2.N = elapsedRealtime;
                                ed2Var2.O = false;
                                if (tLObject2 != null) {
                                    gsd gsdVar = (gsd) tLObject2;
                                    gg7.w1(ed2Var2.C.a).o4(gsdVar.users, false);
                                    gg7.w1(ed2Var2.C.a).h4(gsdVar.chats, false);
                                    tyb tybVar = ed2Var2.b;
                                    int i = tybVar.participants_count;
                                    int i2 = gsdVar.count;
                                    if (i != i2) {
                                        tybVar.participants_count = i2;
                                        if (n21.a) {
                                            c50.q(ed2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        ws7.f(ed2Var2.C.a).k(168, Long.valueOf(ed2Var2.c), Long.valueOf(ed2Var2.b.id), Boolean.FALSE);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                boolean z = tLObject2 instanceof csd;
                                ed2 ed2Var3 = ed2Var;
                                if (z) {
                                    csd csdVar = (csd) tLObject2;
                                    ed2Var3.b = csdVar.call;
                                    gg7.w1(ed2Var3.C.a).o4(csdVar.users, false);
                                    gg7.w1(ed2Var3.C.a).h4(csdVar.chats, false);
                                    ArrayList<xyb> arrayList = csdVar.participants;
                                    String str = csdVar.participants_next_offset;
                                    tyb tybVar2 = csdVar.call;
                                    ed2Var3.n(arrayList, true, "", str, tybVar2.version, tybVar2.participants_count);
                                    return;
                                }
                                ed2Var3.getClass();
                                return;
                        }
                    }
                });
                return;
            default:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                ed2 ed2Var2 = ed2Var;
                                ed2Var2.N = elapsedRealtime;
                                ed2Var2.O = false;
                                if (tLObject2 != null) {
                                    gsd gsdVar = (gsd) tLObject2;
                                    gg7.w1(ed2Var2.C.a).o4(gsdVar.users, false);
                                    gg7.w1(ed2Var2.C.a).h4(gsdVar.chats, false);
                                    tyb tybVar = ed2Var2.b;
                                    int i = tybVar.participants_count;
                                    int i2 = gsdVar.count;
                                    if (i != i2) {
                                        tybVar.participants_count = i2;
                                        if (n21.a) {
                                            c50.q(ed2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        ws7.f(ed2Var2.C.a).k(168, Long.valueOf(ed2Var2.c), Long.valueOf(ed2Var2.b.id), Boolean.FALSE);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                boolean z = tLObject2 instanceof csd;
                                ed2 ed2Var3 = ed2Var;
                                if (z) {
                                    csd csdVar = (csd) tLObject2;
                                    ed2Var3.b = csdVar.call;
                                    gg7.w1(ed2Var3.C.a).o4(csdVar.users, false);
                                    gg7.w1(ed2Var3.C.a).h4(csdVar.chats, false);
                                    ArrayList<xyb> arrayList = csdVar.participants;
                                    String str = csdVar.participants_next_offset;
                                    tyb tybVar2 = csdVar.call;
                                    ed2Var3.n(arrayList, true, "", str, tybVar2.version, tybVar2.participants_count);
                                    return;
                                }
                                ed2Var3.getClass();
                                return;
                        }
                    }
                });
                return;
        }
    }
}
