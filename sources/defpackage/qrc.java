package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.Log;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class qrc implements ngc {
    public final byte a;
    public final wrc b;

    public qrc(wrc wrcVar, byte b) {
        this.a = b;
        this.b = wrcVar;
    }

    @Override
    public final void a(Object obj) {
        zrc zrcVar;
        String str;
        int J0;
        byte b = this.a;
        wrc wrcVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                if (wrcVar.c == 3 && (zrcVar = wrcVar.h) != null) {
                    zrcVar.setBusy(false);
                    if (str2 != null && !str2.trim().isEmpty()) {
                        wrcVar.n = str2;
                        wrcVar.h.r(str2);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!wrcVar.n.trim().isEmpty()) {
                    c cVar = wrcVar.b;
                    String trim = wrcVar.n.trim();
                    if (!trim.isEmpty() && wrcVar.h != null) {
                        hl.r(wrcVar.m0);
                        hl.r(wrcVar.l0);
                        Drawable drawable = null;
                        if (j7f.a == wrcVar) {
                            j7f.a = null;
                        }
                        po3 po3Var = wrcVar.f;
                        if (po3Var != null) {
                            po3Var.c();
                            wrcVar.f = null;
                        }
                        fn3 fn3Var = wrcVar.d;
                        if (fn3Var != null) {
                            fn3Var.d();
                            wrcVar.d = null;
                        }
                        wrcVar.e = null;
                        wrcVar.c = (byte) 3;
                        Log.d("VoiceLive", "review: voice paused, restyling " + trim.length() + " chars");
                        wrcVar.h.setListening(false);
                        cVar.e();
                        if (wrcVar.H == null) {
                            wrcVar.H = trim;
                        }
                        zrc zrcVar2 = wrcVar.h;
                        boolean z = obj instanceof om3;
                        if (z) {
                            str = ((om3) obj).a();
                        } else {
                            str = null;
                        }
                        zrcVar2.setStyleLabel(str);
                        zrc zrcVar3 = wrcVar.h;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        if (z) {
                            om3 om3Var = (om3) obj;
                            long j = om3Var.b;
                            if (j != 0) {
                                drawable = wl.m(chatActivityEnterView.R, j, null, 2);
                            } else if (om3Var.d) {
                                drawable = new hc(chatActivityEnterView.getContext());
                                if (xrb.I.o()) {
                                    J0 = -1;
                                } else {
                                    int i = xrb.G6;
                                    int i2 = ChatActivityEnterView.X7;
                                    J0 = chatActivityEnterView.J0(i);
                                }
                                drawable.setColorFilter(new PorterDuffColorFilter(J0, PorterDuff.Mode.SRC_IN));
                            }
                        }
                        zrcVar3.setStyleIcon(drawable);
                        wrcVar.h.setReview(true);
                        wrcVar.h.setBusy(true);
                        cVar.f(obj, wrcVar.H, new qrc(wrcVar, (byte) 0));
                        hl.e3(wrcVar.I, 400L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
