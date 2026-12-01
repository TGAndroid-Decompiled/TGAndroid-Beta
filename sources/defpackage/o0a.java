package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class o0a implements hb9 {
    public final byte a;
    public final int b;
    public final FrameLayout c;

    public o0a(FrameLayout frameLayout, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
    }

    @Override
    public final void c(int i, View view) {
        boolean z;
        TLRPC.Chat chat;
        m99 m99Var;
        TLRPC.Document document;
        byte b = this.a;
        int i2 = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                t0a t0aVar = (t0a) frameLayout;
                e eVar = t0aVar.H;
                zx0 zx0Var = t0aVar.c;
                a87 E = zx0Var.E(i);
                if (E != null) {
                    boolean z2 = false;
                    if (t0aVar.J.j0()) {
                        t0aVar.J.s(E, view, 0);
                        si4 si4Var = t0aVar.K;
                        int e1 = E.e1();
                        si4Var.a = a87.B0(E.k);
                        si4Var.b = e1;
                        zx0Var.g(i);
                        if (!t0aVar.J.j0()) {
                            zx0Var.l(0, ((t0a) zx0Var.d).r);
                            return;
                        }
                        return;
                    }
                    if (view instanceof q0a) {
                        xja xjaVar = ((q0a) view).a;
                        a87 message = xjaVar.getMessage();
                        TLRPC.Document F0 = message.F0();
                        if (xjaVar.H) {
                            if (!message.g4() && !a87.Q4(message.k)) {
                                boolean x = message.x();
                                if (!x) {
                                    TLRPC.Message message2 = message.k;
                                    if (message2 != null && message2.noforwards) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (E.k.peer_id.channel_id != 0) {
                                        chat = fg7.s1(bgc.t0).M0(Long.valueOf(E.k.peer_id.channel_id));
                                    } else {
                                        chat = null;
                                    }
                                    if (chat == null) {
                                        if (E.k.peer_id.chat_id != 0) {
                                            chat = fg7.s1(bgc.t0).M0(Long.valueOf(E.k.peer_id.chat_id));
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
                                gl.r2(message, t0aVar.G, eVar);
                            } else {
                                MediaController.z().V(message);
                                return;
                            }
                        } else if (!xjaVar.G) {
                            E.P = true;
                            vd4.H(k5.a(bgc.t0).a).Z(F0, E, 0, 0);
                            xjaVar.f(true);
                            tr3.q(i2).y();
                        } else {
                            vd4.H(k5.a(bgc.t0).a).g(F0);
                            xjaVar.f(true);
                        }
                        t0aVar.d(true);
                    }
                    if (view instanceof tja) {
                        ((tja) view).a();
                        return;
                    }
                    return;
                }
                return;
            default:
                h6a h6aVar = (h6a) frameLayout;
                try {
                    if (view instanceof q5a) {
                        q5a q5aVar = (q5a) view;
                        if (!q5aVar.s && (((m99Var = q5aVar.y) == null || !m99Var.a) && i2 != 13 && i2 != 14)) {
                            if (q5aVar.R && (document = q5aVar.d) != null) {
                                if (h6aVar.a0 == 6) {
                                    h6aVar.o(q5aVar, Long.valueOf(document.id), document, q5aVar.w, null);
                                } else {
                                    h6aVar.o(q5aVar, null, document, q5aVar.w, null);
                                }
                            } else {
                                h6aVar.n(q5aVar, q5aVar.e);
                            }
                        } else {
                            h6aVar.k();
                            h6aVar.q(q5aVar, q5aVar.y);
                        }
                        if (i2 != 1 && i2 != 11) {
                            h6aVar.performHapticFeedback(3, 1);
                        } else {
                            return;
                        }
                    } else if (view instanceof ImageView) {
                        h6aVar.n(view, null);
                        if (i2 != 1 && i2 != 11) {
                            h6aVar.performHapticFeedback(3, 1);
                        } else {
                            return;
                        }
                    } else if (view instanceof l5a) {
                        h6aVar.h(i, (l5a) view);
                        if (i2 != 1 && i2 != 11) {
                            h6aVar.performHapticFeedback(3, 1);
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
