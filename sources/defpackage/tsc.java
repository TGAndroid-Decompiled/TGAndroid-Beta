package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.Log;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class tsc implements shc {
    public final byte a;
    public final zsc b;

    public tsc(zsc zscVar, byte b) {
        this.a = b;
        this.b = zscVar;
    }

    @Override
    public final void a(Object obj) {
        ctc ctcVar;
        String str;
        int J0;
        byte b = this.a;
        zsc zscVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                if (zscVar.c == 3 && (ctcVar = zscVar.h) != null) {
                    ctcVar.setBusy(false);
                    if (str2 != null && !str2.trim().isEmpty()) {
                        zscVar.n = str2;
                        zscVar.h.r(str2);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!zscVar.n.trim().isEmpty()) {
                    c cVar = zscVar.b;
                    String trim = zscVar.n.trim();
                    if (!trim.isEmpty() && zscVar.h != null) {
                        gl.r(zscVar.m0);
                        gl.r(zscVar.l0);
                        Drawable drawable = null;
                        if (m8f.a == zscVar) {
                            m8f.a = null;
                        }
                        jp3 jp3Var = zscVar.f;
                        if (jp3Var != null) {
                            jp3Var.c();
                            zscVar.f = null;
                        }
                        yn3 yn3Var = zscVar.d;
                        if (yn3Var != null) {
                            yn3Var.d();
                            zscVar.d = null;
                        }
                        zscVar.e = null;
                        zscVar.c = (byte) 3;
                        Log.d("VoiceLive", "review: voice paused, restyling " + trim.length() + " chars");
                        zscVar.h.setListening(false);
                        cVar.e();
                        if (zscVar.H == null) {
                            zscVar.H = trim;
                        }
                        ctc ctcVar2 = zscVar.h;
                        boolean z = obj instanceof hn3;
                        if (z) {
                            str = ((hn3) obj).a();
                        } else {
                            str = null;
                        }
                        ctcVar2.setStyleLabel(str);
                        ctc ctcVar3 = zscVar.h;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        if (z) {
                            hn3 hn3Var = (hn3) obj;
                            long j = hn3Var.b;
                            if (j != 0) {
                                drawable = vl.m(chatActivityEnterView.R, j, null, 2);
                            } else if (hn3Var.d) {
                                drawable = new gc(chatActivityEnterView.getContext());
                                if (ctb.I.o()) {
                                    J0 = -1;
                                } else {
                                    int i = ctb.G6;
                                    int i2 = ChatActivityEnterView.X7;
                                    J0 = chatActivityEnterView.J0(i);
                                }
                                drawable.setColorFilter(new PorterDuffColorFilter(J0, PorterDuff.Mode.SRC_IN));
                            }
                        }
                        ctcVar3.setStyleIcon(drawable);
                        zscVar.h.setReview(true);
                        zscVar.h.setBusy(true);
                        cVar.f(obj, zscVar.H, new tsc(zscVar, (byte) 0));
                        gl.e3(zscVar.I, 400L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
