package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class sda implements co9 {
    public final byte a;
    public final int b;
    public final FrameLayout c;

    public sda(FrameLayout frameLayout, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
    }

    @Override
    public final void e(int i, View view) {
        boolean z;
        TLRPC.Chat chat;
        jm9 jm9Var;
        TLRPC.Document document;
        byte b = this.a;
        int i2 = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                yda ydaVar = (yda) frameLayout;
                e eVar = ydaVar.K;
                zc zcVar = ydaVar.c;
                vh7 E = zcVar.E(i);
                if (E != null) {
                    boolean z2 = false;
                    if (ydaVar.M.z()) {
                        ydaVar.M.l(E, view, 0);
                        gp4 gp4Var = ydaVar.N;
                        int i1 = E.i1();
                        gp4Var.a = vh7.E0(E.k);
                        gp4Var.b = i1;
                        zcVar.g(i);
                        if (!ydaVar.M.z()) {
                            zcVar.m(0, ((yda) zcVar.d).r);
                            return;
                        }
                        return;
                    }
                    if (view instanceof vda) {
                        rxa rxaVar = ((vda) view).a;
                        vh7 message = rxaVar.getMessage();
                        TLRPC.Document I0 = message.I0();
                        if (rxaVar.K) {
                            if (!message.s4() && !vh7.d5(message.k)) {
                                boolean x = message.x();
                                if (!x) {
                                    TLRPC.Message message2 = message.k;
                                    if (message2 != null && message2.noforwards) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (E.k.peer_id.channel_id != 0) {
                                        chat = kq7.w1(mfe.w0).O0(Long.valueOf(E.k.peer_id.channel_id));
                                    } else {
                                        chat = null;
                                    }
                                    if (chat == null) {
                                        if (E.k.peer_id.chat_id != 0) {
                                            chat = kq7.w1(mfe.w0).O0(Long.valueOf(E.k.peer_id.chat_id));
                                        } else {
                                            chat = null;
                                        }
                                    }
                                    if (chat != null) {
                                        z = chat.noforwards;
                                    }
                                    if (x || z) {
                                        z2 = true;
                                    }
                                    x = z2;
                                }
                                if (x) {
                                    PhotoViewer.s0().U1(null, eVar, null);
                                    ArrayList arrayList = new ArrayList();
                                    arrayList.add(message);
                                    PhotoViewer.s0().U1(null, eVar, null);
                                    PhotoViewer.s0().o1(arrayList, 0, 0L, 0L, 0L, new Object());
                                    return;
                                }
                                an.u2(message, ydaVar.J, eVar);
                            } else {
                                MediaController.x().Q(message);
                                return;
                            }
                        } else if (!rxaVar.J) {
                            E.P = true;
                            hk4.I(k5.a(mfe.w0).a).a0(I0, E, 0, 0);
                            rxaVar.f(true);
                            cx3.q(i2).y();
                        } else {
                            hk4.I(k5.a(mfe.w0).a).g(I0);
                            rxaVar.f(true);
                        }
                        ydaVar.d(true);
                    }
                    if (view instanceof nxa) {
                        ((nxa) view).a();
                        return;
                    }
                    return;
                }
                return;
            default:
                pja pjaVar = (pja) frameLayout;
                try {
                    if (view instanceof zia) {
                        zia ziaVar = (zia) view;
                        if (!ziaVar.r && (((jm9Var = ziaVar.x) == null || !jm9Var.a) && i2 != 13 && i2 != 14)) {
                            if (ziaVar.S && (document = ziaVar.d) != null) {
                                if (pjaVar.d0 == 6) {
                                    pjaVar.n(ziaVar, Long.valueOf(document.id), document, ziaVar.s, null);
                                } else {
                                    pjaVar.n(ziaVar, null, document, ziaVar.s, null);
                                }
                            } else {
                                pjaVar.m(ziaVar, ziaVar.e);
                            }
                        } else {
                            pjaVar.j();
                            pjaVar.p(ziaVar, ziaVar.x);
                        }
                        if (i2 != 1 && i2 != 11) {
                            pjaVar.performHapticFeedback(3, 1);
                        } else {
                            return;
                        }
                    } else if (view instanceof ImageView) {
                        pjaVar.m(view, null);
                        if (i2 != 1 && i2 != 11) {
                            pjaVar.performHapticFeedback(3, 1);
                        } else {
                            return;
                        }
                    } else if (view instanceof uia) {
                        pjaVar.g(i, (uia) view);
                        if (i2 != 1 && i2 != 11) {
                            pjaVar.performHapticFeedback(3, 1);
                        } else {
                            return;
                        }
                    } else if (view != null) {
                        view.callOnClick();
                        return;
                    } else {
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
