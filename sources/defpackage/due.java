package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class due implements qhe {
    public final byte a;
    public final lue b;

    public due(lue lueVar, byte b) {
        this.a = b;
        this.b = lueVar;
    }

    @Override
    public final void a(Object obj) {
        oue oueVar;
        String str;
        int M0;
        byte b = this.a;
        lue lueVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                if (lueVar.c == 3 && (oueVar = lueVar.h) != null) {
                    oueVar.setBusy(false);
                    if (str2 != null && !str2.trim().isEmpty()) {
                        lueVar.n = str2;
                        lueVar.h.r(str2);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!lueVar.n.trim().isEmpty()) {
                    c cVar = lueVar.b;
                    String trim = lueVar.n.trim();
                    if (!trim.isEmpty() && lueVar.h != null) {
                        an.r(lueVar.s0);
                        an.r(lueVar.r0);
                        Drawable drawable = null;
                        if (zah.a == lueVar) {
                            zah.a = null;
                        }
                        ru3 ru3Var = lueVar.f;
                        if (ru3Var != null) {
                            ru3Var.c();
                            lueVar.f = null;
                        }
                        et3 et3Var = lueVar.d;
                        if (et3Var != null) {
                            et3Var.d();
                            lueVar.d = null;
                        }
                        lueVar.e = null;
                        lueVar.c = (byte) 3;
                        mk4.b("VoiceLive: review: voice paused, restyling " + trim.length() + " chars");
                        lueVar.h.setListening(false);
                        cVar.e();
                        if (lueVar.N == null) {
                            lueVar.N = trim;
                        }
                        oue oueVar2 = lueVar.h;
                        boolean z = obj instanceof hs3;
                        if (z) {
                            str = ((hs3) obj).a();
                        } else {
                            str = null;
                        }
                        oueVar2.setStyleLabel(str);
                        oue oueVar3 = lueVar.h;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        if (z) {
                            hs3 hs3Var = (hs3) obj;
                            long j = hs3Var.b;
                            if (j != 0) {
                                drawable = pn.m(chatActivityEnterView.U, j, null, 2);
                            } else if (hs3Var.d) {
                                drawable = new ud(chatActivityEnterView.getContext());
                                if (ord.I.o()) {
                                    M0 = -1;
                                } else {
                                    int i = ord.A6;
                                    float f = ChatActivityEnterView.s9;
                                    M0 = chatActivityEnterView.M0(i);
                                }
                                drawable.setColorFilter(new PorterDuffColorFilter(M0, PorterDuff.Mode.SRC_IN));
                            }
                        }
                        oueVar3.setStyleIcon(drawable);
                        lueVar.h.setReview(true);
                        lueVar.h.setBusy(true);
                        cVar.f(obj, lueVar.N, new due(lueVar, (byte) 0));
                        an.i3(lueVar.O, 400L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
