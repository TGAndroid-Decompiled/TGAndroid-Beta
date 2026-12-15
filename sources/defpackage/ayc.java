package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class ayc implements zmc {
    public final byte a;
    public final hyc b;

    public ayc(hyc hycVar, byte b) {
        this.a = b;
        this.b = hycVar;
    }

    @Override
    public final void a(Object obj) {
        kyc kycVar;
        String str;
        int I0;
        byte b = this.a;
        hyc hycVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                if (hycVar.c == 3 && (kycVar = hycVar.h) != null) {
                    kycVar.setBusy(false);
                    if (str2 != null && !str2.trim().isEmpty()) {
                        hycVar.n = str2;
                        hycVar.h.r(str2);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!hycVar.n.trim().isEmpty()) {
                    c cVar = hycVar.b;
                    String trim = hycVar.n.trim();
                    if (!trim.isEmpty() && hycVar.h != null) {
                        bm.r(hycVar.p0);
                        bm.r(hycVar.o0);
                        Drawable drawable = null;
                        if (def.a == hycVar) {
                            def.a = null;
                        }
                        cr3 cr3Var = hycVar.f;
                        if (cr3Var != null) {
                            cr3Var.c();
                            hycVar.f = null;
                        }
                        qp3 qp3Var = hycVar.d;
                        if (qp3Var != null) {
                            qp3Var.d();
                            hycVar.d = null;
                        }
                        hycVar.e = null;
                        hycVar.c = (byte) 3;
                        cg4.b("VoiceLive: review: voice paused, restyling " + trim.length() + " chars");
                        hycVar.h.setListening(false);
                        cVar.e();
                        if (hycVar.K == null) {
                            hycVar.K = trim;
                        }
                        kyc kycVar2 = hycVar.h;
                        boolean z = obj instanceof uo3;
                        if (z) {
                            str = ((uo3) obj).a();
                        } else {
                            str = null;
                        }
                        kycVar2.setStyleLabel(str);
                        kyc kycVar3 = hycVar.h;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        if (z) {
                            uo3 uo3Var = (uo3) obj;
                            long j = uo3Var.b;
                            if (j != 0) {
                                drawable = qm.m(chatActivityEnterView.R, j, null, 2);
                            } else if (uo3Var.d) {
                                drawable = new sc(chatActivityEnterView.getContext());
                                if (eyb.I.o()) {
                                    I0 = -1;
                                } else {
                                    int i = eyb.A6;
                                    int i2 = ChatActivityEnterView.U7;
                                    I0 = chatActivityEnterView.I0(i);
                                }
                                drawable.setColorFilter(new PorterDuffColorFilter(I0, PorterDuff.Mode.SRC_IN));
                            }
                        }
                        kycVar3.setStyleIcon(drawable);
                        hycVar.h.setReview(true);
                        hycVar.h.setBusy(true);
                        cVar.f(obj, hycVar.K, new ayc(hycVar, (byte) 0));
                        bm.g3(hycVar.L, 400L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
