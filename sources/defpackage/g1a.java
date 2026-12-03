package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class g1a implements ac9 {
    public final byte a;
    public final int b;
    public final FrameLayout c;

    public g1a(FrameLayout frameLayout, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
    }

    @Override
    public final void c(int i, View view) {
        boolean z;
        TLRPC.Chat chat;
        ga9 ga9Var;
        TLRPC.Document document;
        byte b = this.a;
        int i2 = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                l1a l1aVar = (l1a) frameLayout;
                e eVar = l1aVar.H;
                my0 my0Var = l1aVar.c;
                u87 E = my0Var.E(i);
                if (E != null) {
                    boolean z2 = false;
                    if (l1aVar.J.x0()) {
                        l1aVar.J.s(E, view, 0);
                        mj4 mj4Var = l1aVar.K;
                        int f1 = E.f1();
                        mj4Var.a = u87.B0(E.k);
                        mj4Var.b = f1;
                        my0Var.g(i);
                        if (!l1aVar.J.x0()) {
                            my0Var.m(0, ((l1a) my0Var.d).r);
                            return;
                        }
                        return;
                    }
                    if (view instanceof i1a) {
                        oka okaVar = ((i1a) view).a;
                        u87 message = okaVar.getMessage();
                        TLRPC.Document F0 = message.F0();
                        if (okaVar.H) {
                            if (!message.h4() && !u87.R4(message.k)) {
                                boolean x = message.x();
                                if (!x) {
                                    TLRPC.Message message2 = message.k;
                                    if (message2 != null && message2.noforwards) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (E.k.peer_id.channel_id != 0) {
                                        chat = ah7.s1(ygc.t0).M0(Long.valueOf(E.k.peer_id.channel_id));
                                    } else {
                                        chat = null;
                                    }
                                    if (chat == null) {
                                        if (E.k.peer_id.chat_id != 0) {
                                            chat = ah7.s1(ygc.t0).M0(Long.valueOf(E.k.peer_id.chat_id));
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
                                    PhotoViewer.r0().T1(null, eVar, null);
                                    ArrayList arrayList = new ArrayList();
                                    arrayList.add(message);
                                    PhotoViewer.r0().T1(null, eVar, null);
                                    PhotoViewer.r0().n1(arrayList, 0, 0L, 0L, 0L, new Object());
                                    return;
                                }
                                pl.s2(message, l1aVar.G, eVar);
                            } else {
                                MediaController.z().V(message);
                                return;
                            }
                        } else if (!okaVar.G) {
                            E.P = true;
                            qe4.H(k5.a(ygc.t0).a).Z(F0, E, 0, 0);
                            okaVar.f(true);
                            ns3.q(i2).y();
                        } else {
                            qe4.H(k5.a(ygc.t0).a).g(F0);
                            okaVar.f(true);
                        }
                        l1aVar.d(true);
                    }
                    if (view instanceof kka) {
                        ((kka) view).a();
                        return;
                    }
                    return;
                }
                return;
            default:
                y6a y6aVar = (y6a) frameLayout;
                try {
                    if (view instanceof h6a) {
                        h6a h6aVar = (h6a) view;
                        if (!h6aVar.s && (((ga9Var = h6aVar.y) == null || !ga9Var.a) && i2 != 13 && i2 != 14)) {
                            if (h6aVar.R && (document = h6aVar.d) != null) {
                                if (y6aVar.a0 == 6) {
                                    y6aVar.o(h6aVar, Long.valueOf(document.id), document, h6aVar.w, null);
                                } else {
                                    y6aVar.o(h6aVar, null, document, h6aVar.w, null);
                                }
                            } else {
                                y6aVar.n(h6aVar, h6aVar.e);
                            }
                        } else {
                            y6aVar.k();
                            y6aVar.q(h6aVar, h6aVar.y);
                        }
                        if (i2 != 1 && i2 != 11) {
                            y6aVar.performHapticFeedback(3, 1);
                        } else {
                            return;
                        }
                    } else if (view instanceof ImageView) {
                        y6aVar.n(view, null);
                        if (i2 != 1 && i2 != 11) {
                            y6aVar.performHapticFeedback(3, 1);
                        } else {
                            return;
                        }
                    } else if (view instanceof c6a) {
                        y6aVar.h(i, (c6a) view);
                        if (i2 != 1 && i2 != 11) {
                            y6aVar.performHapticFeedback(3, 1);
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
