package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class fy9 implements z89 {
    public final byte a;
    public final int b;
    public final FrameLayout c;

    public fy9(FrameLayout frameLayout, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
    }

    @Override
    public final void e(int i, View view) {
        boolean z;
        TLRPC.Chat chat;
        e79 e79Var;
        TLRPC.Document document;
        byte b = this.a;
        int i2 = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                ky9 ky9Var = (ky9) frameLayout;
                e eVar = ky9Var.H;
                ox0 ox0Var = ky9Var.c;
                y57 E = ox0Var.E(i);
                if (E != null) {
                    boolean z2 = false;
                    if (ky9Var.J.u()) {
                        ky9Var.J.h(E, view, 0);
                        nh4 nh4Var = ky9Var.K;
                        int e1 = E.e1();
                        nh4Var.a = y57.B0(E.k);
                        nh4Var.b = e1;
                        ox0Var.g(i);
                        if (!ky9Var.J.u()) {
                            ox0Var.l(0, ((ky9) ox0Var.d).r);
                            return;
                        }
                        return;
                    }
                    if (view instanceof hy9) {
                        mha mhaVar = ((hy9) view).a;
                        y57 message = mhaVar.getMessage();
                        TLRPC.Document F0 = message.F0();
                        if (mhaVar.H) {
                            if (!message.g4() && !y57.Q4(message.k)) {
                                boolean x = message.x();
                                if (!x) {
                                    TLRPC.Message message2 = message.k;
                                    if (message2 != null && message2.noforwards) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (E.k.peer_id.channel_id != 0) {
                                        chat = ce7.s1(pdc.t0).M0(Long.valueOf(E.k.peer_id.channel_id));
                                    } else {
                                        chat = null;
                                    }
                                    if (chat == null) {
                                        if (E.k.peer_id.chat_id != 0) {
                                            chat = ce7.s1(pdc.t0).M0(Long.valueOf(E.k.peer_id.chat_id));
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
                                gl.r2(message, ky9Var.G, eVar);
                            } else {
                                MediaController.z().W(message);
                                return;
                            }
                        } else if (!mhaVar.G) {
                            E.P = true;
                            tc4.H(k5.a(pdc.t0).a).Y(F0, E, 0, 0);
                            mhaVar.f(true);
                            vq3.q(i2).y();
                        } else {
                            tc4.H(k5.a(pdc.t0).a).g(F0);
                            mhaVar.f(true);
                        }
                        ky9Var.d(true);
                    }
                    if (view instanceof iha) {
                        ((iha) view).a();
                        return;
                    }
                    return;
                }
                return;
            default:
                y3a y3aVar = (y3a) frameLayout;
                try {
                    if (view instanceof h3a) {
                        h3a h3aVar = (h3a) view;
                        if (!h3aVar.s && (((e79Var = h3aVar.y) == null || !e79Var.a) && i2 != 13 && i2 != 14)) {
                            if (h3aVar.R && (document = h3aVar.d) != null) {
                                if (y3aVar.a0 == 6) {
                                    y3aVar.o(h3aVar, Long.valueOf(document.id), document, h3aVar.w, null);
                                } else {
                                    y3aVar.o(h3aVar, null, document, h3aVar.w, null);
                                }
                            } else {
                                y3aVar.n(h3aVar, h3aVar.e);
                            }
                        } else {
                            y3aVar.k();
                            y3aVar.q(h3aVar, h3aVar.y);
                        }
                        if (i2 != 1 && i2 != 11) {
                            y3aVar.performHapticFeedback(3, 1);
                        } else {
                            return;
                        }
                    } else if (view instanceof ImageView) {
                        y3aVar.n(view, null);
                        if (i2 != 1 && i2 != 11) {
                            y3aVar.performHapticFeedback(3, 1);
                        } else {
                            return;
                        }
                    } else if (view instanceof c3a) {
                        y3aVar.h(i, (c3a) view);
                        if (i2 != 1 && i2 != 11) {
                            y3aVar.performHapticFeedback(3, 1);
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
