package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class aea implements io9 {
    public final byte a;
    public final int b;
    public final FrameLayout c;

    public aea(FrameLayout frameLayout, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
    }

    @Override
    public final void d(int i, View view) {
        boolean z;
        TLRPC.Chat chat;
        pm9 pm9Var;
        TLRPC.Document document;
        byte b = this.a;
        int i2 = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                gea geaVar = (gea) frameLayout;
                e eVar = geaVar.K;
                j01 j01Var = geaVar.c;
                fi7 E = j01Var.E(i);
                if (E != null) {
                    boolean z2 = false;
                    if (geaVar.M.r()) {
                        geaVar.M.g(E, view, 0);
                        op4 op4Var = geaVar.N;
                        int i1 = E.i1();
                        op4Var.a = fi7.E0(E.k);
                        op4Var.b = i1;
                        j01Var.g(i);
                        if (!geaVar.M.r()) {
                            j01Var.m(0, ((gea) j01Var.d).r);
                            return;
                        }
                        return;
                    }
                    if (view instanceof dea) {
                        aya ayaVar = ((dea) view).a;
                        fi7 message = ayaVar.getMessage();
                        TLRPC.Document I0 = message.I0();
                        if (ayaVar.K) {
                            if (!message.s4() && !fi7.d5(message.k)) {
                                boolean x = message.x();
                                if (!x) {
                                    TLRPC.Message message2 = message.k;
                                    if (message2 != null && message2.noforwards) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (E.k.peer_id.channel_id != 0) {
                                        chat = pq7.v1(hwc.w0).N0(Long.valueOf(E.k.peer_id.channel_id));
                                    } else {
                                        chat = null;
                                    }
                                    if (chat == null) {
                                        if (E.k.peer_id.chat_id != 0) {
                                            chat = pq7.v1(hwc.w0).N0(Long.valueOf(E.k.peer_id.chat_id));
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
                                    PhotoViewer.r0().U1(null, eVar, null);
                                    ArrayList arrayList = new ArrayList();
                                    arrayList.add(message);
                                    PhotoViewer.r0().U1(null, eVar, null);
                                    PhotoViewer.r0().o1(arrayList, 0, 0L, 0L, 0L, new Object());
                                    return;
                                }
                                cn.u2(message, geaVar.J, eVar);
                            } else {
                                MediaController.x().Q(message);
                                return;
                            }
                        } else if (!ayaVar.J) {
                            E.P = true;
                            ok4.I(k5.a(hwc.w0).a).a0(I0, E, 0, 0);
                            ayaVar.f(true);
                            ix3.q(i2).y();
                        } else {
                            ok4.I(k5.a(hwc.w0).a).g(I0);
                            ayaVar.f(true);
                        }
                        geaVar.d(true);
                    }
                    if (view instanceof wxa) {
                        ((wxa) view).a();
                        return;
                    }
                    return;
                }
                return;
            default:
                xja xjaVar = (xja) frameLayout;
                try {
                    if (view instanceof hja) {
                        hja hjaVar = (hja) view;
                        if (!hjaVar.r && (((pm9Var = hjaVar.x) == null || !pm9Var.a) && i2 != 13 && i2 != 14)) {
                            if (hjaVar.S && (document = hjaVar.d) != null) {
                                if (xjaVar.d0 == 6) {
                                    xjaVar.n(hjaVar, Long.valueOf(document.id), document, hjaVar.s, null);
                                } else {
                                    xjaVar.n(hjaVar, null, document, hjaVar.s, null);
                                }
                            } else {
                                xjaVar.m(hjaVar, hjaVar.e);
                            }
                        } else {
                            xjaVar.j();
                            xjaVar.p(hjaVar, hjaVar.x);
                        }
                        if (i2 != 1 && i2 != 11) {
                            xjaVar.performHapticFeedback(3, 1);
                        } else {
                            return;
                        }
                    } else if (view instanceof ImageView) {
                        xjaVar.m(view, null);
                        if (i2 != 1 && i2 != 11) {
                            xjaVar.performHapticFeedback(3, 1);
                        } else {
                            return;
                        }
                    } else if (view instanceof cja) {
                        xjaVar.g(i, (cja) view);
                        if (i2 != 1 && i2 != 11) {
                            xjaVar.performHapticFeedback(3, 1);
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
