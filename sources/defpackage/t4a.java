package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class t4a implements sf9 {
    public final byte a;
    public final int b;
    public final FrameLayout c;

    public t4a(FrameLayout frameLayout, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
    }

    @Override
    public final void c(int i, View view) {
        boolean z;
        TLRPC.Chat chat;
        yd9 yd9Var;
        TLRPC.Document document;
        byte b = this.a;
        int i2 = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                y4a y4aVar = (y4a) frameLayout;
                e eVar = y4aVar.H;
                wy0 wy0Var = y4aVar.c;
                bb7 E = wy0Var.E(i);
                if (E != null) {
                    boolean z2 = false;
                    if (y4aVar.J.u()) {
                        y4aVar.J.i(E, view, 0);
                        rk4 rk4Var = y4aVar.K;
                        int f1 = E.f1();
                        rk4Var.a = bb7.B0(E.k);
                        rk4Var.b = f1;
                        wy0Var.g(i);
                        if (!y4aVar.J.u()) {
                            wy0Var.m(0, ((y4a) wy0Var.d).r);
                            return;
                        }
                        return;
                    }
                    if (view instanceof v4a) {
                        joa joaVar = ((v4a) view).a;
                        bb7 message = joaVar.getMessage();
                        TLRPC.Document F0 = message.F0();
                        if (joaVar.H) {
                            if (!message.i4() && !bb7.T4(message.k)) {
                                boolean x = message.x();
                                if (!x) {
                                    TLRPC.Message message2 = message.k;
                                    if (message2 != null && message2.noforwards) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (E.k.peer_id.channel_id != 0) {
                                        chat = mj7.s1(glc.t0).M0(Long.valueOf(E.k.peer_id.channel_id));
                                    } else {
                                        chat = null;
                                    }
                                    if (chat == null) {
                                        if (E.k.peer_id.chat_id != 0) {
                                            chat = mj7.s1(glc.t0).M0(Long.valueOf(E.k.peer_id.chat_id));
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
                                bm.t2(message, y4aVar.G, eVar);
                            } else {
                                MediaController.y().Q(message);
                                return;
                            }
                        } else if (!joaVar.G) {
                            E.P = true;
                            xf4.H(k5.a(glc.t0).a).Z(F0, E, 0, 0);
                            joaVar.f(true);
                            lt3.q(i2).y();
                        } else {
                            xf4.H(k5.a(glc.t0).a).g(F0);
                            joaVar.f(true);
                        }
                        y4aVar.d(true);
                    }
                    if (view instanceof foa) {
                        ((foa) view).a();
                        return;
                    }
                    return;
                }
                return;
            default:
                naa naaVar = (naa) frameLayout;
                try {
                    if (view instanceof v9a) {
                        v9a v9aVar = (v9a) view;
                        if (!v9aVar.s && (((yd9Var = v9aVar.y) == null || !yd9Var.a) && i2 != 13 && i2 != 14)) {
                            if (v9aVar.R && (document = v9aVar.d) != null) {
                                if (naaVar.a0 == 6) {
                                    naaVar.o(v9aVar, Long.valueOf(document.id), document, v9aVar.w, null);
                                } else {
                                    naaVar.o(v9aVar, null, document, v9aVar.w, null);
                                }
                            } else {
                                naaVar.n(v9aVar, v9aVar.e);
                            }
                        } else {
                            naaVar.k();
                            naaVar.q(v9aVar, v9aVar.y);
                        }
                        if (i2 != 1 && i2 != 11) {
                            naaVar.performHapticFeedback(3, 1);
                        } else {
                            return;
                        }
                    } else if (view instanceof ImageView) {
                        naaVar.n(view, null);
                        if (i2 != 1 && i2 != 11) {
                            naaVar.performHapticFeedback(3, 1);
                        } else {
                            return;
                        }
                    } else if (view instanceof q9a) {
                        naaVar.h(i, (q9a) view);
                        if (i2 != 1 && i2 != 11) {
                            naaVar.performHapticFeedback(3, 1);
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
