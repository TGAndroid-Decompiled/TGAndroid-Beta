package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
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
import java.io.Serializable;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.LaunchActivity;
public final class ag0 implements fu5, z55, re, lc4, ta6, sbf, obf, sg9, t18, l0g, p98, ym0, rg9, eua, dua, wwa, gmb, gg9, CameraView.CameraViewDelegate {
    public final byte a;
    public final Object b;

    public ag0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        cg0 cg0Var = (cg0) this.b;
        if (z && !z2) {
            cg0Var.b();
        }
    }

    @Override
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        ((Switch) this.b).invalidate();
    }

    @Override
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        ch9 ch9Var = (ch9) recyclerView;
        vm0.a(ch9Var, canvas, rectF, ch9Var, (fua) this.b);
    }

    @Override
    public final void b(r98 r98Var) {
        BubbleActivity bubbleActivity = (BubbleActivity) this.b;
        BubbleActivity bubbleActivity2 = BubbleActivity.e0;
        apa.A = false;
        Intent intent = bubbleActivity.Y;
        if (intent != null) {
            bubbleActivity.z(intent, bubbleActivity.Z, bubbleActivity.b0, true, bubbleActivity.a0);
            bubbleActivity.Y = null;
        }
        bubbleActivity.W.e0();
        ex7.e().k(ex7.q0, r98Var);
    }

    @Override
    public final void c() {
        ((d65) this.b).g();
    }

    @Override
    public final void d(WebView webView, cz czVar, Uri uri, boolean z, g26 g26Var) {
        String uri2;
        dx0 dx0Var = (dx0) this.b;
        hx0 hx0Var = dx0Var.U;
        if (webView == dx0Var && hx0Var != null) {
            if (webView == hx0Var.a && !czVar.b) {
                if (uri == null) {
                    uri2 = null;
                } else {
                    uri2 = uri.toString();
                }
                String i = hx0.i(uri2);
                if (hx0Var.x0 && (TextUtils.isEmpty(hx0Var.K0) || !TextUtils.equals(hx0Var.K0, i) || !TextUtils.equals(hx0Var.K0, hx0Var.getOriginHost()))) {
                    hx0Var.e("onBotWebMessage ignored: untrusted origin");
                    return;
                }
                fx0 d = hx0Var.d();
                try {
                    czVar.a(0);
                    String str = (String) czVar.c;
                    if (str != null && str.length() <= 1048576) {
                        JSONObject c = j0i.c(str);
                        String string = c.getString("eventType");
                        if (!string.isEmpty() && string.length() <= 128) {
                            nm.h3(new yh7(hx0Var, webView, d, string, c.optString("eventData", null), (byte) 7));
                            return;
                        } else {
                            hx0Var.e("onBotWebMessage ignored: invalid event type");
                            return;
                        }
                    }
                    hx0Var.e("onBotWebMessage ignored: invalid payload length");
                    return;
                } catch (JSONException e) {
                    ug4.g(e, true);
                    return;
                }
            }
            hx0Var.e("onBotWebMessage ignored: invalid source or payload");
        }
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        w71 w71Var = (w71) this.b;
        ArrayList arrayList = w71Var.c;
        if (((v71) arrayList.get(i)).a == 1) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("onlySelect", true);
            bundle.putBoolean("checkCanWrite", false);
            int i2 = w71Var.e;
            if (i2 == 1) {
                bundle.putInt("dialogsType", 6);
            } else if (i2 == 2) {
                bundle.putInt("dialogsType", 5);
            } else {
                bundle.putInt("dialogsType", 4);
            }
            bundle.putBoolean("allowGlobalSearch", false);
            an3 an3Var = new an3(bundle);
            an3Var.H2 = new z11(w71Var, an3Var, (byte) 3);
            w71Var.presentFragment(an3Var);
        } else if (((v71) arrayList.get(i)).a == 2) {
            o71 o71Var = ((v71) arrayList.get(i)).c;
            l46 l46Var = new l46(w71Var, view.getContext());
            l46Var.h(false);
            l46Var.setParentWindow(qk.N(w71Var, l46Var, view, f, f2));
            l46Var.setCallback(new u71(w71Var, o71Var, (byte) 1));
        } else if (((v71) arrayList.get(i)).a == 4) {
            ze zeVar = qk.L(w71Var.getParentActivity(), fj6.M0(2131747445, null), fj6.M0(2131747446, null), fj6.M0(2131751521, null), new nt0(w71Var, (byte) 15), null).a;
            zeVar.show();
            zeVar.i();
        }
    }

    @Override
    public final boolean f(int i, View view) {
        dqa dqaVar = ((bt0) this.b).J;
        if (!dqaVar.L.r1 && (view instanceof qsa)) {
            dc7 messageObject = ((qsa) view).getMessageObject();
            if (dqaVar.c(messageObject)) {
                dqaVar.g(messageObject);
                return true;
            }
            dqaVar.e(messageObject);
            return true;
        }
        return false;
    }

    @Override
    public final float g(RecyclerView recyclerView) {
        return fua.j(recyclerView);
    }

    @Override
    public final Object h(Integer num, Object obj) {
        dqa dqaVar = (dqa) this.b;
        Integer num2 = (Integer) obj;
        if (num.intValue() == -1) {
            new et0(dqaVar.a, fj6.M0(2131746224, null), new ng2(dqaVar, (byte) 7)).show();
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final RecyclerView i(View view) {
        return ((e81) this.b).a(view);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 11:
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                ((rq0) obj3).i0((v6f) obj);
                return;
            default:
                qu0 qu0Var = (qu0) obj3;
                v6f v6fVar = (v6f) obj;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                ru0 ru0Var = qu0Var.r;
                if (v6fVar.H instanceof TL_stars.StarsTransaction) {
                    l9b.t1(qu0Var.getContext(), true, ru0Var.b, ru0.k0(ru0Var), (TL_stars.StarsTransaction) v6fVar.H, ru0.l0(ru0Var));
                    return;
                } else if (qu0Var.h) {
                    qu0Var.h = false;
                    qu0Var.a();
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void k(Canvas canvas, RectF rectF, float f) {
        ea1 ea1Var = (ea1) ((j75) this.b).b;
        Paint paint = ea1Var.x;
        TextPaint textPaint = ea1Var.e;
        paint.setAlpha((int) (80.0f * f));
        float V1 = nm.V1(0.0f, Math.min(rectF.width(), rectF.height()) / 2.0f, f);
        canvas.drawRoundRect(rectF, V1, V1, paint);
        float i = Utilities.i((f - 0.5f) / 0.5f, 1.0f, 0.0f);
        if (i > 0.0f) {
            int alpha = textPaint.getAlpha();
            textPaint.setAlpha((int) (alpha * i));
            canvas.save();
            float min = Math.min(2.0f, Math.min(rectF.height(), rectF.width()) / nm.M(44.0f));
            canvas.scale(min, min, rectF.centerX(), rectF.centerY());
            canvas.drawText(Integer.toString(ea1Var.l0 + 1), rectF.centerX(), rectF.centerY() + nm.M(5.0f), textPaint);
            canvas.restore();
            textPaint.setAlpha(alpha);
        }
    }

    @Override
    public final void l(int i) {
        boolean z;
        di0 di0Var = (di0) this.b;
        d65 d65Var = di0Var.a;
        s55 s55Var = di0Var.h;
        if (Build.VERSION.SDK_INT >= 31 && s55Var != null) {
            if (di0Var.m || d65.f().a) {
                if (uvg.a(i, 4) || uvg.a(i, 2)) {
                    n65 e = d65Var.e();
                    ViewGroup viewGroup = di0Var.o;
                    if (viewGroup != null) {
                        e.b(viewGroup.getY(), di0Var.n.getWidth(), di0Var.o.getY() + di0Var.o.getHeight());
                    }
                    s55Var.g(e);
                }
                s55Var.c = di0Var.p;
                s55Var.d = di0Var.n;
                if (d65Var.j > 0) {
                    z = true;
                } else {
                    z = false;
                }
                s55Var.f(!z);
                int i2 = d65Var.k;
                int i3 = d65Var.l;
                s55Var.t = i2;
                s55Var.u = i3;
                s55Var.h();
                s55Var.e();
                Runnable runnable = di0Var.k;
                if (runnable != null) {
                    runnable.run();
                }
            }
        }
    }

    @Override
    public final void m(int i) {
        apa.q().edit().putInt("cache_limit", ((Integer) ((ArrayList) this.b).get(i)).intValue()).apply();
    }

    @Override
    public final void n(Canvas canvas, int i) {
        ((t31) this.b).dispatchDrawImplBlur(canvas, i);
    }

    @Override
    public final void onCameraInit() {
        cc1 cc1Var = (cc1) this.b;
        HandlerThread handlerThread = cc1Var.e;
        handlerThread.start();
        cc1Var.f = new Handler(handlerThread.getLooper());
        nm.i3(cc1Var.i0, 0L);
        if (cc1Var.n0()) {
            sza szaVar = cc1Var.I;
            if (szaVar != null) {
                szaVar.d();
                cc1Var.I = null;
            }
            sza szaVar2 = new sza(new pp4(0.0f));
            cc1Var.I = szaVar2;
            szaVar2.b(new wb1(cc1Var, (byte) 1));
            cc1Var.I.a(new yx0(cc1Var, (byte) 3));
            cc1Var.I.m = new tza(500.0f);
            cc1Var.I.m.a(0.8f);
            cc1Var.I.m.b(250.0f);
            cc1Var.I.h();
        }
    }

    @Override
    public final void t(RecyclerView recyclerView) {
        y69.a(recyclerView);
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ti0 ti0Var = (ti0) obj;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    ti0Var.startActivity(intent);
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 6:
                ((kca) obj).run();
                return;
            case 7:
                ((kca) obj).run();
                return;
            case 8:
                ((a15) obj).run();
                return;
            case 9:
                rhd rhdVar = (rhd) obj;
                e R = LaunchActivity.R();
                if (R != null) {
                    q15.V0(R, rhdVar.gift_code_slug, null);
                    return;
                }
                return;
            case 17:
                ((yh7) obj).run();
                return;
            default:
                k81 k81Var = (k81) obj;
                j81 j81Var = new j81((byte) 0, k81Var.getContext(), false);
                j81Var.D();
                j81Var.e0 = false;
                j81Var.setCancelable(false);
                Context context = k81Var.getContext();
                p8a p8aVar = new p8a(context, (byte) 5);
                ?? imageView = new ImageView(context);
                imageView.setAutoRepeat(true);
                imageView.f(2131624328, 150, 150, null);
                p8aVar.addView((View) imageView, euh.d(150, 150.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
                imageView.d();
                vo voVar = new vo(context, false, true, true);
                p8aVar.b = voVar;
                i63 i63Var = i63.g;
                voVar.b(0.35f, 120L, i63Var);
                voVar.setGravity(1);
                int i2 = yle.d5;
                ane.U(voVar, i2, null);
                voVar.setTextSize(nm.M(24.0f));
                voVar.setTypeface(nm.o());
                p8aVar.addView(voVar, euh.d(-1, 32.0f, 49, 0.0f, 176.0f, 0.0f, 0.0f));
                ?? view = new View(context);
                Paint paint = new Paint(1);
                view.a = paint;
                Paint paint2 = new Paint(1);
                view.b = paint2;
                view.d = new sn(350L, (View) view, i63Var);
                int i3 = yle.H6;
                paint.setColor(yle.v0(null, i3, false));
                paint2.setColor(yle.q1(0.2f, yle.v0(null, i3, false)));
                p8aVar.c = view;
                p8aVar.addView((View) view, euh.d(240, 5.0f, 49, 0.0f, 226.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                textView.setGravity(1);
                sh4.w(textView, i2, null, 1, 16.0f);
                textView.setText(fj6.M0(2131751969, null));
                p8aVar.addView(textView, euh.d(-1, -2.0f, 49, 0.0f, 261.0f, 0.0f, 0.0f));
                TextView textView2 = new TextView(context);
                textView2.setGravity(1);
                ane.X(textView2, i2, null);
                eu2.q(14.0f, 1, 2131751968, textView2, null);
                p8aVar.addView(textView2, euh.d(240, -2.0f, 49, 0.0f, 289.0f, 0.0f, 0.0f));
                p8aVar.f(0.0f);
                j81Var.Q = p8aVar;
                boolean[] zArr = {false};
                float[] fArr = {0.0f};
                boolean[] zArr2 = {false};
                jg7 jg7Var = new jg7(k81Var, p8aVar, fArr, zArr2, (byte) 17);
                long[] jArr = {-1};
                nm.i3(new jg7(k81Var, zArr, jArr, j81Var, (byte) 18), 150L);
                t81 t81Var = k81Var.d;
                p pVar = new p(fArr, zArr2, jg7Var, (byte) 5);
                i81 i81Var = new i81(zArr, p8aVar, jArr, j81Var, (byte) 0);
                x81 x81Var = t81Var.h0;
                if (x81Var != null) {
                    x81Var.d();
                }
                e81 e81Var = t81Var.Q;
                if (e81Var != null) {
                    e81Var.e();
                    t81Var.Q.f(false);
                }
                t81Var.getFileLoader().c();
                t81Var.getFileLoader().getClass();
                pg4.N.b(new a81(t81Var, pVar, i81Var, (byte) 0));
                t81Var.h0 = null;
                e81 e81Var2 = t81Var.Q;
                if (e81Var2 != null) {
                    e81Var2.setCacheModel(null);
                    return;
                }
                return;
        }
    }

    @Override
    public final b4g w1(View view, b4g b4gVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 14:
                ex5 J0 = nm.J0(b4gVar, false);
                lt0 lt0Var = ((kt0) obj).d;
                int i = J0.a;
                int i2 = J0.b;
                int i3 = J0.c;
                int i4 = J0.d;
                Rect rect = lt0Var.x;
                if (rect.left != i || rect.top != i2 || rect.right != i3 || rect.bottom != i4) {
                    rect.set(i, i2, i3, i4);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) lt0Var.n.getLayoutParams();
                    layoutParams.bottomMargin = rect.bottom;
                    layoutParams.leftMargin = rect.left;
                    layoutParams.rightMargin = rect.right;
                    lt0Var.requestLayout();
                    lt0Var.j();
                }
                return b4g.b;
            case 18:
                xz0 xz0Var = (xz0) obj;
                xz0Var.s = b4gVar.a.f(2).d;
                xz0Var.invalidate();
                return b4g.b;
            default:
                ex5 J02 = nm.J0(b4gVar, false);
                h31 h31Var = ((i31) obj).a;
                if (h31Var != null) {
                    h31Var.setPadding(J02.a, J02.b, J02.c, J02.d);
                }
                view.requestLayout();
                return b4g.b;
        }
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    @Override
    public final void o() {
    }

    @Override
    public final void p(ImageReceiver imageReceiver) {
    }

    @Override
    public final void J(int i, Drawable drawable) {
    }

    @Override
    public final void V(float f, int i) {
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
