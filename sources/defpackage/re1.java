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
public final class re1 implements sb3, md, oic, ir5, a36, v89, gj7, zq0, au5, cc9, CameraController.VideoTakeCallback, bd8, t22, dib, cn4, ResultCallback, rw3, m7 {
    public final byte a;
    public final Object b;

    public re1(or1 or1Var, boolean z) {
        this.a = (byte) 9;
        this.b = or1Var;
    }

    @Override
    public final void C(long j, int i, wa8 wa8Var) {
        wa8Var.run();
    }

    @Override
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        l79 y;
        bm1 bm1Var;
        em1 em1Var = (em1) this.b;
        if (z && (y = em1Var.J.y()) != null) {
            t87 t87Var = em1Var.Q0;
            if (t87Var != null && !t87Var.o1) {
                t87Var.o1 = true;
                y.I(0, false, false);
                ol.d3(new am1(y, (byte) 0));
                if (t87Var.n1 || em1Var.M1) {
                    t87Var.n1 = false;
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
                y.I(y.e[0] - 1, false, false);
            }
        }
    }

    @Override
    public final boolean a(co4 co4Var, int i, Bundle bundle) {
        yz1 yz1Var = (yz1) this.b;
        ChatActivityEnterView chatActivityEnterView = yz1Var.g2;
        if (chatActivityEnterView.U7) {
            return true;
        }
        int i2 = a21.a;
        if (Build.VERSION.SDK_INT >= 25 && (i & 1) != 0) {
            try {
                ((cu5) co4Var.b).h();
            } catch (Exception unused) {
                return false;
            }
        }
        cu5 cu5Var = (cu5) co4Var.b;
        if (!cu5Var.getDescription().hasMimeType("image/gif") && !dda.w0(cu5Var.f(), null)) {
            yz1Var.K(cu5Var.f(), cu5Var.getDescription().getMimeType(0));
            return true;
        } else if (chatActivityEnterView.c()) {
            qj.I(chatActivityEnterView.D3, chatActivityEnterView.E3.a(), new f11(yz1Var, co4Var, (byte) 23), chatActivityEnterView.K4);
            return true;
        } else {
            yz1Var.M(co4Var, true, 0, 0);
            return true;
        }
    }

    @Override
    public final void b(tb3 tb3Var) {
        cf1 cf1Var = (cf1) tb3Var;
        cf1Var.clear();
        ((df1) this.b).b.add(cf1Var);
    }

    @Override
    public final boolean c(int i, View view) {
        Object O;
        c52 c52Var = (c52) this.b;
        sc9 adapter = c52Var.K.getAdapter();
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
    public final void d(ArrayList arrayList) {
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
        dk1 dk1Var = (dk1) this.b;
        cec cecVar = (cec) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        fk1 fk1Var = dk1Var.f;
        Object obj3 = cecVar.H;
        if (obj3 instanceof TL_stars.StarsTransaction) {
            f5b.l1(dk1Var.getContext(), true, fk1Var.e, dk1Var.c, (TL_stars.StarsTransaction) cecVar.H, dk1Var.b);
        } else if (obj3 instanceof TL_stats.BroadcastRevenueTransaction) {
            jk1.N(dk1Var.getContext(), dk1Var.c, (TL_stats.BroadcastRevenueTransaction) cecVar.H, fk1Var.e, dk1Var.b);
        }
    }

    public final se1 g(o17 o17Var) {
        InputStream inputStream;
        te1 te1Var = (te1) this.b;
        URL url = (URL) o17Var.b;
        String c = lze.c("CctTransportBackend");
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
        String str = (String) o17Var.d;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                co4 co4Var = te1Var.a;
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                r06 r06Var = (r06) co4Var.b;
                x06 x06Var = new x06(bufferedWriter, r06Var.a, r06Var.b, r06Var.c, r06Var.d);
                x06Var.h((v80) o17Var.c);
                x06Var.j();
                x06Var.b.flush();
                gZIPOutputStream.close();
                if (outputStream != null) {
                    outputStream.close();
                }
                int responseCode = httpURLConnection.getResponseCode();
                Integer valueOf = Integer.valueOf(responseCode);
                String c2 = lze.c("CctTransportBackend");
                if (Log.isLoggable(c2, 4)) {
                    Log.i(c2, String.format("Status Code: %d", valueOf));
                }
                lze.a(httpURLConnection.getHeaderField("Content-Type"), "CctTransportBackend", "Content-Type: %s");
                lze.a(httpURLConnection.getHeaderField("Content-Encoding"), "CctTransportBackend", "Content-Encoding: %s");
                if (responseCode != 302 && responseCode != 301 && responseCode != 307) {
                    if (responseCode != 200) {
                        return new se1(responseCode, null, 0L);
                    }
                    InputStream inputStream2 = httpURLConnection.getInputStream();
                    try {
                        if ("gzip".equals(httpURLConnection.getHeaderField("Content-Encoding"))) {
                            inputStream = new GZIPInputStream(inputStream2);
                        } else {
                            inputStream = inputStream2;
                        }
                        se1 se1Var = new se1(responseCode, null, bb0.a(new BufferedReader(new InputStreamReader(inputStream))).a);
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (inputStream2 != null) {
                            inputStream2.close();
                        }
                        return se1Var;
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
                return new se1(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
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
            lze.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new se1(500, null, 0L);
        } catch (UnknownHostException e2) {
            e = e2;
            lze.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new se1(500, null, 0L);
        } catch (IOException e3) {
            e = e3;
            lze.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new se1(400, null, 0L);
        } catch (r54 e4) {
            e = e4;
            lze.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new se1(400, null, 0L);
        }
    }

    @Override
    public final float get() {
        return ((o22) this.b).getBottom();
    }

    public final void h(String str) {
        bw1 bw1Var = ((ku1) this.b).R;
        if (str.startsWith("@")) {
            bw1Var.getMessagesController().G3(str.substring(1), bw1Var, 0, null);
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            if (str.startsWith("/")) {
                bw1Var.a0.L1(null, str, false, false);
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
    public final void i(boolean z) {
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
    public final void k(int i) {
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
    public final void l(Exception exc) {
        ((br0) this.b).setClickable(false);
    }

    @Override
    public final boolean m(long j, int i, int i2, int i3, eib eibVar) {
        p92 p92Var = (p92) ((o92) this.b).T;
        ImageReceiver imageReceiver = p92Var.a;
        eibVar.c = imageReceiver;
        eibVar.l = imageReceiver;
        o92 o92Var = p92Var.H;
        eibVar.m = o92Var;
        boolean z = o92Var.w;
        p92 p92Var2 = p92Var.L.e;
        eibVar.a = p92Var2;
        eibVar.k = p92Var2.getAlpha();
        eibVar.h = 0.0f;
        eibVar.i = ol.q.y;
        eibVar.g = (View) p92Var.getParent();
        return true;
    }

    @Override
    public final void n(pd pdVar, int i) {
        int i2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                ((hj1) obj).i0(pdVar);
                return;
            case 6:
                ((in1) obj).run();
                return;
            case 8:
                bw1 bw1Var = ((pr1) obj).b;
                bw1Var.finishFragment();
                bw1Var.getNotificationCenter().k(128, bw1Var.e4);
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
                zg7.e1().edit().putBoolean("trimvoicehint", false).apply();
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
                    pd[] pdVarArr = {new pd(3, null, cc2Var.getParentActivity())};
                    TLRPC.TL_channels_setDiscussionGroup tL_channels_setDiscussionGroup = new TLRPC.TL_channels_setDiscussionGroup();
                    if (z) {
                        tL_channels_setDiscussionGroup.broadcast = zg7.i1(cc2Var.f);
                        tL_channels_setDiscussionGroup.group = new TLRPC.TL_inputChannelEmpty();
                    } else {
                        tL_channels_setDiscussionGroup.broadcast = new TLRPC.TL_inputChannelEmpty();
                        tL_channels_setDiscussionGroup.group = zg7.i1(cc2Var.f);
                    }
                    ol.e3(new qb2(cc2Var, pdVarArr, cc2Var.getConnectionsManager().sendRequest(tL_channels_setDiscussionGroup, new xl(cc2Var, pdVarArr, (byte) 21)), (byte) 0), 500L);
                    return;
                }
                return;
            default:
                ((se) obj).a(1);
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
        ls6 ls6Var;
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
                    ls6Var = new ls6(i4, q62Var.a.getAbsolutePath(), 0, true, i3, i2);
                    ls6Var.E = (int) (((float) j) / 1000.0f);
                    ls6Var.c = str;
                    if (w22Var.Z1 != 0) {
                        ds6 ds6Var = new ds6();
                        ls6Var.A = ds6Var;
                        ds6Var.l = true;
                        ds6Var.u = false;
                        ds6Var.v = 1.0f;
                    }
                    chatAttachAlertPhotoLayout.C0(ls6Var, false, false);
                }
            } catch (Exception unused2) {
                i = 0;
            }
            int i32 = i;
            int i42 = ChatAttachAlertPhotoLayout.N1;
            ChatAttachAlertPhotoLayout.N1 = i42 - 1;
            ls6Var = new ls6(i42, q62Var.a.getAbsolutePath(), 0, true, i32, i2);
            ls6Var.E = (int) (((float) j) / 1000.0f);
            ls6Var.c = str;
            if (w22Var.Z1 != 0 && chatAttachAlertPhotoLayout.e0.isFrontface()) {
                ds6 ds6Var2 = new ds6();
                ls6Var.A = ds6Var2;
                ds6Var2.l = true;
                ds6Var2.u = false;
                ds6Var2.v = 1.0f;
            }
            chatAttachAlertPhotoLayout.C0(ls6Var, false, false);
        }
    }

    @Override
    public final boolean run() {
        TLRPC.Message message;
        bh5 bh5Var;
        ld2 ld2Var = (ld2) this.b;
        t87 t87Var = ld2Var.T5;
        if (t87Var != null && (message = t87Var.k) != null) {
            if (t87Var.D != 29 || ((bh5Var = ld2Var.a6) != null && bh5Var.i)) {
                if ((message.noforwards && !t87.c3(message)) || ld2Var.T5.R4() || ld2Var.T5.y2()) {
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

    public re1(Object obj, byte b) {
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
