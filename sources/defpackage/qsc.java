package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.Log;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class qsc implements phc {
    public final byte a;
    public final wsc b;

    public qsc(wsc wscVar, byte b) {
        this.a = b;
        this.b = wscVar;
    }

    @Override
    public final void a(Object obj) {
        zsc zscVar;
        String str;
        int J0;
        byte b = this.a;
        wsc wscVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                if (wscVar.c == 3 && (zscVar = wscVar.h) != null) {
                    zscVar.setBusy(false);
                    if (str2 != null && !str2.trim().isEmpty()) {
                        wscVar.n = str2;
                        wscVar.h.r(str2);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!wscVar.n.trim().isEmpty()) {
                    c cVar = wscVar.b;
                    String trim = wscVar.n.trim();
                    if (!trim.isEmpty() && wscVar.h != null) {
                        gl.r(wscVar.m0);
                        gl.r(wscVar.l0);
                        Drawable drawable = null;
                        if (j8f.a == wscVar) {
                            j8f.a = null;
                        }
                        ip3 ip3Var = wscVar.f;
                        if (ip3Var != null) {
                            ip3Var.c();
                            wscVar.f = null;
                        }
                        xn3 xn3Var = wscVar.d;
                        if (xn3Var != null) {
                            xn3Var.d();
                            wscVar.d = null;
                        }
                        wscVar.e = null;
                        wscVar.c = (byte) 3;
                        Log.d("VoiceLive", "review: voice paused, restyling " + trim.length() + " chars");
                        wscVar.h.setListening(false);
                        cVar.e();
                        if (wscVar.H == null) {
                            wscVar.H = trim;
                        }
                        zsc zscVar2 = wscVar.h;
                        boolean z = obj instanceof gn3;
                        if (z) {
                            str = ((gn3) obj).a();
                        } else {
                            str = null;
                        }
                        zscVar2.setStyleLabel(str);
                        zsc zscVar3 = wscVar.h;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        if (z) {
                            gn3 gn3Var = (gn3) obj;
                            long j = gn3Var.b;
                            if (j != 0) {
                                drawable = vl.m(chatActivityEnterView.R, j, null, 2);
                            } else if (gn3Var.d) {
                                drawable = new gc(chatActivityEnterView.getContext());
                                if (zsb.I.o()) {
                                    J0 = -1;
                                } else {
                                    int i = zsb.G6;
                                    int i2 = ChatActivityEnterView.X7;
                                    J0 = chatActivityEnterView.J0(i);
                                }
                                drawable.setColorFilter(new PorterDuffColorFilter(J0, PorterDuff.Mode.SRC_IN));
                            }
                        }
                        zscVar3.setStyleIcon(drawable);
                        wscVar.h.setReview(true);
                        wscVar.h.setBusy(true);
                        cVar.f(obj, wscVar.H, new qsc(wscVar, (byte) 0));
                        gl.e3(wscVar.I, 400L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
