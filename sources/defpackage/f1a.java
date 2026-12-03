package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class f1a implements zb9 {
    public final byte a;
    public final int b;
    public final FrameLayout c;

    public f1a(FrameLayout frameLayout, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
    }

    @Override
    public final void c(int i, View view) {
        boolean z;
        TLRPC.Chat chat;
        ea9 ea9Var;
        TLRPC.Document document;
        byte b = this.a;
        int i2 = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                k1a k1aVar = (k1a) frameLayout;
                e eVar = k1aVar.H;
                ly0 ly0Var = k1aVar.c;
                s87 E = ly0Var.E(i);
                if (E != null) {
                    boolean z2 = false;
                    if (k1aVar.J.x0()) {
                        k1aVar.J.s(E, view, 0);
                        lj4 lj4Var = k1aVar.K;
                        int e1 = E.e1();
                        lj4Var.a = s87.B0(E.k);
                        lj4Var.b = e1;
                        ly0Var.g(i);
                        if (!k1aVar.J.x0()) {
                            ly0Var.m(0, ((k1a) ly0Var.d).r);
                            return;
                        }
                        return;
                    }
                    if (view instanceof h1a) {
                        nka nkaVar = ((h1a) view).a;
                        s87 message = nkaVar.getMessage();
                        TLRPC.Document F0 = message.F0();
                        if (nkaVar.H) {
                            if (!message.g4() && !s87.Q4(message.k)) {
                                boolean x = message.x();
                                if (!x) {
                                    TLRPC.Message message2 = message.k;
                                    if (message2 != null && message2.noforwards) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (E.k.peer_id.channel_id != 0) {
                                        chat = yg7.s1(xgc.t0).M0(Long.valueOf(E.k.peer_id.channel_id));
                                    } else {
                                        chat = null;
                                    }
                                    if (chat == null) {
                                        if (E.k.peer_id.chat_id != 0) {
                                            chat = yg7.s1(xgc.t0).M0(Long.valueOf(E.k.peer_id.chat_id));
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
                                ol.r2(message, k1aVar.G, eVar);
                            } else {
                                MediaController.y().U(message);
                                return;
                            }
                        } else if (!nkaVar.G) {
                            E.P = true;
                            pe4.H(k5.a(xgc.t0).a).Z(F0, E, 0, 0);
                            nkaVar.f(true);
                            ms3.q(i2).y();
                        } else {
                            pe4.H(k5.a(xgc.t0).a).g(F0);
                            nkaVar.f(true);
                        }
                        k1aVar.d(true);
                    }
                    if (view instanceof jka) {
                        ((jka) view).a();
                        return;
                    }
                    return;
                }
                return;
            default:
                x6a x6aVar = (x6a) frameLayout;
                try {
                    if (view instanceof g6a) {
                        g6a g6aVar = (g6a) view;
                        if (!g6aVar.s && (((ea9Var = g6aVar.y) == null || !ea9Var.a) && i2 != 13 && i2 != 14)) {
                            if (g6aVar.R && (document = g6aVar.d) != null) {
                                if (x6aVar.a0 == 6) {
                                    x6aVar.o(g6aVar, Long.valueOf(document.id), document, g6aVar.w, null);
                                } else {
                                    x6aVar.o(g6aVar, null, document, g6aVar.w, null);
                                }
                            } else {
                                x6aVar.n(g6aVar, g6aVar.e);
                            }
                        } else {
                            x6aVar.k();
                            x6aVar.q(g6aVar, g6aVar.y);
                        }
                        if (i2 != 1 && i2 != 11) {
                            x6aVar.performHapticFeedback(3, 1);
                        } else {
                            return;
                        }
                    } else if (view instanceof ImageView) {
                        x6aVar.n(view, null);
                        if (i2 != 1 && i2 != 11) {
                            x6aVar.performHapticFeedback(3, 1);
                        } else {
                            return;
                        }
                    } else if (view instanceof b6a) {
                        x6aVar.h(i, (b6a) view);
                        if (i2 != 1 && i2 != 11) {
                            x6aVar.performHapticFeedback(3, 1);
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
