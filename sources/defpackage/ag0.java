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
public final class ag0 implements du5, y55, re, kc4, pa6, b8f, x7f, af9, c08, rwf, y78, ym0, ze9, lsa, ksa, bva, lkb, oe9, CameraView.CameraViewDelegate {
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
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        ((Switch) this.b).invalidate();
    }

    @Override
    public final void a(WebView webView, cz czVar, Uri uri, boolean z, f26 f26Var) {
        String uri2;
        cx0 cx0Var = (cx0) this.b;
        hx0 hx0Var = cx0Var.U;
        if (webView == cx0Var && hx0Var != null) {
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
                ex0 d = hx0Var.d();
                try {
                    czVar.a(0);
                    String str = (String) czVar.c;
                    if (str != null && str.length() <= 1048576) {
                        JSONObject c = twh.c(str);
                        String string = c.getString("eventType");
                        if (!string.isEmpty() && string.length() <= 128) {
                            nm.h3(new sg7(hx0Var, webView, d, string, c.optString("eventData", null), (byte) 7));
                            return;
                        } else {
                            hx0Var.e("onBotWebMessage ignored: invalid event type");
                            return;
                        }
                    }
                    hx0Var.e("onBotWebMessage ignored: invalid payload length");
                    return;
                } catch (JSONException e) {
                    tg4.g(e, true);
                    return;
                }
            }
            hx0Var.e("onBotWebMessage ignored: invalid source or payload");
        }
    }

    @Override
    public final void b(a88 a88Var) {
        BubbleActivity bubbleActivity = (BubbleActivity) this.b;
        BubbleActivity bubbleActivity2 = BubbleActivity.e0;
        fna.A = false;
        Intent intent = bubbleActivity.Y;
        if (intent != null) {
            bubbleActivity.z(intent, bubbleActivity.Z, bubbleActivity.b0, true, bubbleActivity.a0);
            bubbleActivity.Y = null;
        }
        bubbleActivity.W.e0();
        yv7.e().k(yv7.q0, a88Var);
    }

    @Override
    public final void c() {
        ((c65) this.b).g();
    }

    @Override
    public final void d(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        kf9 kf9Var = (kf9) recyclerView;
        vm0.a(kf9Var, canvas, rectF, kf9Var, (msa) this.b);
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        v71 v71Var = (v71) this.b;
        ArrayList arrayList = v71Var.c;
        if (((u71) arrayList.get(i)).a == 1) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("onlySelect", true);
            bundle.putBoolean("checkCanWrite", false);
            int i2 = v71Var.e;
            if (i2 == 1) {
                bundle.putInt("dialogsType", 6);
            } else if (i2 == 2) {
                bundle.putInt("dialogsType", 5);
            } else {
                bundle.putInt("dialogsType", 4);
            }
            bundle.putBoolean("allowGlobalSearch", false);
            zm3 zm3Var = new zm3(bundle);
            zm3Var.H2 = new y11(v71Var, zm3Var, (byte) 3);
            v71Var.presentFragment(zm3Var);
        } else if (((u71) arrayList.get(i)).a == 2) {
            n71 n71Var = ((u71) arrayList.get(i)).c;
            k46 k46Var = new k46(v71Var, view.getContext());
            k46Var.h(false);
            k46Var.setParentWindow(qk.N(v71Var, k46Var, view, f, f2));
            k46Var.setCallback(new t71(v71Var, n71Var, (byte) 1));
        } else if (((u71) arrayList.get(i)).a == 4) {
            ze zeVar = qk.L(v71Var.getParentActivity(), ki6.M0(2131747478, null), ki6.M0(2131747479, null), ki6.M0(2131751521, null), new nt0(v71Var, (byte) 15), null).a;
            zeVar.show();
            zeVar.i();
        }
    }

    @Override
    public final boolean f(int i, View view) {
        koa koaVar = ((bt0) this.b).J;
        if (!koaVar.L.r1 && (view instanceof xqa)) {
            xa7 messageObject = ((xqa) view).getMessageObject();
            if (koaVar.c(messageObject)) {
                koaVar.g(messageObject);
                return true;
            }
            koaVar.e(messageObject);
            return true;
        }
        return false;
    }

    @Override
    public final float g(RecyclerView recyclerView) {
        return msa.j(recyclerView);
    }

    @Override
    public final Object h(Integer num, Object obj) {
        koa koaVar = (koa) this.b;
        Integer num2 = (Integer) obj;
        if (num.intValue() == -1) {
            new et0(koaVar.a, ki6.M0(2131746257, null), new mg2(koaVar, (byte) 7)).show();
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final RecyclerView i(View view) {
        return ((d81) this.b).a(view);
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
                ((rq0) obj3).i0((d3f) obj);
                return;
            default:
                qu0 qu0Var = (qu0) obj3;
                d3f d3fVar = (d3f) obj;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                ru0 ru0Var = qu0Var.r;
                if (d3fVar.H instanceof TL_stars.StarsTransaction) {
                    s7b.t1(qu0Var.getContext(), true, ru0Var.b, ru0.k0(ru0Var), (TL_stars.StarsTransaction) d3fVar.H, ru0.l0(ru0Var));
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
        da1 da1Var = (da1) ((i75) this.b).b;
        Paint paint = da1Var.x;
        TextPaint textPaint = da1Var.e;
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
            canvas.drawText(Integer.toString(da1Var.l0 + 1), rectF.centerX(), rectF.centerY() + nm.M(5.0f), textPaint);
            canvas.restore();
            textPaint.setAlpha(alpha);
        }
    }

    @Override
    public final void l(Canvas canvas, int i) {
        ((s31) this.b).dispatchDrawImplBlur(canvas, i);
    }

    @Override
    public final void m(int i) {
        fna.q().edit().putInt("cache_limit", ((Integer) ((ArrayList) this.b).get(i)).intValue()).apply();
    }

    @Override
    public final void n(RecyclerView recyclerView) {
        g59.a(recyclerView);
    }

    @Override
    public final void onCameraInit() {
        bc1 bc1Var = (bc1) this.b;
        HandlerThread handlerThread = bc1Var.e;
        handlerThread.start();
        bc1Var.f = new Handler(handlerThread.getLooper());
        nm.i3(bc1Var.i0, 0L);
        if (bc1Var.n0()) {
            xxa xxaVar = bc1Var.I;
            if (xxaVar != null) {
                xxaVar.d();
                bc1Var.I = null;
            }
            xxa xxaVar2 = new xxa(new op4(0.0f));
            bc1Var.I = xxaVar2;
            xxaVar2.b(new vb1(bc1Var, (byte) 1));
            bc1Var.I.a(new yx0(bc1Var, (byte) 3));
            bc1Var.I.m = new yxa(500.0f);
            bc1Var.I.m.a(0.8f);
            bc1Var.I.m.b(250.0f);
            bc1Var.I.h();
        }
    }

    @Override
    public final void q(int i) {
        boolean z;
        di0 di0Var = (di0) this.b;
        c65 c65Var = di0Var.a;
        r55 r55Var = di0Var.h;
        if (Build.VERSION.SDK_INT >= 31 && r55Var != null) {
            if (di0Var.m || c65.f().a) {
                if (esg.a(i, 4) || esg.a(i, 2)) {
                    m65 e = c65Var.e();
                    ViewGroup viewGroup = di0Var.o;
                    if (viewGroup != null) {
                        e.b(viewGroup.getY(), di0Var.n.getWidth(), di0Var.o.getY() + di0Var.o.getHeight());
                    }
                    r55Var.g(e);
                }
                r55Var.c = di0Var.p;
                r55Var.d = di0Var.n;
                if (c65Var.j > 0) {
                    z = true;
                } else {
                    z = false;
                }
                r55Var.f(!z);
                int i2 = c65Var.k;
                int i3 = c65Var.l;
                r55Var.t = i2;
                r55Var.u = i3;
                r55Var.h();
                r55Var.e();
                Runnable runnable = di0Var.k;
                if (runnable != null) {
                    runnable.run();
                }
            }
        }
    }

    @Override
    public final g0g q1(View view, g0g g0gVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 14:
                dx5 J0 = nm.J0(g0gVar, false);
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
                return g0g.b;
            case 18:
                xz0 xz0Var = (xz0) obj;
                xz0Var.s = g0gVar.a.f(2).d;
                xz0Var.invalidate();
                return g0g.b;
            default:
                dx5 J02 = nm.J0(g0gVar, false);
                g31 g31Var = ((h31) obj).a;
                if (g31Var != null) {
                    g31Var.setPadding(J02.a, J02.b, J02.c, J02.d);
                }
                view.requestLayout();
                return g0g.b;
        }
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
                    tg4.g(e, true);
                    return;
                }
            case 6:
                ((paa) obj).run();
                return;
            case 7:
                ((paa) obj).run();
                return;
            case 8:
                ((z05) obj).run();
                return;
            case 9:
                xed xedVar = (xed) obj;
                e R = LaunchActivity.R();
                if (R != null) {
                    p15.V0(R, xedVar.gift_code_slug, null);
                    return;
                }
                return;
            case 17:
                ((sg7) obj).run();
                return;
            default:
                j81 j81Var = (j81) obj;
                i81 i81Var = new i81((byte) 0, j81Var.getContext(), false);
                i81Var.D();
                i81Var.e0 = false;
                i81Var.setCancelable(false);
                Context context = j81Var.getContext();
                u6a u6aVar = new u6a(context, (byte) 5);
                ?? imageView = new ImageView(context);
                imageView.setAutoRepeat(true);
                imageView.f(2131624328, 150, 150, null);
                u6aVar.addView((View) imageView, nqh.d(150, 150.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
                imageView.d();
                vo voVar = new vo(context, false, true, true);
                u6aVar.b = voVar;
                h63 h63Var = h63.g;
                voVar.b(0.35f, 120L, h63Var);
                voVar.setGravity(1);
                int i2 = aje.d5;
                cke.U(voVar, i2, null);
                voVar.setTextSize(nm.M(24.0f));
                voVar.setTypeface(nm.o());
                u6aVar.addView(voVar, nqh.d(-1, 32.0f, 49, 0.0f, 176.0f, 0.0f, 0.0f));
                ?? view = new View(context);
                Paint paint = new Paint(1);
                view.a = paint;
                Paint paint2 = new Paint(1);
                view.b = paint2;
                view.d = new sn(350L, (View) view, h63Var);
                int i3 = aje.H6;
                paint.setColor(aje.v0(null, i3, false));
                paint2.setColor(aje.q1(0.2f, aje.v0(null, i3, false)));
                u6aVar.c = view;
                u6aVar.addView((View) view, nqh.d(240, 5.0f, 49, 0.0f, 226.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                textView.setGravity(1);
                rh4.w(textView, i2, null, 1, 16.0f);
                textView.setText(ki6.M0(2131751969, null));
                u6aVar.addView(textView, nqh.d(-1, -2.0f, 49, 0.0f, 261.0f, 0.0f, 0.0f));
                TextView textView2 = new TextView(context);
                textView2.setGravity(1);
                cke.X(textView2, i2, null);
                du2.q(14.0f, 1, 2131751968, textView2, null);
                u6aVar.addView(textView2, nqh.d(240, -2.0f, 49, 0.0f, 289.0f, 0.0f, 0.0f));
                u6aVar.f(0.0f);
                i81Var.Q = u6aVar;
                boolean[] zArr = {false};
                float[] fArr = {0.0f};
                boolean[] zArr2 = {false};
                cf7 cf7Var = new cf7(j81Var, u6aVar, fArr, zArr2, (byte) 17);
                long[] jArr = {-1};
                nm.i3(new cf7(j81Var, zArr, jArr, i81Var, (byte) 18), 150L);
                s81 s81Var = j81Var.d;
                p pVar = new p(fArr, zArr2, cf7Var, (byte) 5);
                h81 h81Var = new h81(zArr, u6aVar, jArr, i81Var, (byte) 0);
                w81 w81Var = s81Var.h0;
                if (w81Var != null) {
                    w81Var.d();
                }
                d81 d81Var = s81Var.Q;
                if (d81Var != null) {
                    d81Var.e();
                    s81Var.Q.f(false);
                }
                s81Var.getFileLoader().c();
                s81Var.getFileLoader().getClass();
                og4.N.b(new z71(s81Var, pVar, h81Var, (byte) 0));
                s81Var.h0 = null;
                d81 d81Var2 = s81Var.Q;
                if (d81Var2 != null) {
                    d81Var2.setCacheModel(null);
                    return;
                }
                return;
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
    public final void a0(float f, int i) {
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
