package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.LaunchActivity;
public final class ah0 implements a25, md, ta4, q76, oic, kic, cc9, lw7, p5d, c48, wl0, bc9, mqa, lqa, rsa, cib, pb9, CameraView.CameraViewDelegate, hd1 {
    public final byte a;
    public final Object b;

    public ah0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        ((Switch) this.b).invalidate();
    }

    @Override
    public final void a(e48 e48Var) {
        BubbleActivity bubbleActivity = (BubbleActivity) this.b;
        BubbleActivity bubbleActivity2 = BubbleActivity.b0;
        mka.A = false;
        Intent intent = bubbleActivity.V;
        if (intent != null) {
            bubbleActivity.z(intent, bubbleActivity.W, bubbleActivity.Y, true, bubbleActivity.X);
            bubbleActivity.V = null;
        }
        bubbleActivity.T.e0();
        es7.e().k(es7.o0, e48Var);
    }

    @Override
    public final float b(RecyclerView recyclerView) {
        return nqa.j(recyclerView);
    }

    @Override
    public final boolean c(int i, View view) {
        qla qlaVar = ((ds0) this.b).a0;
        if (!qlaVar.H.F1 && (view instanceof yoa)) {
            t87 messageObject = ((yoa) view).getMessageObject();
            if (qlaVar.c(messageObject)) {
                qlaVar.g(messageObject);
                return true;
            }
            qlaVar.e(messageObject);
            return true;
        }
        return false;
    }

    @Override
    public final void d(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        mc9 mc9Var = (mc9) recyclerView;
        rl0.a(mc9Var, canvas, rectF, mc9Var, (nqa) this.b);
    }

    @Override
    public final void e() {
        ((e25) this.b).g();
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 9:
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                ((sp0) obj3).a0((cec) obj);
                return;
            default:
                xt0 xt0Var = (xt0) obj3;
                cec cecVar = (cec) obj;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                yt0 yt0Var = xt0Var.r;
                if (cecVar.H instanceof TL_stars.StarsTransaction) {
                    f5b.l1(xt0Var.getContext(), true, yt0Var.b, yt0.c0(yt0Var), (TL_stars.StarsTransaction) cecVar.H, yt0.d0(yt0Var));
                    return;
                } else if (xt0Var.h) {
                    xt0Var.h = false;
                    xt0Var.a();
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final Object g(Integer num, Object obj) {
        qla qlaVar = (qla) this.b;
        Integer num2 = (Integer) obj;
        if (num.intValue() == -1) {
            new gs0(qlaVar.a, pf6.M0(2131746407, null), new jg2(qlaVar, (byte) 8)).show();
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        b71 b71Var = (b71) this.b;
        ArrayList arrayList = b71Var.c;
        if (((a71) arrayList.get(i)).a == 1) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("onlySelect", true);
            bundle.putBoolean("checkCanWrite", false);
            int i2 = b71Var.e;
            if (i2 == 1) {
                bundle.putInt("dialogsType", 6);
            } else if (i2 == 2) {
                bundle.putInt("dialogsType", 5);
            } else {
                bundle.putInt("dialogsType", 4);
            }
            bundle.putBoolean("allowGlobalSearch", false);
            rl3 rl3Var = new rl3(bundle);
            rl3Var.E2 = new f11(b71Var, rl3Var, (byte) 3);
            b71Var.presentFragment(rl3Var);
        } else if (((a71) arrayList.get(i)).a == 2) {
            s61 s61Var = ((a71) arrayList.get(i)).c;
            k16 k16Var = new k16(b71Var, view.getContext());
            k16Var.h(false);
            k16Var.setParentWindow(qj.N(b71Var, k16Var, view, f, f2));
            k16Var.setCallback(new y61(b71Var, s61Var, (byte) 1));
        } else if (((a71) arrayList.get(i)).a == 4) {
            pd pdVar = qj.L(b71Var.getParentActivity(), pf6.M0(2131747627, null), pf6.M0(2131747628, null), pf6.M0(2131751555, null), new ss0(b71Var, (byte) 13), null).a;
            pdVar.show();
            pdVar.h();
        }
    }

    @Override
    public final RecyclerView i(View view) {
        return ((j71) this.b).a(view);
    }

    @Override
    public final void j(WebView webView, dy dyVar, Uri uri, boolean z, zy5 zy5Var) {
        String uri2;
        kw0 kw0Var = (kw0) this.b;
        ow0 ow0Var = kw0Var.R;
        if (webView == kw0Var && ow0Var != null) {
            if (webView == ow0Var.a && !dyVar.b) {
                if (uri == null) {
                    uri2 = null;
                } else {
                    uri2 = uri.toString();
                }
                String i = ow0.i(uri2);
                if (ow0Var.u0 && (TextUtils.isEmpty(ow0Var.H0) || !TextUtils.equals(ow0Var.H0, i) || !TextUtils.equals(ow0Var.H0, ow0Var.getOriginHost()))) {
                    ow0Var.e("onBotWebMessage ignored: untrusted origin");
                    return;
                }
                mw0 d = ow0Var.d();
                try {
                    dyVar.b(0);
                    String str = (String) dyVar.c;
                    if (str != null && str.length() <= 1048576) {
                        JSONObject jSONObject = new JSONObject(str);
                        String string = jSONObject.getString("eventType");
                        if (!string.isEmpty() && string.length() <= 128) {
                            ol.d3(new pe7(ow0Var, webView, d, string, jSONObject.optString("eventData", null), (byte) 7));
                            return;
                        } else {
                            ow0Var.e("onBotWebMessage ignored: invalid event type");
                            return;
                        }
                    }
                    ow0Var.e("onBotWebMessage ignored: invalid payload length");
                    return;
                } catch (JSONException e) {
                    ve4.g(e, true);
                    return;
                }
            }
            ow0Var.e("onBotWebMessage ignored: invalid source or payload");
        }
    }

    @Override
    public final void k(int i) {
        mka.q().edit().putInt("cache_limit", ((Integer) ((ArrayList) this.b).get(i)).intValue()).apply();
    }

    @Override
    public final void l(Canvas canvas, RectF rectF, float f) {
        j91 j91Var = (j91) ((sfd) this.b).a;
        Paint paint = j91Var.x;
        TextPaint textPaint = j91Var.e;
        paint.setAlpha((int) (80.0f * f));
        float S1 = ol.S1(0.0f, Math.min(rectF.width(), rectF.height()) / 2.0f, f);
        canvas.drawRoundRect(rectF, S1, S1, paint);
        float i = Utilities.i((f - 0.5f) / 0.5f, 1.0f, 0.0f);
        if (i > 0.0f) {
            int alpha = textPaint.getAlpha();
            textPaint.setAlpha((int) (alpha * i));
            canvas.save();
            float min = Math.min(2.0f, Math.min(rectF.height(), rectF.width()) / ol.M(44.0f));
            canvas.scale(min, min, rectF.centerX(), rectF.centerY());
            canvas.drawText(Integer.toString(j91Var.i0 + 1), rectF.centerX(), rectF.centerY() + ol.M(5.0f), textPaint);
            canvas.restore();
            textPaint.setAlpha(alpha);
        }
    }

    @Override
    public final void m(Canvas canvas, int i) {
        ((x21) this.b).dispatchDrawImplBlur(canvas, i);
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                rh0 rh0Var = (rh0) obj;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    rh0Var.startActivity(intent);
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 4:
                ((z7a) obj).run();
                return;
            case 5:
                ((z7a) obj).run();
                return;
            case 6:
                ((qy4) obj).run();
                return;
            case 7:
                TLRPC.TL_payments_giveawayInfoResults tL_payments_giveawayInfoResults = (TLRPC.TL_payments_giveawayInfoResults) obj;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    cz4.U0(Q, tL_payments_giveawayInfoResults.gift_code_slug, null);
                    return;
                }
                return;
            case 15:
                ((pe7) obj).run();
                return;
            case 23:
                p71 p71Var = (p71) obj;
                o71 o71Var = new o71((byte) 0, p71Var.getContext(), false);
                o71Var.F();
                o71Var.b0 = false;
                o71Var.setCancelable(false);
                Context context = p71Var.getContext();
                eu euVar = new eu(context, (byte) 4);
                ?? imageView = new ImageView(context);
                imageView.setAutoRepeat(true);
                imageView.f(2131624313, 150, 150, null);
                euVar.addView((View) imageView, tye.d(150, 150.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
                imageView.d();
                un unVar = new un(context, false, true, true);
                euVar.b = unVar;
                j63 j63Var = j63.g;
                unVar.b(0.35f, 120L, j63Var);
                unVar.setGravity(1);
                int i2 = xtb.j5;
                vub.U(unVar, i2, null);
                unVar.setTextSize(ol.M(24.0f));
                unVar.setTypeface(ol.o());
                euVar.addView(unVar, tye.d(-1, 32.0f, 49, 0.0f, 176.0f, 0.0f, 0.0f));
                ?? view = new View(context);
                Paint paint = new Paint(1);
                view.a = paint;
                Paint paint2 = new Paint(1);
                view.b = paint2;
                view.d = new tm(350L, (View) view, j63Var);
                int i3 = xtb.N6;
                paint.setColor(xtb.w0(null, i3, false));
                paint2.setColor(xtb.p1(0.2f, xtb.w0(null, i3, false)));
                euVar.c = view;
                euVar.addView((View) view, tye.d(240, 5.0f, 49, 0.0f, 226.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                textView.setGravity(1);
                jg4.w(textView, i2, null, 1, 16.0f);
                textView.setText(pf6.M0(2131752003, null));
                euVar.addView(textView, tye.d(-1, -2.0f, 49, 0.0f, 261.0f, 0.0f, 0.0f));
                TextView textView2 = new TextView(context);
                textView2.setGravity(1);
                vub.X(textView2, i2, null);
                wt2.r(14.0f, 1, 2131752002, textView2, null);
                euVar.addView(textView2, tye.d(240, -2.0f, 49, 0.0f, 289.0f, 0.0f, 0.0f));
                euVar.f(0.0f);
                o71Var.N = euVar;
                boolean[] zArr = {false};
                float[] fArr = {0.0f};
                boolean[] zArr2 = {false};
                rd7 rd7Var = new rd7(p71Var, euVar, fArr, zArr2, (byte) 17);
                long[] jArr = {-1};
                ol.e3(new rd7(p71Var, zArr, jArr, o71Var, (byte) 18), 150L);
                x71 x71Var = p71Var.d;
                p pVar = new p(fArr, zArr2, rd7Var, (byte) 5);
                n71 n71Var = new n71(zArr, euVar, jArr, o71Var, (byte) 0);
                b81 b81Var = x71Var.e0;
                if (b81Var != null) {
                    b81Var.d();
                }
                j71 j71Var = x71Var.N;
                if (j71Var != null) {
                    j71Var.e();
                    x71Var.N.f(false);
                }
                x71Var.getFileLoader().c();
                x71Var.getFileLoader().getClass();
                qe4.K.c(new f71(x71Var, pVar, n71Var, (byte) 0));
                x71Var.e0 = null;
                j71 j71Var2 = x71Var.N;
                if (j71Var2 != null) {
                    j71Var2.setCacheModel(null);
                    return;
                }
                return;
            default:
                ohb ohbVar = ((ehb) ((yc1) obj)).S1;
                dhb dhbVar = ohbVar.Y0;
                if (dhbVar != null) {
                    dhbVar.s(null, null, true);
                }
                sgb sgbVar = ohbVar.w1;
                if (sgbVar != null) {
                    sgbVar.p0();
                }
                ehb ehbVar = ohbVar.d1;
                if (ehbVar != null) {
                    ehbVar.setHasRoundVideo(false);
                }
                wdb wdbVar = ohbVar.L1;
                if (wdbVar != null) {
                    File file = wdbVar.o0;
                    if (file != null) {
                        try {
                            file.delete();
                        } catch (Exception unused) {
                        }
                        wdbVar = ohbVar.L1;
                        wdbVar.o0 = null;
                    }
                    if (wdbVar.p0 != null) {
                        try {
                            new File(ohbVar.L1.p0).delete();
                        } catch (Exception unused2) {
                        }
                        ohbVar.L1.p0 = null;
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void o(int i) {
        boolean z;
        ch0 ch0Var = (ch0) this.b;
        e25 e25Var = ch0Var.a;
        s15 s15Var = ch0Var.g;
        if (Build.VERSION.SDK_INT >= 31 && s15Var != null) {
            if (ch0Var.l || e25.f().a) {
                if (b0e.a(i, 4) || b0e.a(i, 2)) {
                    o25 e = e25Var.e();
                    ViewGroup viewGroup = ch0Var.n;
                    if (viewGroup != null) {
                        e.b(viewGroup.getY(), ch0Var.m.getWidth(), ch0Var.n.getY() + ch0Var.n.getHeight());
                    }
                    s15Var.g(e);
                }
                s15Var.c = ch0Var.o;
                s15Var.d = ch0Var.m;
                if (e25Var.j > 0) {
                    z = true;
                } else {
                    z = false;
                }
                s15Var.f(!z);
                int i2 = e25Var.k;
                int i3 = e25Var.l;
                s15Var.t = i2;
                s15Var.u = i3;
                s15Var.h();
                s15Var.e();
                Runnable runnable = ch0Var.j;
                if (runnable != null) {
                    runnable.run();
                }
            }
        }
    }

    @Override
    public final void onCameraInit() {
        lb1 lb1Var = (lb1) this.b;
        HandlerThread handlerThread = lb1Var.e;
        handlerThread.start();
        lb1Var.f = new Handler(handlerThread.getLooper());
        ol.e3(lb1Var.f0, 0L);
        if (lb1Var.f0()) {
            nva nvaVar = lb1Var.F;
            if (nvaVar != null) {
                nvaVar.d();
                lb1Var.F = null;
            }
            nva nvaVar2 = new nva(new pn4(0.0f));
            lb1Var.F = nvaVar2;
            nvaVar2.b(new fb1(lb1Var, (byte) 1));
            lb1Var.F.a(new fx0(lb1Var, (byte) 3));
            lb1Var.F.m = new ova(500.0f);
            lb1Var.F.m.a(0.8f);
            lb1Var.F.m.b(250.0f);
            lb1Var.F.h();
        }
    }

    @Override
    public final e9d p0(View view, e9d e9dVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                fu5 I0 = ol.I0(e9dVar, false);
                ps0 ps0Var = ((os0) obj).d;
                int i = I0.a;
                int i2 = I0.b;
                int i3 = I0.c;
                int i4 = I0.d;
                Rect rect = ps0Var.x;
                if (rect.left != i || rect.top != i2 || rect.right != i3 || rect.bottom != i4) {
                    rect.set(i, i2, i3, i4);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ps0Var.n.getLayoutParams();
                    layoutParams.bottomMargin = rect.bottom;
                    layoutParams.leftMargin = rect.left;
                    layoutParams.rightMargin = rect.right;
                    ps0Var.requestLayout();
                    ps0Var.h();
                }
                return e9d.b;
            case 16:
                ez0 ez0Var = (ez0) obj;
                ez0Var.s = e9dVar.a.f(2).d;
                ez0Var.invalidate();
                return e9d.b;
            default:
                fu5 I02 = ol.I0(e9dVar, false);
                l21 l21Var = ((m21) obj).a;
                if (l21Var != null) {
                    l21Var.setPadding(I02.a, I02.b, I02.c, I02.d);
                }
                view.requestLayout();
                return e9d.b;
        }
    }

    @Override
    public final void q(RecyclerView recyclerView) {
        dn9.d(recyclerView);
    }

    @Override
    public final void p() {
    }

    @Override
    public final void G(float f, int i) {
    }

    @Override
    public final void J(View view, float f, float f2) {
    }
}
