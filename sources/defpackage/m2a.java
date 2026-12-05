package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class m2a implements hd9 {
    public final byte a;
    public final int b;
    public final FrameLayout c;

    public m2a(FrameLayout frameLayout, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
    }

    @Override
    public final void c(int i, View view) {
        boolean z;
        TLRPC.Chat chat;
        nb9 nb9Var;
        TLRPC.Document document;
        byte b = this.a;
        int i2 = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                r2a r2aVar = (r2a) frameLayout;
                e eVar = r2aVar.H;
                my0 my0Var = r2aVar.c;
                e97 E = my0Var.E(i);
                if (E != null) {
                    boolean z2 = false;
                    if (r2aVar.J.A0()) {
                        r2aVar.J.n(E, view, 0);
                        wj4 wj4Var = r2aVar.K;
                        int f1 = E.f1();
                        wj4Var.a = e97.B0(E.k);
                        wj4Var.b = f1;
                        my0Var.g(i);
                        if (!r2aVar.J.A0()) {
                            my0Var.m(0, ((r2a) my0Var.d).r);
                            return;
                        }
                        return;
                    }
                    if (view instanceof o2a) {
                        vla vlaVar = ((o2a) view).a;
                        e97 message = vlaVar.getMessage();
                        TLRPC.Document F0 = message.F0();
                        if (vlaVar.H) {
                            if (!message.h4() && !e97.R4(message.k)) {
                                boolean x = message.x();
                                if (!x) {
                                    TLRPC.Message message2 = message.k;
                                    if (message2 != null && message2.noforwards) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (E.k.peer_id.channel_id != 0) {
                                        chat = kh7.s1(nic.t0).M0(Long.valueOf(E.k.peer_id.channel_id));
                                    } else {
                                        chat = null;
                                    }
                                    if (chat == null) {
                                        if (E.k.peer_id.chat_id != 0) {
                                            chat = kh7.s1(nic.t0).M0(Long.valueOf(E.k.peer_id.chat_id));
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
                                pl.s2(message, r2aVar.G, eVar);
                            } else {
                                MediaController.z().V(message);
                                return;
                            }
                        } else if (!vlaVar.G) {
                            E.P = true;
                            ze4.H(k5.a(nic.t0).a).Z(F0, E, 0, 0);
                            vlaVar.f(true);
                            os3.q(i2).y();
                        } else {
                            ze4.H(k5.a(nic.t0).a).g(F0);
                            vlaVar.f(true);
                        }
                        r2aVar.d(true);
                    }
                    if (view instanceof qla) {
                        ((qla) view).a();
                        return;
                    }
                    return;
                }
                return;
            default:
                g8a g8aVar = (g8a) frameLayout;
                try {
                    if (view instanceof p7a) {
                        p7a p7aVar = (p7a) view;
                        if (!p7aVar.s && (((nb9Var = p7aVar.y) == null || !nb9Var.a) && i2 != 13 && i2 != 14)) {
                            if (p7aVar.R && (document = p7aVar.d) != null) {
                                if (g8aVar.a0 == 6) {
                                    g8aVar.o(p7aVar, Long.valueOf(document.id), document, p7aVar.w, null);
                                } else {
                                    g8aVar.o(p7aVar, null, document, p7aVar.w, null);
                                }
                            } else {
                                g8aVar.n(p7aVar, p7aVar.e);
                            }
                        } else {
                            g8aVar.k();
                            g8aVar.q(p7aVar, p7aVar.y);
                        }
                        if (i2 != 1 && i2 != 11) {
                            g8aVar.performHapticFeedback(3, 1);
                        } else {
                            return;
                        }
                    } else if (view instanceof ImageView) {
                        g8aVar.n(view, null);
                        if (i2 != 1 && i2 != 11) {
                            g8aVar.performHapticFeedback(3, 1);
                        } else {
                            return;
                        }
                    } else if (view instanceof k7a) {
                        g8aVar.h(i, (k7a) view);
                        if (i2 != 1 && i2 != 11) {
                            g8aVar.performHapticFeedback(3, 1);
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
