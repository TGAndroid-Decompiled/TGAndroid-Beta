package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class ny9 implements i99 {
    public final byte a;
    public final int b;
    public final FrameLayout c;

    public ny9(FrameLayout frameLayout, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
    }

    @Override
    public final void d(int i, View view) {
        boolean z;
        TLRPC.Chat chat;
        l79 l79Var;
        TLRPC.Document document;
        byte b = this.a;
        int i2 = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                sy9 sy9Var = (sy9) frameLayout;
                e eVar = sy9Var.H;
                ny0 ny0Var = sy9Var.c;
                s67 E = ny0Var.E(i);
                if (E != null) {
                    boolean z2 = false;
                    if (sy9Var.J.u()) {
                        sy9Var.J.h(E, view, 0);
                        wh4 wh4Var = sy9Var.K;
                        int e1 = E.e1();
                        wh4Var.a = s67.B0(E.k);
                        wh4Var.b = e1;
                        ny0Var.g(i);
                        if (!sy9Var.J.u()) {
                            ny0Var.l(0, ((sy9) ny0Var.d).r);
                            return;
                        }
                        return;
                    }
                    if (view instanceof py9) {
                        tha thaVar = ((py9) view).a;
                        s67 message = thaVar.getMessage();
                        TLRPC.Document F0 = message.F0();
                        if (thaVar.H) {
                            if (!message.g4() && !s67.Q4(message.k)) {
                                boolean x = message.x();
                                if (!x) {
                                    TLRPC.Message message2 = message.k;
                                    if (message2 != null && message2.noforwards) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (E.k.peer_id.channel_id != 0) {
                                        chat = ye7.t1(aec.t0).N0(Long.valueOf(E.k.peer_id.channel_id));
                                    } else {
                                        chat = null;
                                    }
                                    if (chat == null) {
                                        if (E.k.peer_id.chat_id != 0) {
                                            chat = ye7.t1(aec.t0).N0(Long.valueOf(E.k.peer_id.chat_id));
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
                                hm.q2(message, sy9Var.G, eVar);
                            } else {
                                MediaController.z().V(message);
                                return;
                            }
                        } else if (!thaVar.G) {
                            E.P = true;
                            ad4.G(k5.a(aec.t0).a).X(F0, E, 0, 0);
                            thaVar.f(true);
                            sr3.q(i2).y();
                        } else {
                            ad4.G(k5.a(aec.t0).a).f(F0);
                            thaVar.f(true);
                        }
                        sy9Var.d(true);
                    }
                    if (view instanceof pha) {
                        ((pha) view).a();
                        return;
                    }
                    return;
                }
                return;
            default:
                g4a g4aVar = (g4a) frameLayout;
                try {
                    if (view instanceof p3a) {
                        p3a p3aVar = (p3a) view;
                        if (!p3aVar.s && (((l79Var = p3aVar.y) == null || !l79Var.a) && i2 != 13 && i2 != 14)) {
                            if (p3aVar.R && (document = p3aVar.d) != null) {
                                if (g4aVar.a0 == 6) {
                                    g4aVar.o(p3aVar, Long.valueOf(document.id), document, p3aVar.w, null);
                                } else {
                                    g4aVar.o(p3aVar, null, document, p3aVar.w, null);
                                }
                            } else {
                                g4aVar.n(p3aVar, p3aVar.e);
                            }
                        } else {
                            g4aVar.k();
                            g4aVar.q(p3aVar, p3aVar.y);
                        }
                        if (i2 != 1 && i2 != 11) {
                            g4aVar.performHapticFeedback(3, 1);
                        } else {
                            return;
                        }
                    } else if (view instanceof ImageView) {
                        g4aVar.n(view, null);
                        if (i2 != 1 && i2 != 11) {
                            g4aVar.performHapticFeedback(3, 1);
                        } else {
                            return;
                        }
                    } else if (view instanceof k3a) {
                        g4aVar.h(i, (k3a) view);
                        if (i2 != 1 && i2 != 11) {
                            g4aVar.performHapticFeedback(3, 1);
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
