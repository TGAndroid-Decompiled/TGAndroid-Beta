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
public final class se1 implements tb3, nd, oic, jr5, b36, v89, gj7, ar0, bu5, cc9, CameraController.VideoTakeCallback, bd8, u22, dib, cn4, ResultCallback, sw3, m7 {
    public final byte a;
    public final Object b;

    public se1(pr1 pr1Var, boolean z) {
        this.a = (byte) 9;
        this.b = pr1Var;
    }

    @Override
    public final void C(long j, int i, wa8 wa8Var) {
        wa8Var.run();
    }

    @Override
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        l79 y;
        cm1 cm1Var;
        fm1 fm1Var = (fm1) this.b;
        if (z && (y = fm1Var.J.y()) != null) {
            u87 u87Var = fm1Var.Q0;
            if (u87Var != null && !u87Var.o1) {
                u87Var.o1 = true;
                y.J(0, false, false);
                pl.e3(new bm1(y, (byte) 0));
                if (u87Var.n1 || fm1Var.M1) {
                    u87Var.n1 = false;
                    fm1Var.M1 = false;
                    try {
                        fm1Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    if (fm1Var.getContext() instanceof LaunchActivity) {
                        ((LaunchActivity) fm1Var.getContext()).w0.c(false);
                    }
                    TLRPC.VideoSize videoSize = fm1Var.J1;
                    if (videoSize != null && (cm1Var = fm1Var.g1) != null) {
                        cm1Var.q(fm1Var, fm1Var.I1, videoSize);
                    }
                }
            } else if (y.b0 < 1) {
                y.stop();
                y.J(y.e[0] - 1, false, false);
            }
        }
    }

    @Override
    public final boolean a(do4 do4Var, int i, Bundle bundle) {
        zz1 zz1Var = (zz1) this.b;
        ChatActivityEnterView chatActivityEnterView = zz1Var.g2;
        if (chatActivityEnterView.U7) {
            return true;
        }
        int i2 = b21.a;
        if (Build.VERSION.SDK_INT >= 25 && (i & 1) != 0) {
            try {
                ((du5) do4Var.b).h();
            } catch (Exception unused) {
                return false;
            }
        }
        du5 du5Var = (du5) do4Var.b;
        if (!du5Var.getDescription().hasMimeType("image/gif") && !dda.w0(du5Var.f(), null)) {
            zz1Var.K(du5Var.f(), du5Var.getDescription().getMimeType(0));
            return true;
        } else if (chatActivityEnterView.c()) {
            rj.I(chatActivityEnterView.D3, chatActivityEnterView.E3.a(), new g11(zz1Var, do4Var, (byte) 23), chatActivityEnterView.K4);
            return true;
        } else {
            zz1Var.M(do4Var, true, 0, 0);
            return true;
        }
    }

    @Override
    public final void b(ub3 ub3Var) {
        df1 df1Var = (df1) ub3Var;
        df1Var.clear();
        ((ef1) this.b).b.add(df1Var);
    }

    @Override
    public final boolean c(int i, View view) {
        Object O;
        d52 d52Var = (d52) this.b;
        sc9 adapter = d52Var.K.getAdapter();
        v42 v42Var = d52Var.M;
        if (adapter == v42Var) {
            O = v42Var.E(i);
        } else {
            c52 c52Var = d52Var.P;
            O = c52Var.O(c52Var.S(i), c52Var.Q(i));
        }
        return d52Var.h0(view, O);
    }

    @Override
    public final void d(ArrayList arrayList) {
        lq1 lq1Var = (lq1) this.b;
        cw1 cw1Var = lq1Var.p;
        if (cw1Var.getParentActivity() != null && cw1Var.getParentActivity() != null) {
            kq1 kq1Var = new kq1(lq1Var, cw1Var, cw1Var.getParentActivity(), cw1Var.Da, arrayList);
            boolean X7 = cw1Var.X7();
            kq1Var.g0 = X7;
            kq1Var.h = X7;
            kq1Var.n0 = false;
            cw1Var.M5(false);
            cw1Var.showDialog(kq1Var);
        }
    }

    @Override
    public final void e() {
        ChatsWidgetConfigActivity chatsWidgetConfigActivity = (ChatsWidgetConfigActivity) this.b;
        int i = ChatsWidgetConfigActivity.G;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", chatsWidgetConfigActivity.F);
        chatsWidgetConfigActivity.setResult(-1, intent);
        chatsWidgetConfigActivity.finish();
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ek1 ek1Var = (ek1) this.b;
        cec cecVar = (cec) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        gk1 gk1Var = ek1Var.f;
        Object obj3 = cecVar.H;
        if (obj3 instanceof TL_stars.StarsTransaction) {
            f5b.l1(ek1Var.getContext(), true, gk1Var.e, ek1Var.c, (TL_stars.StarsTransaction) cecVar.H, ek1Var.b);
        } else if (obj3 instanceof TL_stats.BroadcastRevenueTransaction) {
            kk1.N(ek1Var.getContext(), ek1Var.c, (TL_stats.BroadcastRevenueTransaction) cecVar.H, gk1Var.e, ek1Var.b);
        }
    }

    public final te1 g(p17 p17Var) {
        InputStream inputStream;
        ue1 ue1Var = (ue1) this.b;
        URL url = (URL) p17Var.b;
        String c = kze.c("CctTransportBackend");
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
        String str = (String) p17Var.d;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                do4 do4Var = ue1Var.a;
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                s06 s06Var = (s06) do4Var.b;
                y06 y06Var = new y06(bufferedWriter, s06Var.a, s06Var.b, s06Var.c, s06Var.d);
                y06Var.h((w80) p17Var.c);
                y06Var.j();
                y06Var.b.flush();
                gZIPOutputStream.close();
                if (outputStream != null) {
                    outputStream.close();
                }
                int responseCode = httpURLConnection.getResponseCode();
                Integer valueOf = Integer.valueOf(responseCode);
                String c2 = kze.c("CctTransportBackend");
                if (Log.isLoggable(c2, 4)) {
                    Log.i(c2, String.format("Status Code: %d", valueOf));
                }
                kze.a(httpURLConnection.getHeaderField("Content-Type"), "CctTransportBackend", "Content-Type: %s");
                kze.a(httpURLConnection.getHeaderField("Content-Encoding"), "CctTransportBackend", "Content-Encoding: %s");
                if (responseCode != 302 && responseCode != 301 && responseCode != 307) {
                    if (responseCode != 200) {
                        return new te1(responseCode, null, 0L);
                    }
                    InputStream inputStream2 = httpURLConnection.getInputStream();
                    try {
                        if ("gzip".equals(httpURLConnection.getHeaderField("Content-Encoding"))) {
                            inputStream = new GZIPInputStream(inputStream2);
                        } else {
                            inputStream = inputStream2;
                        }
                        te1 te1Var = new te1(responseCode, null, cb0.a(new BufferedReader(new InputStreamReader(inputStream))).a);
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (inputStream2 != null) {
                            inputStream2.close();
                        }
                        return te1Var;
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
                return new te1(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
            } catch (Throwable th3) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        } catch (ConnectException e) {
            e = e;
            kze.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new te1(500, null, 0L);
        } catch (UnknownHostException e2) {
            e = e2;
            kze.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new te1(500, null, 0L);
        } catch (IOException e3) {
            e = e3;
            kze.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new te1(400, null, 0L);
        } catch (s54 e4) {
            e = e4;
            kze.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new te1(400, null, 0L);
        }
    }

    @Override
    public final float get() {
        return ((p22) this.b).getBottom();
    }

    public final void h(String str) {
        cw1 cw1Var = ((lu1) this.b).R;
        if (str.startsWith("@")) {
            cw1Var.getMessagesController().I3(str.substring(1), cw1Var, 0, null);
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            if (str.startsWith("/")) {
                cw1Var.a0.K1(null, str, false, false);
                if (cw1Var.a0.getFieldText() == null) {
                    cw1Var.D7(false);
                    return;
                }
                return;
            }
            cw1Var.Oa(0, str, null, null, false);
        } else {
            sl3 sl3Var = new sl3(null);
            sl3Var.p2 = str;
            cw1Var.presentFragment(sl3Var);
        }
    }

    @Override
    public final void i(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                cw1 cw1Var = ((pr1) obj).b.b;
                cw1Var.Ha(cw1Var.s4, true);
                return;
            case 10:
                cw1 cw1Var2 = ((zt1) obj).i1;
                if (z) {
                    cw1Var2.i6();
                    UndoView undoView = cw1Var2.N3;
                    if (undoView != null) {
                        undoView.j(76, 0L, null);
                        return;
                    }
                    return;
                }
                return;
            default:
                sh2 sh2Var = ((kh2) obj).i1;
                if (z && sh2.c0(sh2Var) != null) {
                    e eVar = (e) sh2.e0(sh2Var).getFragmentStack().get(sh2.d0(sh2Var).getFragmentStack().size() - 2);
                    if (eVar instanceof va2) {
                        eVar.removeSelfFromStack();
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", sh2Var.N);
                        va2 va2Var = new va2(bundle);
                        va2Var.q0(sh2Var.r);
                        ((ActionBarLayout) sh2.g0(sh2Var)).b(sh2.f0(sh2Var).getFragmentStack().size() - 1, va2Var);
                        sh2Var.finishFragment();
                        va2Var.c.j(76, 0L, null);
                        return;
                    }
                    sh2Var.finishFragment();
                    return;
                }
                return;
        }
    }

    @Override
    public final void k(int i) {
        zn2 zn2Var = ((p) this.b).a;
        boolean z = true;
        if (i != 1 && i != 2) {
            if (i == 3) {
                zn2Var.b();
                return;
            }
            return;
        }
        if (i != 2) {
            z = false;
        }
        zn2Var.a(z);
    }

    @Override
    public final void l(Exception exc) {
        ((cr0) this.b).setClickable(false);
    }

    @Override
    public final boolean m(long j, int i, int i2, int i3, eib eibVar) {
        q92 q92Var = (q92) ((p92) this.b).T;
        ImageReceiver imageReceiver = q92Var.a;
        eibVar.c = imageReceiver;
        eibVar.l = imageReceiver;
        p92 p92Var = q92Var.H;
        eibVar.m = p92Var;
        boolean z = p92Var.w;
        q92 q92Var2 = q92Var.L.e;
        eibVar.a = q92Var2;
        eibVar.k = q92Var2.getAlpha();
        eibVar.h = 0.0f;
        eibVar.i = pl.q.y;
        eibVar.g = (View) q92Var.getParent();
        return true;
    }

    @Override
    public final void n(qd qdVar, int i) {
        int i2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                ((ij1) obj).i0(qdVar);
                return;
            case 6:
                ((jn1) obj).run();
                return;
            case 8:
                cw1 cw1Var = ((qr1) obj).b;
                cw1Var.finishFragment();
                cw1Var.getNotificationCenter().k(128, cw1Var.e4);
                return;
            case 12:
                cw1 cw1Var2 = ((gu1) obj).a.R;
                i2 = ((e) cw1Var2).currentAccount;
                rg2.e(i2).a(cw1Var2.l6, true, true);
                return;
            case 13:
                ((tz1) obj).a.V0.p();
                return;
            case 15:
                ((gz1) obj).run();
                ah7.e1().edit().putBoolean("trimvoicehint", false).apply();
                return;
            case 19:
                ((x72) obj).a.Q.p();
                return;
            case 22:
                ((bb2) obj).b.e0();
                return;
            case 23:
                dc2 dc2Var = (dc2) obj;
                boolean z = dc2Var.s;
                if (!z || dc2Var.h.linked_chat_id != 0) {
                    qd[] qdVarArr = {new qd(3, null, dc2Var.getParentActivity())};
                    TLRPC.TL_channels_setDiscussionGroup tL_channels_setDiscussionGroup = new TLRPC.TL_channels_setDiscussionGroup();
                    if (z) {
                        tL_channels_setDiscussionGroup.broadcast = ah7.i1(dc2Var.f);
                        tL_channels_setDiscussionGroup.group = new TLRPC.TL_inputChannelEmpty();
                    } else {
                        tL_channels_setDiscussionGroup.broadcast = new TLRPC.TL_inputChannelEmpty();
                        tL_channels_setDiscussionGroup.group = ah7.i1(dc2Var.f);
                    }
                    pl.f3(new rb2(dc2Var, qdVarArr, dc2Var.getConnectionsManager().sendRequest(tL_channels_setDiscussionGroup, new yl(dc2Var, qdVarArr, (byte) 21)), (byte) 0), 500L);
                    return;
                }
                return;
            default:
                ((te) obj).a(1);
                return;
        }
    }

    @Override
    public final void onComplete(Object obj) {
        rg2 rg2Var = (rg2) this.b;
        Pair pair = (Pair) obj;
        if (pair != null) {
            rg2Var.a.put((Long) pair.first, (Bitmap) pair.second);
        }
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        int i;
        int i2;
        ms6 ms6Var;
        r62 r62Var = (r62) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = r62Var.e;
        x22 x22Var = chatAttachAlertPhotoLayout.d;
        if (r62Var.a != null && !x22Var.W0 && chatAttachAlertPhotoLayout.e0 != null) {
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
                    ms6Var = new ms6(i4, r62Var.a.getAbsolutePath(), 0, true, i3, i2);
                    ms6Var.E = (int) (((float) j) / 1000.0f);
                    ms6Var.c = str;
                    if (x22Var.Z1 != 0) {
                        es6 es6Var = new es6();
                        ms6Var.A = es6Var;
                        es6Var.l = true;
                        es6Var.u = false;
                        es6Var.v = 1.0f;
                    }
                    chatAttachAlertPhotoLayout.C0(ms6Var, false, false);
                }
            } catch (Exception unused2) {
                i = 0;
            }
            int i32 = i;
            int i42 = ChatAttachAlertPhotoLayout.N1;
            ChatAttachAlertPhotoLayout.N1 = i42 - 1;
            ms6Var = new ms6(i42, r62Var.a.getAbsolutePath(), 0, true, i32, i2);
            ms6Var.E = (int) (((float) j) / 1000.0f);
            ms6Var.c = str;
            if (x22Var.Z1 != 0 && chatAttachAlertPhotoLayout.e0.isFrontface()) {
                es6 es6Var2 = new es6();
                ms6Var.A = es6Var2;
                es6Var2.l = true;
                es6Var2.u = false;
                es6Var2.v = 1.0f;
            }
            chatAttachAlertPhotoLayout.C0(ms6Var, false, false);
        }
    }

    @Override
    public final boolean run() {
        TLRPC.Message message;
        ch5 ch5Var;
        md2 md2Var = (md2) this.b;
        u87 u87Var = md2Var.T5;
        if (u87Var != null && (message = u87Var.k) != null) {
            if (u87Var.D != 29 || ((ch5Var = md2Var.a6) != null && ch5Var.i)) {
                if ((message.noforwards && !u87.d3(message)) || md2Var.T5.S4() || md2Var.T5.z2()) {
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

    public se1(Object obj, byte b) {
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
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override
    public final void H(int i, Drawable drawable) {
    }
}
