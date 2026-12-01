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
public final class fe1 implements za3, ed, qhc, oq5, g26, c89, ni7, nq0, gt5, jb9, CameraController.VideoTakeCallback, kc8, g22, jhb, jm4, ResultCallback, yv3, m7 {
    public final byte a;
    public final Object b;

    public fe1(br1 br1Var, boolean z) {
        this.a = (byte) 9;
        this.b = br1Var;
    }

    @Override
    public final void C(long j, int i, fa8 fa8Var) {
        fa8Var.run();
    }

    @Override
    public final void a(ab3 ab3Var) {
        qe1 qe1Var = (qe1) ab3Var;
        qe1Var.clear();
        ((re1) this.b).b.add(qe1Var);
    }

    @Override
    public final boolean b(uh4 uh4Var, int i, Bundle bundle) {
        lz1 lz1Var = (lz1) this.b;
        ChatActivityEnterView chatActivityEnterView = lz1Var.g2;
        if (chatActivityEnterView.T7) {
            return true;
        }
        int i2 = o11.a;
        if (Build.VERSION.SDK_INT >= 25 && (i & 1) != 0) {
            try {
                ((it5) uh4Var.b).i();
            } catch (Exception unused) {
                return false;
            }
        }
        it5 it5Var = (it5) uh4Var.b;
        if (!it5Var.getDescription().hasMimeType("image/gif") && !nca.w0(it5Var.g(), null)) {
            lz1Var.J(it5Var.g(), it5Var.getDescription().getMimeType(0));
            return true;
        } else if (chatActivityEnterView.c()) {
            ij.I(chatActivityEnterView.D3, chatActivityEnterView.E3.a(), new t01(lz1Var, uh4Var, (byte) 23), chatActivityEnterView.K4);
            return true;
        } else {
            lz1Var.L(uh4Var, true, 0, 0);
            return true;
        }
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        r69 y;
        ol1 ol1Var;
        rl1 rl1Var = (rl1) this.b;
        if (z && (y = rl1Var.J.y()) != null) {
            a87 a87Var = rl1Var.Q0;
            if (a87Var != null && !a87Var.o1) {
                a87Var.o1 = true;
                y.I(0, false, false);
                gl.d3(new nl1(y, (byte) 0));
                if (a87Var.n1 || rl1Var.M1) {
                    a87Var.n1 = false;
                    rl1Var.M1 = false;
                    try {
                        rl1Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    if (rl1Var.getContext() instanceof LaunchActivity) {
                        ((LaunchActivity) rl1Var.getContext()).w0.c(false);
                    }
                    TLRPC.VideoSize videoSize = rl1Var.J1;
                    if (videoSize != null && (ol1Var = rl1Var.g1) != null) {
                        ol1Var.r(rl1Var, rl1Var.I1, videoSize);
                    }
                }
            } else if (y.b0 < 1) {
                y.stop();
                y.I(y.e[0] - 1, false, false);
            }
        }
    }

    @Override
    public final boolean c(int i, View view) {
        Object O;
        p42 p42Var = (p42) this.b;
        bc9 adapter = p42Var.K.getAdapter();
        h42 h42Var = p42Var.M;
        if (adapter == h42Var) {
            O = h42Var.E(i);
        } else {
            o42 o42Var = p42Var.P;
            O = o42Var.O(o42Var.S(i), o42Var.Q(i));
        }
        return p42Var.h0(view, O);
    }

    @Override
    public final void d(ArrayList arrayList) {
        xp1 xp1Var = (xp1) this.b;
        ov1 ov1Var = xp1Var.p;
        if (ov1Var.getParentActivity() != null && ov1Var.getParentActivity() != null) {
            wp1 wp1Var = new wp1(xp1Var, ov1Var, ov1Var.getParentActivity(), ov1Var.Da, arrayList);
            boolean W7 = ov1Var.W7();
            wp1Var.g0 = W7;
            wp1Var.h = W7;
            wp1Var.n0 = false;
            ov1Var.L5(false);
            ov1Var.showDialog(wp1Var);
        }
    }

    public final ge1 e(v07 v07Var) {
        InputStream inputStream;
        he1 he1Var = (he1) this.b;
        URL url = (URL) v07Var.b;
        String c = mye.c("CctTransportBackend");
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
        String str = (String) v07Var.d;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                uh4 uh4Var = he1Var.a;
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                xz5 xz5Var = (xz5) uh4Var.b;
                d06 d06Var = new d06(bufferedWriter, xz5Var.a, xz5Var.b, xz5Var.c, xz5Var.d);
                d06Var.h((i80) v07Var.c);
                d06Var.j();
                d06Var.b.flush();
                gZIPOutputStream.close();
                if (outputStream != null) {
                    outputStream.close();
                }
                int responseCode = httpURLConnection.getResponseCode();
                Integer valueOf = Integer.valueOf(responseCode);
                String c2 = mye.c("CctTransportBackend");
                if (Log.isLoggable(c2, 4)) {
                    Log.i(c2, String.format("Status Code: %d", valueOf));
                }
                mye.a(httpURLConnection.getHeaderField("Content-Type"), "CctTransportBackend", "Content-Type: %s");
                mye.a(httpURLConnection.getHeaderField("Content-Encoding"), "CctTransportBackend", "Content-Encoding: %s");
                if (responseCode != 302 && responseCode != 301 && responseCode != 307) {
                    if (responseCode != 200) {
                        return new ge1(responseCode, null, 0L);
                    }
                    InputStream inputStream2 = httpURLConnection.getInputStream();
                    try {
                        if ("gzip".equals(httpURLConnection.getHeaderField("Content-Encoding"))) {
                            inputStream = new GZIPInputStream(inputStream2);
                        } else {
                            inputStream = inputStream2;
                        }
                        ge1 ge1Var = new ge1(responseCode, null, oa0.a(new BufferedReader(new InputStreamReader(inputStream))).a);
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (inputStream2 != null) {
                            inputStream2.close();
                        }
                        return ge1Var;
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
                return new ge1(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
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
            mye.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new ge1(500, null, 0L);
        } catch (UnknownHostException e2) {
            e = e2;
            mye.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new ge1(500, null, 0L);
        } catch (IOException e3) {
            e = e3;
            mye.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new ge1(400, null, 0L);
        } catch (x44 e4) {
            e = e4;
            mye.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new ge1(400, null, 0L);
        }
    }

    public final void f(String str) {
        ov1 ov1Var = ((xt1) this.b).R;
        if (str.startsWith("@")) {
            ov1Var.getMessagesController().H3(str.substring(1), ov1Var, 0, null);
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            if (str.startsWith("/")) {
                ov1Var.a0.L1(null, str, false, false);
                if (ov1Var.a0.getFieldText() == null) {
                    ov1Var.C7(false);
                    return;
                }
                return;
            }
            ov1Var.Na(0, str, null, null, false);
        } else {
            yk3 yk3Var = new yk3(null);
            yk3Var.p2 = str;
            ov1Var.presentFragment(yk3Var);
        }
    }

    @Override
    public final float get() {
        return ((b22) this.b).getBottom();
    }

    @Override
    public final void i(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                ov1 ov1Var = ((br1) obj).b.b;
                ov1Var.Ga(ov1Var.s4, true);
                return;
            case 10:
                ov1 ov1Var2 = ((lt1) obj).i1;
                if (z) {
                    ov1Var2.h6();
                    UndoView undoView = ov1Var2.N3;
                    if (undoView != null) {
                        undoView.j(76, 0L, null);
                        return;
                    }
                    return;
                }
                return;
            default:
                eh2 eh2Var = ((wg2) obj).i1;
                if (z && eh2.b0(eh2Var) != null) {
                    e eVar = (e) eh2.d0(eh2Var).getFragmentStack().get(eh2.c0(eh2Var).getFragmentStack().size() - 2);
                    if (eVar instanceof ha2) {
                        eVar.removeSelfFromStack();
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", eh2Var.N);
                        ha2 ha2Var = new ha2(bundle);
                        ha2Var.p0(eh2Var.r);
                        ((ActionBarLayout) eh2.f0(eh2Var)).b(eh2.e0(eh2Var).getFragmentStack().size() - 1, ha2Var);
                        eh2Var.finishFragment();
                        ha2Var.c.j(76, 0L, null);
                        return;
                    }
                    eh2Var.finishFragment();
                    return;
                }
                return;
        }
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        qj1 qj1Var = (qj1) this.b;
        fdc fdcVar = (fdc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        sj1 sj1Var = qj1Var.f;
        Object obj3 = fdcVar.H;
        if (obj3 instanceof TL_stars.StarsTransaction) {
            l4b.k1(qj1Var.getContext(), true, sj1Var.e, qj1Var.c, (TL_stars.StarsTransaction) fdcVar.H, qj1Var.b);
        } else if (obj3 instanceof TL_stats.BroadcastRevenueTransaction) {
            wj1.N(qj1Var.getContext(), qj1Var.c, (TL_stats.BroadcastRevenueTransaction) fdcVar.H, sj1Var.e, qj1Var.b);
        }
    }

    @Override
    public final void l() {
        ChatsWidgetConfigActivity chatsWidgetConfigActivity = (ChatsWidgetConfigActivity) this.b;
        int i = ChatsWidgetConfigActivity.G;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", chatsWidgetConfigActivity.F);
        chatsWidgetConfigActivity.setResult(-1, intent);
        chatsWidgetConfigActivity.finish();
    }

    @Override
    public final void m(int i) {
        kn2 kn2Var = ((p) this.b).a;
        boolean z = true;
        if (i != 1 && i != 2) {
            if (i == 3) {
                kn2Var.b();
                return;
            }
            return;
        }
        if (i != 2) {
            z = false;
        }
        kn2Var.a(z);
    }

    @Override
    public final boolean n(long j, int i, int i2, int i3, khb khbVar) {
        c92 c92Var = (c92) ((b92) this.b).T;
        ImageReceiver imageReceiver = c92Var.a;
        khbVar.c = imageReceiver;
        khbVar.l = imageReceiver;
        b92 b92Var = c92Var.H;
        khbVar.m = b92Var;
        boolean z = b92Var.w;
        c92 c92Var2 = c92Var.L.e;
        khbVar.a = c92Var2;
        khbVar.k = c92Var2.getAlpha();
        khbVar.h = 0.0f;
        khbVar.i = gl.q.y;
        khbVar.g = (View) c92Var.getParent();
        return true;
    }

    @Override
    public final void o(Exception exc) {
        ((pq0) this.b).setClickable(false);
    }

    @Override
    public final void onComplete(Object obj) {
        dg2 dg2Var = (dg2) this.b;
        Pair pair = (Pair) obj;
        if (pair != null) {
            dg2Var.a.put((Long) pair.first, (Bitmap) pair.second);
        }
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        int i;
        int i2;
        sr6 sr6Var;
        d62 d62Var = (d62) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = d62Var.e;
        j22 j22Var = chatAttachAlertPhotoLayout.d;
        if (d62Var.a != null && !j22Var.W0 && chatAttachAlertPhotoLayout.e0 != null) {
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
                    sr6Var = new sr6(i4, d62Var.a.getAbsolutePath(), 0, true, i3, i2);
                    sr6Var.E = (int) (((float) j) / 1000.0f);
                    sr6Var.c = str;
                    if (j22Var.Z1 != 0) {
                        kr6 kr6Var = new kr6();
                        sr6Var.A = kr6Var;
                        kr6Var.l = true;
                        kr6Var.u = false;
                        kr6Var.v = 1.0f;
                    }
                    chatAttachAlertPhotoLayout.C0(sr6Var, false, false);
                }
            } catch (Exception unused2) {
                i = 0;
            }
            int i32 = i;
            int i42 = ChatAttachAlertPhotoLayout.N1;
            ChatAttachAlertPhotoLayout.N1 = i42 - 1;
            sr6Var = new sr6(i42, d62Var.a.getAbsolutePath(), 0, true, i32, i2);
            sr6Var.E = (int) (((float) j) / 1000.0f);
            sr6Var.c = str;
            if (j22Var.Z1 != 0 && chatAttachAlertPhotoLayout.e0.isFrontface()) {
                kr6 kr6Var2 = new kr6();
                sr6Var.A = kr6Var2;
                kr6Var2.l = true;
                kr6Var2.u = false;
                kr6Var2.v = 1.0f;
            }
            chatAttachAlertPhotoLayout.C0(sr6Var, false, false);
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        int i2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                ((ui1) obj).h0(hdVar);
                return;
            case 6:
                ((vm1) obj).run();
                return;
            case 8:
                ov1 ov1Var = ((cr1) obj).b;
                ov1Var.finishFragment();
                ov1Var.getNotificationCenter().k(128, ov1Var.e4);
                return;
            case 12:
                ov1 ov1Var2 = ((st1) obj).a.R;
                i2 = ((e) ov1Var2).currentAccount;
                dg2.e(i2).a(ov1Var2.l6, true, true);
                return;
            case 13:
                ((fz1) obj).a.V0.p();
                return;
            case 15:
                ((sy1) obj).run();
                fg7.e1().edit().putBoolean("trimvoicehint", false).apply();
                return;
            case 19:
                ((j72) obj).a.Q.p();
                return;
            case 22:
                ((na2) obj).b.d0();
                return;
            case 23:
                pb2 pb2Var = (pb2) obj;
                boolean z = pb2Var.s;
                if (!z || pb2Var.h.linked_chat_id != 0) {
                    hd[] hdVarArr = {new hd(3, null, pb2Var.getParentActivity())};
                    TLRPC.TL_channels_setDiscussionGroup tL_channels_setDiscussionGroup = new TLRPC.TL_channels_setDiscussionGroup();
                    if (z) {
                        tL_channels_setDiscussionGroup.broadcast = fg7.i1(pb2Var.f);
                        tL_channels_setDiscussionGroup.group = new TLRPC.TL_inputChannelEmpty();
                    } else {
                        tL_channels_setDiscussionGroup.broadcast = new TLRPC.TL_inputChannelEmpty();
                        tL_channels_setDiscussionGroup.group = fg7.i1(pb2Var.f);
                    }
                    gl.e3(new db2(pb2Var, hdVarArr, pb2Var.getConnectionsManager().sendRequest(tL_channels_setDiscussionGroup, new pl(pb2Var, hdVarArr, (byte) 21)), (byte) 0), 500L);
                    return;
                }
                return;
            default:
                ((ke) obj).a(1);
                return;
        }
    }

    @Override
    public final boolean run() {
        TLRPC.Message message;
        hg5 hg5Var;
        yc2 yc2Var = (yc2) this.b;
        a87 a87Var = yc2Var.Q5;
        if (a87Var != null && (message = a87Var.k) != null) {
            if (a87Var.D != 29 || ((hg5Var = yc2Var.X5) != null && hg5Var.i)) {
                if ((message.noforwards && !a87.c3(message)) || yc2Var.Q5.R4() || yc2Var.Q5.y2()) {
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

    public fe1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override
    public final void j(boolean z) {
    }

    @Override
    public final void onError(Throwable th) {
    }

    @Override
    public final void B0(int i, Drawable drawable) {
    }
}
