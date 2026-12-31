package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class nwf implements yjf {
    public final byte a;
    public final vwf b;

    public nwf(vwf vwfVar, byte b) {
        this.a = b;
        this.b = vwfVar;
    }

    @Override
    public final void a(Object obj) {
        ywf ywfVar;
        String str;
        int M0;
        byte b = this.a;
        vwf vwfVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                if (vwfVar.c == 3 && (ywfVar = vwfVar.h) != null) {
                    ywfVar.setBusy(false);
                    if (str2 != null && !str2.trim().isEmpty()) {
                        vwfVar.n = str2;
                        vwfVar.h.r(str2);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!vwfVar.n.trim().isEmpty()) {
                    c cVar = vwfVar.b;
                    String trim = vwfVar.n.trim();
                    if (!trim.isEmpty() && vwfVar.h != null) {
                        pm.r(vwfVar.s0);
                        pm.r(vwfVar.r0);
                        Drawable drawable = null;
                        if (rei.a == vwfVar) {
                            rei.a = null;
                        }
                        bq3 bq3Var = vwfVar.f;
                        if (bq3Var != null) {
                            bq3Var.c();
                            vwfVar.f = null;
                        }
                        oo3 oo3Var = vwfVar.d;
                        if (oo3Var != null) {
                            oo3Var.d();
                            vwfVar.d = null;
                        }
                        vwfVar.e = null;
                        vwfVar.c = (byte) 3;
                        qe4.b("VoiceLive: review: voice paused, restyling " + trim.length() + " chars");
                        vwfVar.h.setListening(false);
                        cVar.e();
                        if (vwfVar.N == null) {
                            vwfVar.N = trim;
                        }
                        ywf ywfVar2 = vwfVar.h;
                        boolean z = obj instanceof rn3;
                        if (z) {
                            str = ((rn3) obj).a();
                        } else {
                            str = null;
                        }
                        ywfVar2.setStyleLabel(str);
                        ywf ywfVar3 = vwfVar.h;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        if (z) {
                            rn3 rn3Var = (rn3) obj;
                            long j = rn3Var.b;
                            if (j != 0) {
                                drawable = en.m(chatActivityEnterView.U, j, null, 2);
                            } else if (rn3Var.d) {
                                drawable = new sd(chatActivityEnterView.getContext());
                                if (ave.I.o()) {
                                    M0 = -1;
                                } else {
                                    int i = ave.A6;
                                    float f = ChatActivityEnterView.s9;
                                    M0 = chatActivityEnterView.M0(i);
                                }
                                drawable.setColorFilter(new PorterDuffColorFilter(M0, PorterDuff.Mode.SRC_IN));
                            }
                        }
                        ywfVar3.setStyleIcon(drawable);
                        vwfVar.h.setReview(true);
                        vwfVar.h.setBusy(true);
                        cVar.f(obj, vwfVar.N, new nwf(vwfVar, (byte) 0));
                        pm.i3(vwfVar.O, 400L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
