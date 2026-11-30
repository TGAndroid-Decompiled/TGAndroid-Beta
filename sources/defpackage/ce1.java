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
public final class ce1 implements fa3, fd, lgc, rp5, i16, z69, mh7, cq0, js5, ha9, CameraController.VideoTakeCallback, gb8, fgb, ll4, ResultCallback, av3, m7 {
    public final byte a;
    public final Object b;

    public ce1(pq1 pq1Var, boolean z) {
        this.a = (byte) 8;
        this.b = pq1Var;
    }

    @Override
    public final void A(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                cv1 cv1Var = ((pq1) obj).b.b;
                cv1Var.Ga(cv1Var.s4, true);
                return;
            case 9:
                cv1 cv1Var2 = ((zs1) obj).m1;
                if (z) {
                    cv1Var2.h6();
                    UndoView undoView = cv1Var2.N3;
                    if (undoView != null) {
                        undoView.j(76, 0L, null);
                        return;
                    }
                    return;
                }
                return;
            default:
                lg2 lg2Var = ((dg2) obj).m1;
                if (z && lg2.b0(lg2Var) != null) {
                    e eVar = (e) lg2.d0(lg2Var).getFragmentStack().get(lg2.c0(lg2Var).getFragmentStack().size() - 2);
                    if (eVar instanceof n92) {
                        eVar.removeSelfFromStack();
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", lg2Var.N);
                        n92 n92Var = new n92(bundle);
                        n92Var.p0(lg2Var.r);
                        ((ActionBarLayout) lg2.f0(lg2Var)).b(lg2.e0(lg2Var).getFragmentStack().size() - 1, n92Var);
                        lg2Var.finishFragment();
                        n92Var.c.j(76, 0L, null);
                        return;
                    }
                    lg2Var.finishFragment();
                    return;
                }
                return;
        }
    }

    @Override
    public final void D(long j, int i, c98 c98Var) {
        c98Var.run();
    }

    @Override
    public final void a(ga3 ga3Var) {
        ee1 ee1Var = (ee1) ga3Var;
        ee1Var.clear();
        ((fe1) this.b).b.add(ee1Var);
    }

    public final void b(String str) {
        cv1 cv1Var = ((lt1) this.b).R;
        if (str.startsWith("@")) {
            cv1Var.getMessagesController().H3(str.substring(1), cv1Var, 0, null);
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            if (str.startsWith("/")) {
                cv1Var.a0.L1(null, str, false, false);
                if (cv1Var.a0.getFieldText() == null) {
                    cv1Var.C7(false);
                    return;
                }
                return;
            }
            cv1Var.Na(0, str, null, null, false);
        } else {
            gk3 gk3Var = new gk3(null);
            gk3Var.p2 = str;
            cv1Var.presentFragment(gk3Var);
        }
    }

    @Override
    public final void c(ArrayList arrayList) {
        lp1 lp1Var = (lp1) this.b;
        cv1 cv1Var = lp1Var.p;
        if (cv1Var.getParentActivity() != null && cv1Var.getParentActivity() != null) {
            kp1 kp1Var = new kp1(lp1Var, cv1Var, cv1Var.getParentActivity(), cv1Var.Da, arrayList);
            boolean W7 = cv1Var.W7();
            kp1Var.i0 = W7;
            kp1Var.n = W7;
            kp1Var.p0 = false;
            cv1Var.L5(false);
            cv1Var.showDialog(kp1Var);
        }
    }

    @Override
    public final boolean d(int i, View view) {
        Object O;
        z32 z32Var = (z32) this.b;
        xa9 adapter = z32Var.r.getAdapter();
        r32 r32Var = z32Var.w;
        if (adapter == r32Var) {
            O = r32Var.E(i);
        } else {
            y32 y32Var = z32Var.E;
            O = y32Var.O(y32Var.S(i), y32Var.Q(i));
        }
        return z32Var.T(view, O);
    }

    @Override
    public final boolean e(bj4 bj4Var, int i, Bundle bundle) {
        zy1 zy1Var = (zy1) this.b;
        ChatActivityEnterView chatActivityEnterView = zy1Var.g2;
        if (chatActivityEnterView.T7) {
            return true;
        }
        int i2 = d11.a;
        if (Build.VERSION.SDK_INT >= 25 && (i & 1) != 0) {
            try {
                ((ls5) bj4Var.b).g();
            } catch (Exception unused) {
                return false;
            }
        }
        ls5 ls5Var = (ls5) bj4Var.b;
        if (!ls5Var.getDescription().hasMimeType("image/gif") && !kba.w0(ls5Var.e(), null)) {
            zy1Var.J(ls5Var.e(), ls5Var.getDescription().getMimeType(0));
            return true;
        } else if (chatActivityEnterView.c()) {
            jj.J(chatActivityEnterView.D3, chatActivityEnterView.E3.a(), new i01(zy1Var, bj4Var, (byte) 23), chatActivityEnterView.K4);
            return true;
        } else {
            zy1Var.L(bj4Var, true, 0, 0);
            return true;
        }
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ej1 ej1Var = (ej1) this.b;
        acc accVar = (acc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        gj1 gj1Var = ej1Var.f;
        Object obj3 = accVar.H;
        if (obj3 instanceof TL_stars.StarsTransaction) {
            h3b.k1(ej1Var.getContext(), true, gj1Var.e, ej1Var.c, (TL_stars.StarsTransaction) accVar.H, ej1Var.b);
        } else if (obj3 instanceof TL_stats.BroadcastRevenueTransaction) {
            kj1.N(ej1Var.getContext(), ej1Var.c, (TL_stats.BroadcastRevenueTransaction) accVar.H, gj1Var.e, ej1Var.b);
        }
    }

    @Override
    public final void g() {
        ChatsWidgetConfigActivity chatsWidgetConfigActivity = (ChatsWidgetConfigActivity) this.b;
        int i = ChatsWidgetConfigActivity.G;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", chatsWidgetConfigActivity.F);
        chatsWidgetConfigActivity.setResult(-1, intent);
        chatsWidgetConfigActivity.finish();
    }

    @Override
    public final boolean l(long j, int i, int i2, int i3, ggb ggbVar) {
        i82 i82Var = (i82) ((h82) this.b).T;
        ImageReceiver imageReceiver = i82Var.a;
        ggbVar.c = imageReceiver;
        ggbVar.l = imageReceiver;
        h82 h82Var = i82Var.H;
        ggbVar.m = h82Var;
        boolean z = h82Var.w;
        i82 i82Var2 = i82Var.L.e;
        ggbVar.a = i82Var2;
        ggbVar.k = i82Var2.getAlpha();
        ggbVar.h = 0.0f;
        ggbVar.i = hl.q.y;
        ggbVar.g = (View) i82Var.getParent();
        return true;
    }

    @Override
    public final void m(int i) {
        rm2 rm2Var = ((p) this.b).a;
        boolean z = true;
        if (i != 1 && i != 2) {
            if (i == 3) {
                rm2Var.b();
                return;
            }
            return;
        }
        if (i != 2) {
            z = false;
        }
        rm2Var.a(z);
    }

    @Override
    public final void n(Exception exc) {
        ((eq0) this.b).setClickable(false);
    }

    @Override
    public final void onComplete(Object obj) {
        kf2 kf2Var = (kf2) this.b;
        Pair pair = (Pair) obj;
        if (pair != null) {
            kf2Var.a.put((Long) pair.first, (Bitmap) pair.second);
        }
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        int i;
        int i2;
        uq6 uq6Var;
        l52 l52Var = (l52) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = l52Var.e;
        s12 s12Var = chatAttachAlertPhotoLayout.b;
        if (l52Var.a != null && !s12Var.P1 && chatAttachAlertPhotoLayout.Q != null) {
            ChatAttachAlertPhotoLayout.x1 = false;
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
                    int i4 = ChatAttachAlertPhotoLayout.B1;
                    ChatAttachAlertPhotoLayout.B1 = i4 - 1;
                    uq6Var = new uq6(i4, l52Var.a.getAbsolutePath(), 0, true, i3, i2);
                    uq6Var.E = (int) (((float) j) / 1000.0f);
                    uq6Var.c = str;
                    if (s12Var.N2 != 0) {
                        mq6 mq6Var = new mq6();
                        uq6Var.A = mq6Var;
                        mq6Var.l = true;
                        mq6Var.u = false;
                        mq6Var.v = 1.0f;
                    }
                    chatAttachAlertPhotoLayout.n0(uq6Var, false, false);
                }
            } catch (Exception unused2) {
                i = 0;
            }
            int i32 = i;
            int i42 = ChatAttachAlertPhotoLayout.B1;
            ChatAttachAlertPhotoLayout.B1 = i42 - 1;
            uq6Var = new uq6(i42, l52Var.a.getAbsolutePath(), 0, true, i32, i2);
            uq6Var.E = (int) (((float) j) / 1000.0f);
            uq6Var.c = str;
            if (s12Var.N2 != 0 && chatAttachAlertPhotoLayout.Q.isFrontface()) {
                mq6 mq6Var2 = new mq6();
                uq6Var.A = mq6Var2;
                mq6Var2.l = true;
                mq6Var2.u = false;
                mq6Var2.v = 1.0f;
            }
            chatAttachAlertPhotoLayout.n0(uq6Var, false, false);
        }
    }

    @Override
    public final boolean run() {
        TLRPC.Message message;
        jf5 jf5Var;
        fc2 fc2Var = (fc2) this.b;
        a77 a77Var = fc2Var.Q5;
        if (a77Var != null && (message = a77Var.k) != null) {
            if (a77Var.D != 29 || ((jf5Var = fc2Var.X5) != null && jf5Var.i)) {
                if ((message.noforwards && !a77.c3(message)) || fc2Var.Q5.R4() || fc2Var.Q5.y2()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void u(id idVar, int i) {
        int i2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ((ii1) obj).h0(idVar);
                return;
            case 5:
                ((jm1) obj).run();
                return;
            case 7:
                cv1 cv1Var = ((qq1) obj).b;
                cv1Var.finishFragment();
                cv1Var.getNotificationCenter().k(128, cv1Var.e4);
                return;
            case 11:
                cv1 cv1Var2 = ((gt1) obj).a.R;
                i2 = ((e) cv1Var2).currentAccount;
                kf2.e(i2).a(cv1Var2.l6, true, true);
                return;
            case 12:
                ((ty1) obj).a.V0.p();
                return;
            case 14:
                ((gy1) obj).run();
                ef7.e1().edit().putBoolean("trimvoicehint", false).apply();
                return;
            case 18:
                ((h72) obj).b.dismiss();
                return;
            case 19:
                ((p62) obj).a.F.p();
                return;
            case 21:
                ((t92) obj).b.d0();
                return;
            case 22:
                va2 va2Var = (va2) obj;
                boolean z = va2Var.s;
                if (!z || va2Var.h.linked_chat_id != 0) {
                    id[] idVarArr = {new id(3, null, va2Var.getParentActivity())};
                    TLRPC.TL_channels_setDiscussionGroup tL_channels_setDiscussionGroup = new TLRPC.TL_channels_setDiscussionGroup();
                    if (z) {
                        tL_channels_setDiscussionGroup.broadcast = ef7.i1(va2Var.f);
                        tL_channels_setDiscussionGroup.group = new TLRPC.TL_inputChannelEmpty();
                    } else {
                        tL_channels_setDiscussionGroup.broadcast = new TLRPC.TL_inputChannelEmpty();
                        tL_channels_setDiscussionGroup.group = ef7.i1(va2Var.f);
                    }
                    hl.e3(new ja2(va2Var, idVarArr, va2Var.getConnectionsManager().sendRequest(tL_channels_setDiscussionGroup, new ql(va2Var, idVarArr, (byte) 21)), (byte) 0), 500L);
                    return;
                }
                return;
            default:
                ((le) obj).a(1);
                return;
        }
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        p59 y;
        cl1 cl1Var;
        fl1 fl1Var = (fl1) this.b;
        if (z && (y = fl1Var.J.y()) != null) {
            a77 a77Var = fl1Var.Q0;
            if (a77Var != null && !a77Var.o1) {
                a77Var.o1 = true;
                y.I(0, false, false);
                hl.d3(new bl1(y, (byte) 0));
                if (a77Var.n1 || fl1Var.M1) {
                    a77Var.n1 = false;
                    fl1Var.M1 = false;
                    try {
                        fl1Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    if (fl1Var.getContext() instanceof LaunchActivity) {
                        ((LaunchActivity) fl1Var.getContext()).w0.c(false);
                    }
                    TLRPC.VideoSize videoSize = fl1Var.J1;
                    if (videoSize != null && (cl1Var = fl1Var.g1) != null) {
                        cl1Var.r(fl1Var, fl1Var.I1, videoSize);
                    }
                }
            } else if (y.b0 < 1) {
                y.stop();
                y.I(y.e[0] - 1, false, false);
            }
        }
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public ce1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void j(boolean z) {
    }

    @Override
    public final void onError(Throwable th) {
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override
    public final void G(int i, Drawable drawable) {
    }
}
