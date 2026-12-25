package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class ada implements in9 {
    public final byte a;
    public final int b;
    public final FrameLayout c;

    public ada(FrameLayout frameLayout, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
    }

    @Override
    public final void d(int i, View view) {
        boolean z;
        TLRPC.Chat chat;
        pl9 pl9Var;
        TLRPC.Document document;
        byte b = this.a;
        int i2 = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                gda gdaVar = (gda) frameLayout;
                e eVar = gdaVar.K;
                i01 i01Var = gdaVar.c;
                qh7 E = i01Var.E(i);
                if (E != null) {
                    boolean z2 = false;
                    if (gdaVar.M.r()) {
                        gdaVar.M.g(E, view, 0);
                        mp4 mp4Var = gdaVar.N;
                        int i1 = E.i1();
                        mp4Var.a = qh7.E0(E.k);
                        mp4Var.b = i1;
                        i01Var.g(i);
                        if (!gdaVar.M.r()) {
                            i01Var.m(0, ((gda) i01Var.d).r);
                            return;
                        }
                        return;
                    }
                    if (view instanceof dda) {
                        zwa zwaVar = ((dda) view).a;
                        qh7 message = zwaVar.getMessage();
                        TLRPC.Document I0 = message.I0();
                        if (zwaVar.K) {
                            if (!message.s4() && !qh7.d5(message.k)) {
                                boolean x = message.x();
                                if (!x) {
                                    TLRPC.Message message2 = message.k;
                                    if (message2 != null && message2.noforwards) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (E.k.peer_id.channel_id != 0) {
                                        chat = cq7.w1(yuc.w0).O0(Long.valueOf(E.k.peer_id.channel_id));
                                    } else {
                                        chat = null;
                                    }
                                    if (chat == null) {
                                        if (E.k.peer_id.chat_id != 0) {
                                            chat = cq7.w1(yuc.w0).O0(Long.valueOf(E.k.peer_id.chat_id));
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
                                cn.u2(message, gdaVar.J, eVar);
                            } else {
                                MediaController.x().Q(message);
                                return;
                            }
                        } else if (!zwaVar.J) {
                            E.P = true;
                            mk4.I(k5.a(yuc.w0).a).a0(I0, E, 0, 0);
                            zwaVar.f(true);
                            gx3.q(i2).y();
                        } else {
                            mk4.I(k5.a(yuc.w0).a).g(I0);
                            zwaVar.f(true);
                        }
                        gdaVar.d(true);
                    }
                    if (view instanceof vwa) {
                        ((vwa) view).a();
                        return;
                    }
                    return;
                }
                return;
            default:
                xia xiaVar = (xia) frameLayout;
                try {
                    if (view instanceof gia) {
                        gia giaVar = (gia) view;
                        if (!giaVar.r && (((pl9Var = giaVar.x) == null || !pl9Var.a) && i2 != 13 && i2 != 14)) {
                            if (giaVar.S && (document = giaVar.d) != null) {
                                if (xiaVar.d0 == 6) {
                                    xiaVar.n(giaVar, Long.valueOf(document.id), document, giaVar.s, null);
                                } else {
                                    xiaVar.n(giaVar, null, document, giaVar.s, null);
                                }
                            } else {
                                xiaVar.m(giaVar, giaVar.e);
                            }
                        } else {
                            xiaVar.j();
                            xiaVar.p(giaVar, giaVar.x);
                        }
                        if (i2 != 1 && i2 != 11) {
                            xiaVar.performHapticFeedback(3, 1);
                        } else {
                            return;
                        }
                    } else if (view instanceof ImageView) {
                        xiaVar.m(view, null);
                        if (i2 != 1 && i2 != 11) {
                            xiaVar.performHapticFeedback(3, 1);
                        } else {
                            return;
                        }
                    } else if (view instanceof bia) {
                        xiaVar.g(i, (bia) view);
                        if (i2 != 1 && i2 != 11) {
                            xiaVar.performHapticFeedback(3, 1);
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
