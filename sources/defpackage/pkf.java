package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class pkf implements d8f {
    public final byte a;
    public final ykf b;

    public pkf(ykf ykfVar, byte b) {
        this.a = b;
        this.b = ykfVar;
    }

    @Override
    public final void a(Object obj) {
        blf blfVar;
        String str;
        int M0;
        byte b = this.a;
        ykf ykfVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                if (ykfVar.c == 3 && (blfVar = ykfVar.h) != null) {
                    blfVar.setBusy(false);
                    if (str2 != null && !str2.trim().isEmpty()) {
                        ykfVar.n = str2;
                        ykfVar.h.r(str2);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!ykfVar.n.trim().isEmpty()) {
                    c cVar = ykfVar.b;
                    String trim = ykfVar.n.trim();
                    if (!trim.isEmpty() && ykfVar.h != null) {
                        nm.r(ykfVar.s0);
                        nm.r(ykfVar.r0);
                        Drawable drawable = null;
                        if (i2i.a == ykfVar) {
                            i2i.a = null;
                        }
                        qr3 qr3Var = ykfVar.f;
                        if (qr3Var != null) {
                            qr3Var.c();
                            ykfVar.f = null;
                        }
                        dq3 dq3Var = ykfVar.d;
                        if (dq3Var != null) {
                            dq3Var.d();
                            ykfVar.d = null;
                        }
                        ykfVar.e = null;
                        ykfVar.c = (byte) 3;
                        tg4.b("VoiceLive: review: voice paused, restyling " + trim.length() + " chars");
                        ykfVar.h.setListening(false);
                        cVar.e();
                        if (ykfVar.N == null) {
                            ykfVar.N = trim;
                        }
                        blf blfVar2 = ykfVar.h;
                        boolean z = obj instanceof gp3;
                        if (z) {
                            str = ((gp3) obj).a();
                        } else {
                            str = null;
                        }
                        blfVar2.setStyleLabel(str);
                        blf blfVar3 = ykfVar.h;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        if (z) {
                            gp3 gp3Var = (gp3) obj;
                            long j = gp3Var.b;
                            if (j != 0) {
                                drawable = cn.m(chatActivityEnterView.U, j, null, 2);
                            } else if (gp3Var.d) {
                                drawable = new qd(chatActivityEnterView.getContext());
                                if (aje.I.o()) {
                                    M0 = -1;
                                } else {
                                    int i = aje.A6;
                                    float f = ChatActivityEnterView.s9;
                                    M0 = chatActivityEnterView.M0(i);
                                }
                                drawable.setColorFilter(new PorterDuffColorFilter(M0, PorterDuff.Mode.SRC_IN));
                            }
                        }
                        blfVar3.setStyleIcon(drawable);
                        ykfVar.h.setReview(true);
                        ykfVar.h.setBusy(true);
                        cVar.f(obj, ykfVar.N, new pkf(ykfVar, (byte) 0));
                        nm.i3(ykfVar.O, 400L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
