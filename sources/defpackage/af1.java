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
import org.telegram.tlgen.TLMethod_channels_setDiscussionGroup;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ChatsWidgetConfigActivity;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.UndoView;
public final class af1 implements we, mf1, cf3, iyc, gc6, gl9, vs7, bt0, u26, ko9, CameraController.VideoTakeCallback, wo8, x42, mrb, hwb, ResultCallback, k14 {
    public final byte a;
    public final Object b;

    public af1(nt1 nt1Var, boolean z) {
        this.a = (byte) 10;
        this.b = nt1Var;
    }

    @Override
    public final void a(df3 df3Var) {
        gh1 gh1Var = (gh1) df3Var;
        gh1Var.clear();
        ((hh1) this.b).b.add(gh1Var);
    }

    @Override
    public final void a0(long j, int i, tm8 tm8Var) {
        tm8Var.run();
    }

    @Override
    public final boolean b(oo4 oo4Var, int i, Bundle bundle) {
        z12 z12Var = (z12) this.b;
        ChatActivityEnterView chatActivityEnterView = z12Var.j2;
        if (chatActivityEnterView.o9) {
            return true;
        }
        int i2 = d41.a;
        if (Build.VERSION.SDK_INT >= 25 && (i & 1) != 0) {
            try {
                ((w26) oo4Var.b).c();
            } catch (Exception unused) {
                return false;
            }
        }
        w26 w26Var = (w26) oo4Var.b;
        if (!w26Var.getDescription().hasMimeType("image/gif") && !eqa.w0(w26Var.b(), null)) {
            z12Var.K(w26Var.b(), w26Var.getDescription().getMimeType(0));
            return true;
        } else if (chatActivityEnterView.d()) {
            el.I(chatActivityEnterView.G3, chatActivityEnterView.H3.a(), new g31(z12Var, oo4Var, (byte) 23), chatActivityEnterView.N4);
            return true;
        } else {
            z12Var.M(oo4Var, true, 0, 0);
            return true;
        }
    }

    @Override
    public final void c(ArrayList arrayList) {
        os1 os1Var = (os1) this.b;
        yx1 yx1Var = os1Var.p;
        if (yx1Var.getParentActivity() != null && yx1Var.getParentActivity() != null) {
            ns1 ns1Var = new ns1(os1Var, yx1Var, yx1Var.getParentActivity(), yx1Var.Ma, arrayList);
            boolean c8 = yx1Var.c8();
            ns1Var.j0 = c8;
            ns1Var.h = c8;
            ns1Var.q0 = false;
            yx1Var.S5(false);
            yx1Var.showDialog(ns1Var);
        }
    }

    @Override
    public final boolean d(int i, View view) {
        Object O;
        g72 g72Var = (g72) this.b;
        zo9 adapter = g72Var.N.getAdapter();
        y62 y62Var = g72Var.P;
        if (adapter == y62Var) {
            O = y62Var.E(i);
        } else {
            f72 f72Var = g72Var.S;
            O = f72Var.O(f72Var.S(i), f72Var.Q(i));
        }
        return g72Var.h0(view, O);
    }

    @Override
    public final void e() {
        ChatsWidgetConfigActivity chatsWidgetConfigActivity = (ChatsWidgetConfigActivity) this.b;
        int i = ChatsWidgetConfigActivity.J;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", chatsWidgetConfigActivity.I);
        chatsWidgetConfigActivity.setResult(-1, intent);
        chatsWidgetConfigActivity.finish();
    }

    public final wg1 f(bb7 bb7Var) {
        InputStream inputStream;
        xg1 xg1Var = (xg1) this.b;
        URL url = (URL) bb7Var.b;
        String c = dhf.c("CctTransportBackend");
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
        String str = (String) bb7Var.d;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                ei3 ei3Var = xg1Var.a;
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                w96 w96Var = (w96) ei3Var.a;
                ca6 ca6Var = new ca6(bufferedWriter, w96Var.a, w96Var.b, w96Var.c, w96Var.d);
                ca6Var.h((sa0) bb7Var.c);
                ca6Var.j();
                ca6Var.b.flush();
                gZIPOutputStream.close();
                if (outputStream != null) {
                    outputStream.close();
                }
                int responseCode = httpURLConnection.getResponseCode();
                Integer valueOf = Integer.valueOf(responseCode);
                String c2 = dhf.c("CctTransportBackend");
                if (Log.isLoggable(c2, 4)) {
                    Log.i(c2, String.format("Status Code: %d", valueOf));
                }
                dhf.a(httpURLConnection.getHeaderField("Content-Type"), "CctTransportBackend", "Content-Type: %s");
                dhf.a(httpURLConnection.getHeaderField("Content-Encoding"), "CctTransportBackend", "Content-Encoding: %s");
                if (responseCode != 302 && responseCode != 301 && responseCode != 307) {
                    if (responseCode != 200) {
                        return new wg1(responseCode, null, 0L);
                    }
                    InputStream inputStream2 = httpURLConnection.getInputStream();
                    try {
                        if ("gzip".equals(httpURLConnection.getHeaderField("Content-Encoding"))) {
                            inputStream = new GZIPInputStream(inputStream2);
                        } else {
                            inputStream = inputStream2;
                        }
                        wg1 wg1Var = new wg1(responseCode, null, yc0.a(new BufferedReader(new InputStreamReader(inputStream))).a);
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (inputStream2 != null) {
                            inputStream2.close();
                        }
                        return wg1Var;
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
                return new wg1(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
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
            dhf.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new wg1(500, null, 0L);
        } catch (UnknownHostException e2) {
            e = e2;
            dhf.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new wg1(500, null, 0L);
        } catch (IOException e3) {
            e = e3;
            dhf.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new wg1(400, null, 0L);
        } catch (sa4 e4) {
            e = e4;
            dhf.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new wg1(400, null, 0L);
        }
    }

    public final void g(String str) {
        yx1 yx1Var = ((gw1) this.b).U;
        if (str.startsWith("@")) {
            yx1Var.getMessagesController().M3(str.substring(1), yx1Var, 0, null);
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            if (str.startsWith("/")) {
                yx1Var.e0.R1(null, str, false, false);
                if (yx1Var.e0.getFieldText() == null) {
                    yx1Var.J7(false);
                    return;
                }
                return;
            }
            yx1Var.Va(0, str, null, null, false);
        } else {
            gq3 gq3Var = new gq3(null);
            gq3Var.s2 = str;
            yx1Var.presentFragment(gq3Var);
        }
    }

    @Override
    public final float get() {
        return ((s42) this.b).getBottom();
    }

    @Override
    public final void j(Exception exc) {
        ((dt0) this.b).setClickable(false);
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        jm1 jm1Var = (jm1) this.b;
        htc htcVar = (htc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        lm1 lm1Var = jm1Var.f;
        Object obj3 = htcVar.H;
        if (obj3 instanceof TL_stars.StarsTransaction) {
            djb.t1(jm1Var.getContext(), true, lm1Var.f, jm1Var.c, (TL_stars.StarsTransaction) htcVar.H, jm1Var.b);
        } else if (obj3 instanceof TL_stats.BroadcastRevenueTransaction) {
            pm1.N(jm1Var.getContext(), jm1Var.c, (TL_stats.BroadcastRevenueTransaction) htcVar.H, lm1Var.f, jm1Var.b);
        }
    }

    @Override
    public final void onComplete(Object obj) {
        oj2 oj2Var = (oj2) this.b;
        Pair pair = (Pair) obj;
        if (pair != null) {
            oj2Var.a.put((Long) pair.first, (Bitmap) pair.second);
        }
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        int i;
        int i2;
        a27 a27Var;
        v82 v82Var = (v82) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = v82Var.e;
        a52 a52Var = chatAttachAlertPhotoLayout.d;
        if (v82Var.a != null && !a52Var.Z0 && chatAttachAlertPhotoLayout.h0 != null) {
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
                    a27Var = new a27(i4, v82Var.a.getAbsolutePath(), 0, true, i3, i2);
                    a27Var.E = (int) (((float) j) / 1000.0f);
                    a27Var.c = str;
                    if (a52Var.c2 != 0) {
                        s17 s17Var = new s17();
                        a27Var.A = s17Var;
                        s17Var.l = true;
                        s17Var.u = false;
                        s17Var.v = 1.0f;
                    }
                    chatAttachAlertPhotoLayout.I0(a27Var, false, false);
                }
            } catch (Exception unused2) {
                i = 0;
            }
            int i32 = i;
            int i42 = ChatAttachAlertPhotoLayout.X1;
            ChatAttachAlertPhotoLayout.X1 = i42 - 1;
            a27Var = new a27(i42, v82Var.a.getAbsolutePath(), 0, true, i32, i2);
            a27Var.E = (int) (((float) j) / 1000.0f);
            a27Var.c = str;
            if (a52Var.c2 != 0 && chatAttachAlertPhotoLayout.h0.isFrontface()) {
                s17 s17Var2 = new s17();
                a27Var.A = s17Var2;
                s17Var2.l = true;
                s17Var2.u = false;
                s17Var2.v = 1.0f;
            }
            chatAttachAlertPhotoLayout.I0(a27Var, false, false);
        }
    }

    @Override
    public final void p(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                yx1 yx1Var = ((nt1) obj).b.b;
                yx1Var.Oa(yx1Var.w4, true);
                return;
            case 11:
                yx1 yx1Var2 = ((uv1) obj).l1;
                if (z) {
                    yx1Var2.o6();
                    UndoView undoView = yx1Var2.R3;
                    if (undoView != null) {
                        undoView.j(76, 0L, null);
                        return;
                    }
                    return;
                }
                return;
            default:
                qk2 qk2Var = ((ik2) obj).l1;
                if (z && qk2.j0(qk2Var) != null) {
                    e eVar = (e) qk2.l0(qk2Var).getFragmentStack().get(qk2.k0(qk2Var).getFragmentStack().size() - 2);
                    if (eVar instanceof jd2) {
                        eVar.removeSelfFromStack();
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", qk2Var.Q);
                        jd2 jd2Var = new jd2(bundle);
                        jd2Var.y0(qk2Var.r);
                        ((ActionBarLayout) qk2.n0(qk2Var)).b(qk2.m0(qk2Var).getFragmentStack().size() - 1, jd2Var);
                        qk2Var.finishFragment();
                        jd2Var.c.j(76, 0L, null);
                        return;
                    }
                    qk2Var.finishFragment();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean r(long j, int i, int i2, int i3, iwb iwbVar) {
        ac2 ac2Var = (ac2) ((zb2) this.b).T;
        ImageReceiver imageReceiver = ac2Var.a;
        iwbVar.c = imageReceiver;
        iwbVar.l = imageReceiver;
        zb2 zb2Var = ac2Var.K;
        iwbVar.m = zb2Var;
        boolean z = zb2Var.w;
        ac2 ac2Var2 = ac2Var.O.e;
        iwbVar.a = ac2Var2;
        iwbVar.k = ac2Var2.getAlpha();
        iwbVar.h = 0.0f;
        iwbVar.i = cn.q.y;
        iwbVar.g = (View) ac2Var.getParent();
        return true;
    }

    @Override
    public final void y(ef efVar, int i) {
        int i2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                svb svbVar = ((jvb) ((df1) obj)).V1;
                ivb ivbVar = svbVar.b1;
                if (ivbVar != null) {
                    ivbVar.s(null, null, true);
                }
                xub xubVar = svbVar.z1;
                if (xubVar != null) {
                    xubVar.h0();
                }
                jvb jvbVar = svbVar.g1;
                if (jvbVar != null) {
                    jvbVar.setHasRoundVideo(false);
                }
                bsb bsbVar = svbVar.O1;
                if (bsbVar != null) {
                    File file = bsbVar.o0;
                    if (file != null) {
                        try {
                            file.delete();
                        } catch (Exception unused) {
                        }
                        bsbVar = svbVar.O1;
                        bsbVar.o0 = null;
                    }
                    if (bsbVar.p0 != null) {
                        try {
                            new File(svbVar.O1.p0).delete();
                        } catch (Exception unused2) {
                        }
                        svbVar.O1.p0 = null;
                        return;
                    }
                    return;
                }
                return;
            case 4:
                ((ll1) obj).n0(efVar);
                return;
            case 7:
                ((xo1) obj).run();
                return;
            case 9:
                yx1 yx1Var = ((ot1) obj).b;
                yx1Var.finishFragment();
                yx1Var.getNotificationCenter().k(130, yx1Var.i4);
                return;
            case 13:
                yx1 yx1Var2 = ((aw1) obj).a.U;
                i2 = ((e) yx1Var2).currentAccount;
                oj2.e(i2).a(yx1Var2.p6, true, true);
                return;
            case 14:
                ((u12) obj).a.Y0.p();
                return;
            case 16:
                ((c12) obj).run();
                pq7.f1().edit().putBoolean("trimvoicehint", false).apply();
                return;
            case 20:
                ((ca2) obj).a.T.p();
                return;
            case 24:
                ((pd2) obj).b.m0();
                return;
            case 25:
                te2 te2Var = (te2) obj;
                boolean z = te2Var.s;
                if (!z || te2Var.h.linked_chat_id != 0) {
                    ef[] efVarArr = {new ef(3, null, te2Var.getParentActivity())};
                    TLMethod_channels_setDiscussionGroup tLMethod_channels_setDiscussionGroup = new TLMethod_channels_setDiscussionGroup();
                    if (z) {
                        tLMethod_channels_setDiscussionGroup.broadcast = pq7.j1(te2Var.f);
                        tLMethod_channels_setDiscussionGroup.group = new TLRPC.TL_inputChannelEmpty();
                    } else {
                        tLMethod_channels_setDiscussionGroup.broadcast = new TLRPC.TL_inputChannelEmpty();
                        tLMethod_channels_setDiscussionGroup.group = pq7.j1(te2Var.f);
                    }
                    cn.h3(new he2(te2Var, efVarArr, te2Var.getConnectionsManager().sendRequest(tLMethod_channels_setDiscussionGroup, new ln(te2Var, efVarArr, (byte) 21)), (byte) 0), 500L);
                    return;
                }
                return;
            default:
                ((hg) obj).a(1);
                return;
        }
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public af1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final long get() {
        return ((ub2) this.b).g;
    }

    @Override
    public final void h(boolean z) {
    }

    @Override
    public final void onError(Throwable th) {
    }
}
