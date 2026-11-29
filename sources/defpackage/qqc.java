package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.Log;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class qqc implements rfc {
    public final byte a;
    public final wqc b;

    public qqc(wqc wqcVar, byte b) {
        this.a = b;
        this.b = wqcVar;
    }

    @Override
    public final void a(Object obj) {
        zqc zqcVar;
        String str;
        int J0;
        byte b = this.a;
        wqc wqcVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                if (wqcVar.c == 3 && (zqcVar = wqcVar.h) != null) {
                    zqcVar.setBusy(false);
                    if (str2 != null && !str2.trim().isEmpty()) {
                        wqcVar.n = str2;
                        wqcVar.h.r(str2);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!wqcVar.n.trim().isEmpty()) {
                    c cVar = wqcVar.b;
                    String trim = wqcVar.n.trim();
                    if (!trim.isEmpty() && wqcVar.h != null) {
                        hm.r(wqcVar.m0);
                        hm.r(wqcVar.l0);
                        Drawable drawable = null;
                        if (b6f.a == wqcVar) {
                            b6f.a = null;
                        }
                        jp3 jp3Var = wqcVar.f;
                        if (jp3Var != null) {
                            jp3Var.c();
                            wqcVar.f = null;
                        }
                        zn3 zn3Var = wqcVar.d;
                        if (zn3Var != null) {
                            zn3Var.d();
                            wqcVar.d = null;
                        }
                        wqcVar.e = null;
                        wqcVar.c = (byte) 3;
                        Log.d("VoiceLive", "review: voice paused, restyling " + trim.length() + " chars");
                        wqcVar.h.setListening(false);
                        cVar.e();
                        if (wqcVar.H == null) {
                            wqcVar.H = trim;
                        }
                        zqc zqcVar2 = wqcVar.h;
                        boolean z = obj instanceof jn3;
                        if (z) {
                            str = ((jn3) obj).a();
                        } else {
                            str = null;
                        }
                        zqcVar2.setStyleLabel(str);
                        zqc zqcVar3 = wqcVar.h;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        if (z) {
                            jn3 jn3Var = (jn3) obj;
                            long j = jn3Var.b;
                            if (j != 0) {
                                drawable = wm.m(chatActivityEnterView.R, j, null, 2);
                            } else if (jn3Var.d) {
                                drawable = new id(chatActivityEnterView.getContext());
                                if (brb.I.o()) {
                                    J0 = -1;
                                } else {
                                    int i = brb.G6;
                                    int i2 = ChatActivityEnterView.f8;
                                    J0 = chatActivityEnterView.J0(i);
                                }
                                drawable.setColorFilter(new PorterDuffColorFilter(J0, PorterDuff.Mode.SRC_IN));
                            }
                        }
                        zqcVar3.setStyleIcon(drawable);
                        wqcVar.h.setReview(true);
                        wqcVar.h.setBusy(true);
                        cVar.f(obj, wqcVar.H, new qqc(wqcVar, (byte) 0));
                        hm.d3(wqcVar.I, 400L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
