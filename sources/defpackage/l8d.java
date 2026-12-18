package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class l8d implements yvc {
    public final byte a;
    public final s8d b;

    public l8d(s8d s8dVar, byte b) {
        this.a = b;
        this.b = s8dVar;
    }

    @Override
    public final void a(Object obj) {
        v8d v8dVar;
        String str;
        int L0;
        byte b = this.a;
        s8d s8dVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                if (s8dVar.c == 3 && (v8dVar = s8dVar.h) != null) {
                    v8dVar.setBusy(false);
                    if (str2 != null && !str2.trim().isEmpty()) {
                        s8dVar.n = str2;
                        s8dVar.h.r(str2);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!s8dVar.n.trim().isEmpty()) {
                    c cVar = s8dVar.b;
                    String trim = s8dVar.n.trim();
                    if (!trim.isEmpty() && s8dVar.h != null) {
                        cm.r(s8dVar.s0);
                        cm.r(s8dVar.r0);
                        Drawable drawable = null;
                        if (bpf.a == s8dVar) {
                            bpf.a = null;
                        }
                        qt3 qt3Var = s8dVar.f;
                        if (qt3Var != null) {
                            qt3Var.c();
                            s8dVar.f = null;
                        }
                        es3 es3Var = s8dVar.d;
                        if (es3Var != null) {
                            es3Var.d();
                            s8dVar.d = null;
                        }
                        s8dVar.e = null;
                        s8dVar.c = (byte) 3;
                        pj4.b("VoiceLive: review: voice paused, restyling " + trim.length() + " chars");
                        s8dVar.h.setListening(false);
                        cVar.e();
                        if (s8dVar.N == null) {
                            s8dVar.N = trim;
                        }
                        v8d v8dVar2 = s8dVar.h;
                        boolean z = obj instanceof jr3;
                        if (z) {
                            str = ((jr3) obj).a();
                        } else {
                            str = null;
                        }
                        v8dVar2.setStyleLabel(str);
                        v8d v8dVar3 = s8dVar.h;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        if (z) {
                            jr3 jr3Var = (jr3) obj;
                            long j = jr3Var.b;
                            if (j != 0) {
                                drawable = rm.m(chatActivityEnterView.U, j, null, 2);
                            } else if (jr3Var.d) {
                                drawable = new sc(chatActivityEnterView.getContext());
                                if (j6c.I.o()) {
                                    L0 = -1;
                                } else {
                                    int i = j6c.A6;
                                    float f = ChatActivityEnterView.j9;
                                    L0 = chatActivityEnterView.L0(i);
                                }
                                drawable.setColorFilter(new PorterDuffColorFilter(L0, PorterDuff.Mode.SRC_IN));
                            }
                        }
                        v8dVar3.setStyleIcon(drawable);
                        s8dVar.h.setReview(true);
                        s8dVar.h.setBusy(true);
                        cVar.f(obj, s8dVar.N, new l8d(s8dVar, (byte) 0));
                        cm.g3(s8dVar.O, 400L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
