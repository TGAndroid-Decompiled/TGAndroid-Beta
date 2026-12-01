package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class m0a implements eb9 {
    public final byte a;
    public final int b;
    public final FrameLayout c;

    public m0a(FrameLayout frameLayout, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
    }

    @Override
    public final void c(int i, View view) {
        boolean z;
        TLRPC.Chat chat;
        k99 k99Var;
        TLRPC.Document document;
        byte b = this.a;
        int i2 = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                r0a r0aVar = (r0a) frameLayout;
                e eVar = r0aVar.H;
                zx0 zx0Var = r0aVar.c;
                z77 E = zx0Var.E(i);
                if (E != null) {
                    boolean z2 = false;
                    if (r0aVar.J.j0()) {
                        r0aVar.J.s(E, view, 0);
                        ri4 ri4Var = r0aVar.K;
                        int e1 = E.e1();
                        ri4Var.a = z77.B0(E.k);
                        ri4Var.b = e1;
                        zx0Var.g(i);
                        if (!r0aVar.J.j0()) {
                            zx0Var.l(0, ((r0a) zx0Var.d).r);
                            return;
                        }
                        return;
                    }
                    if (view instanceof o0a) {
                        uja ujaVar = ((o0a) view).a;
                        z77 message = ujaVar.getMessage();
                        TLRPC.Document F0 = message.F0();
                        if (ujaVar.H) {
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
                                        chat = fg7.s1(yfc.t0).M0(Long.valueOf(E.k.peer_id.channel_id));
                                    } else {
                                        chat = null;
                                    }
                                    if (chat == null) {
                                        if (E.k.peer_id.chat_id != 0) {
                                            chat = fg7.s1(yfc.t0).M0(Long.valueOf(E.k.peer_id.chat_id));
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
                                gl.r2(message, r0aVar.G, eVar);
                            } else {
                                MediaController.z().V(message);
                                return;
                            }
                        } else if (!ujaVar.G) {
                            E.P = true;
                            ud4.H(k5.a(yfc.t0).a).Z(F0, E, 0, 0);
                            ujaVar.f(true);
                            sr3.q(i2).y();
                        } else {
                            ud4.H(k5.a(yfc.t0).a).g(F0);
                            ujaVar.f(true);
                        }
                        r0aVar.d(true);
                    }
                    if (view instanceof qja) {
                        ((qja) view).a();
                        return;
                    }
                    return;
                }
                return;
            default:
                e6a e6aVar = (e6a) frameLayout;
                try {
                    if (view instanceof n5a) {
                        n5a n5aVar = (n5a) view;
                        if (!n5aVar.s && (((k99Var = n5aVar.y) == null || !k99Var.a) && i2 != 13 && i2 != 14)) {
                            if (n5aVar.R && (document = n5aVar.d) != null) {
                                if (e6aVar.a0 == 6) {
                                    e6aVar.o(n5aVar, Long.valueOf(document.id), document, n5aVar.w, null);
                                } else {
                                    e6aVar.o(n5aVar, null, document, n5aVar.w, null);
                                }
                            } else {
                                e6aVar.n(n5aVar, n5aVar.e);
                            }
                        } else {
                            e6aVar.k();
                            e6aVar.q(n5aVar, n5aVar.y);
                        }
                        if (i2 != 1 && i2 != 11) {
                            e6aVar.performHapticFeedback(3, 1);
                        } else {
                            return;
                        }
                    } else if (view instanceof ImageView) {
                        e6aVar.n(view, null);
                        if (i2 != 1 && i2 != 11) {
                            e6aVar.performHapticFeedback(3, 1);
                        } else {
                            return;
                        }
                    } else if (view instanceof i5a) {
                        e6aVar.h(i, (i5a) view);
                        if (i2 != 1 && i2 != 11) {
                            e6aVar.performHapticFeedback(3, 1);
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
