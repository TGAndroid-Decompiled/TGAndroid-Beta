package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class s4a implements rf9 {
    public final byte a;
    public final int b;
    public final FrameLayout c;

    public s4a(FrameLayout frameLayout, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
    }

    @Override
    public final void c(int i, View view) {
        boolean z;
        TLRPC.Chat chat;
        xd9 xd9Var;
        TLRPC.Document document;
        byte b = this.a;
        int i2 = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                x4a x4aVar = (x4a) frameLayout;
                e eVar = x4aVar.H;
                wy0 wy0Var = x4aVar.c;
                ab7 E = wy0Var.E(i);
                if (E != null) {
                    boolean z2 = false;
                    if (x4aVar.J.u()) {
                        x4aVar.J.i(E, view, 0);
                        qk4 qk4Var = x4aVar.K;
                        int f1 = E.f1();
                        qk4Var.a = ab7.B0(E.k);
                        qk4Var.b = f1;
                        wy0Var.g(i);
                        if (!x4aVar.J.u()) {
                            wy0Var.m(0, ((x4a) wy0Var.d).r);
                            return;
                        }
                        return;
                    }
                    if (view instanceof u4a) {
                        ioa ioaVar = ((u4a) view).a;
                        ab7 message = ioaVar.getMessage();
                        TLRPC.Document F0 = message.F0();
                        if (ioaVar.H) {
                            if (!message.i4() && !ab7.T4(message.k)) {
                                boolean x = message.x();
                                if (!x) {
                                    TLRPC.Message message2 = message.k;
                                    if (message2 != null && message2.noforwards) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (E.k.peer_id.channel_id != 0) {
                                        chat = lj7.s1(dlc.t0).M0(Long.valueOf(E.k.peer_id.channel_id));
                                    } else {
                                        chat = null;
                                    }
                                    if (chat == null) {
                                        if (E.k.peer_id.chat_id != 0) {
                                            chat = lj7.s1(dlc.t0).M0(Long.valueOf(E.k.peer_id.chat_id));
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
                                bm.t2(message, x4aVar.G, eVar);
                            } else {
                                MediaController.y().Q(message);
                                return;
                            }
                        } else if (!ioaVar.G) {
                            E.P = true;
                            wf4.H(k5.a(dlc.t0).a).Z(F0, E, 0, 0);
                            ioaVar.f(true);
                            kt3.q(i2).y();
                        } else {
                            wf4.H(k5.a(dlc.t0).a).g(F0);
                            ioaVar.f(true);
                        }
                        x4aVar.d(true);
                    }
                    if (view instanceof eoa) {
                        ((eoa) view).a();
                        return;
                    }
                    return;
                }
                return;
            default:
                maa maaVar = (maa) frameLayout;
                try {
                    if (view instanceof u9a) {
                        u9a u9aVar = (u9a) view;
                        if (!u9aVar.s && (((xd9Var = u9aVar.y) == null || !xd9Var.a) && i2 != 13 && i2 != 14)) {
                            if (u9aVar.R && (document = u9aVar.d) != null) {
                                if (maaVar.a0 == 6) {
                                    maaVar.o(u9aVar, Long.valueOf(document.id), document, u9aVar.w, null);
                                } else {
                                    maaVar.o(u9aVar, null, document, u9aVar.w, null);
                                }
                            } else {
                                maaVar.n(u9aVar, u9aVar.e);
                            }
                        } else {
                            maaVar.k();
                            maaVar.q(u9aVar, u9aVar.y);
                        }
                        if (i2 != 1 && i2 != 11) {
                            maaVar.performHapticFeedback(3, 1);
                        } else {
                            return;
                        }
                    } else if (view instanceof ImageView) {
                        maaVar.n(view, null);
                        if (i2 != 1 && i2 != 11) {
                            maaVar.performHapticFeedback(3, 1);
                        } else {
                            return;
                        }
                    } else if (view instanceof p9a) {
                        maaVar.h(i, (p9a) view);
                        if (i2 != 1 && i2 != 11) {
                            maaVar.performHapticFeedback(3, 1);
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
