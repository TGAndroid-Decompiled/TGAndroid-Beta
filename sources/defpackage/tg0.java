package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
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
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.LaunchActivity;
public final class tg0 implements fd, d94, y56, lgc, hgc, ha9, qu7, m3d, i28, zk0, ga9, ooa, noa, tqa, egb, v99, CameraView.CameraViewDelegate, kc1 {
    public final byte a;
    public final Object b;

    public tg0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void B(int i, float f, float f2, e94 e94Var) {
        ((Switch) this.b).invalidate();
    }

    @Override
    public final a7d O(View view, a7d a7dVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                os5 I0 = hl.I0(a7dVar, false);
                sr0 sr0Var = ((rr0) obj).d;
                int i = I0.a;
                int i2 = I0.b;
                int i3 = I0.c;
                int i4 = I0.d;
                Rect rect = sr0Var.x;
                if (rect.left != i || rect.top != i2 || rect.right != i3 || rect.bottom != i4) {
                    rect.set(i, i2, i3, i4);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) sr0Var.n.getLayoutParams();
                    layoutParams.bottomMargin = rect.bottom;
                    layoutParams.leftMargin = rect.left;
                    layoutParams.rightMargin = rect.right;
                    sr0Var.requestLayout();
                    sr0Var.h();
                }
                return a7d.b;
            case 15:
                hy0 hy0Var = (hy0) obj;
                hy0Var.s = a7dVar.a.f(2).d;
                hy0Var.invalidate();
                return a7d.b;
            default:
                os5 I02 = hl.I0(a7dVar, false);
                o11 o11Var = ((p11) obj).a;
                if (o11Var != null) {
                    o11Var.setPadding(I02.a, I02.b, I02.c, I02.d);
                }
                view.requestLayout();
                return a7d.b;
        }
    }

    @Override
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        ra9 ra9Var = (ra9) recyclerView;
        uk0.a(ra9Var, canvas, rectF, ra9Var, (poa) this.b);
    }

    @Override
    public final float b(RecyclerView recyclerView) {
        return poa.j(recyclerView);
    }

    public final td1 c(wz6 wz6Var) {
        InputStream inputStream;
        ud1 ud1Var = (ud1) this.b;
        URL url = (URL) wz6Var.b;
        String c = jxe.c("CctTransportBackend");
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
        String str = (String) wz6Var.d;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                bj4 bj4Var = ud1Var.a;
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                zy5 zy5Var = (zy5) bj4Var.b;
                fz5 fz5Var = new fz5(bufferedWriter, zy5Var.a, zy5Var.b, zy5Var.c, zy5Var.d);
                fz5Var.h((y70) wz6Var.c);
                fz5Var.j();
                fz5Var.b.flush();
                gZIPOutputStream.close();
                if (outputStream != null) {
                    outputStream.close();
                }
                int responseCode = httpURLConnection.getResponseCode();
                Integer valueOf = Integer.valueOf(responseCode);
                String c2 = jxe.c("CctTransportBackend");
                if (Log.isLoggable(c2, 4)) {
                    Log.i(c2, String.format("Status Code: %d", valueOf));
                }
                jxe.a(httpURLConnection.getHeaderField("Content-Type"), "CctTransportBackend", "Content-Type: %s");
                jxe.a(httpURLConnection.getHeaderField("Content-Encoding"), "CctTransportBackend", "Content-Encoding: %s");
                if (responseCode != 302 && responseCode != 301 && responseCode != 307) {
                    if (responseCode != 200) {
                        return new td1(responseCode, null, 0L);
                    }
                    InputStream inputStream2 = httpURLConnection.getInputStream();
                    try {
                        if ("gzip".equals(httpURLConnection.getHeaderField("Content-Encoding"))) {
                            inputStream = new GZIPInputStream(inputStream2);
                        } else {
                            inputStream = inputStream2;
                        }
                        td1 td1Var = new td1(responseCode, null, ea0.a(new BufferedReader(new InputStreamReader(inputStream))).a);
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (inputStream2 != null) {
                            inputStream2.close();
                        }
                        return td1Var;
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
                return new td1(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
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
        } catch (a44 e) {
            e = e;
            jxe.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new td1(400, null, 0L);
        } catch (ConnectException e2) {
            e = e2;
            jxe.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new td1(500, null, 0L);
        } catch (UnknownHostException e3) {
            e = e3;
            jxe.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new td1(500, null, 0L);
        } catch (IOException e4) {
            e = e4;
            jxe.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new td1(400, null, 0L);
        }
    }

    @Override
    public final boolean d(int i, View view) {
        vja vjaVar = ((gr0) this.b).a0;
        if (!vjaVar.H.F1 && (view instanceof cna)) {
            a77 messageObject = ((cna) view).getMessageObject();
            if (vjaVar.c(messageObject)) {
                vjaVar.g(messageObject);
                return true;
            }
            vjaVar.e(messageObject);
            return true;
        }
        return false;
    }

    @Override
    public final void e() {
        ((n05) this.b).g();
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 8:
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                ((vo0) obj3).Z((acc) obj);
                return;
            default:
                zs0 zs0Var = (zs0) obj3;
                acc accVar = (acc) obj;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                at0 at0Var = zs0Var.r;
                if (accVar.H instanceof TL_stars.StarsTransaction) {
                    h3b.k1(zs0Var.getContext(), true, at0Var.b, at0.b0(at0Var), (TL_stars.StarsTransaction) accVar.H, at0.c0(at0Var));
                    return;
                } else if (zs0Var.h) {
                    zs0Var.h = false;
                    zs0Var.a();
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final Object g(Integer num, Object obj) {
        vja vjaVar = (vja) this.b;
        Integer num2 = (Integer) obj;
        if (num.intValue() == -1) {
            new jr0(vjaVar.a, xd6.M0(2131746412, null), new df2(vjaVar, (byte) 8)).show();
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        e61 e61Var = (e61) this.b;
        ArrayList arrayList = e61Var.c;
        if (((d61) arrayList.get(i)).a == 1) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("onlySelect", true);
            bundle.putBoolean("checkCanWrite", false);
            int i2 = e61Var.e;
            if (i2 == 1) {
                bundle.putInt("dialogsType", 6);
            } else if (i2 == 2) {
                bundle.putInt("dialogsType", 5);
            } else {
                bundle.putInt("dialogsType", 4);
            }
            bundle.putBoolean("allowGlobalSearch", false);
            gk3 gk3Var = new gk3(bundle);
            gk3Var.E2 = new i01(e61Var, gk3Var, (byte) 3);
            e61Var.presentFragment(gk3Var);
        } else if (((d61) arrayList.get(i)).a == 2) {
            v51 v51Var = ((d61) arrayList.get(i)).c;
            sz5 sz5Var = new sz5(e61Var, view.getContext());
            sz5Var.h(false);
            sz5Var.setParentWindow(jj.N(e61Var, sz5Var, view, f, f2));
            sz5Var.setCallback(new b61(e61Var, v51Var, (byte) 1));
        } else if (((d61) arrayList.get(i)).a == 4) {
            id idVar = jj.L(e61Var.getParentActivity(), xd6.M0(2131747632, null), xd6.M0(2131747633, null), xd6.M0(2131751555, null), new fv0(e61Var, (byte) 11), null).a;
            idVar.show();
            idVar.h();
        }
    }

    @Override
    public final RecyclerView i(View view) {
        return ((m61) this.b).a(view);
    }

    @Override
    public final void j(k28 k28Var) {
        BubbleActivity bubbleActivity = (BubbleActivity) this.b;
        BubbleActivity bubbleActivity2 = BubbleActivity.b0;
        qia.B = false;
        Intent intent = bubbleActivity.V;
        if (intent != null) {
            bubbleActivity.z(intent, bubbleActivity.W, bubbleActivity.Y, true, bubbleActivity.X);
            bubbleActivity.V = null;
        }
        bubbleActivity.T.e0();
        lq7.e().k(lq7.o0, k28Var);
    }

    @Override
    public final void k(WebView webView, qx qxVar, Uri uri, boolean z, gx5 gx5Var) {
        String uri2;
        nv0 nv0Var = (nv0) this.b;
        rv0 rv0Var = nv0Var.R;
        if (webView == nv0Var && rv0Var != null) {
            if (webView == rv0Var.a && !qxVar.b) {
                if (uri == null) {
                    uri2 = null;
                } else {
                    uri2 = uri.toString();
                }
                String i = rv0.i(uri2);
                if (rv0Var.u0 && (TextUtils.isEmpty(rv0Var.H0) || !TextUtils.equals(rv0Var.H0, i) || !TextUtils.equals(rv0Var.H0, rv0Var.getOriginHost()))) {
                    rv0Var.e("onBotWebMessage ignored: untrusted origin");
                    return;
                }
                pv0 d = rv0Var.d();
                try {
                    qxVar.b(0);
                    String str = (String) qxVar.c;
                    if (str != null && str.length() <= 1048576) {
                        JSONObject jSONObject = new JSONObject(str);
                        String string = jSONObject.getString("eventType");
                        if (!string.isEmpty() && string.length() <= 128) {
                            hl.d3(new vc7(rv0Var, webView, d, string, jSONObject.optString("eventData", null), (byte) 7));
                            return;
                        } else {
                            rv0Var.e("onBotWebMessage ignored: invalid event type");
                            return;
                        }
                    }
                    rv0Var.e("onBotWebMessage ignored: invalid payload length");
                    return;
                } catch (JSONException e) {
                    ed4.g(e, true);
                    return;
                }
            }
            rv0Var.e("onBotWebMessage ignored: invalid source or payload");
        }
    }

    @Override
    public final void l(int i) {
        qia.q().edit().putInt("cache_limit", ((Integer) ((ArrayList) this.b).get(i)).intValue()).apply();
    }

    @Override
    public final void n(Canvas canvas, RectF rectF, float f) {
        l81 l81Var = (l81) ((pdd) this.b).b;
        Paint paint = l81Var.x;
        TextPaint textPaint = l81Var.e;
        paint.setAlpha((int) (80.0f * f));
        float S1 = hl.S1(0.0f, Math.min(rectF.width(), rectF.height()) / 2.0f, f);
        canvas.drawRoundRect(rectF, S1, S1, paint);
        float i = Utilities.i((f - 0.5f) / 0.5f, 1.0f, 0.0f);
        if (i > 0.0f) {
            int alpha = textPaint.getAlpha();
            textPaint.setAlpha((int) (alpha * i));
            canvas.save();
            float min = Math.min(2.0f, Math.min(rectF.height(), rectF.width()) / hl.M(44.0f));
            canvas.scale(min, min, rectF.centerX(), rectF.centerY());
            canvas.drawText(Integer.toString(l81Var.i0 + 1), rectF.centerX(), rectF.centerY() + hl.M(5.0f), textPaint);
            canvas.restore();
            textPaint.setAlpha(alpha);
        }
    }

    @Override
    public final void onCameraInit() {
        na1 na1Var = (na1) this.b;
        HandlerThread handlerThread = na1Var.e;
        handlerThread.start();
        na1Var.f = new Handler(handlerThread.getLooper());
        hl.e3(na1Var.f0, 0L);
        if (na1Var.e0()) {
            pta ptaVar = na1Var.F;
            if (ptaVar != null) {
                ptaVar.d();
                na1Var.F = null;
            }
            pta ptaVar2 = new pta(new yl4(0.0f));
            na1Var.F = ptaVar2;
            ptaVar2.b(new ha1(na1Var, (byte) 1));
            na1Var.F.a(new iw0(na1Var, (byte) 3));
            na1Var.F.m = new qta(500.0f);
            na1Var.F.m.a(0.8f);
            na1Var.F.m.b(250.0f);
            na1Var.F.h();
        }
    }

    @Override
    public final void p(Canvas canvas, int i) {
        ((a21) this.b).dispatchDrawImplBlur(canvas, i);
    }

    @Override
    public final void q(RecyclerView recyclerView) {
        jl9.d(recyclerView);
    }

    @Override
    public final boolean r(View view) {
        return false;
    }

    @Override
    public final void u(id idVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ug0 ug0Var = (ug0) obj;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    ug0Var.startActivity(intent);
                    return;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            case 3:
                ((g6a) obj).run();
                return;
            case 4:
                ((g6a) obj).run();
                return;
            case 5:
                ((zw4) obj).run();
                return;
            case 6:
                TLRPC.TL_payments_giveawayInfoResults tL_payments_giveawayInfoResults = (TLRPC.TL_payments_giveawayInfoResults) obj;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    lx4.a1(Q, tL_payments_giveawayInfoResults.gift_code_slug, null);
                    return;
                }
                return;
            case 14:
                ((vc7) obj).run();
                return;
            case 22:
                s61 s61Var = (s61) obj;
                r61 r61Var = new r61((byte) 0, s61Var.getContext(), false);
                r61Var.J();
                r61Var.c0 = false;
                r61Var.setCancelable(false);
                Context context = s61Var.getContext();
                st stVar = new st(context, (byte) 4);
                ?? imageView = new ImageView(context);
                imageView.setAutoRepeat(true);
                imageView.f(2131624313, 150, 150, null);
                stVar.addView((View) imageView, rwe.d(150, 150.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
                imageView.d();
                in inVar = new in(context, false, true, true);
                stVar.b = inVar;
                v43 v43Var = v43.g;
                inVar.b(0.35f, 120L, v43Var);
                inVar.setGravity(1);
                int i2 = xrb.j5;
                vsb.U(inVar, i2, null);
                inVar.setTextSize(hl.M(24.0f));
                inVar.setTypeface(hl.o());
                stVar.addView(inVar, rwe.d(-1, 32.0f, 49, 0.0f, 176.0f, 0.0f, 0.0f));
                ?? view = new View(context);
                Paint paint = new Paint(1);
                view.a = paint;
                Paint paint2 = new Paint(1);
                view.b = paint2;
                view.d = new mm(350L, (View) view, v43Var);
                int i3 = xrb.N6;
                paint.setColor(xrb.w0(null, i3, false));
                paint2.setColor(xrb.p1(0.2f, xrb.w0(null, i3, false)));
                stVar.c = view;
                stVar.addView((View) view, rwe.d(240, 5.0f, 49, 0.0f, 226.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                textView.setGravity(1);
                se4.x(textView, i2, null, 1, 16.0f);
                textView.setText(xd6.M0(2131752003, null));
                stVar.addView(textView, rwe.d(-1, -2.0f, 49, 0.0f, 261.0f, 0.0f, 0.0f));
                TextView textView2 = new TextView(context);
                textView2.setGravity(1);
                vsb.X(textView2, i2, null);
                ls2.q(14.0f, 1, 2131752002, textView2, null);
                stVar.addView(textView2, rwe.d(240, -2.0f, 49, 0.0f, 289.0f, 0.0f, 0.0f));
                stVar.f(0.0f);
                r61Var.O = stVar;
                boolean[] zArr = {false};
                float[] fArr = {0.0f};
                boolean[] zArr2 = {false};
                xb7 xb7Var = new xb7(s61Var, stVar, fArr, zArr2, (byte) 17);
                long[] jArr = {-1};
                hl.e3(new xb7(s61Var, zArr, jArr, r61Var, (byte) 18), 150L);
                a71 a71Var = s61Var.d;
                p pVar = new p(fArr, zArr2, xb7Var, (byte) 5);
                q61 q61Var = new q61(zArr, stVar, jArr, r61Var, (byte) 0);
                e71 e71Var = a71Var.e0;
                if (e71Var != null) {
                    e71Var.d();
                }
                m61 m61Var = a71Var.N;
                if (m61Var != null) {
                    m61Var.e();
                    a71Var.N.f(false);
                }
                a71Var.getFileLoader().c();
                a71Var.getFileLoader().getClass();
                zc4.K.c(new i61(a71Var, pVar, q61Var, (byte) 0));
                a71Var.e0 = null;
                m61 m61Var2 = a71Var.N;
                if (m61Var2 != null) {
                    m61Var2.setCacheModel(null);
                    return;
                }
                return;
            default:
                qfb qfbVar = ((gfb) ((bc1) obj)).S1;
                ffb ffbVar = qfbVar.Y0;
                if (ffbVar != null) {
                    ffbVar.s(null, null, true);
                }
                ueb uebVar = qfbVar.w1;
                if (uebVar != null) {
                    uebVar.n0();
                }
                gfb gfbVar = qfbVar.d1;
                if (gfbVar != null) {
                    gfbVar.setHasRoundVideo(false);
                }
                zbb zbbVar = qfbVar.L1;
                if (zbbVar != null) {
                    File file = zbbVar.o0;
                    if (file != null) {
                        try {
                            file.delete();
                        } catch (Exception unused) {
                        }
                        zbbVar = qfbVar.L1;
                        zbbVar.o0 = null;
                    }
                    if (zbbVar.p0 != null) {
                        try {
                            new File(qfbVar.L1.p0).delete();
                        } catch (Exception unused2) {
                        }
                        qfbVar.L1.p0 = null;
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void o() {
    }

    @Override
    public final void X(float f, int i) {
    }

    @Override
    public final void m(View view, float f, float f2) {
    }
}
