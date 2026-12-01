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
public final class ng0 implements g15, ed, z94, w66, qhc, mhc, jb9, uv7, p4d, m38, kl0, ib9, vpa, upa, xra, ihb, wa9, CameraView.CameraViewDelegate, vc1 {
    public final byte a;
    public final Object b;

    public ng0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        tb9 tb9Var = (tb9) recyclerView;
        fl0.a(tb9Var, canvas, rectF, tb9Var, (wpa) this.b);
    }

    @Override
    public final void b(o38 o38Var) {
        BubbleActivity bubbleActivity = (BubbleActivity) this.b;
        BubbleActivity bubbleActivity2 = BubbleActivity.b0;
        vja.B = false;
        Intent intent = bubbleActivity.V;
        if (intent != null) {
            bubbleActivity.z(intent, bubbleActivity.W, bubbleActivity.Y, true, bubbleActivity.X);
            bubbleActivity.V = null;
        }
        bubbleActivity.T.e0();
        nr7.e().k(nr7.o0, o38Var);
    }

    @Override
    public final boolean c(int i, View view) {
        ala alaVar = ((rr0) this.b).a0;
        if (!alaVar.H.F1 && (view instanceof ioa)) {
            a87 messageObject = ((ioa) view).getMessageObject();
            if (alaVar.c(messageObject)) {
                alaVar.g(messageObject);
                return true;
            }
            alaVar.e(messageObject);
            return true;
        }
        return false;
    }

    @Override
    public final float d(RecyclerView recyclerView) {
        return wpa.j(recyclerView);
    }

    @Override
    public final void e() {
        ((k15) this.b).g();
    }

    @Override
    public final RecyclerView f(View view) {
        return ((x61) this.b).a(view);
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final Object g(Integer num, Object obj) {
        ala alaVar = (ala) this.b;
        Integer num2 = (Integer) obj;
        if (num.intValue() == -1) {
            new ur0(alaVar.a, ve6.M0(2131746412, null), new wf2(alaVar, (byte) 8)).show();
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        p61 p61Var = (p61) this.b;
        ArrayList arrayList = p61Var.c;
        if (((o61) arrayList.get(i)).a == 1) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("onlySelect", true);
            bundle.putBoolean("checkCanWrite", false);
            int i2 = p61Var.e;
            if (i2 == 1) {
                bundle.putInt("dialogsType", 6);
            } else if (i2 == 2) {
                bundle.putInt("dialogsType", 5);
            } else {
                bundle.putInt("dialogsType", 4);
            }
            bundle.putBoolean("allowGlobalSearch", false);
            yk3 yk3Var = new yk3(bundle);
            yk3Var.E2 = new t01(p61Var, yk3Var, (byte) 3);
            p61Var.presentFragment(yk3Var);
        } else if (((o61) arrayList.get(i)).a == 2) {
            g61 g61Var = ((o61) arrayList.get(i)).c;
            q06 q06Var = new q06(p61Var, view.getContext());
            q06Var.h(false);
            q06Var.setParentWindow(ij.N(p61Var, q06Var, view, f, f2));
            q06Var.setCallback(new m61(p61Var, g61Var, (byte) 1));
        } else if (((o61) arrayList.get(i)).a == 4) {
            hd hdVar = ij.L(p61Var.getParentActivity(), ve6.M0(2131747632, null), ve6.M0(2131747633, null), ve6.M0(2131751555, null), new gs0(p61Var, (byte) 13), null).a;
            hdVar.show();
            hdVar.h();
        }
    }

    @Override
    public final void i(WebView webView, px pxVar, Uri uri, boolean z, fy5 fy5Var) {
        String uri2;
        yv0 yv0Var = (yv0) this.b;
        cw0 cw0Var = yv0Var.R;
        if (webView == yv0Var && cw0Var != null) {
            if (webView == cw0Var.a && !pxVar.b) {
                if (uri == null) {
                    uri2 = null;
                } else {
                    uri2 = uri.toString();
                }
                String i = cw0.i(uri2);
                if (cw0Var.u0 && (TextUtils.isEmpty(cw0Var.H0) || !TextUtils.equals(cw0Var.H0, i) || !TextUtils.equals(cw0Var.H0, cw0Var.getOriginHost()))) {
                    cw0Var.e("onBotWebMessage ignored: untrusted origin");
                    return;
                }
                aw0 d = cw0Var.d();
                try {
                    pxVar.b(0);
                    String str = (String) pxVar.c;
                    if (str != null && str.length() <= 1048576) {
                        JSONObject jSONObject = new JSONObject(str);
                        String string = jSONObject.getString("eventType");
                        if (!string.isEmpty() && string.length() <= 128) {
                            gl.d3(new wd7(cw0Var, webView, d, string, jSONObject.optString("eventData", null), (byte) 7));
                            return;
                        } else {
                            cw0Var.e("onBotWebMessage ignored: invalid event type");
                            return;
                        }
                    }
                    cw0Var.e("onBotWebMessage ignored: invalid payload length");
                    return;
                } catch (JSONException e) {
                    ae4.g(e, true);
                    return;
                }
            }
            cw0Var.e("onBotWebMessage ignored: invalid source or payload");
        }
    }

    @Override
    public final void j(int i) {
        vja.q().edit().putInt("cache_limit", ((Integer) ((ArrayList) this.b).get(i)).intValue()).apply();
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 9:
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                ((gp0) obj3).Z((fdc) obj);
                return;
            default:
                lt0 lt0Var = (lt0) obj3;
                fdc fdcVar = (fdc) obj;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                mt0 mt0Var = lt0Var.r;
                if (fdcVar.H instanceof TL_stars.StarsTransaction) {
                    l4b.k1(lt0Var.getContext(), true, mt0Var.b, mt0.b0(mt0Var), (TL_stars.StarsTransaction) fdcVar.H, mt0.c0(mt0Var));
                    return;
                } else if (lt0Var.h) {
                    lt0Var.h = false;
                    lt0Var.a();
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void l(Canvas canvas, RectF rectF, float f) {
        x81 x81Var = (x81) ((red) this.b).a;
        Paint paint = x81Var.x;
        TextPaint textPaint = x81Var.e;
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
            canvas.drawText(Integer.toString(x81Var.i0 + 1), rectF.centerX(), rectF.centerY() + gl.M(5.0f), textPaint);
            canvas.restore();
            textPaint.setAlpha(alpha);
        }
    }

    @Override
    public final void n(Canvas canvas, int i) {
        ((l21) this.b).dispatchDrawImplBlur(canvas, i);
    }

    @Override
    public final void o(int i) {
        boolean z;
        pg0 pg0Var = (pg0) this.b;
        k15 k15Var = pg0Var.a;
        y05 y05Var = pg0Var.g;
        if (Build.VERSION.SDK_INT >= 31 && y05Var != null) {
            if (pg0Var.l || k15.f().a) {
                if (azd.a(i, 4) || azd.a(i, 2)) {
                    u15 e = k15Var.e();
                    ViewGroup viewGroup = pg0Var.n;
                    if (viewGroup != null) {
                        e.b(viewGroup.getY(), pg0Var.m.getWidth(), pg0Var.n.getY() + pg0Var.n.getHeight());
                    }
                    y05Var.g(e);
                }
                y05Var.c = pg0Var.o;
                y05Var.d = pg0Var.m;
                if (k15Var.j > 0) {
                    z = true;
                } else {
                    z = false;
                }
                y05Var.f(!z);
                int i2 = k15Var.k;
                int i3 = k15Var.l;
                y05Var.t = i2;
                y05Var.u = i3;
                y05Var.h();
                y05Var.e();
                Runnable runnable = pg0Var.j;
                if (runnable != null) {
                    runnable.run();
                }
            }
        }
    }

    @Override
    public final void onCameraInit() {
        za1 za1Var = (za1) this.b;
        HandlerThread handlerThread = za1Var.e;
        handlerThread.start();
        za1Var.f = new Handler(handlerThread.getLooper());
        gl.e3(za1Var.f0, 0L);
        if (za1Var.e0()) {
            tua tuaVar = za1Var.F;
            if (tuaVar != null) {
                tuaVar.d();
                za1Var.F = null;
            }
            tua tuaVar2 = new tua(new wm4(0.0f));
            za1Var.F = tuaVar2;
            tuaVar2.b(new ta1(za1Var, (byte) 1));
            za1Var.F.a(new tw0(za1Var, (byte) 3));
            za1Var.F.m = new uua(500.0f);
            za1Var.F.m.a(0.8f);
            za1Var.F.m.b(250.0f);
            za1Var.F.h();
        }
    }

    @Override
    public final void p(RecyclerView recyclerView) {
        mm9.d(recyclerView);
    }

    @Override
    public final e8d q0(View view, e8d e8dVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                lt5 I0 = gl.I0(e8dVar, false);
                ds0 ds0Var = ((cs0) obj).d;
                int i = I0.a;
                int i2 = I0.b;
                int i3 = I0.c;
                int i4 = I0.d;
                Rect rect = ds0Var.x;
                if (rect.left != i || rect.top != i2 || rect.right != i3 || rect.bottom != i4) {
                    rect.set(i, i2, i3, i4);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ds0Var.n.getLayoutParams();
                    layoutParams.bottomMargin = rect.bottom;
                    layoutParams.leftMargin = rect.left;
                    layoutParams.rightMargin = rect.right;
                    ds0Var.requestLayout();
                    ds0Var.h();
                }
                return e8d.b;
            case 16:
                sy0 sy0Var = (sy0) obj;
                sy0Var.s = e8dVar.a.f(2).d;
                sy0Var.invalidate();
                return e8d.b;
            default:
                lt5 I02 = gl.I0(e8dVar, false);
                z11 z11Var = ((a21) obj).a;
                if (z11Var != null) {
                    z11Var.setPadding(I02.a, I02.b, I02.c, I02.d);
                }
                view.requestLayout();
                return e8d.b;
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                eh0 eh0Var = (eh0) obj;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    eh0Var.startActivity(intent);
                    return;
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
            case 4:
                ((j7a) obj).run();
                return;
            case 5:
                ((j7a) obj).run();
                return;
            case 6:
                ((wx4) obj).run();
                return;
            case 7:
                TLRPC.TL_payments_giveawayInfoResults tL_payments_giveawayInfoResults = (TLRPC.TL_payments_giveawayInfoResults) obj;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    iy4.U0(Q, tL_payments_giveawayInfoResults.gift_code_slug, null);
                    return;
                }
                return;
            case 15:
                ((wd7) obj).run();
                return;
            case 23:
                d71 d71Var = (d71) obj;
                c71 c71Var = new c71((byte) 0, d71Var.getContext(), false);
                c71Var.G();
                c71Var.b0 = false;
                c71Var.setCancelable(false);
                Context context = d71Var.getContext();
                rt rtVar = new rt(context, (byte) 4);
                ?? imageView = new ImageView(context);
                imageView.setAutoRepeat(true);
                imageView.f(2131624313, 150, 150, null);
                rtVar.addView((View) imageView, uxe.d(150, 150.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
                imageView.d();
                hn hnVar = new hn(context, false, true, true);
                rtVar.b = hnVar;
                q53 q53Var = q53.g;
                hnVar.b(0.35f, 120L, q53Var);
                hnVar.setGravity(1);
                int i2 = ctb.j5;
                aub.U(hnVar, i2, null);
                hnVar.setTextSize(gl.M(24.0f));
                hnVar.setTypeface(gl.o());
                rtVar.addView(hnVar, uxe.d(-1, 32.0f, 49, 0.0f, 176.0f, 0.0f, 0.0f));
                ?? view = new View(context);
                Paint paint = new Paint(1);
                view.a = paint;
                Paint paint2 = new Paint(1);
                view.b = paint2;
                view.d = new lm(350L, (View) view, q53Var);
                int i3 = ctb.N6;
                paint.setColor(ctb.w0(null, i3, false));
                paint2.setColor(ctb.p1(0.2f, ctb.w0(null, i3, false)));
                rtVar.c = view;
                rtVar.addView((View) view, uxe.d(240, 5.0f, 49, 0.0f, 226.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                textView.setGravity(1);
                of4.x(textView, i2, null, 1, 16.0f);
                textView.setText(ve6.M0(2131752003, null));
                rtVar.addView(textView, uxe.d(-1, -2.0f, 49, 0.0f, 261.0f, 0.0f, 0.0f));
                TextView textView2 = new TextView(context);
                textView2.setGravity(1);
                aub.X(textView2, i2, null);
                et2.q(14.0f, 1, 2131752002, textView2, null);
                rtVar.addView(textView2, uxe.d(240, -2.0f, 49, 0.0f, 289.0f, 0.0f, 0.0f));
                rtVar.f(0.0f);
                c71Var.N = rtVar;
                boolean[] zArr = {false};
                float[] fArr = {0.0f};
                boolean[] zArr2 = {false};
                yc7 yc7Var = new yc7(d71Var, rtVar, fArr, zArr2, (byte) 17);
                long[] jArr = {-1};
                gl.e3(new yc7(d71Var, zArr, jArr, c71Var, (byte) 18), 150L);
                l71 l71Var = d71Var.d;
                p pVar = new p(fArr, zArr2, yc7Var, (byte) 5);
                b71 b71Var = new b71(zArr, rtVar, jArr, c71Var, (byte) 0);
                p71 p71Var = l71Var.e0;
                if (p71Var != null) {
                    p71Var.d();
                }
                x61 x61Var = l71Var.N;
                if (x61Var != null) {
                    x61Var.e();
                    l71Var.N.f(false);
                }
                l71Var.getFileLoader().c();
                l71Var.getFileLoader().getClass();
                vd4.K.c(new t61(l71Var, pVar, b71Var, (byte) 0));
                l71Var.e0 = null;
                x61 x61Var2 = l71Var.N;
                if (x61Var2 != null) {
                    x61Var2.setCacheModel(null);
                    return;
                }
                return;
            default:
                ugb ugbVar = ((kgb) ((mc1) obj)).S1;
                jgb jgbVar = ugbVar.Y0;
                if (jgbVar != null) {
                    jgbVar.s(null, null, true);
                }
                yfb yfbVar = ugbVar.w1;
                if (yfbVar != null) {
                    yfbVar.n0();
                }
                kgb kgbVar = ugbVar.d1;
                if (kgbVar != null) {
                    kgbVar.setHasRoundVideo(false);
                }
                cdb cdbVar = ugbVar.L1;
                if (cdbVar != null) {
                    File file = cdbVar.o0;
                    if (file != null) {
                        try {
                            file.delete();
                        } catch (Exception unused) {
                        }
                        cdbVar = ugbVar.L1;
                        cdbVar.o0 = null;
                    }
                    if (cdbVar.p0 != null) {
                        try {
                            new File(ugbVar.L1.p0).delete();
                        } catch (Exception unused2) {
                        }
                        ugbVar.L1.p0 = null;
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        ((Switch) this.b).invalidate();
    }

    @Override
    public final void m() {
    }

    @Override
    public final void D(float f, int i) {
    }

    @Override
    public final void H(View view, float f, float f2) {
    }
}
