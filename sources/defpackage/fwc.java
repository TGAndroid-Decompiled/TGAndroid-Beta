package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class fwc implements glc {
    public final byte a;
    public final mwc b;

    public fwc(mwc mwcVar, byte b) {
        this.a = b;
        this.b = mwcVar;
    }

    @Override
    public final void a(Object obj) {
        pwc pwcVar;
        String str;
        int I0;
        byte b = this.a;
        mwc mwcVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                if (mwcVar.c == 3 && (pwcVar = mwcVar.h) != null) {
                    pwcVar.setBusy(false);
                    if (str2 != null && !str2.trim().isEmpty()) {
                        mwcVar.n = str2;
                        mwcVar.h.r(str2);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!mwcVar.n.trim().isEmpty()) {
                    c cVar = mwcVar.b;
                    String trim = mwcVar.n.trim();
                    if (!trim.isEmpty() && mwcVar.h != null) {
                        bm.r(mwcVar.m0);
                        bm.r(mwcVar.l0);
                        Drawable drawable = null;
                        if (gcf.a == mwcVar) {
                            gcf.a = null;
                        }
                        mq3 mq3Var = mwcVar.f;
                        if (mq3Var != null) {
                            mq3Var.c();
                            mwcVar.f = null;
                        }
                        cp3 cp3Var = mwcVar.d;
                        if (cp3Var != null) {
                            cp3Var.d();
                            mwcVar.d = null;
                        }
                        mwcVar.e = null;
                        mwcVar.c = (byte) 3;
                        mf4.b("VoiceLive: review: voice paused, restyling " + trim.length() + " chars");
                        mwcVar.h.setListening(false);
                        cVar.e();
                        if (mwcVar.H == null) {
                            mwcVar.H = trim;
                        }
                        pwc pwcVar2 = mwcVar.h;
                        boolean z = obj instanceof io3;
                        if (z) {
                            str = ((io3) obj).a();
                        } else {
                            str = null;
                        }
                        pwcVar2.setStyleLabel(str);
                        pwc pwcVar3 = mwcVar.h;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        if (z) {
                            io3 io3Var = (io3) obj;
                            long j = io3Var.b;
                            if (j != 0) {
                                drawable = qm.m(chatActivityEnterView.R, j, null, 2);
                            } else if (io3Var.d) {
                                drawable = new sc(chatActivityEnterView.getContext());
                                if (nwb.I.o()) {
                                    I0 = -1;
                                } else {
                                    int i = nwb.G6;
                                    int i2 = ChatActivityEnterView.W7;
                                    I0 = chatActivityEnterView.I0(i);
                                }
                                drawable.setColorFilter(new PorterDuffColorFilter(I0, PorterDuff.Mode.SRC_IN));
                            }
                        }
                        pwcVar3.setStyleIcon(drawable);
                        mwcVar.h.setReview(true);
                        mwcVar.h.setBusy(true);
                        cVar.f(obj, mwcVar.H, new fwc(mwcVar, (byte) 0));
                        bm.g3(mwcVar.I, 400L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
