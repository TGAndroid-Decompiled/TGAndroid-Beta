package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class q6a implements ph9 {
    public final byte a;
    public final int b;
    public final FrameLayout c;

    public q6a(FrameLayout frameLayout, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
    }

    @Override
    public final void e(int i, View view) {
        boolean z;
        TLRPC.Chat chat;
        vf9 vf9Var;
        TLRPC.Document document;
        byte b = this.a;
        int i2 = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                w6a w6aVar = (w6a) frameLayout;
                e eVar = w6aVar.H;
                sy0 sy0Var = w6aVar.c;
                fc7 E = sy0Var.E(i);
                if (E != null) {
                    boolean z2 = false;
                    if (w6aVar.J.m()) {
                        w6aVar.J.f(E, view, 0);
                        nk4 nk4Var = w6aVar.K;
                        int i1 = E.i1();
                        nk4Var.a = fc7.E0(E.k);
                        nk4Var.b = i1;
                        sy0Var.g(i);
                        if (!w6aVar.J.m()) {
                            sy0Var.m(0, ((w6a) sy0Var.d).r);
                            return;
                        }
                        return;
                    }
                    if (view instanceof t6a) {
                        jqa jqaVar = ((t6a) view).a;
                        fc7 message = jqaVar.getMessage();
                        TLRPC.Document I0 = message.I0();
                        if (jqaVar.H) {
                            if (!message.q4() && !fc7.b5(message.k)) {
                                boolean x = message.x();
                                if (!x) {
                                    TLRPC.Message message2 = message.k;
                                    if (message2 != null && message2.noforwards) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (E.k.peer_id.channel_id != 0) {
                                        chat = pk7.u1(znc.t0).M0(Long.valueOf(E.k.peer_id.channel_id));
                                    } else {
                                        chat = null;
                                    }
                                    if (chat == null) {
                                        if (E.k.peer_id.chat_id != 0) {
                                            chat = pk7.u1(znc.t0).M0(Long.valueOf(E.k.peer_id.chat_id));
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
                                bm.u2(message, w6aVar.G, eVar);
                            } else {
                                MediaController.y().Q(message);
                                return;
                            }
                        } else if (!jqaVar.G) {
                            E.P = true;
                            uf4.I(k5.a(znc.t0).a).a0(I0, E, 0, 0);
                            jqaVar.f(true);
                            ot3.q(i2).y();
                        } else {
                            uf4.I(k5.a(znc.t0).a).g(I0);
                            jqaVar.f(true);
                        }
                        w6aVar.d(true);
                    }
                    if (view instanceof fqa) {
                        ((fqa) view).a();
                        return;
                    }
                    return;
                }
                return;
            default:
                jca jcaVar = (jca) frameLayout;
                try {
                    if (view instanceof sba) {
                        sba sbaVar = (sba) view;
                        if (!sbaVar.r && (((vf9Var = sbaVar.x) == null || !vf9Var.a) && i2 != 13 && i2 != 14)) {
                            if (sbaVar.P && (document = sbaVar.d) != null) {
                                if (jcaVar.a0 == 6) {
                                    jcaVar.n(sbaVar, Long.valueOf(document.id), document, sbaVar.s, null);
                                } else {
                                    jcaVar.n(sbaVar, null, document, sbaVar.s, null);
                                }
                            } else {
                                jcaVar.m(sbaVar, sbaVar.e);
                            }
                        } else {
                            jcaVar.j();
                            jcaVar.p(sbaVar, sbaVar.x);
                        }
                        if (i2 != 1 && i2 != 11) {
                            jcaVar.performHapticFeedback(3, 1);
                        } else {
                            return;
                        }
                    } else if (view instanceof ImageView) {
                        jcaVar.m(view, null);
                        if (i2 != 1 && i2 != 11) {
                            jcaVar.performHapticFeedback(3, 1);
                        } else {
                            return;
                        }
                    } else if (view instanceof nba) {
                        jcaVar.g(i, (nba) view);
                        if (i2 != 1 && i2 != 11) {
                            jcaVar.performHapticFeedback(3, 1);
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
