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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ChatsWidgetConfigActivity;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.UndoView;
public final class md1 implements re, yd1, yb3, sbf, c66, sd9, tm7, yr0, yw5, sg9, CameraController.VideoTakeCallback, ci8, t22, phb, hmb, ResultCallback, fy3 {
    public final byte a;
    public final Object b;

    public md1(f51 f51Var, boolean z) {
        this.a = (byte) 10;
        this.b = f51Var;
    }

    @Override
    public final void a(zb3 zb3Var) {
        sf1 sf1Var = (sf1) zb3Var;
        sf1Var.clear();
        ((tf1) this.b).b.add(sf1Var);
    }

    @Override
    public final boolean b(nk4 nk4Var, int i, Bundle bundle) {
        yz1 yz1Var = (yz1) this.b;
        ChatActivityEnterView chatActivityEnterView = yz1Var.j2;
        if (chatActivityEnterView.o9) {
            return true;
        }
        int i2 = w21.a;
        if (Build.VERSION.SDK_INT >= 25 && (i & 1) != 0) {
            try {
                ((ax5) nk4Var.a).b();
            } catch (Exception unused) {
                return false;
            }
        }
        ax5 ax5Var = (ax5) nk4Var.a;
        if (!ax5Var.getDescription().hasMimeType("image/gif") && !oha.w0(ax5Var.a(), null)) {
            yz1Var.K(ax5Var.a(), ax5Var.getDescription().getMimeType(0));
            return true;
        } else if (chatActivityEnterView.e()) {
            qk.I(chatActivityEnterView.G3, chatActivityEnterView.H3.a(), new z11(yz1Var, nk4Var, (byte) 23), chatActivityEnterView.N4);
            return true;
        } else {
            yz1Var.M(nk4Var, true, 0, 0);
            return true;
        }
    }

    @Override
    public final void d(ArrayList arrayList) {
        zq1 zq1Var = (zq1) this.b;
        yv1 yv1Var = zq1Var.p;
        if (yv1Var.getParentActivity() != null && yv1Var.getParentActivity() != null) {
            yq1 yq1Var = new yq1(zq1Var, yv1Var, yv1Var.getParentActivity(), yv1Var.Na, arrayList, (byte) 0);
            boolean g8 = yv1Var.g8();
            yq1Var.j0 = g8;
            yq1Var.h = g8;
            yq1Var.q0 = false;
            yv1Var.T5(false);
            yv1Var.showDialog(yq1Var);
        }
    }

    public final if1 e(d57 d57Var) {
        InputStream inputStream;
        jf1 jf1Var = (jf1) this.b;
        URL url = (URL) d57Var.b;
        String c = wuh.c("CctTransportBackend");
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
        String str = (String) d57Var.d;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                zd3 zd3Var = jf1Var.a;
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                s36 s36Var = (s36) zd3Var.b;
                y36 y36Var = new y36(bufferedWriter, s36Var.a, s36Var.b, s36Var.c, s36Var.d);
                y36Var.h((aa0) d57Var.c);
                y36Var.j();
                y36Var.b.flush();
                gZIPOutputStream.close();
                if (outputStream != null) {
                    outputStream.close();
                }
                int responseCode = httpURLConnection.getResponseCode();
                Integer valueOf = Integer.valueOf(responseCode);
                String c2 = wuh.c("CctTransportBackend");
                if (Log.isLoggable(c2, 4)) {
                    Log.i(c2, String.format("Status Code: %d", valueOf));
                }
                wuh.a(httpURLConnection.getHeaderField("Content-Type"), "CctTransportBackend", "Content-Type: %s");
                wuh.a(httpURLConnection.getHeaderField("Content-Encoding"), "CctTransportBackend", "Content-Encoding: %s");
                if (responseCode != 302 && responseCode != 301 && responseCode != 307) {
                    if (responseCode != 200) {
                        return new if1(responseCode, null, 0L);
                    }
                    InputStream inputStream2 = httpURLConnection.getInputStream();
                    try {
                        if ("gzip".equals(httpURLConnection.getHeaderField("Content-Encoding"))) {
                            inputStream = new GZIPInputStream(inputStream2);
                        } else {
                            inputStream = inputStream2;
                        }
                        if1 if1Var = new if1(responseCode, null, gc0.a(new BufferedReader(new InputStreamReader(inputStream))).a);
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (inputStream2 != null) {
                            inputStream2.close();
                        }
                        return if1Var;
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
                return new if1(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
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
            wuh.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new if1(500, null, 0L);
        } catch (UnknownHostException e2) {
            e = e2;
            wuh.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new if1(500, null, 0L);
        } catch (IOException e3) {
            e = e3;
            wuh.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new if1(400, null, 0L);
        } catch (x64 e4) {
            e = e4;
            wuh.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new if1(400, null, 0L);
        }
    }

    @Override
    public final boolean f(int i, View view) {
        Object O;
        c52 c52Var = (c52) this.b;
        gh9 adapter = c52Var.N.getAdapter();
        u42 u42Var = c52Var.P;
        if (adapter == u42Var) {
            O = u42Var.E(i);
        } else {
            b52 b52Var = c52Var.S;
            O = b52Var.O(b52Var.S(i), b52Var.Q(i));
        }
        return c52Var.i0(view, O);
    }

    public final void g(String str) {
        yv1 yv1Var = ((lu1) this.b).U;
        if (str.startsWith("@")) {
            yv1Var.getMessagesController().M3(str.substring(1), yv1Var, 0, null);
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            if (str.startsWith("/")) {
                yv1Var.e0.R1(null, str, false, false);
                if (yv1Var.e0.getFieldText() == null) {
                    yv1Var.M7(false);
                    return;
                }
                return;
            }
            yv1Var.Za(0, str, null, null, false);
        } else {
            an3 an3Var = new an3(null);
            an3Var.s2 = str;
            yv1Var.presentFragment(an3Var);
        }
    }

    @Override
    public final float get() {
        return ((o22) this.b).getBottom();
    }

    @Override
    public final boolean h(long j, int i, int i2, int i3, imb imbVar) {
        s92 s92Var = (s92) ((r92) this.b).T;
        ImageReceiver imageReceiver = s92Var.a;
        imbVar.c = imageReceiver;
        imbVar.l = imageReceiver;
        r92 r92Var = s92Var.K;
        imbVar.m = r92Var;
        boolean z = r92Var.w;
        s92 s92Var2 = s92Var.O.e;
        imbVar.a = s92Var2;
        imbVar.k = s92Var2.getAlpha();
        imbVar.h = 0.0f;
        imbVar.i = nm.q.y;
        imbVar.g = (View) s92Var.getParent();
        return true;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        tk1 tk1Var = (tk1) this.b;
        v6f v6fVar = (v6f) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        vk1 vk1Var = tk1Var.f;
        Object obj3 = v6fVar.H;
        if (obj3 instanceof TL_stars.StarsTransaction) {
            l9b.t1(tk1Var.getContext(), true, vk1Var.f, tk1Var.c, (TL_stars.StarsTransaction) v6fVar.H, tk1Var.b);
        } else if (obj3 instanceof TL_stats.BroadcastRevenueTransaction) {
            zk1.N(tk1Var.getContext(), tk1Var.c, (TL_stats.BroadcastRevenueTransaction) v6fVar.H, vk1Var.f, tk1Var.b);
        }
    }

    @Override
    public final void k() {
        ChatsWidgetConfigActivity chatsWidgetConfigActivity = (ChatsWidgetConfigActivity) this.b;
        int i = ChatsWidgetConfigActivity.J;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", chatsWidgetConfigActivity.I);
        chatsWidgetConfigActivity.setResult(-1, intent);
        chatsWidgetConfigActivity.finish();
    }

    @Override
    public final void l(Exception exc) {
        ((as0) this.b).setClickable(false);
    }

    @Override
    public final void n(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                yv1 yv1Var = ((xr1) ((f51) obj).c).b;
                yv1Var.Sa(yv1Var.w4, true);
                return;
            case 11:
                yv1 yv1Var2 = (yv1) ((au1) obj).l1;
                if (z) {
                    yv1Var2.o6();
                    UndoView undoView = yv1Var2.R3;
                    if (undoView != null) {
                        undoView.j(76, 0L, null);
                        return;
                    }
                    return;
                }
                return;
            default:
                vh2 vh2Var = (vh2) ((au1) obj).l1;
                if (z && vh2.k0(vh2Var) != null) {
                    e eVar = (e) vh2.m0(vh2Var).getFragmentStack().get(vh2.l0(vh2Var).getFragmentStack().size() - 2);
                    if (eVar instanceof bb2) {
                        eVar.removeSelfFromStack();
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", vh2Var.Q);
                        bb2 bb2Var = new bb2(bundle);
                        bb2Var.y0(vh2Var.r);
                        ((ActionBarLayout) vh2.o0(vh2Var)).b(vh2.n0(vh2Var).getFragmentStack().size() - 1, bb2Var);
                        vh2Var.finishFragment();
                        bb2Var.c.j(76, 0L, null);
                        return;
                    }
                    vh2Var.finishFragment();
                    return;
                }
                return;
        }
    }

    @Override
    public final void onComplete(Object obj) {
        tg2 tg2Var = (tg2) this.b;
        Pair pair = (Pair) obj;
        if (pair != null) {
            tg2Var.a.put((Long) pair.first, (Bitmap) pair.second);
        }
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        int i;
        int i2;
        bw6 bw6Var;
        p62 p62Var = (p62) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = p62Var.e;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        if (p62Var.a != null && !w22Var.Z0 && chatAttachAlertPhotoLayout.h0 != null) {
            ChatAttachAlertPhotoLayout.T1 = false;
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
                    int i4 = ChatAttachAlertPhotoLayout.X1;
                    ChatAttachAlertPhotoLayout.X1 = i4 - 1;
                    bw6Var = new bw6(i4, p62Var.a.getAbsolutePath(), 0, true, i3, i2);
                    bw6Var.E = (int) (((float) j) / 1000.0f);
                    bw6Var.c = str;
                    if (w22Var.c2 != 0) {
                        tv6 tv6Var = new tv6();
                        bw6Var.A = tv6Var;
                        tv6Var.l = true;
                        tv6Var.u = false;
                        tv6Var.v = 1.0f;
                    }
                    chatAttachAlertPhotoLayout.I0(bw6Var, false, false);
                }
            } catch (Exception unused2) {
                i = 0;
            }
            int i32 = i;
            int i42 = ChatAttachAlertPhotoLayout.X1;
            ChatAttachAlertPhotoLayout.X1 = i42 - 1;
            bw6Var = new bw6(i42, p62Var.a.getAbsolutePath(), 0, true, i32, i2);
            bw6Var.E = (int) (((float) j) / 1000.0f);
            bw6Var.c = str;
            if (w22Var.c2 != 0 && chatAttachAlertPhotoLayout.h0.isFrontface()) {
                tv6 tv6Var2 = new tv6();
                bw6Var.A = tv6Var2;
                tv6Var2.l = true;
                tv6Var2.u = false;
                tv6Var2.v = 1.0f;
            }
            chatAttachAlertPhotoLayout.I0(bw6Var, false, false);
        }
    }

    @Override
    public final void s(long j, int i, dg8 dg8Var) {
        dg8Var.run();
    }

    @Override
    public final void u(ze zeVar, int i) {
        int i2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                rlb rlbVar = ((ilb) ((pd1) obj)).V1;
                hlb hlbVar = rlbVar.b1;
                if (hlbVar != null) {
                    hlbVar.s(null, null, true);
                }
                wkb wkbVar = rlbVar.z1;
                if (wkbVar != null) {
                    wkbVar.h0();
                }
                ilb ilbVar = rlbVar.g1;
                if (ilbVar != null) {
                    ilbVar.setHasRoundVideo(false);
                }
                fib fibVar = rlbVar.O1;
                if (fibVar != null) {
                    File file = fibVar.o0;
                    if (file != null) {
                        try {
                            file.delete();
                        } catch (Exception unused) {
                        }
                        fibVar = rlbVar.O1;
                        fibVar.o0 = null;
                    }
                    if (fibVar.p0 != null) {
                        try {
                            new File(rlbVar.O1.p0).delete();
                        } catch (Exception unused2) {
                        }
                        rlbVar.O1.p0 = null;
                        return;
                    }
                    return;
                }
                return;
            case 4:
                ((vj1) obj).o0(zeVar);
                return;
            case 7:
                ((hn1) obj).run();
                return;
            case 9:
                yv1 yv1Var = ((xr1) obj).b;
                yv1Var.finishFragment();
                yv1Var.getNotificationCenter().k(130, yv1Var.i4);
                return;
            case 13:
                yv1 yv1Var2 = ((fu1) obj).a.U;
                i2 = ((e) yv1Var2).currentAccount;
                tg2.e(i2).a(yv1Var2.q6, true, true);
                return;
            case 14:
                ((tz1) obj).a.Y0.p();
                return;
            case 16:
                ((bz1) obj).run();
                mk7.g1().edit().putBoolean("trimvoicehint", false).apply();
                return;
            case 20:
                ((w72) obj).a.T.p();
                return;
            case 24:
                ((ob2) ((hb2) obj).c).n0();
                return;
            case 25:
                ec2 ec2Var = (ec2) obj;
                boolean z = ec2Var.s;
                if (!z || ec2Var.h.linked_chat_id != 0) {
                    ze[] zeVarArr = {new ze(3, null, ec2Var.getParentActivity())};
                    ?? tLMethod = new TLMethod();
                    if (z) {
                        tLMethod.broadcast = mk7.k1(ec2Var.f);
                        tLMethod.group = new TLObject();
                    } else {
                        tLMethod.broadcast = new TLObject();
                        tLMethod.group = mk7.k1(ec2Var.f);
                    }
                    nm.i3(new wb2(ec2Var, zeVarArr, ec2Var.getConnectionsManager().sendRequest(tLMethod, new wm(ec2Var, zeVarArr, (byte) 21)), (byte) 0), 500L);
                    return;
                }
                return;
            default:
                ((uf) obj).a(1);
                return;
        }
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public md1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final long mo17get() {
        return ((m92) this.b).g;
    }

    @Override
    public final void c(boolean z) {
    }

    @Override
    public final void onError(Throwable th) {
    }
}
