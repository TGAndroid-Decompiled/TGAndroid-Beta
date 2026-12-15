package defpackage;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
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
public final class ff1 implements oc3, vd, anc, t56, qc9, tl7, lr0, sw5, wf9, CameraController.VideoTakeCallback, ug8, y22, omb, ho4, ResultCallback, qx3, o7 {
    public final byte a;
    public final Object b;

    public ff1(vr1 vr1Var, boolean z) {
        this.a = (byte) 8;
        this.b = vr1Var;
    }

    @Override
    public final void a(pc3 pc3Var) {
        qf1 qf1Var = (qf1) pc3Var;
        qf1Var.clear();
        ((rf1) this.b).b.add(qf1Var);
    }

    @Override
    public final void b(ArrayList arrayList) {
        rq1 rq1Var = (rq1) this.b;
        gw1 gw1Var = rq1Var.p;
        if (gw1Var.getParentActivity() != null && gw1Var.getParentActivity() != null) {
            qq1 qq1Var = new qq1(rq1Var, gw1Var, gw1Var.getParentActivity(), gw1Var.Ga, arrayList);
            boolean U7 = gw1Var.U7();
            qq1Var.g0 = U7;
            qq1Var.h = U7;
            qq1Var.n0 = false;
            gw1Var.L5(false);
            gw1Var.showDialog(qq1Var);
        }
    }

    @Override
    public final boolean c(int i, View view) {
        Object O;
        h52 h52Var = (h52) this.b;
        lg9 adapter = h52Var.K.getAdapter();
        z42 z42Var = h52Var.M;
        if (adapter == z42Var) {
            O = z42Var.E(i);
        } else {
            g52 g52Var = h52Var.P;
            O = g52Var.O(g52Var.S(i), g52Var.Q(i));
        }
        return h52Var.i0(view, O);
    }

    @Override
    public final boolean d(xl4 xl4Var, int i, Bundle bundle) {
        d02 d02Var = (d02) this.b;
        ChatActivityEnterView chatActivityEnterView = d02Var.g2;
        if (chatActivityEnterView.Q7) {
            return true;
        }
        int i2 = l21.a;
        if (Build.VERSION.SDK_INT >= 25 && (i & 1) != 0) {
            try {
                ((uw5) xl4Var.b).h();
            } catch (Exception unused) {
                return false;
            }
        }
        uw5 uw5Var = (uw5) xl4Var.b;
        if (!uw5Var.getDescription().hasMimeType("image/gif") && !tga.w0(uw5Var.e(), null)) {
            d02Var.K(uw5Var.e(), uw5Var.getDescription().getMimeType(0));
            return true;
        } else if (chatActivityEnterView.c()) {
            dk.I(chatActivityEnterView.D3, chatActivityEnterView.E3.a(), new q11(d02Var, xl4Var, (byte) 23), chatActivityEnterView.K4);
            return true;
        } else {
            d02Var.M(xl4Var, true, 0, 0);
            return true;
        }
    }

    public final gf1 e(y37 y37Var) {
        InputStream inputStream;
        hf1 hf1Var = (hf1) this.b;
        URL url = (URL) y37Var.b;
        String c = d4f.c("CctTransportBackend");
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
        String str = (String) y37Var.d;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
            xl4 xl4Var = hf1Var.a;
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
            k36 k36Var = (k36) xl4Var.b;
            q36 q36Var = new q36(bufferedWriter, k36Var.a, k36Var.b, k36Var.c, k36Var.d);
            q36Var.h((h90) y37Var.c);
            q36Var.j();
            q36Var.b.flush();
            gZIPOutputStream.close();
            if (outputStream != null) {
                outputStream.close();
            }
            int responseCode = httpURLConnection.getResponseCode();
            Integer valueOf = Integer.valueOf(responseCode);
            String c2 = d4f.c("CctTransportBackend");
            if (Log.isLoggable(c2, 4)) {
                Log.i(c2, String.format("Status Code: %d", valueOf));
            }
            d4f.a(httpURLConnection.getHeaderField("Content-Type"), "CctTransportBackend", "Content-Type: %s");
            d4f.a(httpURLConnection.getHeaderField("Content-Encoding"), "CctTransportBackend", "Content-Encoding: %s");
            if (responseCode != 302 && responseCode != 301 && responseCode != 307) {
                if (responseCode != 200) {
                    return new gf1(responseCode, null, 0L);
                }
                InputStream inputStream2 = httpURLConnection.getInputStream();
                try {
                    if ("gzip".equals(httpURLConnection.getHeaderField("Content-Encoding"))) {
                        inputStream = new GZIPInputStream(inputStream2);
                    } else {
                        inputStream = inputStream2;
                    }
                    gf1 gf1Var = new gf1(responseCode, null, nb0.a(new BufferedReader(new InputStreamReader(inputStream))).a);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    if (inputStream2 != null) {
                        inputStream2.close();
                    }
                    return gf1Var;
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
            return new gf1(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
        } catch (ConnectException e) {
            e = e;
            d4f.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new gf1(500, null, 0L);
        } catch (UnknownHostException e2) {
            e = e2;
            d4f.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new gf1(500, null, 0L);
        } catch (IOException e3) {
            e = e3;
            d4f.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new gf1(400, null, 0L);
        } catch (p64 e4) {
            e = e4;
            d4f.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new gf1(400, null, 0L);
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

    public final void g(String str) {
        gw1 gw1Var = ((pu1) this.b).R;
        if (str.startsWith("@")) {
            gw1Var.getMessagesController().I3(str.substring(1), gw1Var, 0, null);
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            if (str.startsWith("/")) {
                gw1Var.a0.K1(null, str, false, false);
                if (gw1Var.a0.getFieldText() == null) {
                    gw1Var.A7(false);
                    return;
                }
                return;
            }
            gw1Var.La(0, str, null, null, false);
        } else {
            om3 om3Var = new om3(null);
            om3Var.p2 = str;
            gw1Var.presentFragment(om3Var);
        }
    }

    @Override
    public final float get() {
        return ((t22) this.b).getBottom();
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        pk1 pk1Var = (pk1) this.b;
        kic kicVar = (kic) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        rk1 rk1Var = pk1Var.f;
        Object obj3 = kicVar.H;
        if (obj3 instanceof TL_stars.StarsTransaction) {
            m9b.m1(pk1Var.getContext(), true, rk1Var.f, pk1Var.c, (TL_stars.StarsTransaction) kicVar.H, pk1Var.b);
        } else if (obj3 instanceof TL_stats.BroadcastRevenueTransaction) {
            vk1.N(pk1Var.getContext(), pk1Var.c, (TL_stats.BroadcastRevenueTransaction) kicVar.H, rk1Var.f, pk1Var.b);
        }
    }

    @Override
    public final void j0(long j, int i, qe8 qe8Var) {
        qe8Var.run();
    }

    @Override
    public final void k(Exception exc) {
        ((nr0) this.b).setClickable(false);
    }

    @Override
    public final void l(int i) {
        to2 to2Var = ((p) this.b).a;
        boolean z = true;
        if (i != 1 && i != 2) {
            if (i == 3) {
                to2Var.b();
                return;
            }
            return;
        }
        if (i != 2) {
            z = false;
        }
        to2Var.a(z);
    }

    @Override
    public final void n(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                gw1 gw1Var = ((vr1) obj).b.b;
                gw1Var.Ea(gw1Var.s4, true);
                return;
            case 9:
                gw1 gw1Var2 = ((eu1) obj).i1;
                if (z) {
                    gw1Var2.h6();
                    UndoView undoView = gw1Var2.N3;
                    if (undoView != null) {
                        undoView.j(76, 0L, null);
                        return;
                    }
                    return;
                }
                return;
            default:
                ji2 ji2Var = ((bi2) obj).i1;
                if (z && ji2.d0(ji2Var) != null) {
                    e eVar = (e) ji2.f0(ji2Var).getFragmentStack().get(ji2.e0(ji2Var).getFragmentStack().size() - 2);
                    if (eVar instanceof fb2) {
                        eVar.removeSelfFromStack();
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", ji2Var.N);
                        fb2 fb2Var = new fb2(bundle);
                        fb2Var.r0(ji2Var.r);
                        ((ActionBarLayout) ji2.h0(ji2Var)).b(ji2.g0(ji2Var).getFragmentStack().size() - 1, fb2Var);
                        ji2Var.finishFragment();
                        fb2Var.c.j(76, 0L, null);
                        return;
                    }
                    ji2Var.finishFragment();
                    return;
                }
                return;
        }
    }

    @Override
    public final void o(de deVar, int i) {
        int i2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                ((sj1) obj).h0(deVar);
                return;
            case 5:
                ((on1) obj).run();
                return;
            case 7:
                gw1 gw1Var = ((wr1) obj).b;
                gw1Var.finishFragment();
                gw1Var.getNotificationCenter().k(130, gw1Var.e4);
                return;
            case 11:
                gw1 gw1Var2 = ((ku1) obj).a.R;
                i2 = ((e) gw1Var2).currentAccount;
                hh2.e(i2).a(gw1Var2.l6, true, true);
                return;
            case 12:
                ((xz1) obj).a.V0.p();
                return;
            case 14:
                ((kz1) obj).run();
                oj7.e1().edit().putBoolean("trimvoicehint", false).apply();
                return;
            case 18:
                ((c82) obj).a.Q.p();
                return;
            case 21:
                ((lb2) obj).b.f0();
                return;
            case 22:
                pc2 pc2Var = (pc2) obj;
                boolean z = pc2Var.s;
                if (!z || pc2Var.h.linked_chat_id != 0) {
                    de[] deVarArr = {new de(3, null, pc2Var.getParentActivity())};
                    TLRPC.TL_channels_setDiscussionGroup tL_channels_setDiscussionGroup = new TLRPC.TL_channels_setDiscussionGroup();
                    if (z) {
                        tL_channels_setDiscussionGroup.broadcast = oj7.i1(pc2Var.f);
                        tL_channels_setDiscussionGroup.group = new TLRPC.TL_inputChannelEmpty();
                    } else {
                        tL_channels_setDiscussionGroup.broadcast = new TLRPC.TL_inputChannelEmpty();
                        tL_channels_setDiscussionGroup.group = oj7.i1(pc2Var.f);
                    }
                    bm.g3(new dc2(pc2Var, deVarArr, pc2Var.getConnectionsManager().sendRequest(tL_channels_setDiscussionGroup, new km(pc2Var, deVarArr, (byte) 21)), (byte) 0), 500L);
                    return;
                }
                return;
            default:
                ((ff) obj).a(1);
                return;
        }
    }

    @Override
    public final void onComplete(Object obj) {
        hh2 hh2Var = (hh2) this.b;
        Pair pair = (Pair) obj;
        if (pair != null) {
            hh2Var.a.put((Long) pair.first, (Bitmap) pair.second);
        }
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        int i;
        int i2;
        wu6 wu6Var;
        w62 w62Var = (w62) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w62Var.e;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        if (w62Var.a != null && !b32Var.W0 && chatAttachAlertPhotoLayout.e0 != null) {
            ChatAttachAlertPhotoLayout.W1 = false;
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
                    int i4 = ChatAttachAlertPhotoLayout.a2;
                    ChatAttachAlertPhotoLayout.a2 = i4 - 1;
                    wu6Var = new wu6(i4, w62Var.a.getAbsolutePath(), 0, true, i3, i2);
                    wu6Var.E = (int) (((float) j) / 1000.0f);
                    wu6Var.c = str;
                    if (b32Var.Z1 != 0) {
                        nu6 nu6Var = new nu6();
                        wu6Var.A = nu6Var;
                        nu6Var.l = true;
                        nu6Var.u = false;
                        nu6Var.v = 1.0f;
                    }
                    chatAttachAlertPhotoLayout.J0(wu6Var, false, false);
                }
            } catch (Exception unused2) {
                i = 0;
            }
            int i32 = i;
            int i42 = ChatAttachAlertPhotoLayout.a2;
            ChatAttachAlertPhotoLayout.a2 = i42 - 1;
            wu6Var = new wu6(i42, w62Var.a.getAbsolutePath(), 0, true, i32, i2);
            wu6Var.E = (int) (((float) j) / 1000.0f);
            wu6Var.c = str;
            if (b32Var.Z1 != 0 && chatAttachAlertPhotoLayout.e0.isFrontface()) {
                nu6 nu6Var2 = new nu6();
                wu6Var.A = nu6Var2;
                nu6Var2.l = true;
                nu6Var2.u = false;
                nu6Var2.v = 1.0f;
            }
            chatAttachAlertPhotoLayout.J0(wu6Var, false, false);
        }
    }

    @Override
    public final boolean run() {
        TLRPC.Message message;
        sj5 sj5Var;
        yd2 yd2Var = (yd2) this.b;
        db7 db7Var = yd2Var.T5;
        if (db7Var != null && (message = db7Var.k) != null) {
            if (db7Var.D != 29 || ((sj5Var = yd2Var.a6) != null && sj5Var.i)) {
                if ((message.noforwards && !db7.e3(message)) || yd2Var.T5.U4() || yd2Var.T5.z2()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean w(long j, int i, int i2, int i3, pmb pmbVar) {
        w92 w92Var = (w92) ((v92) this.b).T;
        ImageReceiver imageReceiver = w92Var.a;
        pmbVar.c = imageReceiver;
        pmbVar.l = imageReceiver;
        v92 v92Var = w92Var.H;
        pmbVar.m = v92Var;
        boolean z = v92Var.w;
        w92 w92Var2 = w92Var.L.e;
        pmbVar.a = w92Var2;
        pmbVar.k = w92Var2.getAlpha();
        pmbVar.h = 0.0f;
        pmbVar.i = bm.q.y;
        pmbVar.g = (View) w92Var.getParent();
        return true;
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public ff1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void i(boolean z) {
    }

    @Override
    public final void onError(Throwable th) {
    }
}
