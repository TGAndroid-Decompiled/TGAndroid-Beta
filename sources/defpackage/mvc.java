package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class mvc implements mkc {
    public final byte a;
    public final svc b;

    public mvc(svc svcVar, byte b) {
        this.a = b;
        this.b = svcVar;
    }

    @Override
    public final void a(Object obj) {
        vvc vvcVar;
        String str;
        int I0;
        byte b = this.a;
        svc svcVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                if (svcVar.c == 3 && (vvcVar = svcVar.h) != null) {
                    vvcVar.setBusy(false);
                    if (str2 != null && !str2.trim().isEmpty()) {
                        svcVar.n = str2;
                        svcVar.h.r(str2);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!svcVar.n.trim().isEmpty()) {
                    c cVar = svcVar.b;
                    String trim = svcVar.n.trim();
                    if (!trim.isEmpty() && svcVar.h != null) {
                        ul.r(svcVar.m0);
                        ul.r(svcVar.l0);
                        Drawable drawable = null;
                        if (kbf.a == svcVar) {
                            kbf.a = null;
                        }
                        jq3 jq3Var = svcVar.f;
                        if (jq3Var != null) {
                            jq3Var.c();
                            svcVar.f = null;
                        }
                        zo3 zo3Var = svcVar.d;
                        if (zo3Var != null) {
                            zo3Var.d();
                            svcVar.d = null;
                        }
                        svcVar.e = null;
                        svcVar.c = (byte) 3;
                        if4.b("VoiceLive: review: voice paused, restyling " + trim.length() + " chars");
                        svcVar.h.setListening(false);
                        cVar.e();
                        if (svcVar.H == null) {
                            svcVar.H = trim;
                        }
                        vvc vvcVar2 = svcVar.h;
                        boolean z = obj instanceof fo3;
                        if (z) {
                            str = ((fo3) obj).a();
                        } else {
                            str = null;
                        }
                        vvcVar2.setStyleLabel(str);
                        vvc vvcVar3 = svcVar.h;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        if (z) {
                            fo3 fo3Var = (fo3) obj;
                            long j = fo3Var.b;
                            if (j != 0) {
                                drawable = jm.m(chatActivityEnterView.R, j, null, 2);
                            } else if (fo3Var.d) {
                                drawable = new rc(chatActivityEnterView.getContext());
                                if (svb.I.o()) {
                                    I0 = -1;
                                } else {
                                    int i = svb.G6;
                                    int i2 = ChatActivityEnterView.W7;
                                    I0 = chatActivityEnterView.I0(i);
                                }
                                drawable.setColorFilter(new PorterDuffColorFilter(I0, PorterDuff.Mode.SRC_IN));
                            }
                        }
                        vvcVar3.setStyleIcon(drawable);
                        svcVar.h.setReview(true);
                        svcVar.h.setBusy(true);
                        cVar.f(obj, svcVar.H, new mvc(svcVar, (byte) 0));
                        ul.f3(svcVar.I, 400L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
