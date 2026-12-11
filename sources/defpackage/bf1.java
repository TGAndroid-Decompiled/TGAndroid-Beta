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
public final class bf1 implements ac3, ud, vkc, at5, s46, jb9, qk7, lr0, sv5, oe9, CameraController.VideoTakeCallback, mf8, y22, qkb, rn4, ResultCallback, zw3, o7 {
    public final byte a;
    public final Object b;

    public bf1(xr1 xr1Var, boolean z) {
        this.a = (byte) 9;
        this.b = xr1Var;
    }

    @Override
    public final void a(bc3 bc3Var) {
        mf1 mf1Var = (mf1) bc3Var;
        mf1Var.clear();
        ((nf1) this.b).b.add(mf1Var);
    }

    @Override
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        z99 y;
        jm1 jm1Var;
        mm1 mm1Var = (mm1) this.b;
        if (z && (y = mm1Var.I.y()) != null) {
            ca7 ca7Var = mm1Var.P0;
            if (ca7Var != null && !ca7Var.o1) {
                ca7Var.o1 = true;
                y.J(0, false, false);
                am.f3(new im1(y, (byte) 0));
                if (ca7Var.n1 || mm1Var.L1) {
                    ca7Var.n1 = false;
                    mm1Var.L1 = false;
                    try {
                        mm1Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    if (mm1Var.getContext() instanceof LaunchActivity) {
                        ((LaunchActivity) mm1Var.getContext()).w0.c(false);
                    }
                    TLRPC.VideoSize videoSize = mm1Var.I1;
                    if (videoSize != null && (jm1Var = mm1Var.f1) != null) {
                        jm1Var.p(mm1Var, mm1Var.H1, videoSize);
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
        tq1 tq1Var = (tq1) this.b;
        hw1 hw1Var = tq1Var.p;
        if (hw1Var.getParentActivity() != null && hw1Var.getParentActivity() != null) {
            sq1 sq1Var = new sq1(tq1Var, hw1Var, hw1Var.getParentActivity(), hw1Var.Ha, arrayList);
            boolean Y7 = hw1Var.Y7();
            sq1Var.g0 = Y7;
            sq1Var.h = Y7;
            sq1Var.n0 = false;
            hw1Var.N5(false);
            hw1Var.showDialog(sq1Var);
        }
    }

    public final cf1 c(x27 x27Var) {
        InputStream inputStream;
        df1 df1Var = (df1) this.b;
        URL url = (URL) x27Var.b;
        String c = v1f.c("CctTransportBackend");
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
        String str = (String) x27Var.d;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                dd3 dd3Var = df1Var.a;
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                j26 j26Var = (j26) dd3Var.b;
                p26 p26Var = new p26(bufferedWriter, j26Var.a, j26Var.b, j26Var.c, j26Var.d);
                p26Var.h((g90) x27Var.c);
                p26Var.j();
                p26Var.b.flush();
                gZIPOutputStream.close();
                if (outputStream != null) {
                    outputStream.close();
                }
                int responseCode = httpURLConnection.getResponseCode();
                Integer valueOf = Integer.valueOf(responseCode);
                String c2 = v1f.c("CctTransportBackend");
                if (Log.isLoggable(c2, 4)) {
                    Log.i(c2, String.format("Status Code: %d", valueOf));
                }
                v1f.a(httpURLConnection.getHeaderField("Content-Type"), "CctTransportBackend", "Content-Type: %s");
                v1f.a(httpURLConnection.getHeaderField("Content-Encoding"), "CctTransportBackend", "Content-Encoding: %s");
                if (responseCode != 302 && responseCode != 301 && responseCode != 307) {
                    if (responseCode != 200) {
                        return new cf1(responseCode, null, 0L);
                    }
                    InputStream inputStream2 = httpURLConnection.getInputStream();
                    try {
                        if ("gzip".equals(httpURLConnection.getHeaderField("Content-Encoding"))) {
                            inputStream = new GZIPInputStream(inputStream2);
                        } else {
                            inputStream = inputStream2;
                        }
                        cf1 cf1Var = new cf1(responseCode, null, mb0.a(new BufferedReader(new InputStreamReader(inputStream))).a);
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (inputStream2 != null) {
                            inputStream2.close();
                        }
                        return cf1Var;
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
                return new cf1(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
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
            v1f.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new cf1(500, null, 0L);
        } catch (UnknownHostException e2) {
            e = e2;
            v1f.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new cf1(500, null, 0L);
        } catch (IOException e3) {
            e = e3;
            v1f.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new cf1(400, null, 0L);
        } catch (y54 e4) {
            e = e4;
            v1f.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new cf1(400, null, 0L);
        }
    }

    @Override
    public final boolean d(int i, View view) {
        Object O;
        h52 h52Var = (h52) this.b;
        df9 adapter = h52Var.K.getAdapter();
        z42 z42Var = h52Var.M;
        if (adapter == z42Var) {
            O = z42Var.E(i);
        } else {
            g52 g52Var = h52Var.P;
            O = g52Var.O(g52Var.S(i), g52Var.Q(i));
        }
        return h52Var.h0(view, O);
    }

    @Override
    public final boolean e(dd3 dd3Var, int i, Bundle bundle) {
        d02 d02Var = (d02) this.b;
        ChatActivityEnterView chatActivityEnterView = d02Var.g2;
        if (chatActivityEnterView.S7) {
            return true;
        }
        int i2 = l21.a;
        if (Build.VERSION.SDK_INT >= 25 && (i & 1) != 0) {
            try {
                ((uv5) dd3Var.b).g();
            } catch (Exception unused) {
                return false;
            }
        }
        uv5 uv5Var = (uv5) dd3Var.b;
        if (!uv5Var.getDescription().hasMimeType("image/gif") && !ifa.w0(uv5Var.e(), null)) {
            d02Var.K(uv5Var.e(), uv5Var.getDescription().getMimeType(0));
            return true;
        } else if (chatActivityEnterView.c()) {
            ck.I(chatActivityEnterView.D3, chatActivityEnterView.E3.a(), new q11(d02Var, dd3Var, (byte) 23), chatActivityEnterView.K4);
            return true;
        } else {
            d02Var.M(dd3Var, true, 0, 0);
            return true;
        }
    }

    @Override
    public final void f(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                hw1 hw1Var = ((xr1) obj).b.b;
                hw1Var.Ia(hw1Var.s4, true);
                return;
            case 10:
                hw1 hw1Var2 = ((eu1) obj).i1;
                if (z) {
                    hw1Var2.j6();
                    UndoView undoView = hw1Var2.N3;
                    if (undoView != null) {
                        undoView.j(76, 0L, null);
                        return;
                    }
                    return;
                }
                return;
            default:
                zh2 zh2Var = ((rh2) obj).i1;
                if (z && zh2.d0(zh2Var) != null) {
                    e eVar = (e) zh2.f0(zh2Var).getFragmentStack().get(zh2.e0(zh2Var).getFragmentStack().size() - 2);
                    if (eVar instanceof cb2) {
                        eVar.removeSelfFromStack();
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", zh2Var.N);
                        cb2 cb2Var = new cb2(bundle);
                        cb2Var.r0(zh2Var.r);
                        ((ActionBarLayout) zh2.h0(zh2Var)).b(zh2.g0(zh2Var).getFragmentStack().size() - 1, cb2Var);
                        zh2Var.finishFragment();
                        cb2Var.c.j(76, 0L, null);
                        return;
                    }
                    zh2Var.finishFragment();
                    return;
                }
                return;
        }
    }

    public final void g(String str) {
        hw1 hw1Var = ((qu1) this.b).R;
        if (str.startsWith("@")) {
            hw1Var.getMessagesController().I3(str.substring(1), hw1Var, 0, null);
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            if (str.startsWith("/")) {
                hw1Var.a0.K1(null, str, false, false);
                if (hw1Var.a0.getFieldText() == null) {
                    hw1Var.E7(false);
                    return;
                }
                return;
            }
            hw1Var.Pa(0, str, null, null, false);
        } else {
            am3 am3Var = new am3(null);
            am3Var.p2 = str;
            hw1Var.presentFragment(am3Var);
        }
    }

    @Override
    public final float get() {
        return ((t22) this.b).getBottom();
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        mk1 mk1Var = (mk1) this.b;
        ggc ggcVar = (ggc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        ok1 ok1Var = mk1Var.f;
        Object obj3 = ggcVar.H;
        if (obj3 instanceof TL_stars.StarsTransaction) {
            t7b.m1(mk1Var.getContext(), true, ok1Var.f, mk1Var.c, (TL_stars.StarsTransaction) ggcVar.H, mk1Var.b);
        } else if (obj3 instanceof TL_stats.BroadcastRevenueTransaction) {
            sk1.N(mk1Var.getContext(), mk1Var.c, (TL_stats.BroadcastRevenueTransaction) ggcVar.H, ok1Var.f, mk1Var.b);
        }
    }

    @Override
    public final void j(int i) {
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
    public final void l() {
        ChatsWidgetConfigActivity chatsWidgetConfigActivity = (ChatsWidgetConfigActivity) this.b;
        int i = ChatsWidgetConfigActivity.G;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", chatsWidgetConfigActivity.F);
        chatsWidgetConfigActivity.setResult(-1, intent);
        chatsWidgetConfigActivity.finish();
    }

    @Override
    public final boolean o(long j, int i, int i2, int i3, rkb rkbVar) {
        w92 w92Var = (w92) ((v92) this.b).T;
        ImageReceiver imageReceiver = w92Var.a;
        rkbVar.c = imageReceiver;
        rkbVar.l = imageReceiver;
        v92 v92Var = w92Var.H;
        rkbVar.m = v92Var;
        boolean z = v92Var.w;
        w92 w92Var2 = w92Var.L.e;
        rkbVar.a = w92Var2;
        rkbVar.k = w92Var2.getAlpha();
        rkbVar.h = 0.0f;
        rkbVar.i = am.q.y;
        rkbVar.g = (View) w92Var.getParent();
        return true;
    }

    @Override
    public final void onComplete(Object obj) {
        yg2 yg2Var = (yg2) this.b;
        Pair pair = (Pair) obj;
        if (pair != null) {
            yg2Var.a.put((Long) pair.first, (Bitmap) pair.second);
        }
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        int i;
        int i2;
        vt6 vt6Var;
        w62 w62Var = (w62) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w62Var.e;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        if (w62Var.a != null && !b32Var.W0 && chatAttachAlertPhotoLayout.e0 != null) {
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
                    vt6Var = new vt6(i4, w62Var.a.getAbsolutePath(), 0, true, i3, i2);
                    vt6Var.E = (int) (((float) j) / 1000.0f);
                    vt6Var.c = str;
                    if (b32Var.Z1 != 0) {
                        nt6 nt6Var = new nt6();
                        vt6Var.A = nt6Var;
                        nt6Var.l = true;
                        nt6Var.u = false;
                        nt6Var.v = 1.0f;
                    }
                    chatAttachAlertPhotoLayout.C0(vt6Var, false, false);
                }
            } catch (Exception unused2) {
                i = 0;
            }
            int i32 = i;
            int i42 = ChatAttachAlertPhotoLayout.N1;
            ChatAttachAlertPhotoLayout.N1 = i42 - 1;
            vt6Var = new vt6(i42, w62Var.a.getAbsolutePath(), 0, true, i32, i2);
            vt6Var.E = (int) (((float) j) / 1000.0f);
            vt6Var.c = str;
            if (b32Var.Z1 != 0 && chatAttachAlertPhotoLayout.e0.isFrontface()) {
                nt6 nt6Var2 = new nt6();
                vt6Var.A = nt6Var2;
                nt6Var2.l = true;
                nt6Var2.u = false;
                nt6Var2.v = 1.0f;
            }
            chatAttachAlertPhotoLayout.C0(vt6Var, false, false);
        }
    }

    @Override
    public final void p(ce ceVar, int i) {
        int i2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                ((pj1) obj).h0(ceVar);
                return;
            case 6:
                ((pn1) obj).run();
                return;
            case 8:
                hw1 hw1Var = ((yr1) obj).b;
                hw1Var.finishFragment();
                hw1Var.getNotificationCenter().k(130, hw1Var.e4);
                return;
            case 12:
                hw1 hw1Var2 = ((lu1) obj).a.R;
                i2 = ((e) hw1Var2).currentAccount;
                yg2.e(i2).a(hw1Var2.l6, true, true);
                return;
            case 13:
                ((xz1) obj).a.V0.p();
                return;
            case 15:
                ((gz1) obj).run();
                li7.e1().edit().putBoolean("trimvoicehint", false).apply();
                return;
            case 19:
                ((c82) obj).a.Q.p();
                return;
            case 22:
                ((ib2) obj).b.f0();
                return;
            case 23:
                kc2 kc2Var = (kc2) obj;
                boolean z = kc2Var.s;
                if (!z || kc2Var.h.linked_chat_id != 0) {
                    ce[] ceVarArr = {new ce(3, null, kc2Var.getParentActivity())};
                    TLRPC.TL_channels_setDiscussionGroup tL_channels_setDiscussionGroup = new TLRPC.TL_channels_setDiscussionGroup();
                    if (z) {
                        tL_channels_setDiscussionGroup.broadcast = li7.i1(kc2Var.f);
                        tL_channels_setDiscussionGroup.group = new TLRPC.TL_inputChannelEmpty();
                    } else {
                        tL_channels_setDiscussionGroup.broadcast = new TLRPC.TL_inputChannelEmpty();
                        tL_channels_setDiscussionGroup.group = li7.i1(kc2Var.f);
                    }
                    am.g3(new yb2(kc2Var, ceVarArr, kc2Var.getConnectionsManager().sendRequest(tL_channels_setDiscussionGroup, new jm(kc2Var, ceVarArr, (byte) 21)), (byte) 0), 500L);
                    return;
                }
                return;
            default:
                ((ef) obj).a(1);
                return;
        }
    }

    @Override
    public final void r(Exception exc) {
        ((nr0) this.b).setClickable(false);
    }

    @Override
    public final boolean run() {
        TLRPC.Message message;
        si5 si5Var;
        td2 td2Var = (td2) this.b;
        ca7 ca7Var = td2Var.S5;
        if (ca7Var != null && (message = ca7Var.k) != null) {
            if (ca7Var.D != 29 || ((si5Var = td2Var.Z5) != null && si5Var.i)) {
                if ((message.noforwards && !ca7.d3(message)) || td2Var.S5.S4() || td2Var.S5.z2()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void x(long j, int i, id8 id8Var) {
        id8Var.run();
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public bf1(Object obj, byte b) {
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
    public final void y0(int i, Drawable drawable) {
    }
}
