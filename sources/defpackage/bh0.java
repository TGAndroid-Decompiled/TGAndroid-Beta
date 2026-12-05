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
public final class bh0 implements j25, nd, sa4, a86, dkc, zjc, jd9, ux7, e7d, l58, xl0, id9, sra, rra, dua, pjb, xc9, CameraView.CameraViewDelegate, id1 {
    public final byte a;
    public final Object b;

    public bh0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        ((Switch) this.b).invalidate();
    }

    @Override
    public final tad A0(View view, tad tadVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                nu5 I0 = pl.I0(tadVar, false);
                qs0 qs0Var = ((ps0) obj).d;
                int i = I0.a;
                int i2 = I0.b;
                int i3 = I0.c;
                int i4 = I0.d;
                Rect rect = qs0Var.x;
                if (rect.left != i || rect.top != i2 || rect.right != i3 || rect.bottom != i4) {
                    rect.set(i, i2, i3, i4);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) qs0Var.n.getLayoutParams();
                    layoutParams.bottomMargin = rect.bottom;
                    layoutParams.leftMargin = rect.left;
                    layoutParams.rightMargin = rect.right;
                    qs0Var.requestLayout();
                    qs0Var.i();
                }
                return tad.b;
            case 16:
                fz0 fz0Var = (fz0) obj;
                fz0Var.s = tadVar.a.f(2).d;
                fz0Var.invalidate();
                return tad.b;
            default:
                nu5 I02 = pl.I0(tadVar, false);
                m21 m21Var = ((n21) obj).a;
                if (m21Var != null) {
                    m21Var.setPadding(I02.a, I02.b, I02.c, I02.d);
                }
                view.requestLayout();
                return tad.b;
        }
    }

    @Override
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        td9 td9Var = (td9) recyclerView;
        sl0.a(td9Var, canvas, rectF, td9Var, (tra) this.b);
    }

    @Override
    public final float b(RecyclerView recyclerView) {
        return tra.j(recyclerView);
    }

    @Override
    public final boolean c(int i, View view) {
        zma zmaVar = ((es0) this.b).a0;
        if (!zmaVar.H.F1 && (view instanceof fqa)) {
            e97 messageObject = ((fqa) view).getMessageObject();
            if (zmaVar.c(messageObject)) {
                zmaVar.g(messageObject);
                return true;
            }
            zmaVar.e(messageObject);
            return true;
        }
        return false;
    }

    @Override
    public final void d(Canvas canvas, RectF rectF, float f) {
        k91 k91Var = (k91) ((ghd) this.b).a;
        Paint paint = k91Var.x;
        TextPaint textPaint = k91Var.e;
        paint.setAlpha((int) (80.0f * f));
        float T1 = pl.T1(0.0f, Math.min(rectF.width(), rectF.height()) / 2.0f, f);
        canvas.drawRoundRect(rectF, T1, T1, paint);
        float i = Utilities.i((f - 0.5f) / 0.5f, 1.0f, 0.0f);
        if (i > 0.0f) {
            int alpha = textPaint.getAlpha();
            textPaint.setAlpha((int) (alpha * i));
            canvas.save();
            float min = Math.min(2.0f, Math.min(rectF.height(), rectF.width()) / pl.M(44.0f));
            canvas.scale(min, min, rectF.centerX(), rectF.centerY());
            canvas.drawText(Integer.toString(k91Var.i0 + 1), rectF.centerX(), rectF.centerY() + pl.M(5.0f), textPaint);
            canvas.restore();
            textPaint.setAlpha(alpha);
        }
    }

    @Override
    public final void e() {
        ((n25) this.b).g();
    }

    @Override
    public final boolean e0(View view) {
        return false;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        c71 c71Var = (c71) this.b;
        ArrayList arrayList = c71Var.c;
        if (((b71) arrayList.get(i)).a == 1) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("onlySelect", true);
            bundle.putBoolean("checkCanWrite", false);
            int i2 = c71Var.e;
            if (i2 == 1) {
                bundle.putInt("dialogsType", 6);
            } else if (i2 == 2) {
                bundle.putInt("dialogsType", 5);
            } else {
                bundle.putInt("dialogsType", 4);
            }
            bundle.putBoolean("allowGlobalSearch", false);
            rl3 rl3Var = new rl3(bundle);
            rl3Var.E2 = new g11(c71Var, rl3Var, (byte) 3);
            c71Var.presentFragment(rl3Var);
        } else if (((b71) arrayList.get(i)).a == 2) {
            t61 t61Var = ((b71) arrayList.get(i)).c;
            u16 u16Var = new u16(c71Var, view.getContext());
            u16Var.h(false);
            u16Var.setParentWindow(rj.N(c71Var, u16Var, view, f, f2));
            u16Var.setCallback(new z61(c71Var, t61Var, (byte) 1));
        } else if (((b71) arrayList.get(i)).a == 4) {
            qd qdVar = rj.L(c71Var.getParentActivity(), ag6.M0(2131747587, null), ag6.M0(2131747588, null), ag6.M0(2131751555, null), new ts0(c71Var, (byte) 13), null).a;
            qdVar.show();
            qdVar.h();
        }
    }

    @Override
    public final Object g(Integer num, Object obj) {
        zma zmaVar = (zma) this.b;
        Integer num2 = (Integer) obj;
        if (num.intValue() == -1) {
            new hs0(zmaVar.a, ag6.M0(2131746367, null), new jg2(zmaVar, (byte) 8)).show();
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final RecyclerView h(View view) {
        return ((k71) this.b).a(view);
    }

    @Override
    public final void i(n58 n58Var) {
        BubbleActivity bubbleActivity = (BubbleActivity) this.b;
        BubbleActivity bubbleActivity2 = BubbleActivity.b0;
        tla.A = false;
        Intent intent = bubbleActivity.V;
        if (intent != null) {
            bubbleActivity.z(intent, bubbleActivity.W, bubbleActivity.Y, true, bubbleActivity.X);
            bubbleActivity.V = null;
        }
        bubbleActivity.T.e0();
        rt7.e().k(rt7.q0, n58Var);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 9:
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                ((tp0) obj3).a0((rfc) obj);
                return;
            default:
                yt0 yt0Var = (yt0) obj3;
                rfc rfcVar = (rfc) obj;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                zt0 zt0Var = yt0Var.r;
                if (rfcVar.H instanceof TL_stars.StarsTransaction) {
                    t6b.l1(yt0Var.getContext(), true, zt0Var.b, zt0.c0(zt0Var), (TL_stars.StarsTransaction) rfcVar.H, zt0.d0(zt0Var));
                    return;
                } else if (yt0Var.h) {
                    yt0Var.h = false;
                    yt0Var.a();
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void k(WebView webView, ey eyVar, Uri uri, boolean z, kz5 kz5Var) {
        String uri2;
        lw0 lw0Var = (lw0) this.b;
        pw0 pw0Var = lw0Var.R;
        if (webView == lw0Var && pw0Var != null) {
            if (webView == pw0Var.a && !eyVar.b) {
                if (uri == null) {
                    uri2 = null;
                } else {
                    uri2 = uri.toString();
                }
                String i = pw0.i(uri2);
                if (pw0Var.u0 && (TextUtils.isEmpty(pw0Var.H0) || !TextUtils.equals(pw0Var.H0, i) || !TextUtils.equals(pw0Var.H0, pw0Var.getOriginHost()))) {
                    pw0Var.e("onBotWebMessage ignored: untrusted origin");
                    return;
                }
                nw0 d = pw0Var.d();
                try {
                    eyVar.b(0);
                    String str = (String) eyVar.c;
                    if (str != null && str.length() <= 1048576) {
                        JSONObject jSONObject = new JSONObject(str);
                        String string = jSONObject.getString("eventType");
                        if (!string.isEmpty() && string.length() <= 128) {
                            pl.e3(new ze7(pw0Var, webView, d, string, jSONObject.optString("eventData", null), (byte) 7));
                            return;
                        } else {
                            pw0Var.e("onBotWebMessage ignored: invalid event type");
                            return;
                        }
                    }
                    pw0Var.e("onBotWebMessage ignored: invalid payload length");
                    return;
                } catch (JSONException e) {
                    ef4.g(e, true);
                    return;
                }
            }
            pw0Var.e("onBotWebMessage ignored: invalid source or payload");
        }
    }

    @Override
    public final void l(int i) {
        tla.q().edit().putInt("cache_limit", ((Integer) ((ArrayList) this.b).get(i)).intValue()).apply();
    }

    @Override
    public final void m(Canvas canvas, int i) {
        ((y21) this.b).dispatchDrawImplBlur(canvas, i);
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                sh0 sh0Var = (sh0) obj;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    sh0Var.startActivity(intent);
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            case 4:
                ((g9a) obj).run();
                return;
            case 5:
                ((g9a) obj).run();
                return;
            case 6:
                ((zy4) obj).run();
                return;
            case 7:
                TLRPC.TL_payments_giveawayInfoResults tL_payments_giveawayInfoResults = (TLRPC.TL_payments_giveawayInfoResults) obj;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    lz4.U0(Q, tL_payments_giveawayInfoResults.gift_code_slug, null);
                    return;
                }
                return;
            case 15:
                ((ze7) obj).run();
                return;
            case 23:
                q71 q71Var = (q71) obj;
                p71 p71Var = new p71((byte) 0, q71Var.getContext(), false);
                p71Var.F();
                p71Var.b0 = false;
                p71Var.setCancelable(false);
                Context context = q71Var.getContext();
                fu fuVar = new fu(context, (byte) 4);
                ?? imageView = new ImageView(context);
                imageView.setAutoRepeat(true);
                imageView.f(2131624313, 150, 150, null);
                fuVar.addView((View) imageView, j0f.d(150, 150.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
                imageView.d();
                vn vnVar = new vn(context, false, true, true);
                fuVar.b = vnVar;
                j63 j63Var = j63.g;
                vnVar.b(0.35f, 120L, j63Var);
                vnVar.setGravity(1);
                int i2 = lvb.j5;
                jwb.U(vnVar, i2, null);
                vnVar.setTextSize(pl.M(24.0f));
                vnVar.setTypeface(pl.o());
                fuVar.addView(vnVar, j0f.d(-1, 32.0f, 49, 0.0f, 176.0f, 0.0f, 0.0f));
                ?? view = new View(context);
                Paint paint = new Paint(1);
                view.a = paint;
                Paint paint2 = new Paint(1);
                view.b = paint2;
                view.d = new um(350L, (View) view, j63Var);
                int i3 = lvb.N6;
                paint.setColor(lvb.w0(null, i3, false));
                paint2.setColor(lvb.p1(0.2f, lvb.w0(null, i3, false)));
                fuVar.c = view;
                fuVar.addView((View) view, j0f.d(240, 5.0f, 49, 0.0f, 226.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                textView.setGravity(1);
                tg4.x(textView, i2, null, 1, 16.0f);
                textView.setText(ag6.M0(2131752003, null));
                fuVar.addView(textView, j0f.d(-1, -2.0f, 49, 0.0f, 261.0f, 0.0f, 0.0f));
                TextView textView2 = new TextView(context);
                textView2.setGravity(1);
                jwb.X(textView2, i2, null);
                zt2.q(14.0f, 1, 2131752002, textView2, null);
                fuVar.addView(textView2, j0f.d(240, -2.0f, 49, 0.0f, 289.0f, 0.0f, 0.0f));
                fuVar.f(0.0f);
                p71Var.N = fuVar;
                boolean[] zArr = {false};
                float[] fArr = {0.0f};
                boolean[] zArr2 = {false};
                ed7 ed7Var = new ed7(q71Var, fuVar, fArr, zArr2, (byte) 17);
                long[] jArr = {-1};
                pl.f3(new ed7(q71Var, zArr, jArr, p71Var, (byte) 18), 150L);
                y71 y71Var = q71Var.d;
                p pVar = new p(fArr, zArr2, ed7Var, (byte) 5);
                o71 o71Var = new o71(zArr, fuVar, jArr, p71Var, (byte) 0);
                c81 c81Var = y71Var.e0;
                if (c81Var != null) {
                    c81Var.d();
                }
                k71 k71Var = y71Var.N;
                if (k71Var != null) {
                    k71Var.e();
                    y71Var.N.f(false);
                }
                y71Var.getFileLoader().c();
                y71Var.getFileLoader().getClass();
                ze4.K.b(new g71(y71Var, pVar, o71Var, (byte) 0));
                y71Var.e0 = null;
                k71 k71Var2 = y71Var.N;
                if (k71Var2 != null) {
                    k71Var2.setCacheModel(null);
                    return;
                }
                return;
            default:
                bjb bjbVar = ((rib) ((zc1) obj)).S1;
                qib qibVar = bjbVar.Y0;
                if (qibVar != null) {
                    qibVar.s(null, null, true);
                }
                fib fibVar = bjbVar.w1;
                if (fibVar != null) {
                    fibVar.p0();
                }
                rib ribVar = bjbVar.d1;
                if (ribVar != null) {
                    ribVar.setHasRoundVideo(false);
                }
                lfb lfbVar = bjbVar.L1;
                if (lfbVar != null) {
                    File file = lfbVar.o0;
                    if (file != null) {
                        try {
                            file.delete();
                        } catch (Exception unused) {
                        }
                        lfbVar = bjbVar.L1;
                        lfbVar.o0 = null;
                    }
                    if (lfbVar.p0 != null) {
                        try {
                            new File(bjbVar.L1.p0).delete();
                        } catch (Exception unused2) {
                        }
                        bjbVar.L1.p0 = null;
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
        dh0 dh0Var = (dh0) this.b;
        n25 n25Var = dh0Var.a;
        b25 b25Var = dh0Var.g;
        if (Build.VERSION.SDK_INT >= 31 && b25Var != null) {
            if (dh0Var.l || n25.f().a) {
                if (q1e.a(i, 4) || q1e.a(i, 2)) {
                    x25 e = n25Var.e();
                    ViewGroup viewGroup = dh0Var.n;
                    if (viewGroup != null) {
                        e.b(viewGroup.getY(), dh0Var.m.getWidth(), dh0Var.n.getY() + dh0Var.n.getHeight());
                    }
                    b25Var.g(e);
                }
                b25Var.c = dh0Var.o;
                b25Var.d = dh0Var.m;
                if (n25Var.j > 0) {
                    z = true;
                } else {
                    z = false;
                }
                b25Var.f(!z);
                int i2 = n25Var.k;
                int i3 = n25Var.l;
                b25Var.t = i2;
                b25Var.u = i3;
                b25Var.h();
                b25Var.e();
                Runnable runnable = dh0Var.j;
                if (runnable != null) {
                    runnable.run();
                }
            }
        }
    }

    @Override
    public final void onCameraInit() {
        mb1 mb1Var = (mb1) this.b;
        HandlerThread handlerThread = mb1Var.e;
        handlerThread.start();
        mb1Var.f = new Handler(handlerThread.getLooper());
        pl.f3(mb1Var.f0, 0L);
        if (mb1Var.f0()) {
            axa axaVar = mb1Var.F;
            if (axaVar != null) {
                axaVar.d();
                mb1Var.F = null;
            }
            axa axaVar2 = new axa(new zn4(0.0f));
            mb1Var.F = axaVar2;
            axaVar2.b(new gb1(mb1Var, (byte) 1));
            mb1Var.F.a(new gx0(mb1Var, (byte) 3));
            mb1Var.F.m = new bxa(500.0f);
            mb1Var.F.m.a(0.8f);
            mb1Var.F.m.b(250.0f);
            mb1Var.F.h();
        }
    }

    @Override
    public final void q(RecyclerView recyclerView) {
        io9.d(recyclerView);
    }

    @Override
    public final void p() {
    }

    @Override
    public final void J(float f, int i) {
    }

    @Override
    public final void H(View view, float f, float f2) {
    }
}
