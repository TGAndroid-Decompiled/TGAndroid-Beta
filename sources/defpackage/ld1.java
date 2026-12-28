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
public final class ld1 implements re, xd1, xb3, b8f, a66, ac9, ol7, yr0, ww5, af9, CameraController.VideoTakeCallback, jg8, s22, vfb, mkb, ResultCallback, ey3 {
    public final byte a;
    public final Object b;

    public ld1(e51 e51Var, boolean z) {
        this.a = (byte) 10;
        this.b = e51Var;
    }

    @Override
    public final void a(yb3 yb3Var) {
        rf1 rf1Var = (rf1) yb3Var;
        rf1Var.clear();
        ((sf1) this.b).b.add(rf1Var);
    }

    @Override
    public final boolean b(mk4 mk4Var, int i, Bundle bundle) {
        xz1 xz1Var = (xz1) this.b;
        ChatActivityEnterView chatActivityEnterView = xz1Var.j2;
        if (chatActivityEnterView.o9) {
            return true;
        }
        int i2 = v21.a;
        if (Build.VERSION.SDK_INT >= 25 && (i & 1) != 0) {
            try {
                ((yw5) mk4Var.a).b();
            } catch (Exception unused) {
                return false;
            }
        }
        yw5 yw5Var = (yw5) mk4Var.a;
        if (!yw5Var.getDescription().hasMimeType("image/gif") && !vfa.w0(yw5Var.a(), null)) {
            xz1Var.K(yw5Var.a(), yw5Var.getDescription().getMimeType(0));
            return true;
        } else if (chatActivityEnterView.e()) {
            qk.I(chatActivityEnterView.G3, chatActivityEnterView.H3.a(), new y11(xz1Var, mk4Var, (byte) 23), chatActivityEnterView.N4);
            return true;
        } else {
            xz1Var.M(mk4Var, true, 0, 0);
            return true;
        }
    }

    @Override
    public final void d(ArrayList arrayList) {
        xq1 xq1Var = (xq1) this.b;
        yv1 yv1Var = xq1Var.p;
        if (yv1Var.getParentActivity() != null && yv1Var.getParentActivity() != null) {
            wq1 wq1Var = new wq1(xq1Var, yv1Var, yv1Var.getParentActivity(), yv1Var.Na, arrayList, (byte) 0);
            boolean g8 = yv1Var.g8();
            wq1Var.j0 = g8;
            wq1Var.h = g8;
            wq1Var.q0 = false;
            yv1Var.T5(false);
            yv1Var.showDialog(wq1Var);
        }
    }

    public final hf1 e(w37 w37Var) {
        InputStream inputStream;
        if1 if1Var = (if1) this.b;
        URL url = (URL) w37Var.b;
        String c = drh.c("CctTransportBackend");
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
        String str = (String) w37Var.d;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                yd3 yd3Var = if1Var.a;
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                r36 r36Var = (r36) yd3Var.b;
                x36 x36Var = new x36(bufferedWriter, r36Var.a, r36Var.b, r36Var.c, r36Var.d);
                x36Var.h((aa0) w37Var.c);
                x36Var.j();
                x36Var.b.flush();
                gZIPOutputStream.close();
                if (outputStream != null) {
                    outputStream.close();
                }
                int responseCode = httpURLConnection.getResponseCode();
                Integer valueOf = Integer.valueOf(responseCode);
                String c2 = drh.c("CctTransportBackend");
                if (Log.isLoggable(c2, 4)) {
                    Log.i(c2, String.format("Status Code: %d", valueOf));
                }
                drh.a(httpURLConnection.getHeaderField("Content-Type"), "CctTransportBackend", "Content-Type: %s");
                drh.a(httpURLConnection.getHeaderField("Content-Encoding"), "CctTransportBackend", "Content-Encoding: %s");
                if (responseCode != 302 && responseCode != 301 && responseCode != 307) {
                    if (responseCode != 200) {
                        return new hf1(responseCode, null, 0L);
                    }
                    InputStream inputStream2 = httpURLConnection.getInputStream();
                    try {
                        if ("gzip".equals(httpURLConnection.getHeaderField("Content-Encoding"))) {
                            inputStream = new GZIPInputStream(inputStream2);
                        } else {
                            inputStream = inputStream2;
                        }
                        hf1 hf1Var = new hf1(responseCode, null, gc0.a(new BufferedReader(new InputStreamReader(inputStream))).a);
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (inputStream2 != null) {
                            inputStream2.close();
                        }
                        return hf1Var;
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
                return new hf1(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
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
            drh.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new hf1(500, null, 0L);
        } catch (UnknownHostException e2) {
            e = e2;
            drh.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new hf1(500, null, 0L);
        } catch (IOException e3) {
            e = e3;
            drh.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new hf1(400, null, 0L);
        } catch (w64 e4) {
            e = e4;
            drh.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new hf1(400, null, 0L);
        }
    }

    @Override
    public final boolean f(int i, View view) {
        Object O;
        b52 b52Var = (b52) this.b;
        of9 adapter = b52Var.N.getAdapter();
        t42 t42Var = b52Var.P;
        if (adapter == t42Var) {
            O = t42Var.E(i);
        } else {
            a52 a52Var = b52Var.S;
            O = a52Var.O(a52Var.S(i), a52Var.Q(i));
        }
        return b52Var.i0(view, O);
    }

    public final void g(String str) {
        yv1 yv1Var = ((ku1) this.b).U;
        if (str.startsWith("@")) {
            yv1Var.getMessagesController().O3(str.substring(1), yv1Var, 0, null);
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
            zm3 zm3Var = new zm3(null);
            zm3Var.s2 = str;
            yv1Var.presentFragment(zm3Var);
        }
    }

    @Override
    public final float get() {
        return ((n22) this.b).getBottom();
    }

    @Override
    public final boolean h(long j, int i, int i2, int i3, nkb nkbVar) {
        r92 r92Var = (r92) ((q92) this.b).T;
        ImageReceiver imageReceiver = r92Var.a;
        nkbVar.c = imageReceiver;
        nkbVar.l = imageReceiver;
        q92 q92Var = r92Var.K;
        nkbVar.m = q92Var;
        boolean z = q92Var.w;
        r92 r92Var2 = r92Var.O.e;
        nkbVar.a = r92Var2;
        nkbVar.k = r92Var2.getAlpha();
        nkbVar.h = 0.0f;
        nkbVar.i = nm.q.y;
        nkbVar.g = (View) r92Var.getParent();
        return true;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        sk1 sk1Var = (sk1) this.b;
        d3f d3fVar = (d3f) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        uk1 uk1Var = sk1Var.f;
        Object obj3 = d3fVar.H;
        if (obj3 instanceof TL_stars.StarsTransaction) {
            s7b.t1(sk1Var.getContext(), true, uk1Var.f, sk1Var.c, (TL_stars.StarsTransaction) d3fVar.H, sk1Var.b);
        } else if (obj3 instanceof TL_stats.BroadcastRevenueTransaction) {
            yk1.N(sk1Var.getContext(), sk1Var.c, (TL_stats.BroadcastRevenueTransaction) d3fVar.H, uk1Var.f, sk1Var.b);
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
    public final void n(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                yv1 yv1Var = ((vr1) ((e51) obj).c).b;
                yv1Var.Sa(yv1Var.w4, true);
                return;
            case 11:
                yv1 yv1Var2 = (yv1) ((yt1) obj).l1;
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
                uh2 uh2Var = (uh2) ((yt1) obj).l1;
                if (z && uh2.k0(uh2Var) != null) {
                    e eVar = (e) uh2.m0(uh2Var).getFragmentStack().get(uh2.l0(uh2Var).getFragmentStack().size() - 2);
                    if (eVar instanceof ab2) {
                        eVar.removeSelfFromStack();
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", uh2Var.Q);
                        ab2 ab2Var = new ab2(bundle);
                        ab2Var.y0(uh2Var.r);
                        ((ActionBarLayout) uh2.o0(uh2Var)).b(uh2.n0(uh2Var).getFragmentStack().size() - 1, ab2Var);
                        uh2Var.finishFragment();
                        ab2Var.c.j(76, 0L, null);
                        return;
                    }
                    uh2Var.finishFragment();
                    return;
                }
                return;
        }
    }

    @Override
    public final void o(Exception exc) {
        ((as0) this.b).setClickable(false);
    }

    @Override
    public final void onComplete(Object obj) {
        sg2 sg2Var = (sg2) this.b;
        Pair pair = (Pair) obj;
        if (pair != null) {
            sg2Var.a.put((Long) pair.first, (Bitmap) pair.second);
        }
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        int i;
        int i2;
        uu6 uu6Var;
        o62 o62Var = (o62) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = o62Var.e;
        v22 v22Var = chatAttachAlertPhotoLayout.d;
        if (o62Var.a != null && !v22Var.Z0 && chatAttachAlertPhotoLayout.h0 != null) {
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
                    uu6Var = new uu6(i4, o62Var.a.getAbsolutePath(), 0, true, i3, i2);
                    uu6Var.E = (int) (((float) j) / 1000.0f);
                    uu6Var.c = str;
                    if (v22Var.c2 != 0) {
                        nu6 nu6Var = new nu6();
                        uu6Var.A = nu6Var;
                        nu6Var.l = true;
                        nu6Var.u = false;
                        nu6Var.v = 1.0f;
                    }
                    chatAttachAlertPhotoLayout.I0(uu6Var, false, false);
                }
            } catch (Exception unused2) {
                i = 0;
            }
            int i32 = i;
            int i42 = ChatAttachAlertPhotoLayout.X1;
            ChatAttachAlertPhotoLayout.X1 = i42 - 1;
            uu6Var = new uu6(i42, o62Var.a.getAbsolutePath(), 0, true, i32, i2);
            uu6Var.E = (int) (((float) j) / 1000.0f);
            uu6Var.c = str;
            if (v22Var.c2 != 0 && chatAttachAlertPhotoLayout.h0.isFrontface()) {
                nu6 nu6Var2 = new nu6();
                uu6Var.A = nu6Var2;
                nu6Var2.l = true;
                nu6Var2.u = false;
                nu6Var2.v = 1.0f;
            }
            chatAttachAlertPhotoLayout.I0(uu6Var, false, false);
        }
    }

    @Override
    public final void s(long j, int i, le8 le8Var) {
        le8Var.run();
    }

    @Override
    public final void u(ze zeVar, int i) {
        int i2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                xjb xjbVar = ((njb) ((od1) obj)).V1;
                mjb mjbVar = xjbVar.b1;
                if (mjbVar != null) {
                    mjbVar.s(null, null, true);
                }
                bjb bjbVar = xjbVar.z1;
                if (bjbVar != null) {
                    bjbVar.h0();
                }
                njb njbVar = xjbVar.g1;
                if (njbVar != null) {
                    njbVar.setHasRoundVideo(false);
                }
                kgb kgbVar = xjbVar.O1;
                if (kgbVar != null) {
                    File file = kgbVar.o0;
                    if (file != null) {
                        try {
                            file.delete();
                        } catch (Exception unused) {
                        }
                        kgbVar = xjbVar.O1;
                        kgbVar.o0 = null;
                    }
                    if (kgbVar.p0 != null) {
                        try {
                            new File(xjbVar.O1.p0).delete();
                        } catch (Exception unused2) {
                        }
                        xjbVar.O1.p0 = null;
                        return;
                    }
                    return;
                }
                return;
            case 4:
                ((uj1) obj).o0(zeVar);
                return;
            case 7:
                ((gn1) obj).run();
                return;
            case 9:
                yv1 yv1Var = ((vr1) obj).b;
                yv1Var.finishFragment();
                yv1Var.getNotificationCenter().k(130, yv1Var.i4);
                return;
            case 13:
                yv1 yv1Var2 = ((eu1) obj).a.U;
                i2 = ((e) yv1Var2).currentAccount;
                sg2.e(i2).a(yv1Var2.q6, true, true);
                return;
            case 14:
                ((sz1) obj).a.Y0.p();
                return;
            case 16:
                ((az1) obj).run();
                gj7.g1().edit().putBoolean("trimvoicehint", false).apply();
                return;
            case 20:
                ((v72) obj).a.T.p();
                return;
            case 24:
                ((nb2) ((gb2) obj).c).n0();
                return;
            case 25:
                dc2 dc2Var = (dc2) obj;
                boolean z = dc2Var.s;
                if (!z || dc2Var.h.linked_chat_id != 0) {
                    ze[] zeVarArr = {new ze(3, null, dc2Var.getParentActivity())};
                    ?? tLMethod = new TLMethod();
                    if (z) {
                        tLMethod.broadcast = gj7.k1(dc2Var.f);
                        tLMethod.group = new TLObject();
                    } else {
                        tLMethod.broadcast = new TLObject();
                        tLMethod.group = gj7.k1(dc2Var.f);
                    }
                    nm.i3(new vb2(dc2Var, zeVarArr, dc2Var.getConnectionsManager().sendRequest(tLMethod, new wm(dc2Var, zeVarArr, (byte) 21)), (byte) 0), 500L);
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

    public ld1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final long get() {
        return ((l92) this.b).g;
    }

    @Override
    public final void c(boolean z) {
    }

    @Override
    public final void onError(Throwable th) {
    }
}
