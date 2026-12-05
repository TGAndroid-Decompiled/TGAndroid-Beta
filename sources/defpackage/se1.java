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
public final class se1 implements sb3, nd, dkc, qr5, k36, da9, rj7, ar0, iu5, jd9, CameraController.VideoTakeCallback, je8, t22, qjb, mn4, ResultCallback, tw3, n7 {
    public final byte a;
    public final Object b;

    public se1(or1 or1Var, boolean z) {
        this.a = (byte) 9;
        this.b = or1Var;
    }

    @Override
    public final void B(long j, int i, gc8 gc8Var) {
        gc8Var.run();
    }

    @Override
    public final void a(tb3 tb3Var) {
        df1 df1Var = (df1) tb3Var;
        df1Var.clear();
        ((ef1) this.b).b.add(df1Var);
    }

    @Override
    public final void b(ArrayList arrayList) {
        kq1 kq1Var = (kq1) this.b;
        bw1 bw1Var = kq1Var.p;
        if (bw1Var.getParentActivity() != null && bw1Var.getParentActivity() != null) {
            jq1 jq1Var = new jq1(kq1Var, bw1Var, bw1Var.getParentActivity(), bw1Var.Da, arrayList);
            boolean X7 = bw1Var.X7();
            jq1Var.g0 = X7;
            jq1Var.h = X7;
            jq1Var.n0 = false;
            bw1Var.M5(false);
            bw1Var.showDialog(jq1Var);
        }
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        u89 y;
        bm1 bm1Var;
        em1 em1Var = (em1) this.b;
        if (z && (y = em1Var.J.y()) != null) {
            e97 e97Var = em1Var.Q0;
            if (e97Var != null && !e97Var.o1) {
                e97Var.o1 = true;
                y.J(0, false, false);
                pl.e3(new am1(y, (byte) 0));
                if (e97Var.n1 || em1Var.M1) {
                    e97Var.n1 = false;
                    em1Var.M1 = false;
                    try {
                        em1Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    if (em1Var.getContext() instanceof LaunchActivity) {
                        ((LaunchActivity) em1Var.getContext()).w0.c(false);
                    }
                    TLRPC.VideoSize videoSize = em1Var.J1;
                    if (videoSize != null && (bm1Var = em1Var.g1) != null) {
                        bm1Var.q(em1Var, em1Var.I1, videoSize);
                    }
                }
            } else if (y.b0 < 1) {
                y.stop();
                y.J(y.e[0] - 1, false, false);
            }
        }
    }

    @Override
    public final boolean c(int i, View view) {
        Object O;
        c52 c52Var = (c52) this.b;
        yd9 adapter = c52Var.K.getAdapter();
        u42 u42Var = c52Var.M;
        if (adapter == u42Var) {
            O = u42Var.E(i);
        } else {
            b52 b52Var = c52Var.P;
            O = b52Var.O(b52Var.S(i), b52Var.Q(i));
        }
        return c52Var.h0(view, O);
    }

    @Override
    public final boolean d(yi4 yi4Var, int i, Bundle bundle) {
        yz1 yz1Var = (yz1) this.b;
        ChatActivityEnterView chatActivityEnterView = yz1Var.g2;
        if (chatActivityEnterView.U7) {
            return true;
        }
        int i2 = b21.a;
        if (Build.VERSION.SDK_INT >= 25 && (i & 1) != 0) {
            try {
                ((ku5) yi4Var.b).g();
            } catch (Exception unused) {
                return false;
            }
        }
        ku5 ku5Var = (ku5) yi4Var.b;
        if (!ku5Var.getDescription().hasMimeType("image/gif") && !kea.w0(ku5Var.e(), null)) {
            yz1Var.K(ku5Var.e(), ku5Var.getDescription().getMimeType(0));
            return true;
        } else if (chatActivityEnterView.c()) {
            rj.I(chatActivityEnterView.D3, chatActivityEnterView.E3.a(), new g11(yz1Var, yi4Var, (byte) 23), chatActivityEnterView.K4);
            return true;
        } else {
            yz1Var.M(yi4Var, true, 0, 0);
            return true;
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

    public final te1 f(z17 z17Var) {
        InputStream inputStream;
        ue1 ue1Var = (ue1) this.b;
        URL url = (URL) z17Var.b;
        String c = b1f.c("CctTransportBackend");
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
        String str = (String) z17Var.d;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                yi4 yi4Var = ue1Var.a;
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                b16 b16Var = (b16) yi4Var.b;
                h16 h16Var = new h16(bufferedWriter, b16Var.a, b16Var.b, b16Var.c, b16Var.d);
                h16Var.h((w80) z17Var.c);
                h16Var.j();
                h16Var.b.flush();
                gZIPOutputStream.close();
                if (outputStream != null) {
                    outputStream.close();
                }
                int responseCode = httpURLConnection.getResponseCode();
                Integer valueOf = Integer.valueOf(responseCode);
                String c2 = b1f.c("CctTransportBackend");
                if (Log.isLoggable(c2, 4)) {
                    Log.i(c2, String.format("Status Code: %d", valueOf));
                }
                b1f.a(httpURLConnection.getHeaderField("Content-Type"), "CctTransportBackend", "Content-Type: %s");
                b1f.a(httpURLConnection.getHeaderField("Content-Encoding"), "CctTransportBackend", "Content-Encoding: %s");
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
            b1f.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new te1(500, null, 0L);
        } catch (UnknownHostException e2) {
            e = e2;
            b1f.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new te1(500, null, 0L);
        } catch (IOException e3) {
            e = e3;
            b1f.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new te1(400, null, 0L);
        } catch (s54 e4) {
            e = e4;
            b1f.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new te1(400, null, 0L);
        }
    }

    @Override
    public final void g(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                bw1 bw1Var = ((or1) obj).b.b;
                bw1Var.Ha(bw1Var.s4, true);
                return;
            case 10:
                bw1 bw1Var2 = ((yt1) obj).i1;
                if (z) {
                    bw1Var2.i6();
                    UndoView undoView = bw1Var2.N3;
                    if (undoView != null) {
                        undoView.j(76, 0L, null);
                        return;
                    }
                    return;
                }
                return;
            default:
                rh2 rh2Var = ((jh2) obj).i1;
                if (z && rh2.c0(rh2Var) != null) {
                    e eVar = (e) rh2.e0(rh2Var).getFragmentStack().get(rh2.d0(rh2Var).getFragmentStack().size() - 2);
                    if (eVar instanceof ua2) {
                        eVar.removeSelfFromStack();
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", rh2Var.N);
                        ua2 ua2Var = new ua2(bundle);
                        ua2Var.q0(rh2Var.r);
                        ((ActionBarLayout) rh2.g0(rh2Var)).b(rh2.f0(rh2Var).getFragmentStack().size() - 1, ua2Var);
                        rh2Var.finishFragment();
                        ua2Var.c.j(76, 0L, null);
                        return;
                    }
                    rh2Var.finishFragment();
                    return;
                }
                return;
        }
    }

    @Override
    public final float get() {
        return ((o22) this.b).getBottom();
    }

    @Override
    public final void h(int i) {
        yn2 yn2Var = ((p) this.b).a;
        boolean z = true;
        if (i != 1 && i != 2) {
            if (i == 3) {
                yn2Var.b();
                return;
            }
            return;
        }
        if (i != 2) {
            z = false;
        }
        yn2Var.a(z);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        dk1 dk1Var = (dk1) this.b;
        rfc rfcVar = (rfc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        fk1 fk1Var = dk1Var.f;
        Object obj3 = rfcVar.H;
        if (obj3 instanceof TL_stars.StarsTransaction) {
            t6b.l1(dk1Var.getContext(), true, fk1Var.e, dk1Var.c, (TL_stars.StarsTransaction) rfcVar.H, dk1Var.b);
        } else if (obj3 instanceof TL_stats.BroadcastRevenueTransaction) {
            jk1.N(dk1Var.getContext(), dk1Var.c, (TL_stats.BroadcastRevenueTransaction) rfcVar.H, fk1Var.e, dk1Var.b);
        }
    }

    public final void k(String str) {
        bw1 bw1Var = ((ku1) this.b).R;
        if (str.startsWith("@")) {
            bw1Var.getMessagesController().I3(str.substring(1), bw1Var, 0, null);
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            if (str.startsWith("/")) {
                bw1Var.a0.K1(null, str, false, false);
                if (bw1Var.a0.getFieldText() == null) {
                    bw1Var.D7(false);
                    return;
                }
                return;
            }
            bw1Var.Oa(0, str, null, null, false);
        } else {
            rl3 rl3Var = new rl3(null);
            rl3Var.p2 = str;
            bw1Var.presentFragment(rl3Var);
        }
    }

    @Override
    public final void l(Exception exc) {
        ((cr0) this.b).setClickable(false);
    }

    @Override
    public final boolean m(long j, int i, int i2, int i3, rjb rjbVar) {
        p92 p92Var = (p92) ((o92) this.b).T;
        ImageReceiver imageReceiver = p92Var.a;
        rjbVar.c = imageReceiver;
        rjbVar.l = imageReceiver;
        o92 o92Var = p92Var.H;
        rjbVar.m = o92Var;
        boolean z = o92Var.w;
        p92 p92Var2 = p92Var.L.e;
        rjbVar.a = p92Var2;
        rjbVar.k = p92Var2.getAlpha();
        rjbVar.h = 0.0f;
        rjbVar.i = pl.q.y;
        rjbVar.g = (View) p92Var.getParent();
        return true;
    }

    @Override
    public final void n(qd qdVar, int i) {
        int i2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                ((hj1) obj).i0(qdVar);
                return;
            case 6:
                ((hn1) obj).run();
                return;
            case 8:
                bw1 bw1Var = ((pr1) obj).b;
                bw1Var.finishFragment();
                bw1Var.getNotificationCenter().k(130, bw1Var.e4);
                return;
            case 12:
                bw1 bw1Var2 = ((fu1) obj).a.R;
                i2 = ((e) bw1Var2).currentAccount;
                qg2.e(i2).a(bw1Var2.l6, true, true);
                return;
            case 13:
                ((sz1) obj).a.V0.p();
                return;
            case 15:
                ((fz1) obj).run();
                kh7.e1().edit().putBoolean("trimvoicehint", false).apply();
                return;
            case 19:
                ((w72) obj).a.Q.p();
                return;
            case 22:
                ((ab2) obj).b.e0();
                return;
            case 23:
                cc2 cc2Var = (cc2) obj;
                boolean z = cc2Var.s;
                if (!z || cc2Var.h.linked_chat_id != 0) {
                    qd[] qdVarArr = {new qd(3, null, cc2Var.getParentActivity())};
                    TLRPC.TL_channels_setDiscussionGroup tL_channels_setDiscussionGroup = new TLRPC.TL_channels_setDiscussionGroup();
                    if (z) {
                        tL_channels_setDiscussionGroup.broadcast = kh7.i1(cc2Var.f);
                        tL_channels_setDiscussionGroup.group = new TLRPC.TL_inputChannelEmpty();
                    } else {
                        tL_channels_setDiscussionGroup.broadcast = new TLRPC.TL_inputChannelEmpty();
                        tL_channels_setDiscussionGroup.group = kh7.i1(cc2Var.f);
                    }
                    pl.f3(new qb2(cc2Var, qdVarArr, cc2Var.getConnectionsManager().sendRequest(tL_channels_setDiscussionGroup, new yl(cc2Var, qdVarArr, (byte) 21)), (byte) 0), 500L);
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
        qg2 qg2Var = (qg2) this.b;
        Pair pair = (Pair) obj;
        if (pair != null) {
            qg2Var.a.put((Long) pair.first, (Bitmap) pair.second);
        }
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        int i;
        int i2;
        ws6 ws6Var;
        q62 q62Var = (q62) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = q62Var.e;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        if (q62Var.a != null && !w22Var.W0 && chatAttachAlertPhotoLayout.e0 != null) {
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
                    ws6Var = new ws6(i4, q62Var.a.getAbsolutePath(), 0, true, i3, i2);
                    ws6Var.E = (int) (((float) j) / 1000.0f);
                    ws6Var.c = str;
                    if (w22Var.Z1 != 0) {
                        os6 os6Var = new os6();
                        ws6Var.A = os6Var;
                        os6Var.l = true;
                        os6Var.u = false;
                        os6Var.v = 1.0f;
                    }
                    chatAttachAlertPhotoLayout.C0(ws6Var, false, false);
                }
            } catch (Exception unused2) {
                i = 0;
            }
            int i32 = i;
            int i42 = ChatAttachAlertPhotoLayout.N1;
            ChatAttachAlertPhotoLayout.N1 = i42 - 1;
            ws6Var = new ws6(i42, q62Var.a.getAbsolutePath(), 0, true, i32, i2);
            ws6Var.E = (int) (((float) j) / 1000.0f);
            ws6Var.c = str;
            if (w22Var.Z1 != 0 && chatAttachAlertPhotoLayout.e0.isFrontface()) {
                os6 os6Var2 = new os6();
                ws6Var.A = os6Var2;
                os6Var2.l = true;
                os6Var2.u = false;
                os6Var2.v = 1.0f;
            }
            chatAttachAlertPhotoLayout.C0(ws6Var, false, false);
        }
    }

    @Override
    public final boolean run() {
        TLRPC.Message message;
        jh5 jh5Var;
        ld2 ld2Var = (ld2) this.b;
        e97 e97Var = ld2Var.T5;
        if (e97Var != null && (message = e97Var.k) != null) {
            if (e97Var.D != 29 || ((jh5Var = ld2Var.a6) != null && jh5Var.i)) {
                if ((message.noforwards && !e97.d3(message)) || ld2Var.T5.S4() || ld2Var.T5.z2()) {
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
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override
    public final void i(boolean z) {
    }

    @Override
    public final void onError(Throwable th) {
    }

    @Override
    public final void z0(int i, Drawable drawable) {
    }
}
