package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class q0a implements ib9 {
    public final byte a;
    public final int b;
    public final FrameLayout c;

    public q0a(FrameLayout frameLayout, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
    }

    @Override
    public final void c(int i, View view) {
        boolean z;
        TLRPC.Chat chat;
        o99 o99Var;
        TLRPC.Document document;
        byte b = this.a;
        int i2 = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                v0a v0aVar = (v0a) frameLayout;
                e eVar = v0aVar.H;
                zx0 zx0Var = v0aVar.c;
                z77 E = zx0Var.E(i);
                if (E != null) {
                    boolean z2 = false;
                    if (v0aVar.J.j0()) {
                        v0aVar.J.s(E, view, 0);
                        ri4 ri4Var = v0aVar.K;
                        int e1 = E.e1();
                        ri4Var.a = z77.B0(E.k);
                        ri4Var.b = e1;
                        zx0Var.g(i);
                        if (!v0aVar.J.j0()) {
                            zx0Var.l(0, ((v0a) zx0Var.d).r);
                            return;
                        }
                        return;
                    }
                    if (view instanceof s0a) {
                        yja yjaVar = ((s0a) view).a;
                        z77 message = yjaVar.getMessage();
                        TLRPC.Document F0 = message.F0();
                        if (yjaVar.H) {
                            if (!message.g4() && !z77.Q4(message.k)) {
                                boolean x = message.x();
                                if (!x) {
                                    TLRPC.Message message2 = message.k;
                                    if (message2 != null && message2.noforwards) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (E.k.peer_id.channel_id != 0) {
                                        chat = fg7.s1(dgc.t0).M0(Long.valueOf(E.k.peer_id.channel_id));
                                    } else {
                                        chat = null;
                                    }
                                    if (chat == null) {
                                        if (E.k.peer_id.chat_id != 0) {
                                            chat = fg7.s1(dgc.t0).M0(Long.valueOf(E.k.peer_id.chat_id));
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
                                gl.r2(message, v0aVar.G, eVar);
                            } else {
                                MediaController.z().V(message);
                                return;
                            }
                        } else if (!yjaVar.G) {
                            E.P = true;
                            ud4.H(k5.a(dgc.t0).a).Z(F0, E, 0, 0);
                            yjaVar.f(true);
                            sr3.q(i2).y();
                        } else {
                            ud4.H(k5.a(dgc.t0).a).g(F0);
                            yjaVar.f(true);
                        }
                        v0aVar.d(true);
                    }
                    if (view instanceof uja) {
                        ((uja) view).a();
                        return;
                    }
                    return;
                }
                return;
            default:
                i6a i6aVar = (i6a) frameLayout;
                try {
                    if (view instanceof r5a) {
                        r5a r5aVar = (r5a) view;
                        if (!r5aVar.s && (((o99Var = r5aVar.y) == null || !o99Var.a) && i2 != 13 && i2 != 14)) {
                            if (r5aVar.R && (document = r5aVar.d) != null) {
                                if (i6aVar.a0 == 6) {
                                    i6aVar.o(r5aVar, Long.valueOf(document.id), document, r5aVar.w, null);
                                } else {
                                    i6aVar.o(r5aVar, null, document, r5aVar.w, null);
                                }
                            } else {
                                i6aVar.n(r5aVar, r5aVar.e);
                            }
                        } else {
                            i6aVar.k();
                            i6aVar.q(r5aVar, r5aVar.y);
                        }
                        if (i2 != 1 && i2 != 11) {
                            i6aVar.performHapticFeedback(3, 1);
                        } else {
                            return;
                        }
                    } else if (view instanceof ImageView) {
                        i6aVar.n(view, null);
                        if (i2 != 1 && i2 != 11) {
                            i6aVar.performHapticFeedback(3, 1);
                        } else {
                            return;
                        }
                    } else if (view instanceof m5a) {
                        i6aVar.h(i, (m5a) view);
                        if (i2 != 1 && i2 != 11) {
                            i6aVar.performHapticFeedback(3, 1);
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
