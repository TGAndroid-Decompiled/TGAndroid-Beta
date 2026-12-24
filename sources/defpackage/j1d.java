package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class j1d implements cqc {
    public final byte a;
    public final q1d b;

    public j1d(q1d q1dVar, byte b) {
        this.a = b;
        this.b = q1dVar;
    }

    @Override
    public final void a(Object obj) {
        t1d t1dVar;
        String str;
        int J0;
        byte b = this.a;
        q1d q1dVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                if (q1dVar.c == 3 && (t1dVar = q1dVar.h) != null) {
                    t1dVar.setBusy(false);
                    if (str2 != null && !str2.trim().isEmpty()) {
                        q1dVar.n = str2;
                        q1dVar.h.r(str2);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!q1dVar.n.trim().isEmpty()) {
                    c cVar = q1dVar.b;
                    String trim = q1dVar.n.trim();
                    if (!trim.isEmpty() && q1dVar.h != null) {
                        bm.r(q1dVar.p0);
                        bm.r(q1dVar.o0);
                        Drawable drawable = null;
                        if (jhf.a == q1dVar) {
                            jhf.a = null;
                        }
                        fr3 fr3Var = q1dVar.f;
                        if (fr3Var != null) {
                            fr3Var.c();
                            q1dVar.f = null;
                        }
                        tp3 tp3Var = q1dVar.d;
                        if (tp3Var != null) {
                            tp3Var.d();
                            q1dVar.d = null;
                        }
                        q1dVar.e = null;
                        q1dVar.c = (byte) 3;
                        zf4.b("VoiceLive: review: voice paused, restyling " + trim.length() + " chars");
                        q1dVar.h.setListening(false);
                        cVar.e();
                        if (q1dVar.K == null) {
                            q1dVar.K = trim;
                        }
                        t1d t1dVar2 = q1dVar.h;
                        boolean z = obj instanceof vo3;
                        if (z) {
                            str = ((vo3) obj).a();
                        } else {
                            str = null;
                        }
                        t1dVar2.setStyleLabel(str);
                        t1d t1dVar3 = q1dVar.h;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        if (z) {
                            vo3 vo3Var = (vo3) obj;
                            long j = vo3Var.b;
                            if (j != 0) {
                                drawable = qm.m(chatActivityEnterView.R, j, null, 2);
                            } else if (vo3Var.d) {
                                drawable = new sc(chatActivityEnterView.getContext());
                                if (p0c.I.o()) {
                                    J0 = -1;
                                } else {
                                    int i = p0c.A6;
                                    int i2 = ChatActivityEnterView.V7;
                                    J0 = chatActivityEnterView.J0(i);
                                }
                                drawable.setColorFilter(new PorterDuffColorFilter(J0, PorterDuff.Mode.SRC_IN));
                            }
                        }
                        t1dVar3.setStyleIcon(drawable);
                        q1dVar.h.setReview(true);
                        q1dVar.h.setBusy(true);
                        cVar.f(obj, q1dVar.K, new j1d(q1dVar, (byte) 0));
                        bm.h3(q1dVar.L, 400L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
