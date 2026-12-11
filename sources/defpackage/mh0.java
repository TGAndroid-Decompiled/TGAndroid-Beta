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
public final class mh0 implements u35, ud, za4, k96, vkc, rkc, oe9, ty7, w7d, o68, hm0, ne9, usa, tsa, dva, pkb, be9, CameraView.CameraViewDelegate, sd1 {
    public final byte a;
    public final Object b;

    public mh0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final kbd F0(View view, kbd kbdVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                xv5 I0 = am.I0(kbdVar, false);
                at0 at0Var = ((zs0) obj).d;
                int i = I0.a;
                int i2 = I0.b;
                int i3 = I0.c;
                int i4 = I0.d;
                Rect rect = at0Var.x;
                if (rect.left != i || rect.top != i2 || rect.right != i3 || rect.bottom != i4) {
                    rect.set(i, i2, i3, i4);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) at0Var.n.getLayoutParams();
                    layoutParams.bottomMargin = rect.bottom;
                    layoutParams.leftMargin = rect.left;
                    layoutParams.rightMargin = rect.right;
                    at0Var.requestLayout();
                    at0Var.h();
                }
                return kbd.b;
            case 16:
                pz0 pz0Var = (pz0) obj;
                pz0Var.s = kbdVar.a.f(2).d;
                pz0Var.invalidate();
                return kbd.b;
            default:
                xv5 I02 = am.I0(kbdVar, false);
                w21 w21Var = ((x21) obj).a;
                if (w21Var != null) {
                    w21Var.setPadding(I02.a, I02.b, I02.c, I02.d);
                }
                view.requestLayout();
                return kbd.b;
        }
    }

    @Override
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        ye9 ye9Var = (ye9) recyclerView;
        em0.a(ye9Var, canvas, rectF, ye9Var, (vsa) this.b);
    }

    @Override
    public final void b(q68 q68Var) {
        BubbleActivity bubbleActivity = (BubbleActivity) this.b;
        BubbleActivity bubbleActivity2 = BubbleActivity.b0;
        uma.B = false;
        Intent intent = bubbleActivity.V;
        if (intent != null) {
            bubbleActivity.z(intent, bubbleActivity.W, bubbleActivity.Y, true, bubbleActivity.X);
            bubbleActivity.V = null;
        }
        bubbleActivity.T.d0();
        ru7.e().k(ru7.q0, q68Var);
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        m71 m71Var = (m71) this.b;
        ArrayList arrayList = m71Var.c;
        if (((l71) arrayList.get(i)).a == 1) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("onlySelect", true);
            bundle.putBoolean("checkCanWrite", false);
            int i2 = m71Var.e;
            if (i2 == 1) {
                bundle.putInt("dialogsType", 6);
            } else if (i2 == 2) {
                bundle.putInt("dialogsType", 5);
            } else {
                bundle.putInt("dialogsType", 4);
            }
            bundle.putBoolean("allowGlobalSearch", false);
            am3 am3Var = new am3(bundle);
            am3Var.E2 = new q11(m71Var, am3Var, (byte) 3);
            m71Var.presentFragment(am3Var);
        } else if (((l71) arrayList.get(i)).a == 2) {
            d71 d71Var = ((l71) arrayList.get(i)).c;
            c36 c36Var = new c36(m71Var, view.getContext());
            c36Var.h(false);
            c36Var.setParentWindow(ck.N(m71Var, c36Var, view, f, f2));
            c36Var.setCallback(new j71(m71Var, d71Var, (byte) 1));
        } else if (((l71) arrayList.get(i)).a == 4) {
            ce ceVar = ck.L(m71Var.getParentActivity(), jh6.M0(2131747571, null), jh6.M0(2131747572, null), jh6.M0(2131751557, null), new ct0(m71Var, (byte) 14), null).a;
            ceVar.show();
            ceVar.i();
        }
    }

    @Override
    public final boolean d(int i, View view) {
        zna znaVar = ((ps0) this.b).a0;
        if (!znaVar.H.F1 && (view instanceof hra)) {
            ca7 messageObject = ((hra) view).getMessageObject();
            if (znaVar.c(messageObject)) {
                znaVar.g(messageObject);
                return true;
            }
            znaVar.e(messageObject);
            return true;
        }
        return false;
    }

    @Override
    public final void e() {
        ((y35) this.b).g();
    }

    @Override
    public final float f(RecyclerView recyclerView) {
        return vsa.j(recyclerView);
    }

    @Override
    public final Object g(Integer num, Object obj) {
        zna znaVar = (zna) this.b;
        Integer num2 = (Integer) obj;
        if (num.intValue() == -1) {
            new ss0(znaVar.a, jh6.M0(2131746351, null), new rg2(znaVar, (byte) 8)).show();
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void h(WebView webView, ny nyVar, Uri uri, boolean z, r06 r06Var) {
        String uri2;
        uw0 uw0Var = (uw0) this.b;
        zw0 zw0Var = uw0Var.R;
        if (webView == uw0Var && zw0Var != null) {
            if (webView == zw0Var.a && !nyVar.b) {
                if (uri == null) {
                    uri2 = null;
                } else {
                    uri2 = uri.toString();
                }
                String i = zw0.i(uri2);
                if (zw0Var.u0 && (TextUtils.isEmpty(zw0Var.H0) || !TextUtils.equals(zw0Var.H0, i) || !TextUtils.equals(zw0Var.H0, zw0Var.getOriginHost()))) {
                    zw0Var.e("onBotWebMessage ignored: untrusted origin");
                    return;
                }
                ww0 d = zw0Var.d();
                try {
                    nyVar.a(0);
                    String str = (String) nyVar.c;
                    if (str != null && str.length() <= 1048576) {
                        JSONObject jSONObject = new JSONObject(str);
                        String string = jSONObject.getString("eventType");
                        if (!string.isEmpty() && string.length() <= 128) {
                            am.f3(new vf7(zw0Var, webView, d, string, jSONObject.optString("eventData", null), (byte) 7));
                            return;
                        } else {
                            zw0Var.e("onBotWebMessage ignored: invalid event type");
                            return;
                        }
                    }
                    zw0Var.e("onBotWebMessage ignored: invalid payload length");
                    return;
                } catch (JSONException e) {
                    lf4.g(e, true);
                    return;
                }
            }
            zw0Var.e("onBotWebMessage ignored: invalid source or payload");
        }
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 9:
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                ((eq0) obj3).b0((ggc) obj);
                return;
            default:
                iu0 iu0Var = (iu0) obj3;
                ggc ggcVar = (ggc) obj;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                ju0 ju0Var = iu0Var.r;
                if (ggcVar.H instanceof TL_stars.StarsTransaction) {
                    t7b.m1(iu0Var.getContext(), true, ju0Var.b, ju0.d0(ju0Var), (TL_stars.StarsTransaction) ggcVar.H, ju0.e0(ju0Var));
                    return;
                } else if (iu0Var.h) {
                    iu0Var.h = false;
                    iu0Var.a();
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final RecyclerView j(View view) {
        return ((u71) this.b).a(view);
    }

    @Override
    public final void k(int i) {
        uma.q().edit().putInt("cache_limit", ((Integer) ((ArrayList) this.b).get(i)).intValue()).apply();
    }

    @Override
    public final void l(Canvas canvas, RectF rectF, float f) {
        v91 v91Var = (v91) ((xhd) this.b).a;
        Paint paint = v91Var.x;
        TextPaint textPaint = v91Var.e;
        paint.setAlpha((int) (80.0f * f));
        float U1 = am.U1(0.0f, Math.min(rectF.width(), rectF.height()) / 2.0f, f);
        canvas.drawRoundRect(rectF, U1, U1, paint);
        float i = Utilities.i((f - 0.5f) / 0.5f, 1.0f, 0.0f);
        if (i > 0.0f) {
            int alpha = textPaint.getAlpha();
            textPaint.setAlpha((int) (alpha * i));
            canvas.save();
            float min = Math.min(2.0f, Math.min(rectF.height(), rectF.width()) / am.M(44.0f));
            canvas.scale(min, min, rectF.centerX(), rectF.centerY());
            canvas.drawText(Integer.toString(v91Var.i0 + 1), rectF.centerX(), rectF.centerY() + am.M(5.0f), textPaint);
            canvas.restore();
            textPaint.setAlpha(alpha);
        }
    }

    @Override
    public final void m(Canvas canvas, int i) {
        ((i31) this.b).dispatchDrawImplBlur(canvas, i);
    }

    @Override
    public final void o(int i) {
        boolean z;
        oh0 oh0Var = (oh0) this.b;
        y35 y35Var = oh0Var.a;
        m35 m35Var = oh0Var.h;
        if (Build.VERSION.SDK_INT >= 31 && m35Var != null) {
            if (oh0Var.m || y35.f().a) {
                if (h2e.a(i, 4) || h2e.a(i, 2)) {
                    i45 e = y35Var.e();
                    ViewGroup viewGroup = oh0Var.o;
                    if (viewGroup != null) {
                        e.b(viewGroup.getY(), oh0Var.n.getWidth(), oh0Var.o.getY() + oh0Var.o.getHeight());
                    }
                    m35Var.g(e);
                }
                m35Var.c = oh0Var.p;
                m35Var.d = oh0Var.n;
                if (y35Var.j > 0) {
                    z = true;
                } else {
                    z = false;
                }
                m35Var.f(!z);
                int i2 = y35Var.k;
                int i3 = y35Var.l;
                m35Var.t = i2;
                m35Var.u = i3;
                m35Var.h();
                m35Var.e();
                Runnable runnable = oh0Var.k;
                if (runnable != null) {
                    runnable.run();
                }
            }
        }
    }

    @Override
    public final boolean o0(View view) {
        return false;
    }

    @Override
    public final void onCameraInit() {
        wb1 wb1Var = (wb1) this.b;
        HandlerThread handlerThread = wb1Var.e;
        handlerThread.start();
        wb1Var.f = new Handler(handlerThread.getLooper());
        am.g3(wb1Var.f0, 0L);
        if (wb1Var.g0()) {
            zxa zxaVar = wb1Var.F;
            if (zxaVar != null) {
                zxaVar.d();
                wb1Var.F = null;
            }
            zxa zxaVar2 = new zxa(new eo4(0.0f));
            wb1Var.F = zxaVar2;
            zxaVar2.b(new qb1(wb1Var, (byte) 1));
            wb1Var.F.a(new qx0(wb1Var, (byte) 3));
            wb1Var.F.m = new aya(500.0f);
            wb1Var.F.m.a(0.8f);
            wb1Var.F.m.b(250.0f);
            wb1Var.F.h();
        }
    }

    @Override
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                di0 di0Var = (di0) obj;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    di0Var.startActivity(intent);
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            case 4:
                ((eaa) obj).run();
                return;
            case 5:
                ((eaa) obj).run();
                return;
            case 6:
                ((hz4) obj).run();
                return;
            case 7:
                TLRPC.TL_payments_giveawayInfoResults tL_payments_giveawayInfoResults = (TLRPC.TL_payments_giveawayInfoResults) obj;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    tz4.U0(Q, tL_payments_giveawayInfoResults.gift_code_slug, null);
                    return;
                }
                return;
            case 15:
                ((vf7) obj).run();
                return;
            case 23:
                a81 a81Var = (a81) obj;
                z71 z71Var = new z71((byte) 0, a81Var.getContext(), false);
                z71Var.F();
                z71Var.b0 = false;
                z71Var.setCancelable(false);
                Context context = a81Var.getContext();
                f6a f6aVar = new f6a(context, (byte) 5);
                ?? imageView = new ImageView(context);
                imageView.setAutoRepeat(true);
                imageView.f(2131624314, 150, 150, null);
                f6aVar.addView((View) imageView, b1f.d(150, 150.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
                imageView.d();
                io ioVar = new io(context, false, true, true);
                f6aVar.b = ioVar;
                r63 r63Var = r63.g;
                ioVar.b(0.35f, 120L, r63Var);
                ioVar.setGravity(1);
                int i2 = jwb.j5;
                hxb.U(ioVar, i2, null);
                ioVar.setTextSize(am.M(24.0f));
                ioVar.setTypeface(am.o());
                f6aVar.addView(ioVar, b1f.d(-1, 32.0f, 49, 0.0f, 176.0f, 0.0f, 0.0f));
                ?? view = new View(context);
                Paint paint = new Paint(1);
                view.a = paint;
                Paint paint2 = new Paint(1);
                view.b = paint2;
                view.d = new fn(350L, (View) view, r63Var);
                int i3 = jwb.N6;
                paint.setColor(jwb.x0(null, i3, false));
                paint2.setColor(jwb.r1(0.2f, jwb.x0(null, i3, false)));
                f6aVar.c = view;
                f6aVar.addView((View) view, b1f.d(240, 5.0f, 49, 0.0f, 226.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                textView.setGravity(1);
                ah4.w(textView, i2, null, 1, 16.0f);
                textView.setText(jh6.M0(2131752005, null));
                f6aVar.addView(textView, b1f.d(-1, -2.0f, 49, 0.0f, 261.0f, 0.0f, 0.0f));
                TextView textView2 = new TextView(context);
                textView2.setGravity(1);
                hxb.X(textView2, i2, null);
                ku2.q(14.0f, 1, 2131752004, textView2, null);
                f6aVar.addView(textView2, b1f.d(240, -2.0f, 49, 0.0f, 289.0f, 0.0f, 0.0f));
                f6aVar.f(0.0f);
                z71Var.N = f6aVar;
                boolean[] zArr = {false};
                float[] fArr = {0.0f};
                boolean[] zArr2 = {false};
                bf7 bf7Var = new bf7(a81Var, f6aVar, fArr, zArr2, (byte) 17);
                long[] jArr = {-1};
                am.g3(new bf7(a81Var, zArr, jArr, z71Var, (byte) 18), 150L);
                i81 i81Var = a81Var.d;
                p pVar = new p(fArr, zArr2, bf7Var, (byte) 5);
                y71 y71Var = new y71(zArr, f6aVar, jArr, z71Var, (byte) 0);
                m81 m81Var = i81Var.e0;
                if (m81Var != null) {
                    m81Var.d();
                }
                u71 u71Var = i81Var.N;
                if (u71Var != null) {
                    u71Var.e();
                    i81Var.N.f(false);
                }
                i81Var.getFileLoader().c();
                i81Var.getFileLoader().getClass();
                gf4.K.b(new q71(i81Var, pVar, y71Var, (byte) 0));
                i81Var.e0 = null;
                u71 u71Var2 = i81Var.N;
                if (u71Var2 != null) {
                    u71Var2.setCacheModel(null);
                    return;
                }
                return;
            default:
                bkb bkbVar = ((rjb) ((jd1) obj)).S1;
                qjb qjbVar = bkbVar.Y0;
                if (qjbVar != null) {
                    qjbVar.s(null, null, true);
                }
                fjb fjbVar = bkbVar.w1;
                if (fjbVar != null) {
                    fjbVar.h0();
                }
                rjb rjbVar = bkbVar.d1;
                if (rjbVar != null) {
                    rjbVar.setHasRoundVideo(false);
                }
                kgb kgbVar = bkbVar.L1;
                if (kgbVar != null) {
                    File file = kgbVar.o0;
                    if (file != null) {
                        try {
                            file.delete();
                        } catch (Exception unused) {
                        }
                        kgbVar = bkbVar.L1;
                        kgbVar.o0 = null;
                    }
                    if (kgbVar.p0 != null) {
                        try {
                            new File(bkbVar.L1.p0).delete();
                        } catch (Exception unused2) {
                        }
                        bkbVar.L1.p0 = null;
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        ((Switch) this.b).invalidate();
    }

    @Override
    public final void r(RecyclerView recyclerView) {
        gp9.d(recyclerView);
    }

    @Override
    public final void n() {
    }

    @Override
    public final void I(float f, int i) {
    }

    @Override
    public final void O(View view, float f, float f2) {
    }
}
