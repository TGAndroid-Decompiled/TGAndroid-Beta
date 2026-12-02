package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class qtc implements qic {
    public final byte a;
    public final wtc b;

    public qtc(wtc wtcVar, byte b) {
        this.a = b;
        this.b = wtcVar;
    }

    @Override
    public final void a(Object obj) {
        ztc ztcVar;
        String str;
        int J0;
        byte b = this.a;
        wtc wtcVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                if (wtcVar.c == 3 && (ztcVar = wtcVar.h) != null) {
                    ztcVar.setBusy(false);
                    if (str2 != null && !str2.trim().isEmpty()) {
                        wtcVar.n = str2;
                        wtcVar.h.r(str2);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!wtcVar.n.trim().isEmpty()) {
                    c cVar = wtcVar.b;
                    String trim = wtcVar.n.trim();
                    if (!trim.isEmpty() && wtcVar.h != null) {
                        ol.r(wtcVar.m0);
                        ol.r(wtcVar.l0);
                        Drawable drawable = null;
                        if (n9f.a == wtcVar) {
                            n9f.a = null;
                        }
                        dq3 dq3Var = wtcVar.f;
                        if (dq3Var != null) {
                            dq3Var.c();
                            wtcVar.f = null;
                        }
                        so3 so3Var = wtcVar.d;
                        if (so3Var != null) {
                            so3Var.d();
                            wtcVar.d = null;
                        }
                        wtcVar.e = null;
                        wtcVar.c = (byte) 3;
                        ve4.b("VoiceLive: review: voice paused, restyling " + trim.length() + " chars");
                        wtcVar.h.setListening(false);
                        cVar.e();
                        if (wtcVar.H == null) {
                            wtcVar.H = trim;
                        }
                        ztc ztcVar2 = wtcVar.h;
                        boolean z = obj instanceof zn3;
                        if (z) {
                            str = ((zn3) obj).a();
                        } else {
                            str = null;
                        }
                        ztcVar2.setStyleLabel(str);
                        ztc ztcVar3 = wtcVar.h;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        if (z) {
                            zn3 zn3Var = (zn3) obj;
                            long j = zn3Var.b;
                            if (j != 0) {
                                drawable = dm.m(chatActivityEnterView.R, j, null, 2);
                            } else if (zn3Var.d) {
                                drawable = new oc(chatActivityEnterView.getContext());
                                if (xtb.I.o()) {
                                    J0 = -1;
                                } else {
                                    int i = xtb.G6;
                                    int i2 = ChatActivityEnterView.Y7;
                                    J0 = chatActivityEnterView.J0(i);
                                }
                                drawable.setColorFilter(new PorterDuffColorFilter(J0, PorterDuff.Mode.SRC_IN));
                            }
                        }
                        ztcVar3.setStyleIcon(drawable);
                        wtcVar.h.setReview(true);
                        wtcVar.h.setBusy(true);
                        cVar.f(obj, wtcVar.H, new qtc(wtcVar, (byte) 0));
                        ol.e3(wtcVar.I, 400L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
