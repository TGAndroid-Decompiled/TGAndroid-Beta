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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ChatsWidgetConfigActivity;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.UndoView;
public final class ue1 implements ve, gf1, ue3, ohe, yb6, al9, rs7, ws0, m26, eo9, CameraController.VideoTakeCallback, so8, q42, frb, awb, ResultCallback, f14 {
    public final byte a;
    public final Object b;

    public ue1(ht1 ht1Var, boolean z) {
        this.a = (byte) 10;
        this.b = ht1Var;
    }

    @Override
    public final void a(ve3 ve3Var) {
        ah1 ah1Var = (ah1) ve3Var;
        ah1Var.clear();
        ((bh1) this.b).b.add(ah1Var);
    }

    @Override
    public final boolean b(hk3 hk3Var, int i, Bundle bundle) {
        s12 s12Var = (s12) this.b;
        ChatActivityEnterView chatActivityEnterView = s12Var.j2;
        if (chatActivityEnterView.o9) {
            return true;
        }
        int i2 = x31.a;
        if (Build.VERSION.SDK_INT >= 25 && (i & 1) != 0) {
            try {
                ((o26) hk3Var.b).d();
            } catch (Exception unused) {
                return false;
            }
        }
        o26 o26Var = (o26) hk3Var.b;
        if (!o26Var.getDescription().hasMimeType("image/gif") && !wpa.w0(o26Var.c(), null)) {
            s12Var.K(o26Var.c(), o26Var.getDescription().getMimeType(0));
            return true;
        } else if (chatActivityEnterView.d()) {
            dl.I(chatActivityEnterView.G3, chatActivityEnterView.H3.a(), new a31(s12Var, hk3Var, (byte) 23), chatActivityEnterView.N4);
            return true;
        } else {
            s12Var.M(hk3Var, true, 0, 0);
            return true;
        }
    }

    @Override
    public final void c(ArrayList arrayList) {
        is1 is1Var = (is1) this.b;
        rx1 rx1Var = is1Var.p;
        if (rx1Var.getParentActivity() != null && rx1Var.getParentActivity() != null) {
            hs1 hs1Var = new hs1(is1Var, rx1Var, rx1Var.getParentActivity(), rx1Var.Na, arrayList);
            boolean g8 = rx1Var.g8();
            hs1Var.j0 = g8;
            hs1Var.h = g8;
            hs1Var.q0 = false;
            rx1Var.T5(false);
            rx1Var.showDialog(hs1Var);
        }
    }

    @Override
    public final void c0(long j, int i, pm8 pm8Var) {
        pm8Var.run();
    }

    public final qg1 d(ta7 ta7Var) {
        InputStream inputStream;
        rg1 rg1Var = (rg1) this.b;
        URL url = (URL) ta7Var.b;
        String c = l0h.c("CctTransportBackend");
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
        String str = (String) ta7Var.d;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                bl3 bl3Var = rg1Var.a;
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                o96 o96Var = (o96) bl3Var.b;
                u96 u96Var = new u96(bufferedWriter, o96Var.a, o96Var.b, o96Var.c, o96Var.d);
                u96Var.h((qa0) ta7Var.c);
                u96Var.j();
                u96Var.b.flush();
                gZIPOutputStream.close();
                if (outputStream != null) {
                    outputStream.close();
                }
                int responseCode = httpURLConnection.getResponseCode();
                Integer valueOf = Integer.valueOf(responseCode);
                String c2 = l0h.c("CctTransportBackend");
                if (Log.isLoggable(c2, 4)) {
                    Log.i(c2, String.format("Status Code: %d", valueOf));
                }
                l0h.a(httpURLConnection.getHeaderField("Content-Type"), "CctTransportBackend", "Content-Type: %s");
                l0h.a(httpURLConnection.getHeaderField("Content-Encoding"), "CctTransportBackend", "Content-Encoding: %s");
                if (responseCode != 302 && responseCode != 301 && responseCode != 307) {
                    if (responseCode != 200) {
                        return new qg1(responseCode, null, 0L);
                    }
                    InputStream inputStream2 = httpURLConnection.getInputStream();
                    try {
                        if ("gzip".equals(httpURLConnection.getHeaderField("Content-Encoding"))) {
                            inputStream = new GZIPInputStream(inputStream2);
                        } else {
                            inputStream = inputStream2;
                        }
                        qg1 qg1Var = new qg1(responseCode, null, wc0.a(new BufferedReader(new InputStreamReader(inputStream))).a);
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (inputStream2 != null) {
                            inputStream2.close();
                        }
                        return qg1Var;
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
                return new qg1(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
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
            l0h.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new qg1(500, null, 0L);
        } catch (UnknownHostException e2) {
            e = e2;
            l0h.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new qg1(500, null, 0L);
        } catch (IOException e3) {
            e = e3;
            l0h.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new qg1(400, null, 0L);
        } catch (ma4 e4) {
            e = e4;
            l0h.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new qg1(400, null, 0L);
        }
    }

    @Override
    public final boolean e(int i, View view) {
        Object O;
        z62 z62Var = (z62) this.b;
        to9 adapter = z62Var.N.getAdapter();
        r62 r62Var = z62Var.P;
        if (adapter == r62Var) {
            O = r62Var.E(i);
        } else {
            y62 y62Var = z62Var.S;
            O = y62Var.O(y62Var.S(i), y62Var.Q(i));
        }
        return z62Var.i0(view, O);
    }

    @Override
    public final void f() {
        ChatsWidgetConfigActivity chatsWidgetConfigActivity = (ChatsWidgetConfigActivity) this.b;
        int i = ChatsWidgetConfigActivity.J;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", chatsWidgetConfigActivity.I);
        chatsWidgetConfigActivity.setResult(-1, intent);
        chatsWidgetConfigActivity.finish();
    }

    @Override
    public final float get() {
        return ((l42) this.b).getBottom();
    }

    public final void h(String str) {
        rx1 rx1Var = ((zv1) this.b).U;
        if (str.startsWith("@")) {
            rx1Var.getMessagesController().O3(str.substring(1), rx1Var, 0, null);
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            if (str.startsWith("/")) {
                rx1Var.e0.R1(null, str, false, false);
                if (rx1Var.e0.getFieldText() == null) {
                    rx1Var.M7(false);
                    return;
                }
                return;
            }
            rx1Var.Za(0, str, null, null, false);
        } else {
            zp3 zp3Var = new zp3(null);
            zp3Var.s2 = str;
            rx1Var.presentFragment(zp3Var);
        }
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        dm1 dm1Var = (dm1) this.b;
        lce lceVar = (lce) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        fm1 fm1Var = dm1Var.f;
        Object obj3 = lceVar.H;
        if (obj3 instanceof TL_stars.StarsTransaction) {
            wib.t1(dm1Var.getContext(), true, fm1Var.f, dm1Var.c, (TL_stars.StarsTransaction) lceVar.H, dm1Var.b);
        } else if (obj3 instanceof TL_stats.BroadcastRevenueTransaction) {
            jm1.N(dm1Var.getContext(), dm1Var.c, (TL_stats.BroadcastRevenueTransaction) lceVar.H, fm1Var.f, dm1Var.b);
        }
    }

    @Override
    public final boolean m(long j, int i, int i2, int i3, bwb bwbVar) {
        sb2 sb2Var = (sb2) ((rb2) this.b).T;
        ImageReceiver imageReceiver = sb2Var.a;
        bwbVar.c = imageReceiver;
        bwbVar.l = imageReceiver;
        rb2 rb2Var = sb2Var.K;
        bwbVar.m = rb2Var;
        boolean z = rb2Var.w;
        sb2 sb2Var2 = sb2Var.O.e;
        bwbVar.a = sb2Var2;
        bwbVar.k = sb2Var2.getAlpha();
        bwbVar.h = 0.0f;
        bwbVar.i = an.q.y;
        bwbVar.g = (View) sb2Var.getParent();
        return true;
    }

    @Override
    public final void n(Exception exc) {
        ((ys0) this.b).setClickable(false);
    }

    @Override
    public final void o(df dfVar, int i) {
        int i2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                lvb lvbVar = ((cvb) ((xe1) obj)).V1;
                bvb bvbVar = lvbVar.b1;
                if (bvbVar != null) {
                    bvbVar.s(null, null, true);
                }
                qub qubVar = lvbVar.z1;
                if (qubVar != null) {
                    qubVar.h0();
                }
                cvb cvbVar = lvbVar.g1;
                if (cvbVar != null) {
                    cvbVar.setHasRoundVideo(false);
                }
                urb urbVar = lvbVar.O1;
                if (urbVar != null) {
                    File file = urbVar.o0;
                    if (file != null) {
                        try {
                            file.delete();
                        } catch (Exception unused) {
                        }
                        urbVar = lvbVar.O1;
                        urbVar.o0 = null;
                    }
                    if (urbVar.p0 != null) {
                        try {
                            new File(lvbVar.O1.p0).delete();
                        } catch (Exception unused2) {
                        }
                        lvbVar.O1.p0 = null;
                        return;
                    }
                    return;
                }
                return;
            case 4:
                ((fl1) obj).o0(dfVar);
                return;
            case 7:
                ((ro1) obj).run();
                return;
            case 9:
                rx1 rx1Var = ((it1) obj).b;
                rx1Var.finishFragment();
                rx1Var.getNotificationCenter().k(130, rx1Var.i4);
                return;
            case 13:
                rx1 rx1Var2 = ((tv1) obj).a.U;
                i2 = ((e) rx1Var2).currentAccount;
                fj2.e(i2).a(rx1Var2.q6, true, true);
                return;
            case 14:
                ((n12) obj).a.Y0.p();
                return;
            case 16:
                ((v02) obj).run();
                kq7.g1().edit().putBoolean("trimvoicehint", false).apply();
                return;
            case 20:
                ((v92) obj).a.T.p();
                return;
            case 24:
                ((id2) obj).b.n0();
                return;
            case 25:
                le2 le2Var = (le2) obj;
                boolean z = le2Var.s;
                if (!z || le2Var.h.linked_chat_id != 0) {
                    df[] dfVarArr = {new df(3, null, le2Var.getParentActivity())};
                    ?? tLMethod = new TLMethod();
                    if (z) {
                        tLMethod.broadcast = kq7.k1(le2Var.f);
                        tLMethod.group = new TLRPC.TL_inputChannelEmpty();
                    } else {
                        tLMethod.broadcast = new TLRPC.TL_inputChannelEmpty();
                        tLMethod.group = kq7.k1(le2Var.f);
                    }
                    an.i3(new zd2(le2Var, dfVarArr, le2Var.getConnectionsManager().sendRequest(tLMethod, new jn(le2Var, dfVarArr, (byte) 21)), (byte) 0), 500L);
                    return;
                }
                return;
            default:
                ((gg) obj).a(1);
                return;
        }
    }

    @Override
    public final void onComplete(Object obj) {
        fj2 fj2Var = (fj2) this.b;
        Pair pair = (Pair) obj;
        if (pair != null) {
            fj2Var.a.put((Long) pair.first, (Bitmap) pair.second);
        }
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        int i;
        int i2;
        t17 t17Var;
        o82 o82Var = (o82) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = o82Var.e;
        t42 t42Var = chatAttachAlertPhotoLayout.d;
        if (o82Var.a != null && !t42Var.Z0 && chatAttachAlertPhotoLayout.h0 != null) {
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
                    t17Var = new t17(i4, o82Var.a.getAbsolutePath(), 0, true, i3, i2);
                    t17Var.E = (int) (((float) j) / 1000.0f);
                    t17Var.c = str;
                    if (t42Var.c2 != 0) {
                        l17 l17Var = new l17();
                        t17Var.A = l17Var;
                        l17Var.l = true;
                        l17Var.u = false;
                        l17Var.v = 1.0f;
                    }
                    chatAttachAlertPhotoLayout.I0(t17Var, false, false);
                }
            } catch (Exception unused2) {
                i = 0;
            }
            int i32 = i;
            int i42 = ChatAttachAlertPhotoLayout.X1;
            ChatAttachAlertPhotoLayout.X1 = i42 - 1;
            t17Var = new t17(i42, o82Var.a.getAbsolutePath(), 0, true, i32, i2);
            t17Var.E = (int) (((float) j) / 1000.0f);
            t17Var.c = str;
            if (t42Var.c2 != 0 && chatAttachAlertPhotoLayout.h0.isFrontface()) {
                l17 l17Var2 = new l17();
                t17Var.A = l17Var2;
                l17Var2.l = true;
                l17Var2.u = false;
                l17Var2.v = 1.0f;
            }
            chatAttachAlertPhotoLayout.I0(t17Var, false, false);
        }
    }

    @Override
    public final void p(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                rx1 rx1Var = ((ht1) obj).b.b;
                rx1Var.Sa(rx1Var.w4, true);
                return;
            case 11:
                rx1 rx1Var2 = ((nv1) obj).l1;
                if (z) {
                    rx1Var2.o6();
                    UndoView undoView = rx1Var2.R3;
                    if (undoView != null) {
                        undoView.j(76, 0L, null);
                        return;
                    }
                    return;
                }
                return;
            default:
                hk2 hk2Var = ((zj2) obj).l1;
                if (z && hk2.k0(hk2Var) != null) {
                    e eVar = (e) hk2.m0(hk2Var).getFragmentStack().get(hk2.l0(hk2Var).getFragmentStack().size() - 2);
                    if (eVar instanceof cd2) {
                        eVar.removeSelfFromStack();
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", hk2Var.Q);
                        cd2 cd2Var = new cd2(bundle);
                        cd2Var.y0(hk2Var.r);
                        ((ActionBarLayout) hk2.o0(hk2Var)).b(hk2.n0(hk2Var).getFragmentStack().size() - 1, cd2Var);
                        hk2Var.finishFragment();
                        cd2Var.c.j(76, 0L, null);
                        return;
                    }
                    hk2Var.finishFragment();
                    return;
                }
                return;
        }
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public ue1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final long get() {
        return ((mb2) this.b).g;
    }

    @Override
    public final void g(boolean z) {
    }

    @Override
    public final void onError(Throwable th) {
    }
}
