package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class lca implements pm9 {
    public final byte a;
    public final int b;
    public final FrameLayout c;

    public lca(FrameLayout frameLayout, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
    }

    @Override
    public final void d(int i, View view) {
        boolean z;
        TLRPC.Chat chat;
        vk9 vk9Var;
        TLRPC.Document document;
        byte b = this.a;
        int i2 = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                rca rcaVar = (rca) frameLayout;
                e eVar = rcaVar.K;
                kz0 kz0Var = rcaVar.c;
                ug7 E = kz0Var.E(i);
                if (E != null) {
                    boolean z2 = false;
                    if (rcaVar.M.k()) {
                        rcaVar.M.g(E, view, 0);
                        ho4 ho4Var = rcaVar.N;
                        int f1 = E.f1();
                        ho4Var.a = ug7.B0(E.k);
                        ho4Var.b = f1;
                        kz0Var.g(i);
                        if (!rcaVar.M.k()) {
                            kz0Var.m(0, ((rca) kz0Var.d).r);
                            return;
                        }
                        return;
                    }
                    if (view instanceof oca) {
                        jwa jwaVar = ((oca) view).a;
                        ug7 message = jwaVar.getMessage();
                        TLRPC.Document F0 = message.F0();
                        if (jwaVar.K) {
                            if (!message.l4() && !ug7.W4(message.k)) {
                                boolean x = message.x();
                                if (!x) {
                                    TLRPC.Message message2 = message.k;
                                    if (message2 != null && message2.noforwards) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (E.k.peer_id.channel_id != 0) {
                                        chat = ep7.s1(ztc.w0).M0(Long.valueOf(E.k.peer_id.channel_id));
                                    } else {
                                        chat = null;
                                    }
                                    if (chat == null) {
                                        if (E.k.peer_id.chat_id != 0) {
                                            chat = ep7.s1(ztc.w0).M0(Long.valueOf(E.k.peer_id.chat_id));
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
                                    PhotoViewer.q0().T1(null, eVar, null);
                                    ArrayList arrayList = new ArrayList();
                                    arrayList.add(message);
                                    PhotoViewer.q0().T1(null, eVar, null);
                                    PhotoViewer.q0().n1(arrayList, 0, 0L, 0L, 0L, new Object());
                                    return;
                                }
                                cm.t2(message, rcaVar.J, eVar);
                            } else {
                                MediaController.x().Q(message);
                                return;
                            }
                        } else if (!jwaVar.J) {
                            E.P = true;
                            kj4.H(k5.a(ztc.w0).a).Z(F0, E, 0, 0);
                            jwaVar.f(true);
                            bw3.q(i2).y();
                        } else {
                            kj4.H(k5.a(ztc.w0).a).g(F0);
                            jwaVar.f(true);
                        }
                        rcaVar.d(true);
                    }
                    if (view instanceof fwa) {
                        ((fwa) view).a();
                        return;
                    }
                    return;
                }
                return;
            default:
                iia iiaVar = (iia) frameLayout;
                try {
                    if (view instanceof rha) {
                        rha rhaVar = (rha) view;
                        if (!rhaVar.r && (((vk9Var = rhaVar.x) == null || !vk9Var.a) && i2 != 13 && i2 != 14)) {
                            if (rhaVar.S && (document = rhaVar.d) != null) {
                                if (iiaVar.d0 == 6) {
                                    iiaVar.n(rhaVar, Long.valueOf(document.id), document, rhaVar.s, null);
                                } else {
                                    iiaVar.n(rhaVar, null, document, rhaVar.s, null);
                                }
                            } else {
                                iiaVar.m(rhaVar, rhaVar.e);
                            }
                        } else {
                            iiaVar.j();
                            iiaVar.p(rhaVar, rhaVar.x);
                        }
                        if (i2 != 1 && i2 != 11) {
                            iiaVar.performHapticFeedback(3, 1);
                        } else {
                            return;
                        }
                    } else if (view instanceof ImageView) {
                        iiaVar.m(view, null);
                        if (i2 != 1 && i2 != 11) {
                            iiaVar.performHapticFeedback(3, 1);
                        } else {
                            return;
                        }
                    } else if (view instanceof mha) {
                        iiaVar.g(i, (mha) view);
                        if (i2 != 1 && i2 != 11) {
                            iiaVar.performHapticFeedback(3, 1);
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
