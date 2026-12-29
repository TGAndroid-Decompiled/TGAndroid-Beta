package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class u5a implements qg9 {
    public final byte a;
    public final int b;
    public final FrameLayout c;

    public u5a(FrameLayout frameLayout, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
    }

    @Override
    public final void f(int i, View view) {
        boolean z;
        bxb bxbVar;
        af9 af9Var;
        TLRPC.Document document;
        byte b = this.a;
        int i2 = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                z5a z5aVar = (z5a) frameLayout;
                e eVar = z5aVar.K;
                vc vcVar = z5aVar.c;
                dc7 E = vcVar.E(i);
                if (E != null) {
                    boolean z2 = false;
                    if (z5aVar.M.q()) {
                        z5aVar.M.i(E, view, 0);
                        ol4 ol4Var = z5aVar.N;
                        int j1 = E.j1();
                        ol4Var.a = dc7.E0(E.k);
                        ol4Var.b = j1;
                        vcVar.g(i);
                        if (!z5aVar.M.q()) {
                            vcVar.m(0, ((z5a) vcVar.d).r);
                            return;
                        }
                        return;
                    }
                    if (view instanceof w5a) {
                        cpa cpaVar = ((w5a) view).a;
                        dc7 message = cpaVar.getMessage();
                        TLRPC.Document I0 = message.I0();
                        if (cpaVar.K) {
                            if (!message.u4() && !dc7.f5(message.k)) {
                                boolean x = message.x();
                                if (!x) {
                                    TLRPC.Message message2 = message.k;
                                    if (message2 != null && message2.noforwards) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (E.k.peer_id.channel_id != 0) {
                                        bxbVar = mk7.w1(t9f.w0).O0(Long.valueOf(E.k.peer_id.channel_id));
                                    } else {
                                        bxbVar = null;
                                    }
                                    if (bxbVar == null) {
                                        if (E.k.peer_id.chat_id != 0) {
                                            bxbVar = mk7.w1(t9f.w0).O0(Long.valueOf(E.k.peer_id.chat_id));
                                        } else {
                                            bxbVar = null;
                                        }
                                    }
                                    if (bxbVar != null) {
                                        z = bxbVar.noforwards;
                                    }
                                    if (x || z) {
                                        z2 = true;
                                    }
                                    x = z2;
                                }
                                if (x) {
                                    PhotoViewer.s0().U1(null, eVar, null);
                                    ArrayList arrayList = new ArrayList();
                                    arrayList.add(message);
                                    PhotoViewer.s0().U1(null, eVar, null);
                                    PhotoViewer.s0().o1(arrayList, 0, 0L, 0L, 0L, new Object());
                                    return;
                                }
                                nm.u2(message, z5aVar.J, eVar);
                            } else {
                                MediaController.x().Q(message);
                                return;
                            }
                        } else if (!cpaVar.J) {
                            E.P = true;
                            pg4.I(j5.a(t9f.w0).a).a0(I0, E, 0, 0);
                            cpaVar.f(true);
                            bu3.q(i2).y();
                        } else {
                            pg4.I(j5.a(t9f.w0).a).g(I0);
                            cpaVar.f(true);
                        }
                        z5aVar.d(true);
                    }
                    if (view instanceof yoa) {
                        ((yoa) view).a();
                        return;
                    }
                    return;
                }
                return;
            default:
                qba qbaVar = (qba) frameLayout;
                try {
                    if (view instanceof aba) {
                        aba abaVar = (aba) view;
                        if (!abaVar.r && (((af9Var = abaVar.x) == null || !af9Var.a) && i2 != 13 && i2 != 14)) {
                            if (abaVar.S && (document = abaVar.d) != null) {
                                if (qbaVar.d0 == 6) {
                                    qbaVar.n(abaVar, Long.valueOf(document.id), document, abaVar.s, null);
                                } else {
                                    qbaVar.n(abaVar, null, document, abaVar.s, null);
                                }
                            } else {
                                qbaVar.m(abaVar, abaVar.e);
                            }
                        } else {
                            qbaVar.j();
                            qbaVar.p(abaVar, abaVar.x);
                        }
                        if (i2 != 1 && i2 != 11) {
                            qbaVar.performHapticFeedback(3, 1);
                        } else {
                            return;
                        }
                    } else if (view instanceof ImageView) {
                        qbaVar.m(view, null);
                        if (i2 != 1 && i2 != 11) {
                            qbaVar.performHapticFeedback(3, 1);
                        } else {
                            return;
                        }
                    } else if (view instanceof vaa) {
                        qbaVar.g(i, (vaa) view);
                        if (i2 != 1 && i2 != 11) {
                            qbaVar.performHapticFeedback(3, 1);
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
