package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.Log;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class gqc implements gfc {
    public final byte a;
    public final mqc b;

    public gqc(mqc mqcVar, byte b) {
        this.a = b;
        this.b = mqcVar;
    }

    @Override
    public final void a(Object obj) {
        pqc pqcVar;
        String str;
        int J0;
        byte b = this.a;
        mqc mqcVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                if (mqcVar.c == 3 && (pqcVar = mqcVar.h) != null) {
                    pqcVar.setBusy(false);
                    if (str2 != null && !str2.trim().isEmpty()) {
                        mqcVar.n = str2;
                        mqcVar.h.r(str2);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!mqcVar.n.trim().isEmpty()) {
                    c cVar = mqcVar.b;
                    String trim = mqcVar.n.trim();
                    if (!trim.isEmpty() && mqcVar.h != null) {
                        gl.r(mqcVar.m0);
                        gl.r(mqcVar.l0);
                        Drawable drawable = null;
                        if (p5f.a == mqcVar) {
                            p5f.a = null;
                        }
                        mo3 mo3Var = mqcVar.f;
                        if (mo3Var != null) {
                            mo3Var.c();
                            mqcVar.f = null;
                        }
                        cn3 cn3Var = mqcVar.d;
                        if (cn3Var != null) {
                            cn3Var.d();
                            mqcVar.d = null;
                        }
                        mqcVar.e = null;
                        mqcVar.c = (byte) 3;
                        Log.d("VoiceLive", "review: voice paused, restyling " + trim.length() + " chars");
                        mqcVar.h.setListening(false);
                        cVar.e();
                        if (mqcVar.H == null) {
                            mqcVar.H = trim;
                        }
                        pqc pqcVar2 = mqcVar.h;
                        boolean z = obj instanceof mm3;
                        if (z) {
                            str = ((mm3) obj).a();
                        } else {
                            str = null;
                        }
                        pqcVar2.setStyleLabel(str);
                        pqc pqcVar3 = mqcVar.h;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        if (z) {
                            mm3 mm3Var = (mm3) obj;
                            long j = mm3Var.b;
                            if (j != 0) {
                                drawable = vl.m(chatActivityEnterView.R, j, null, 2);
                            } else if (mm3Var.d) {
                                drawable = new gc(chatActivityEnterView.getContext());
                                if (pqb.I.o()) {
                                    J0 = -1;
                                } else {
                                    int i = pqb.G6;
                                    int i2 = ChatActivityEnterView.X7;
                                    J0 = chatActivityEnterView.J0(i);
                                }
                                drawable.setColorFilter(new PorterDuffColorFilter(J0, PorterDuff.Mode.SRC_IN));
                            }
                        }
                        pqcVar3.setStyleIcon(drawable);
                        mqcVar.h.setReview(true);
                        mqcVar.h.setBusy(true);
                        cVar.f(obj, mqcVar.H, new gqc(mqcVar, (byte) 0));
                        gl.e3(mqcVar.I, 400L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
