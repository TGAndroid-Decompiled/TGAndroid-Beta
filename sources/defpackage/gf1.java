package defpackage;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.camera.CameraController;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ChatsWidgetConfigActivity;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.Components.p;
import org.telegram.ui.LaunchActivity;
public final class gf1 implements xb3, td, kkc, xr5, p36, ma9, xj7, fr0, pu5, sd9, CameraController.VideoTakeCallback, qe8, y22, zjb, nn4, ResultCallback, xw3, o7 {
    public final byte a;
    public final Object b;

    public gf1(ur1 ur1Var, boolean z) {
        this.a = (byte) 8;
        this.b = ur1Var;
    }

    @Override
    public final void C(long j, int i, nc8 nc8Var) {
        nc8Var.run();
    }

    @Override
    public final void a(yb3 yb3Var) {
        if1 if1Var = (if1) yb3Var;
        if1Var.clear();
        ((jf1) this.b).b.add(if1Var);
    }

    @Override
    public final void b(ArrayList arrayList) {
        qq1 qq1Var = (qq1) this.b;
        gw1 gw1Var = qq1Var.p;
        if (gw1Var.getParentActivity() != null && gw1Var.getParentActivity() != null) {
            pq1 pq1Var = new pq1(qq1Var, gw1Var, gw1Var.getParentActivity(), gw1Var.Da, arrayList);
            boolean X7 = gw1Var.X7();
            pq1Var.g0 = X7;
            pq1Var.h = X7;
            pq1Var.n0 = false;
            gw1Var.M5(false);
            gw1Var.showDialog(pq1Var);
        }
    }

    public final void c(String str) {
        gw1 gw1Var = ((pu1) this.b).R;
        if (str.startsWith("@")) {
            gw1Var.getMessagesController().I3(str.substring(1), gw1Var, 0, null);
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            if (str.startsWith("/")) {
                gw1Var.a0.K1(null, str, false, false);
                if (gw1Var.a0.getFieldText() == null) {
                    gw1Var.D7(false);
                    return;
                }
                return;
            }
            gw1Var.Oa(0, str, null, null, false);
        } else {
            xl3 xl3Var = new xl3(null);
            xl3Var.p2 = str;
            gw1Var.presentFragment(xl3Var);
        }
    }

    @Override
    public final boolean d(int i, View view) {
        Object O;
        h52 h52Var = (h52) this.b;
        ie9 adapter = h52Var.K.getAdapter();
        z42 z42Var = h52Var.M;
        if (adapter == z42Var) {
            O = z42Var.E(i);
        } else {
            g52 g52Var = h52Var.P;
            O = g52Var.O(g52Var.S(i), g52Var.Q(i));
        }
        return h52Var.h0(view, O);
    }

    @Override
    public final boolean e(kt4 kt4Var, int i, Bundle bundle) {
        d02 d02Var = (d02) this.b;
        ChatActivityEnterView chatActivityEnterView = d02Var.g2;
        if (chatActivityEnterView.S7) {
            return true;
        }
        int i2 = g21.a;
        if (Build.VERSION.SDK_INT >= 25 && (i & 1) != 0) {
            try {
                ((ru5) kt4Var.b).g();
            } catch (Exception unused) {
                return false;
            }
        }
        ru5 ru5Var = (ru5) kt4Var.b;
        if (!ru5Var.getDescription().hasMimeType("image/gif") && !vea.w0(ru5Var.e(), null)) {
            d02Var.K(ru5Var.e(), ru5Var.getDescription().getMimeType(0));
            return true;
        } else if (chatActivityEnterView.c()) {
            xj.I(chatActivityEnterView.D3, chatActivityEnterView.E3.a(), new l11(d02Var, kt4Var, (byte) 23), chatActivityEnterView.K4);
            return true;
        } else {
            d02Var.M(kt4Var, true, 0, 0);
            return true;
        }
    }

    @Override
    public final void g(int i) {
        co2 co2Var = ((p) this.b).a;
        boolean z = true;
        if (i != 1 && i != 2) {
            if (i == 3) {
                co2Var.b();
                return;
            }
            return;
        }
        if (i != 2) {
            z = false;
        }
        co2Var.a(z);
    }

    @Override
    public final float get() {
        return ((t22) this.b).getBottom();
    }

    @Override
    public final void i(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                gw1 gw1Var = ((ur1) obj).b.b;
                gw1Var.Ha(gw1Var.s4, true);
                return;
            case 9:
                gw1 gw1Var2 = ((du1) obj).i1;
                if (z) {
                    gw1Var2.i6();
                    UndoView undoView = gw1Var2.N3;
                    if (undoView != null) {
                        undoView.j(76, 0L, null);
                        return;
                    }
                    return;
                }
                return;
            default:
                wh2 wh2Var = ((oh2) obj).i1;
                if (z && wh2.c0(wh2Var) != null) {
                    e eVar = (e) wh2.e0(wh2Var).getFragmentStack().get(wh2.d0(wh2Var).getFragmentStack().size() - 2);
                    if (eVar instanceof za2) {
                        eVar.removeSelfFromStack();
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", wh2Var.N);
                        za2 za2Var = new za2(bundle);
                        za2Var.q0(wh2Var.r);
                        ((ActionBarLayout) wh2.g0(wh2Var)).b(wh2.f0(wh2Var).getFragmentStack().size() - 1, za2Var);
                        wh2Var.finishFragment();
                        za2Var.c.j(76, 0L, null);
                        return;
                    }
                    wh2Var.finishFragment();
                    return;
                }
                return;
        }
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        jk1 jk1Var = (jk1) this.b;
        yfc yfcVar = (yfc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        lk1 lk1Var = jk1Var.f;
        Object obj3 = yfcVar.H;
        if (obj3 instanceof TL_stars.StarsTransaction) {
            c7b.l1(jk1Var.getContext(), true, lk1Var.e, jk1Var.c, (TL_stars.StarsTransaction) yfcVar.H, jk1Var.b);
        } else if (obj3 instanceof TL_stats.BroadcastRevenueTransaction) {
            pk1.N(jk1Var.getContext(), jk1Var.c, (TL_stats.BroadcastRevenueTransaction) yfcVar.H, lk1Var.e, jk1Var.b);
        }
    }

    @Override
    public final boolean l(long j, int i, int i2, int i3, akb akbVar) {
        u92 u92Var = (u92) ((t92) this.b).T;
        ImageReceiver imageReceiver = u92Var.a;
        akbVar.c = imageReceiver;
        akbVar.l = imageReceiver;
        t92 t92Var = u92Var.H;
        akbVar.m = t92Var;
        boolean z = t92Var.w;
        u92 u92Var2 = u92Var.L.e;
        akbVar.a = u92Var2;
        akbVar.k = u92Var2.getAlpha();
        akbVar.h = 0.0f;
        akbVar.i = ul.q.y;
        akbVar.g = (View) u92Var.getParent();
        return true;
    }

    @Override
    public final void m() {
        ChatsWidgetConfigActivity chatsWidgetConfigActivity = (ChatsWidgetConfigActivity) this.b;
        int i = ChatsWidgetConfigActivity.G;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", chatsWidgetConfigActivity.F);
        chatsWidgetConfigActivity.setResult(-1, intent);
        chatsWidgetConfigActivity.finish();
    }

    @Override
    public final void n(Exception exc) {
        ((hr0) this.b).setClickable(false);
    }

    @Override
    public final void onComplete(Object obj) {
        vg2 vg2Var = (vg2) this.b;
        Pair pair = (Pair) obj;
        if (pair != null) {
            vg2Var.a.put((Long) pair.first, (Bitmap) pair.second);
        }
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        int i;
        int i2;
        ct6 ct6Var;
        v62 v62Var = (v62) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = v62Var.e;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        if (v62Var.a != null && !b32Var.W0 && chatAttachAlertPhotoLayout.e0 != null) {
            ChatAttachAlertPhotoLayout.J1 = false;
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(new File(str).getAbsolutePath(), options);
                i = options.outWidth;
                try {
                    i2 = options.outHeight;
                } catch (Exception unused) {
                    i2 = 0;
                    int i3 = i;
                    int i4 = ChatAttachAlertPhotoLayout.N1;
                    ChatAttachAlertPhotoLayout.N1 = i4 - 1;
                    ct6Var = new ct6(i4, v62Var.a.getAbsolutePath(), 0, true, i3, i2);
                    ct6Var.E = (int) (((float) j) / 1000.0f);
                    ct6Var.c = str;
                    if (b32Var.Z1 != 0) {
                        us6 us6Var = new us6();
                        ct6Var.A = us6Var;
                        us6Var.l = true;
                        us6Var.u = false;
                        us6Var.v = 1.0f;
                    }
                    chatAttachAlertPhotoLayout.C0(ct6Var, false, false);
                }
            } catch (Exception unused2) {
                i = 0;
            }
            int i32 = i;
            int i42 = ChatAttachAlertPhotoLayout.N1;
            ChatAttachAlertPhotoLayout.N1 = i42 - 1;
            ct6Var = new ct6(i42, v62Var.a.getAbsolutePath(), 0, true, i32, i2);
            ct6Var.E = (int) (((float) j) / 1000.0f);
            ct6Var.c = str;
            if (b32Var.Z1 != 0 && chatAttachAlertPhotoLayout.e0.isFrontface()) {
                us6 us6Var2 = new us6();
                ct6Var.A = us6Var2;
                us6Var2.l = true;
                us6Var2.u = false;
                us6Var2.v = 1.0f;
            }
            chatAttachAlertPhotoLayout.C0(ct6Var, false, false);
        }
    }

    @Override
    public final void r(wd wdVar, int i) {
        int i2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ((nj1) obj).i0(wdVar);
                return;
            case 5:
                ((nn1) obj).run();
                return;
            case 7:
                gw1 gw1Var = ((vr1) obj).b;
                gw1Var.finishFragment();
                gw1Var.getNotificationCenter().k(130, gw1Var.e4);
                return;
            case 11:
                gw1 gw1Var2 = ((ku1) obj).a.R;
                i2 = ((e) gw1Var2).currentAccount;
                vg2.e(i2).a(gw1Var2.l6, true, true);
                return;
            case 12:
                ((xz1) obj).a.V0.p();
                return;
            case 14:
                ((kz1) obj).run();
                qh7.e1().edit().putBoolean("trimvoicehint", false).apply();
                return;
            case 18:
                ((b82) obj).a.Q.p();
                return;
            case 21:
                ((fb2) obj).b.e0();
                return;
            case 22:
                hc2 hc2Var = (hc2) obj;
                boolean z = hc2Var.s;
                if (!z || hc2Var.h.linked_chat_id != 0) {
                    wd[] wdVarArr = {new wd(3, null, hc2Var.getParentActivity())};
                    TLRPC.TL_channels_setDiscussionGroup tL_channels_setDiscussionGroup = new TLRPC.TL_channels_setDiscussionGroup();
                    if (z) {
                        tL_channels_setDiscussionGroup.broadcast = qh7.i1(hc2Var.f);
                        tL_channels_setDiscussionGroup.group = new TLRPC.TL_inputChannelEmpty();
                    } else {
                        tL_channels_setDiscussionGroup.broadcast = new TLRPC.TL_inputChannelEmpty();
                        tL_channels_setDiscussionGroup.group = qh7.i1(hc2Var.f);
                    }
                    ul.f3(new vb2(hc2Var, wdVarArr, hc2Var.getConnectionsManager().sendRequest(tL_channels_setDiscussionGroup, new dm(hc2Var, wdVarArr, (byte) 21)), (byte) 0), 500L);
                    return;
                }
                return;
            default:
                ((ze) obj).a(1);
                return;
        }
    }

    @Override
    public final boolean run() {
        TLRPC.Message message;
        ph5 ph5Var;
        qd2 qd2Var = (qd2) this.b;
        k97 k97Var = qd2Var.S5;
        if (k97Var != null && (message = k97Var.k) != null) {
            if (k97Var.D != 29 || ((ph5Var = qd2Var.Z5) != null && ph5Var.i)) {
                if ((message.noforwards && !k97.d3(message)) || qd2Var.S5.S4() || qd2Var.S5.z2()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        d99 y;
        hm1 hm1Var;
        km1 km1Var = (km1) this.b;
        if (z && (y = km1Var.I.y()) != null) {
            k97 k97Var = km1Var.P0;
            if (k97Var != null && !k97Var.o1) {
                k97Var.o1 = true;
                y.J(0, false, false);
                ul.e3(new gm1(y, (byte) 0));
                if (k97Var.n1 || km1Var.L1) {
                    k97Var.n1 = false;
                    km1Var.L1 = false;
                    try {
                        km1Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    if (km1Var.getContext() instanceof LaunchActivity) {
                        ((LaunchActivity) km1Var.getContext()).w0.c(false);
                    }
                    TLRPC.VideoSize videoSize = km1Var.I1;
                    if (videoSize != null && (hm1Var = km1Var.f1) != null) {
                        hm1Var.p(km1Var, km1Var.H1, videoSize);
                    }
                }
            } else if (y.b0 < 1) {
                y.stop();
                y.J(y.e[0] - 1, false, false);
            }
        }
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public gf1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void h(boolean z) {
    }

    @Override
    public final void onError(Throwable th) {
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override
    public final void D(int i, Drawable drawable) {
    }
}
