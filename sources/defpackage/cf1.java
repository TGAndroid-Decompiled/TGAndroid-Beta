package defpackage;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Serializable;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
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
public final class cf1 implements cc3, vd, elc, bt5, v46, sb9, dl7, kr0, tv5, xe9, CameraController.VideoTakeCallback, vf8, c32, vkb, sn4, ResultCallback, bx3, o7 {
    public final byte a;
    public final Object b;

    public cf1(zr1 zr1Var, boolean z) {
        this.a = (byte) 9;
        this.b = zr1Var;
    }

    @Override
    public final void a(dc3 dc3Var) {
        nf1 nf1Var = (nf1) dc3Var;
        nf1Var.clear();
        ((of1) this.b).b.add(nf1Var);
    }

    @Override
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ia9 y;
        mm1 mm1Var;
        pm1 pm1Var = (pm1) this.b;
        if (z && (y = pm1Var.I.y()) != null) {
            pa7 pa7Var = pm1Var.P0;
            if (pa7Var != null && !pa7Var.o1) {
                pa7Var.o1 = true;
                y.J(0, false, false);
                bm.f3(new lm1(y, (byte) 0));
                if (pa7Var.n1 || pm1Var.L1) {
                    pa7Var.n1 = false;
                    pm1Var.L1 = false;
                    try {
                        pm1Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    if (pm1Var.getContext() instanceof LaunchActivity) {
                        ((LaunchActivity) pm1Var.getContext()).w0.c(false);
                    }
                    TLRPC.VideoSize videoSize = pm1Var.I1;
                    if (videoSize != null && (mm1Var = pm1Var.f1) != null) {
                        mm1Var.p(pm1Var, pm1Var.H1, videoSize);
                    }
                }
            } else if (y.b0 < 1) {
                y.stop();
                y.J(y.e[0] - 1, false, false);
            }
        }
    }

    @Override
    public final void b(ArrayList arrayList) {
        vq1 vq1Var = (vq1) this.b;
        kw1 kw1Var = vq1Var.p;
        if (kw1Var.getParentActivity() != null && kw1Var.getParentActivity() != null) {
            uq1 uq1Var = new uq1(vq1Var, kw1Var, kw1Var.getParentActivity(), kw1Var.Da, arrayList);
            boolean X7 = kw1Var.X7();
            uq1Var.g0 = X7;
            uq1Var.h = X7;
            uq1Var.n0 = false;
            kw1Var.M5(false);
            kw1Var.showDialog(uq1Var);
        }
    }

    public final df1 c(j37 j37Var) {
        InputStream inputStream;
        ef1 ef1Var = (ef1) this.b;
        URL url = (URL) j37Var.b;
        String c = e2f.c("CctTransportBackend");
        if (Log.isLoggable(c, 4)) {
            Log.i(c, String.format("Making request to: %s", url));
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(130000);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", "datatransport/3.3.0 android/");
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = (String) j37Var.d;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
            wr3 wr3Var = ef1Var.a;
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
            l26 l26Var = (l26) wr3Var.b;
            r26 r26Var = new r26(bufferedWriter, l26Var.a, l26Var.b, l26Var.c, l26Var.d);
            r26Var.h((g90) j37Var.c);
            r26Var.j();
            r26Var.b.flush();
            gZIPOutputStream.close();
            if (outputStream != null) {
                outputStream.close();
            }
            int responseCode = httpURLConnection.getResponseCode();
            Integer valueOf = Integer.valueOf(responseCode);
            String c2 = e2f.c("CctTransportBackend");
            if (Log.isLoggable(c2, 4)) {
                Log.i(c2, String.format("Status Code: %d", valueOf));
            }
            e2f.a(httpURLConnection.getHeaderField("Content-Type"), "CctTransportBackend", "Content-Type: %s");
            e2f.a(httpURLConnection.getHeaderField("Content-Encoding"), "CctTransportBackend", "Content-Encoding: %s");
            if (responseCode != 302 && responseCode != 301 && responseCode != 307) {
                if (responseCode != 200) {
                    return new df1(responseCode, null, 0L);
                }
                InputStream inputStream2 = httpURLConnection.getInputStream();
                try {
                    if ("gzip".equals(httpURLConnection.getHeaderField("Content-Encoding"))) {
                        inputStream = new GZIPInputStream(inputStream2);
                    } else {
                        inputStream = inputStream2;
                    }
                    df1 df1Var = new df1(responseCode, null, mb0.a(new BufferedReader(new InputStreamReader(inputStream))).a);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    if (inputStream2 != null) {
                        inputStream2.close();
                    }
                    return df1Var;
                } catch (Throwable th) {
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
            return new df1(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
        } catch (a64 e) {
            e = e;
            e2f.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new df1(400, null, 0L);
        } catch (ConnectException e2) {
            e = e2;
            e2f.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new df1(500, null, 0L);
        } catch (UnknownHostException e3) {
            e = e3;
            e2f.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new df1(500, null, 0L);
        } catch (IOException e4) {
            e = e4;
            e2f.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new df1(400, null, 0L);
        }
    }

    @Override
    public final boolean d(int i, View view) {
        Object O;
        l52 l52Var = (l52) this.b;
        mf9 adapter = l52Var.K.getAdapter();
        d52 d52Var = l52Var.M;
        if (adapter == d52Var) {
            O = d52Var.E(i);
        } else {
            k52 k52Var = l52Var.P;
            O = k52Var.O(k52Var.S(i), k52Var.Q(i));
        }
        return l52Var.h0(view, O);
    }

    @Override
    public final boolean e(wr3 wr3Var, int i, Bundle bundle) {
        h02 h02Var = (h02) this.b;
        ChatActivityEnterView chatActivityEnterView = h02Var.g2;
        if (chatActivityEnterView.S7) {
            return true;
        }
        int i2 = l21.a;
        if (Build.VERSION.SDK_INT >= 25 && (i & 1) != 0) {
            try {
                ((vv5) wr3Var.b).g();
            } catch (Exception unused) {
                return false;
            }
        }
        vv5 vv5Var = (vv5) wr3Var.b;
        if (!vv5Var.getDescription().hasMimeType("image/gif") && !qfa.w0(vv5Var.e(), null)) {
            h02Var.K(vv5Var.e(), vv5Var.getDescription().getMimeType(0));
            return true;
        } else if (chatActivityEnterView.c()) {
            dk.I(chatActivityEnterView.D3, chatActivityEnterView.E3.a(), new q11(h02Var, wr3Var, (byte) 23), chatActivityEnterView.K4);
            return true;
        } else {
            h02Var.M(wr3Var, true, 0, 0);
            return true;
        }
    }

    @Override
    public final void f() {
        ChatsWidgetConfigActivity chatsWidgetConfigActivity = (ChatsWidgetConfigActivity) this.b;
        int i = ChatsWidgetConfigActivity.G;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", chatsWidgetConfigActivity.F);
        chatsWidgetConfigActivity.setResult(-1, intent);
        chatsWidgetConfigActivity.finish();
    }

    @Override
    public final void g(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                kw1 kw1Var = ((zr1) obj).b.b;
                kw1Var.Ha(kw1Var.s4, true);
                return;
            case 10:
                kw1 kw1Var2 = ((hu1) obj).i1;
                if (z) {
                    kw1Var2.i6();
                    UndoView undoView = kw1Var2.N3;
                    if (undoView != null) {
                        undoView.j(76, 0L, null);
                        return;
                    }
                    return;
                }
                return;
            default:
                ai2 ai2Var = ((sh2) obj).i1;
                if (z && ai2.c0(ai2Var) != null) {
                    e eVar = (e) ai2.e0(ai2Var).getFragmentStack().get(ai2.d0(ai2Var).getFragmentStack().size() - 2);
                    if (eVar instanceof eb2) {
                        eVar.removeSelfFromStack();
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", ai2Var.N);
                        eb2 eb2Var = new eb2(bundle);
                        eb2Var.q0(ai2Var.r);
                        ((ActionBarLayout) ai2.g0(ai2Var)).b(ai2.f0(ai2Var).getFragmentStack().size() - 1, eb2Var);
                        ai2Var.finishFragment();
                        eb2Var.c.j(76, 0L, null);
                        return;
                    }
                    ai2Var.finishFragment();
                    return;
                }
                return;
        }
    }

    @Override
    public final float get() {
        return ((x22) this.b).getBottom();
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        pk1 pk1Var = (pk1) this.b;
        sgc sgcVar = (sgc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        rk1 rk1Var = pk1Var.f;
        Object obj3 = sgcVar.H;
        if (obj3 instanceof TL_stars.StarsTransaction) {
            y7b.l1(pk1Var.getContext(), true, rk1Var.e, pk1Var.c, (TL_stars.StarsTransaction) sgcVar.H, pk1Var.b);
        } else if (obj3 instanceof TL_stats.BroadcastRevenueTransaction) {
            vk1.N(pk1Var.getContext(), pk1Var.c, (TL_stats.BroadcastRevenueTransaction) sgcVar.H, rk1Var.e, pk1Var.b);
        }
    }

    public final void j(String str) {
        kw1 kw1Var = ((tu1) this.b).R;
        if (str.startsWith("@")) {
            kw1Var.getMessagesController().I3(str.substring(1), kw1Var, 0, null);
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            if (str.startsWith("/")) {
                kw1Var.a0.K1(null, str, false, false);
                if (kw1Var.a0.getFieldText() == null) {
                    kw1Var.D7(false);
                    return;
                }
                return;
            }
            kw1Var.Oa(0, str, null, null, false);
        } else {
            bm3 bm3Var = new bm3(null);
            bm3Var.p2 = str;
            kw1Var.presentFragment(bm3Var);
        }
    }

    @Override
    public final void k(int i) {
        ho2 ho2Var = ((p) this.b).a;
        boolean z = true;
        if (i != 1 && i != 2) {
            if (i == 3) {
                ho2Var.b();
                return;
            }
            return;
        }
        if (i != 2) {
            z = false;
        }
        ho2Var.a(z);
    }

    @Override
    public final void l(Exception exc) {
        ((mr0) this.b).setClickable(false);
    }

    @Override
    public final void m(de deVar, int i) {
        int i2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                ((rj1) obj).i0(deVar);
                return;
            case 6:
                ((sn1) obj).run();
                return;
            case 8:
                kw1 kw1Var = ((as1) obj).b;
                kw1Var.finishFragment();
                kw1Var.getNotificationCenter().k(130, kw1Var.e4);
                return;
            case 12:
                kw1 kw1Var2 = ((ou1) obj).a.R;
                i2 = ((e) kw1Var2).currentAccount;
                zg2.e(i2).a(kw1Var2.l6, true, true);
                return;
            case 13:
                ((b02) obj).a.V0.p();
                return;
            case 15:
                ((kz1) obj).run();
                xi7.e1().edit().putBoolean("trimvoicehint", false).apply();
                return;
            case 19:
                ((f82) obj).a.Q.p();
                return;
            case 22:
                ((kb2) obj).b.e0();
                return;
            case 23:
                mc2 mc2Var = (mc2) obj;
                boolean z = mc2Var.s;
                if (!z || mc2Var.h.linked_chat_id != 0) {
                    de[] deVarArr = {new de(3, null, mc2Var.getParentActivity())};
                    TLRPC.TL_channels_setDiscussionGroup tL_channels_setDiscussionGroup = new TLRPC.TL_channels_setDiscussionGroup();
                    if (z) {
                        tL_channels_setDiscussionGroup.broadcast = xi7.i1(mc2Var.f);
                        tL_channels_setDiscussionGroup.group = new TLRPC.TL_inputChannelEmpty();
                    } else {
                        tL_channels_setDiscussionGroup.broadcast = new TLRPC.TL_inputChannelEmpty();
                        tL_channels_setDiscussionGroup.group = xi7.i1(mc2Var.f);
                    }
                    bm.g3(new ac2(mc2Var, deVarArr, mc2Var.getConnectionsManager().sendRequest(tL_channels_setDiscussionGroup, new km(mc2Var, deVarArr, (byte) 21)), (byte) 0), 500L);
                    return;
                }
                return;
            default:
                ((ff) obj).a(1);
                return;
        }
    }

    @Override
    public final boolean o(long j, int i, int i2, int i3, wkb wkbVar) {
        y92 y92Var = (y92) ((x92) this.b).T;
        ImageReceiver imageReceiver = y92Var.a;
        wkbVar.c = imageReceiver;
        wkbVar.l = imageReceiver;
        x92 x92Var = y92Var.H;
        wkbVar.m = x92Var;
        boolean z = x92Var.w;
        y92 y92Var2 = y92Var.L.e;
        wkbVar.a = y92Var2;
        wkbVar.k = y92Var2.getAlpha();
        wkbVar.h = 0.0f;
        wkbVar.i = bm.q.y;
        wkbVar.g = (View) y92Var.getParent();
        return true;
    }

    @Override
    public final void onComplete(Object obj) {
        zg2 zg2Var = (zg2) this.b;
        Pair pair = (Pair) obj;
        if (pair != null) {
            zg2Var.a.put((Long) pair.first, (Bitmap) pair.second);
        }
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        int i;
        int i2;
        hu6 hu6Var;
        z62 z62Var = (z62) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = z62Var.e;
        f32 f32Var = chatAttachAlertPhotoLayout.d;
        if (z62Var.a != null && !f32Var.W0 && chatAttachAlertPhotoLayout.e0 != null) {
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
                    hu6Var = new hu6(i4, z62Var.a.getAbsolutePath(), 0, true, i3, i2);
                    hu6Var.E = (int) (((float) j) / 1000.0f);
                    hu6Var.c = str;
                    if (f32Var.Z1 != 0) {
                        zt6 zt6Var = new zt6();
                        hu6Var.A = zt6Var;
                        zt6Var.l = true;
                        zt6Var.u = false;
                        zt6Var.v = 1.0f;
                    }
                    chatAttachAlertPhotoLayout.C0(hu6Var, false, false);
                }
            } catch (Exception unused2) {
                i = 0;
            }
            int i32 = i;
            int i42 = ChatAttachAlertPhotoLayout.N1;
            ChatAttachAlertPhotoLayout.N1 = i42 - 1;
            hu6Var = new hu6(i42, z62Var.a.getAbsolutePath(), 0, true, i32, i2);
            hu6Var.E = (int) (((float) j) / 1000.0f);
            hu6Var.c = str;
            if (f32Var.Z1 != 0 && chatAttachAlertPhotoLayout.e0.isFrontface()) {
                zt6 zt6Var2 = new zt6();
                hu6Var.A = zt6Var2;
                zt6Var2.l = true;
                zt6Var2.u = false;
                zt6Var2.v = 1.0f;
            }
            chatAttachAlertPhotoLayout.C0(hu6Var, false, false);
        }
    }

    @Override
    public final void p(long j, int i, rd8 rd8Var) {
        rd8Var.run();
    }

    @Override
    public final boolean run() {
        TLRPC.Message message;
        ti5 ti5Var;
        vd2 vd2Var = (vd2) this.b;
        pa7 pa7Var = vd2Var.S5;
        if (pa7Var != null && (message = pa7Var.k) != null) {
            if (pa7Var.D != 29 || ((ti5Var = vd2Var.Z5) != null && ti5Var.i)) {
                if ((message.noforwards && !pa7.d3(message)) || vd2Var.S5.S4() || vd2Var.S5.z2()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public cf1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override
    public final void h(boolean z) {
    }

    @Override
    public final void onError(Throwable th) {
    }

    @Override
    public final void z0(int i, Drawable drawable) {
    }
}
