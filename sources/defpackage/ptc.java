package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class ptc implements pic {
    public final byte a;
    public final vtc b;

    public ptc(vtc vtcVar, byte b) {
        this.a = b;
        this.b = vtcVar;
    }

    @Override
    public final void a(Object obj) {
        ytc ytcVar;
        String str;
        int J0;
        byte b = this.a;
        vtc vtcVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                if (vtcVar.c == 3 && (ytcVar = vtcVar.h) != null) {
                    ytcVar.setBusy(false);
                    if (str2 != null && !str2.trim().isEmpty()) {
                        vtcVar.n = str2;
                        vtcVar.h.r(str2);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!vtcVar.n.trim().isEmpty()) {
                    c cVar = vtcVar.b;
                    String trim = vtcVar.n.trim();
                    if (!trim.isEmpty() && vtcVar.h != null) {
                        ol.r(vtcVar.m0);
                        ol.r(vtcVar.l0);
                        Drawable drawable = null;
                        if (m9f.a == vtcVar) {
                            m9f.a = null;
                        }
                        dq3 dq3Var = vtcVar.f;
                        if (dq3Var != null) {
                            dq3Var.c();
                            vtcVar.f = null;
                        }
                        so3 so3Var = vtcVar.d;
                        if (so3Var != null) {
                            so3Var.d();
                            vtcVar.d = null;
                        }
                        vtcVar.e = null;
                        vtcVar.c = (byte) 3;
                        ue4.b("VoiceLive: review: voice paused, restyling " + trim.length() + " chars");
                        vtcVar.h.setListening(false);
                        cVar.e();
                        if (vtcVar.H == null) {
                            vtcVar.H = trim;
                        }
                        ytc ytcVar2 = vtcVar.h;
                        boolean z = obj instanceof zn3;
                        if (z) {
                            str = ((zn3) obj).a();
                        } else {
                            str = null;
                        }
                        ytcVar2.setStyleLabel(str);
                        ytc ytcVar3 = vtcVar.h;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        if (z) {
                            zn3 zn3Var = (zn3) obj;
                            long j = zn3Var.b;
                            if (j != 0) {
                                drawable = dm.m(chatActivityEnterView.R, j, null, 2);
                            } else if (zn3Var.d) {
                                drawable = new oc(chatActivityEnterView.getContext());
                                if (wtb.I.o()) {
                                    J0 = -1;
                                } else {
                                    int i = wtb.G6;
                                    int i2 = ChatActivityEnterView.Y7;
                                    J0 = chatActivityEnterView.J0(i);
                                }
                                drawable.setColorFilter(new PorterDuffColorFilter(J0, PorterDuff.Mode.SRC_IN));
                            }
                        }
                        ytcVar3.setStyleIcon(drawable);
                        vtcVar.h.setReview(true);
                        vtcVar.h.setBusy(true);
                        cVar.f(obj, vtcVar.H, new ptc(vtcVar, (byte) 0));
                        ol.e3(vtcVar.I, 400L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
