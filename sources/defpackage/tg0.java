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
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraView;
import org.telegram.messenger.voip.CallAudioDevice;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.LaunchActivity;
import org.webrtc.voiceengine.WebRtcAudioRecord;
public final class tg0 implements ed, b94, v46, efc, afc, b99, it7, v1d, c18, zk0, a99, hna, gna, lpa, xeb, WebRtcAudioRecord.WebRtcAudioRecordSamplesReadyCallback, p89, CameraView.CameraViewDelegate, jc1 {
    public final byte a;
    public final Object b;

    public tg0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean C(View view) {
        return false;
    }

    @Override
    public final i5d S(View view, i5d i5dVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                lr5 I0 = gl.I0(i5dVar, false);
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
                    sr0Var.j();
                }
                return i5d.b;
            case 15:
                hy0 hy0Var = (hy0) obj;
                hy0Var.s = i5dVar.a.f(2).d;
                hy0Var.invalidate();
                return i5d.b;
            default:
                lr5 I02 = gl.I0(i5dVar, false);
                o11 o11Var = ((p11) obj).a;
                if (o11Var != null) {
                    o11Var.setPadding(I02.a, I02.b, I02.c, I02.d);
                }
                view.requestLayout();
                return i5d.b;
        }
    }

    @Override
    public final void a(e18 e18Var) {
        BubbleActivity bubbleActivity = (BubbleActivity) this.b;
        BubbleActivity bubbleActivity2 = BubbleActivity.b0;
        kha.B = false;
        Intent intent = bubbleActivity.V;
        if (intent != null) {
            bubbleActivity.z(intent, bubbleActivity.W, bubbleActivity.Y, true, bubbleActivity.X);
            bubbleActivity.V = null;
        }
        bubbleActivity.T.e0();
        ep7.e().k(ep7.o0, e18Var);
    }

    @Override
    public final void b(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        l99 l99Var = (l99) recyclerView;
        uk0.a(l99Var, canvas, rectF, l99Var, (ina) this.b);
    }

    @Override
    public final void d(float f, float f2, int i, View view) {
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
            dk3 dk3Var = new dk3(bundle);
            dk3Var.E2 = new i01(e61Var, dk3Var, (byte) 3);
            e61Var.presentFragment(dk3Var);
        } else if (((d61) arrayList.get(i)).a == 2) {
            v51 v51Var = ((d61) arrayList.get(i)).c;
            py5 py5Var = new py5(e61Var, view.getContext());
            py5Var.h(false);
            py5Var.setParentWindow(ij.N(e61Var, py5Var, view, f, f2));
            py5Var.setCallback(new b61(e61Var, v51Var, (byte) 1));
        } else if (((d61) arrayList.get(i)).a == 4) {
            hd hdVar = ij.L(e61Var.getParentActivity(), sc6.M0(2131747632, null), sc6.M0(2131747633, null), sc6.M0(2131751555, null), new fv0(e61Var, (byte) 11), null).a;
            hdVar.show();
            hdVar.h();
        }
    }

    @Override
    public final boolean e(int i, View view) {
        oia oiaVar = ((gr0) this.b).a0;
        if (!oiaVar.H.F1 && (view instanceof vla)) {
            y57 messageObject = ((vla) view).getMessageObject();
            if (oiaVar.c(messageObject)) {
                oiaVar.g(messageObject);
                return true;
            }
            oiaVar.e(messageObject);
            return true;
        }
        return false;
    }

    @Override
    public final void f() {
        ((sz4) this.b).g();
    }

    @Override
    public final float g(RecyclerView recyclerView) {
        return ina.j(recyclerView);
    }

    @Override
    public final Object h(Integer num, Object obj) {
        oia oiaVar = (oia) this.b;
        Integer num2 = (Integer) obj;
        if (num.intValue() == -1) {
            new jr0(oiaVar.a, sc6.M0(2131746412, null), new cf2(oiaVar, (byte) 8)).show();
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 8:
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                ((vo0) obj3).Y((tac) obj);
                return;
            default:
                zs0 zs0Var = (zs0) obj3;
                tac tacVar = (tac) obj;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                at0 at0Var = zs0Var.r;
                if (tacVar.H instanceof TL_stars.StarsTransaction) {
                    b2b.k1(zs0Var.getContext(), true, at0Var.b, at0.a0(at0Var), (TL_stars.StarsTransaction) tacVar.H, at0.b0(at0Var));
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
    public final RecyclerView j(View view) {
        return ((m61) this.b).a(view);
    }

    @Override
    public final void k(WebView webView, qx qxVar, Uri uri, boolean z, dw5 dw5Var) {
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
                            gl.d3(new tb7(rv0Var, webView, d, string, jSONObject.optString("eventData", null), (byte) 7));
                            return;
                        } else {
                            rv0Var.e("onBotWebMessage ignored: invalid event type");
                            return;
                        }
                    }
                    rv0Var.e("onBotWebMessage ignored: invalid payload length");
                    return;
                } catch (JSONException e) {
                    yc4.g(e, true);
                    return;
                }
            }
            rv0Var.e("onBotWebMessage ignored: invalid source or payload");
        }
    }

    @Override
    public final void l(int i) {
        kha.q().edit().putInt("cache_limit", ((Integer) ((ArrayList) this.b).get(i)).intValue()).apply();
    }

    @Override
    public final void m(Canvas canvas, RectF rectF, float f) {
        l81 l81Var = (l81) ((wbd) this.b).b;
        Paint paint = l81Var.x;
        TextPaint textPaint = l81Var.e;
        paint.setAlpha((int) (80.0f * f));
        float S1 = gl.S1(0.0f, Math.min(rectF.width(), rectF.height()) / 2.0f, f);
        canvas.drawRoundRect(rectF, S1, S1, paint);
        float i = Utilities.i((f - 0.5f) / 0.5f, 1.0f, 0.0f);
        if (i > 0.0f) {
            int alpha = textPaint.getAlpha();
            textPaint.setAlpha((int) (alpha * i));
            canvas.save();
            float min = Math.min(2.0f, Math.min(rectF.height(), rectF.width()) / gl.M(44.0f));
            canvas.scale(min, min, rectF.centerX(), rectF.centerY());
            canvas.drawText(Integer.toString(l81Var.i0 + 1), rectF.centerX(), rectF.centerY() + gl.M(5.0f), textPaint);
            canvas.restore();
            textPaint.setAlpha(alpha);
        }
    }

    @Override
    public final void o(Canvas canvas, int i) {
        ((a21) this.b).dispatchDrawImplBlur(canvas, i);
    }

    @Override
    public final void onCameraInit() {
        na1 na1Var = (na1) this.b;
        HandlerThread handlerThread = na1Var.e;
        handlerThread.start();
        na1Var.f = new Handler(handlerThread.getLooper());
        gl.e3(na1Var.f0, 0L);
        if (na1Var.d0()) {
            hsa hsaVar = na1Var.F;
            if (hsaVar != null) {
                hsaVar.d();
                na1Var.F = null;
            }
            hsa hsaVar2 = new hsa(new tl4(0.0f));
            na1Var.F = hsaVar2;
            hsaVar2.b(new ha1(na1Var, (byte) 1));
            na1Var.F.a(new iw0(na1Var, (byte) 3));
            na1Var.F.m = new isa(500.0f);
            na1Var.F.m.a(0.8f);
            na1Var.F.m.b(250.0f);
            na1Var.F.h();
        }
    }

    @Override
    public final void onWebRtcAudioRecordSamplesReady(WebRtcAudioRecord.AudioSamples audioSamples) {
        CallAudioDevice.a((CallAudioDevice.SamplesCallback) this.b, audioSamples);
    }

    @Override
    public final void p(RecyclerView recyclerView) {
        ck9.d(recyclerView);
    }

    @Override
    public final void t(int i, float f, float f2, c94 c94Var) {
        ((Switch) this.b).invalidate();
    }

    @Override
    public final void w(hd hdVar, int i) {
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
                    yc4.g(e, true);
                    return;
                }
            case 3:
                ((z4a) obj).run();
                return;
            case 4:
                ((z4a) obj).run();
                return;
            case 5:
                ((ew4) obj).run();
                return;
            case 6:
                TLRPC.TL_payments_giveawayInfoResults tL_payments_giveawayInfoResults = (TLRPC.TL_payments_giveawayInfoResults) obj;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    qw4.a1(Q, tL_payments_giveawayInfoResults.gift_code_slug, null);
                    return;
                }
                return;
            case 14:
                ((tb7) obj).run();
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
                stVar.addView((View) imageView, que.d(150, 150.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
                imageView.d();
                hn hnVar = new hn(context, false, true, true);
                stVar.b = hnVar;
                t43 t43Var = t43.g;
                hnVar.b(0.35f, 120L, t43Var);
                hnVar.setGravity(1);
                int i2 = pqb.j5;
                nrb.U(hnVar, i2, null);
                hnVar.setTextSize(gl.M(24.0f));
                hnVar.setTypeface(gl.o());
                stVar.addView(hnVar, que.d(-1, 32.0f, 49, 0.0f, 176.0f, 0.0f, 0.0f));
                ?? view = new View(context);
                Paint paint = new Paint(1);
                view.a = paint;
                Paint paint2 = new Paint(1);
                view.b = paint2;
                view.d = new lm(350L, (View) view, t43Var);
                int i3 = pqb.N6;
                paint.setColor(pqb.w0(null, i3, false));
                paint2.setColor(pqb.p1(0.2f, pqb.w0(null, i3, false)));
                stVar.c = view;
                stVar.addView((View) view, que.d(240, 5.0f, 49, 0.0f, 226.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                textView.setGravity(1);
                me4.w(textView, i2, null, 1, 16.0f);
                textView.setText(sc6.M0(2131752003, null));
                stVar.addView(textView, que.d(-1, -2.0f, 49, 0.0f, 261.0f, 0.0f, 0.0f));
                TextView textView2 = new TextView(context);
                textView2.setGravity(1);
                nrb.X(textView2, i2, null);
                ks2.r(14.0f, 1, 2131752002, textView2, null);
                stVar.addView(textView2, que.d(240, -2.0f, 49, 0.0f, 289.0f, 0.0f, 0.0f));
                stVar.f(0.0f);
                r61Var.O = stVar;
                boolean[] zArr = {false};
                float[] fArr = {0.0f};
                boolean[] zArr2 = {false};
                va7 va7Var = new va7(s61Var, stVar, fArr, zArr2, (byte) 17);
                long[] jArr = {-1};
                gl.e3(new va7(s61Var, zArr, jArr, r61Var, (byte) 18), 150L);
                a71 a71Var = s61Var.d;
                p pVar = new p(fArr, zArr2, va7Var, (byte) 5);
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
                tc4.K.c(new i61(a71Var, pVar, q61Var, (byte) 0));
                a71Var.e0 = null;
                m61 m61Var2 = a71Var.N;
                if (m61Var2 != null) {
                    m61Var2.setCacheModel(null);
                    return;
                }
                return;
            default:
                jeb jebVar = ((zdb) ((bc1) obj)).S1;
                ydb ydbVar = jebVar.Y0;
                if (ydbVar != null) {
                    ydbVar.s(null, null, true);
                }
                ndb ndbVar = jebVar.w1;
                if (ndbVar != null) {
                    ndbVar.n0();
                }
                zdb zdbVar = jebVar.d1;
                if (zdbVar != null) {
                    zdbVar.setHasRoundVideo(false);
                }
                rab rabVar = jebVar.L1;
                if (rabVar != null) {
                    File file = rabVar.o0;
                    if (file != null) {
                        try {
                            file.delete();
                        } catch (Exception unused) {
                        }
                        rabVar = jebVar.L1;
                        rabVar.o0 = null;
                    }
                    if (rabVar.p0 != null) {
                        try {
                            new File(jebVar.L1.p0).delete();
                        } catch (Exception unused2) {
                        }
                        jebVar.L1.p0 = null;
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void n() {
    }

    @Override
    public final void v0(float f, int i) {
    }

    @Override
    public final void u(View view, float f, float f2) {
    }
}
