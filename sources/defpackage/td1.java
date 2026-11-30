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
public final class td1 implements ca3, ed, efc, no5, f06, t59, jg7, cq0, fr5, b99, CameraController.VideoTakeCallback, z98, yeb, gl4, ResultCallback, wu3, m7 {
    public final byte a;
    public final Object b;

    public td1(pq1 pq1Var, boolean z) {
        this.a = (byte) 9;
        this.b = pq1Var;
    }

    @Override
    public final void A(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                cv1 cv1Var = ((pq1) obj).b.b;
                cv1Var.Ha(cv1Var.s4, true);
                return;
            case 10:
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
                kg2 kg2Var = ((cg2) obj).m1;
                if (z && kg2.a0(kg2Var) != null) {
                    e eVar = (e) kg2.c0(kg2Var).getFragmentStack().get(kg2.b0(kg2Var).getFragmentStack().size() - 2);
                    if (eVar instanceof m92) {
                        eVar.removeSelfFromStack();
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", kg2Var.N);
                        m92 m92Var = new m92(bundle);
                        m92Var.o0(kg2Var.r);
                        ((ActionBarLayout) kg2.e0(kg2Var)).b(kg2.d0(kg2Var).getFragmentStack().size() - 1, m92Var);
                        kg2Var.finishFragment();
                        m92Var.c.j(76, 0L, null);
                        return;
                    }
                    kg2Var.finishFragment();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean a(hk4 hk4Var, int i, Bundle bundle) {
        zy1 zy1Var = (zy1) this.b;
        ChatActivityEnterView chatActivityEnterView = zy1Var.g2;
        if (chatActivityEnterView.T7) {
            return true;
        }
        int i2 = d11.a;
        if (Build.VERSION.SDK_INT >= 25 && (i & 1) != 0) {
            try {
                ((hr5) hk4Var.b).g();
            } catch (Exception unused) {
                return false;
            }
        }
        hr5 hr5Var = (hr5) hk4Var.b;
        if (!hr5Var.getDescription().hasMimeType("image/gif") && !eaa.w0(hr5Var.e(), null)) {
            zy1Var.J(hr5Var.e(), hr5Var.getDescription().getMimeType(0));
            return true;
        } else if (chatActivityEnterView.c()) {
            ij.J(chatActivityEnterView.D3, chatActivityEnterView.E3.a(), new i01(zy1Var, hk4Var, (byte) 23), chatActivityEnterView.K4);
            return true;
        } else {
            zy1Var.L(hk4Var, true, 0, 0);
            return true;
        }
    }

    @Override
    public final void b(da3 da3Var) {
        ee1 ee1Var = (ee1) da3Var;
        ee1Var.clear();
        ((fe1) this.b).b.add(ee1Var);
    }

    @Override
    public final void c(ArrayList arrayList) {
        lp1 lp1Var = (lp1) this.b;
        cv1 cv1Var = lp1Var.p;
        if (cv1Var.getParentActivity() != null && cv1Var.getParentActivity() != null) {
            kp1 kp1Var = new kp1(lp1Var, cv1Var, cv1Var.getParentActivity(), cv1Var.Ca, arrayList);
            boolean X7 = cv1Var.X7();
            kp1Var.i0 = X7;
            kp1Var.n = X7;
            kp1Var.p0 = false;
            cv1Var.L5(false);
            cv1Var.showDialog(kp1Var);
        }
    }

    public final ud1 d(vy6 vy6Var) {
        InputStream inputStream;
        vd1 vd1Var = (vd1) this.b;
        URL url = (URL) vy6Var.b;
        String c = mve.c("CctTransportBackend");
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
        String str = (String) vy6Var.d;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
            hk4 hk4Var = vd1Var.a;
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
            wx5 wx5Var = (wx5) hk4Var.b;
            cy5 cy5Var = new cy5(bufferedWriter, wx5Var.a, wx5Var.b, wx5Var.c, wx5Var.d);
            cy5Var.h((y70) vy6Var.c);
            cy5Var.j();
            cy5Var.b.flush();
            gZIPOutputStream.close();
            if (outputStream != null) {
                outputStream.close();
            }
            int responseCode = httpURLConnection.getResponseCode();
            Integer valueOf = Integer.valueOf(responseCode);
            String c2 = mve.c("CctTransportBackend");
            if (Log.isLoggable(c2, 4)) {
                Log.i(c2, String.format("Status Code: %d", valueOf));
            }
            mve.a(httpURLConnection.getHeaderField("Content-Type"), "CctTransportBackend", "Content-Type: %s");
            mve.a(httpURLConnection.getHeaderField("Content-Encoding"), "CctTransportBackend", "Content-Encoding: %s");
            if (responseCode != 302 && responseCode != 301 && responseCode != 307) {
                if (responseCode != 200) {
                    return new ud1(responseCode, null, 0L);
                }
                InputStream inputStream2 = httpURLConnection.getInputStream();
                try {
                    if ("gzip".equals(httpURLConnection.getHeaderField("Content-Encoding"))) {
                        inputStream = new GZIPInputStream(inputStream2);
                    } else {
                        inputStream = inputStream2;
                    }
                    ud1 ud1Var = new ud1(responseCode, null, ea0.a(new BufferedReader(new InputStreamReader(inputStream))).a);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    if (inputStream2 != null) {
                        inputStream2.close();
                    }
                    return ud1Var;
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
            return new ud1(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
        } catch (ConnectException e) {
            e = e;
            mve.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new ud1(500, null, 0L);
        } catch (UnknownHostException e2) {
            e = e2;
            mve.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new ud1(500, null, 0L);
        } catch (IOException e3) {
            e = e3;
            mve.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new ud1(400, null, 0L);
        } catch (x34 e4) {
            e = e4;
            mve.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new ud1(400, null, 0L);
        }
    }

    @Override
    public final boolean e(int i, View view) {
        Object O;
        z32 z32Var = (z32) this.b;
        r99 adapter = z32Var.r.getAdapter();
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
    public final void g(int i) {
        qm2 qm2Var = ((p) this.b).a;
        boolean z = true;
        if (i != 1 && i != 2) {
            if (i == 3) {
                qm2Var.b();
                return;
            }
            return;
        }
        if (i != 2) {
            z = false;
        }
        qm2Var.a(z);
    }

    public final void h(String str) {
        cv1 cv1Var = ((lt1) this.b).R;
        if (str.startsWith("@")) {
            cv1Var.getMessagesController().H3(str.substring(1), cv1Var, 0, null);
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            if (str.startsWith("/")) {
                cv1Var.a0.L1(null, str, false, false);
                if (cv1Var.a0.getFieldText() == null) {
                    cv1Var.D7(false);
                    return;
                }
                return;
            }
            cv1Var.Oa(0, str, null, null, false);
        } else {
            dk3 dk3Var = new dk3(null);
            dk3Var.p2 = str;
            cv1Var.presentFragment(dk3Var);
        }
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ej1 ej1Var = (ej1) this.b;
        tac tacVar = (tac) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        gj1 gj1Var = ej1Var.f;
        Object obj3 = tacVar.H;
        if (obj3 instanceof TL_stars.StarsTransaction) {
            b2b.k1(ej1Var.getContext(), true, gj1Var.e, ej1Var.c, (TL_stars.StarsTransaction) tacVar.H, ej1Var.b);
        } else if (obj3 instanceof TL_stats.BroadcastRevenueTransaction) {
            kj1.N(ej1Var.getContext(), ej1Var.c, (TL_stats.BroadcastRevenueTransaction) tacVar.H, gj1Var.e, ej1Var.b);
        }
    }

    @Override
    public final boolean j(long j, int i, int i2, int i3, zeb zebVar) {
        h82 h82Var = (h82) ((g82) this.b).T;
        ImageReceiver imageReceiver = h82Var.a;
        zebVar.c = imageReceiver;
        zebVar.l = imageReceiver;
        g82 g82Var = h82Var.H;
        zebVar.m = g82Var;
        boolean z = g82Var.w;
        h82 h82Var2 = h82Var.L.e;
        zebVar.a = h82Var2;
        zebVar.k = h82Var2.getAlpha();
        zebVar.h = 0.0f;
        zebVar.i = gl.q.y;
        zebVar.g = (View) h82Var.getParent();
        return true;
    }

    @Override
    public final void l(Exception exc) {
        ((eq0) this.b).setClickable(false);
    }

    @Override
    public final void m() {
        ChatsWidgetConfigActivity chatsWidgetConfigActivity = (ChatsWidgetConfigActivity) this.b;
        int i = ChatsWidgetConfigActivity.G;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", chatsWidgetConfigActivity.F);
        chatsWidgetConfigActivity.setResult(-1, intent);
        chatsWidgetConfigActivity.finish();
    }

    @Override
    public final void onComplete(Object obj) {
        jf2 jf2Var = (jf2) this.b;
        Pair pair = (Pair) obj;
        if (pair != null) {
            jf2Var.a.put((Long) pair.first, (Bitmap) pair.second);
        }
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        int i;
        int i2;
        rp6 rp6Var;
        m52 m52Var = (m52) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = m52Var.e;
        s12 s12Var = chatAttachAlertPhotoLayout.b;
        if (m52Var.a != null && !s12Var.P1 && chatAttachAlertPhotoLayout.Q != null) {
            ChatAttachAlertPhotoLayout.t1 = false;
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
                    int i4 = ChatAttachAlertPhotoLayout.x1;
                    ChatAttachAlertPhotoLayout.x1 = i4 - 1;
                    rp6Var = new rp6(i4, m52Var.a.getAbsolutePath(), 0, true, i3, i2);
                    rp6Var.E = (int) (((float) j) / 1000.0f);
                    rp6Var.c = str;
                    if (s12Var.N2 != 0) {
                        jp6 jp6Var = new jp6();
                        rp6Var.A = jp6Var;
                        jp6Var.l = true;
                        jp6Var.u = false;
                        jp6Var.v = 1.0f;
                    }
                    chatAttachAlertPhotoLayout.l0(rp6Var, false, false);
                }
            } catch (Exception unused2) {
                i = 0;
            }
            int i32 = i;
            int i42 = ChatAttachAlertPhotoLayout.x1;
            ChatAttachAlertPhotoLayout.x1 = i42 - 1;
            rp6Var = new rp6(i42, m52Var.a.getAbsolutePath(), 0, true, i32, i2);
            rp6Var.E = (int) (((float) j) / 1000.0f);
            rp6Var.c = str;
            if (s12Var.N2 != 0 && chatAttachAlertPhotoLayout.Q.isFrontface()) {
                jp6 jp6Var2 = new jp6();
                rp6Var.A = jp6Var2;
                jp6Var2.l = true;
                jp6Var2.u = false;
                jp6Var2.v = 1.0f;
            }
            chatAttachAlertPhotoLayout.l0(rp6Var, false, false);
        }
    }

    @Override
    public final boolean run() {
        TLRPC.Message message;
        fe5 fe5Var;
        ec2 ec2Var = (ec2) this.b;
        y57 y57Var = ec2Var.Q5;
        if (y57Var != null && (message = y57Var.k) != null) {
            if (y57Var.D != 29 || ((fe5Var = ec2Var.X5) != null && fe5Var.i)) {
                if ((message.noforwards && !y57.c3(message)) || ec2Var.Q5.R4() || ec2Var.Q5.y2()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void v(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        j49 y;
        cl1 cl1Var;
        fl1 fl1Var = (fl1) this.b;
        if (z && (y = fl1Var.J.y()) != null) {
            y57 y57Var = fl1Var.Q0;
            if (y57Var != null && !y57Var.o1) {
                y57Var.o1 = true;
                y.I(0, false, false);
                gl.d3(new bl1(y, (byte) 0));
                if (y57Var.n1 || fl1Var.M1) {
                    y57Var.n1 = false;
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
                        cl1Var.q(fl1Var, fl1Var.I1, videoSize);
                    }
                }
            } else if (y.b0 < 1) {
                y.stop();
                y.I(y.e[0] - 1, false, false);
            }
        }
    }

    @Override
    public final void w(hd hdVar, int i) {
        int i2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                ((ii1) obj).g0(hdVar);
                return;
            case 6:
                ((jm1) obj).run();
                return;
            case 8:
                cv1 cv1Var = ((qq1) obj).b;
                cv1Var.finishFragment();
                cv1Var.getNotificationCenter().k(128, cv1Var.e4);
                return;
            case 12:
                cv1 cv1Var2 = ((gt1) obj).a.R;
                i2 = ((e) cv1Var2).currentAccount;
                jf2.e(i2).a(cv1Var2.l6, true, true);
                return;
            case 13:
                ((ty1) obj).a.V0.p();
                return;
            case 15:
                ((gy1) obj).run();
                ce7.e1().edit().putBoolean("trimvoicehint", false).apply();
                return;
            case 19:
                ((g72) obj).b.dismiss();
                return;
            case 20:
                ((o62) obj).a.F.p();
                return;
            case 22:
                ((s92) obj).b.c0();
                return;
            case 23:
                ua2 ua2Var = (ua2) obj;
                boolean z = ua2Var.s;
                if (!z || ua2Var.h.linked_chat_id != 0) {
                    hd[] hdVarArr = {new hd(3, null, ua2Var.getParentActivity())};
                    TLRPC.TL_channels_setDiscussionGroup tL_channels_setDiscussionGroup = new TLRPC.TL_channels_setDiscussionGroup();
                    if (z) {
                        tL_channels_setDiscussionGroup.broadcast = ce7.i1(ua2Var.f);
                        tL_channels_setDiscussionGroup.group = new TLRPC.TL_inputChannelEmpty();
                    } else {
                        tL_channels_setDiscussionGroup.broadcast = new TLRPC.TL_inputChannelEmpty();
                        tL_channels_setDiscussionGroup.group = ce7.i1(ua2Var.f);
                    }
                    gl.e3(new ia2(ua2Var, hdVarArr, ua2Var.getConnectionsManager().sendRequest(tL_channels_setDiscussionGroup, new pl(ua2Var, hdVarArr, (byte) 21)), (byte) 0), 500L);
                    return;
                }
                return;
            default:
                ((ke) obj).a(1);
                return;
        }
    }

    @Override
    public final void x(long j, int i, v78 v78Var) {
        v78Var.run();
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public td1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void f(boolean z) {
    }

    @Override
    public final void onError(Throwable th) {
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override
    public final void z(int i, Drawable drawable) {
    }
}
