package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class cyc implements cnc {
    public final byte a;
    public final jyc b;

    public cyc(jyc jycVar, byte b) {
        this.a = b;
        this.b = jycVar;
    }

    @Override
    public final void a(Object obj) {
        myc mycVar;
        String str;
        int I0;
        byte b = this.a;
        jyc jycVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                if (jycVar.c == 3 && (mycVar = jycVar.h) != null) {
                    mycVar.setBusy(false);
                    if (str2 != null && !str2.trim().isEmpty()) {
                        jycVar.n = str2;
                        jycVar.h.r(str2);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!jycVar.n.trim().isEmpty()) {
                    c cVar = jycVar.b;
                    String trim = jycVar.n.trim();
                    if (!trim.isEmpty() && jycVar.h != null) {
                        bm.r(jycVar.p0);
                        bm.r(jycVar.o0);
                        Drawable drawable = null;
                        if (fef.a == jycVar) {
                            fef.a = null;
                        }
                        cr3 cr3Var = jycVar.f;
                        if (cr3Var != null) {
                            cr3Var.c();
                            jycVar.f = null;
                        }
                        qp3 qp3Var = jycVar.d;
                        if (qp3Var != null) {
                            qp3Var.d();
                            jycVar.d = null;
                        }
                        jycVar.e = null;
                        jycVar.c = (byte) 3;
                        cg4.b("VoiceLive: review: voice paused, restyling " + trim.length() + " chars");
                        jycVar.h.setListening(false);
                        cVar.e();
                        if (jycVar.K == null) {
                            jycVar.K = trim;
                        }
                        myc mycVar2 = jycVar.h;
                        boolean z = obj instanceof uo3;
                        if (z) {
                            str = ((uo3) obj).a();
                        } else {
                            str = null;
                        }
                        mycVar2.setStyleLabel(str);
                        myc mycVar3 = jycVar.h;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        if (z) {
                            uo3 uo3Var = (uo3) obj;
                            long j = uo3Var.b;
                            if (j != 0) {
                                drawable = qm.m(chatActivityEnterView.R, j, null, 2);
                            } else if (uo3Var.d) {
                                drawable = new sc(chatActivityEnterView.getContext());
                                if (gyb.I.o()) {
                                    I0 = -1;
                                } else {
                                    int i = gyb.A6;
                                    int i2 = ChatActivityEnterView.U7;
                                    I0 = chatActivityEnterView.I0(i);
                                }
                                drawable.setColorFilter(new PorterDuffColorFilter(I0, PorterDuff.Mode.SRC_IN));
                            }
                        }
                        mycVar3.setStyleIcon(drawable);
                        jycVar.h.setReview(true);
                        jycVar.h.setBusy(true);
                        cVar.f(obj, jycVar.K, new cyc(jycVar, (byte) 0));
                        bm.g3(jycVar.L, 400L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
