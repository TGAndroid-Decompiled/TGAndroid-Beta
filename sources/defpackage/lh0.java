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
public final class lh0 implements u35, vd, ab4, m96, elc, alc, xe9, gz7, f8d, z68, gm0, we9, bta, ata, jva, ukb, ke9, CameraView.CameraViewDelegate, sd1 {
    public final byte a;
    public final Object b;

    public lh0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        hf9 hf9Var = (hf9) recyclerView;
        dm0.a(hf9Var, canvas, rectF, hf9Var, (cta) this.b);
    }

    @Override
    public final void b(b78 b78Var) {
        BubbleActivity bubbleActivity = (BubbleActivity) this.b;
        BubbleActivity bubbleActivity2 = BubbleActivity.b0;
        bna.B = false;
        Intent intent = bubbleActivity.V;
        if (intent != null) {
            bubbleActivity.z(intent, bubbleActivity.W, bubbleActivity.Y, true, bubbleActivity.X);
            bubbleActivity.V = null;
        }
        bubbleActivity.T.e0();
        dv7.e().k(dv7.q0, b78Var);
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
            bm3 bm3Var = new bm3(bundle);
            bm3Var.E2 = new q11(m71Var, bm3Var, (byte) 3);
            m71Var.presentFragment(bm3Var);
        } else if (((l71) arrayList.get(i)).a == 2) {
            d71 d71Var = ((l71) arrayList.get(i)).c;
            e36 e36Var = new e36(m71Var, view.getContext());
            e36Var.h(false);
            e36Var.setParentWindow(dk.N(m71Var, e36Var, view, f, f2));
            e36Var.setCallback(new j71(m71Var, d71Var, (byte) 1));
        } else if (((l71) arrayList.get(i)).a == 4) {
            de deVar = dk.L(m71Var.getParentActivity(), kh6.M0(2131747579, null), kh6.M0(2131747580, null), kh6.M0(2131751556, null), new ct0(m71Var, (byte) 15), null).a;
            deVar.show();
            deVar.i();
        }
    }

    @Override
    public final boolean d(int i, View view) {
        foa foaVar = ((os0) this.b).a0;
        if (!foaVar.H.F1 && (view instanceof ora)) {
            pa7 messageObject = ((ora) view).getMessageObject();
            if (foaVar.c(messageObject)) {
                foaVar.g(messageObject);
                return true;
            }
            foaVar.e(messageObject);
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
        return cta.j(recyclerView);
    }

    @Override
    public final sbd f0(View view, sbd sbdVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                yv5 I0 = bm.I0(sbdVar, false);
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
                return sbd.b;
            case 16:
                pz0 pz0Var = (pz0) obj;
                pz0Var.s = sbdVar.a.f(2).d;
                pz0Var.invalidate();
                return sbd.b;
            default:
                yv5 I02 = bm.I0(sbdVar, false);
                w21 w21Var = ((x21) obj).a;
                if (w21Var != null) {
                    w21Var.setPadding(I02.a, I02.b, I02.c, I02.d);
                }
                view.requestLayout();
                return sbd.b;
        }
    }

    @Override
    public final Object g(Integer num, Object obj) {
        foa foaVar = (foa) this.b;
        Integer num2 = (Integer) obj;
        if (num.intValue() == -1) {
            new rs0(foaVar.a, kh6.M0(2131746359, null), new sg2(foaVar, (byte) 8)).show();
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final RecyclerView h(View view) {
        return ((u71) this.b).a(view);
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
                ((dq0) obj3).a0((sgc) obj);
                return;
            default:
                iu0 iu0Var = (iu0) obj3;
                sgc sgcVar = (sgc) obj;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                ju0 ju0Var = iu0Var.r;
                if (sgcVar.H instanceof TL_stars.StarsTransaction) {
                    y7b.l1(iu0Var.getContext(), true, ju0Var.b, ju0.c0(ju0Var), (TL_stars.StarsTransaction) sgcVar.H, ju0.d0(ju0Var));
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
    public final void j(WebView webView, oy oyVar, Uri uri, boolean z, t06 t06Var) {
        String uri2;
        vw0 vw0Var = (vw0) this.b;
        zw0 zw0Var = vw0Var.R;
        if (webView == vw0Var && zw0Var != null) {
            if (webView == zw0Var.a && !oyVar.b) {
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
                xw0 d = zw0Var.d();
                try {
                    oyVar.a(0);
                    String str = (String) oyVar.c;
                    if (str != null && str.length() <= 1048576) {
                        JSONObject jSONObject = new JSONObject(str);
                        String string = jSONObject.getString("eventType");
                        if (!string.isEmpty() && string.length() <= 128) {
                            bm.f3(new ig7(zw0Var, webView, d, string, jSONObject.optString("eventData", null), (byte) 7));
                            return;
                        } else {
                            zw0Var.e("onBotWebMessage ignored: invalid event type");
                            return;
                        }
                    }
                    zw0Var.e("onBotWebMessage ignored: invalid payload length");
                    return;
                } catch (JSONException e) {
                    mf4.g(e, true);
                    return;
                }
            }
            zw0Var.e("onBotWebMessage ignored: invalid source or payload");
        }
    }

    @Override
    public final void k(int i) {
        bna.q().edit().putInt("cache_limit", ((Integer) ((ArrayList) this.b).get(i)).intValue()).apply();
    }

    @Override
    public final void l(Canvas canvas, RectF rectF, float f) {
        v91 v91Var = (v91) ((oo6) this.b).a;
        Paint paint = v91Var.x;
        TextPaint textPaint = v91Var.e;
        paint.setAlpha((int) (80.0f * f));
        float U1 = bm.U1(0.0f, Math.min(rectF.width(), rectF.height()) / 2.0f, f);
        canvas.drawRoundRect(rectF, U1, U1, paint);
        float i = Utilities.i((f - 0.5f) / 0.5f, 1.0f, 0.0f);
        if (i > 0.0f) {
            int alpha = textPaint.getAlpha();
            textPaint.setAlpha((int) (alpha * i));
            canvas.save();
            float min = Math.min(2.0f, Math.min(rectF.height(), rectF.width()) / bm.M(44.0f));
            canvas.scale(min, min, rectF.centerX(), rectF.centerY());
            canvas.drawText(Integer.toString(v91Var.i0 + 1), rectF.centerX(), rectF.centerY() + bm.M(5.0f), textPaint);
            canvas.restore();
            textPaint.setAlpha(alpha);
        }
    }

    @Override
    public final void m(de deVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ci0 ci0Var = (ci0) obj;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    ci0Var.startActivity(intent);
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            case 4:
                ((maa) obj).run();
                return;
            case 5:
                ((maa) obj).run();
                return;
            case 6:
                ((jz4) obj).run();
                return;
            case 7:
                TLRPC.TL_payments_giveawayInfoResults tL_payments_giveawayInfoResults = (TLRPC.TL_payments_giveawayInfoResults) obj;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    vz4.U0(Q, tL_payments_giveawayInfoResults.gift_code_slug, null);
                    return;
                }
                return;
            case 15:
                ((ig7) obj).run();
                return;
            case 23:
                a81 a81Var = (a81) obj;
                z71 z71Var = new z71((byte) 0, a81Var.getContext(), false);
                z71Var.G();
                z71Var.b0 = false;
                z71Var.setCancelable(false);
                Context context = a81Var.getContext();
                pu puVar = new pu(context, (byte) 4);
                ?? imageView = new ImageView(context);
                imageView.setAutoRepeat(true);
                imageView.f(2131624314, 150, 150, null);
                puVar.addView((View) imageView, k1f.d(150, 150.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
                imageView.d();
                io ioVar = new io(context, false, true, true);
                puVar.b = ioVar;
                t63 t63Var = t63.g;
                ioVar.b(0.35f, 120L, t63Var);
                ioVar.setGravity(1);
                int i2 = nwb.j5;
                lxb.U(ioVar, i2, null);
                ioVar.setTextSize(bm.M(24.0f));
                ioVar.setTypeface(bm.o());
                puVar.addView(ioVar, k1f.d(-1, 32.0f, 49, 0.0f, 176.0f, 0.0f, 0.0f));
                ?? view = new View(context);
                Paint paint = new Paint(1);
                view.a = paint;
                Paint paint2 = new Paint(1);
                view.b = paint2;
                view.d = new gn(350L, (View) view, t63Var);
                int i3 = nwb.N6;
                paint.setColor(nwb.x0(null, i3, false));
                paint2.setColor(nwb.r1(0.2f, nwb.x0(null, i3, false)));
                puVar.c = view;
                puVar.addView((View) view, k1f.d(240, 5.0f, 49, 0.0f, 226.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                textView.setGravity(1);
                bh4.w(textView, i2, null, 1, 16.0f);
                textView.setText(kh6.M0(2131752004, null));
                puVar.addView(textView, k1f.d(-1, -2.0f, 49, 0.0f, 261.0f, 0.0f, 0.0f));
                TextView textView2 = new TextView(context);
                textView2.setGravity(1);
                lxb.X(textView2, i2, null);
                lu2.q(14.0f, 1, 2131752003, textView2, null);
                puVar.addView(textView2, k1f.d(240, -2.0f, 49, 0.0f, 289.0f, 0.0f, 0.0f));
                puVar.f(0.0f);
                z71Var.N = puVar;
                boolean[] zArr = {false};
                float[] fArr = {0.0f};
                boolean[] zArr2 = {false};
                nf7 nf7Var = new nf7(a81Var, puVar, fArr, zArr2, (byte) 17);
                long[] jArr = {-1};
                bm.g3(new nf7(a81Var, zArr, jArr, z71Var, (byte) 18), 150L);
                i81 i81Var = a81Var.d;
                p pVar = new p(fArr, zArr2, nf7Var, (byte) 5);
                y71 y71Var = new y71(zArr, puVar, jArr, z71Var, (byte) 0);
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
                hf4.K.b(new q71(i81Var, pVar, y71Var, (byte) 0));
                i81Var.e0 = null;
                u71 u71Var2 = i81Var.N;
                if (u71Var2 != null) {
                    u71Var2.setCacheModel(null);
                    return;
                }
                return;
            default:
                gkb gkbVar = ((wjb) ((jd1) obj)).S1;
                vjb vjbVar = gkbVar.Y0;
                if (vjbVar != null) {
                    vjbVar.s(null, null, true);
                }
                kjb kjbVar = gkbVar.w1;
                if (kjbVar != null) {
                    kjbVar.h0();
                }
                wjb wjbVar = gkbVar.d1;
                if (wjbVar != null) {
                    wjbVar.setHasRoundVideo(false);
                }
                pgb pgbVar = gkbVar.L1;
                if (pgbVar != null) {
                    File file = pgbVar.o0;
                    if (file != null) {
                        try {
                            file.delete();
                        } catch (Exception unused) {
                        }
                        pgbVar = gkbVar.L1;
                        pgbVar.o0 = null;
                    }
                    if (pgbVar.p0 != null) {
                        try {
                            new File(gkbVar.L1.p0).delete();
                        } catch (Exception unused2) {
                        }
                        gkbVar.L1.p0 = null;
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void o(Canvas canvas, int i) {
        ((i31) this.b).dispatchDrawImplBlur(canvas, i);
    }

    @Override
    public final void onCameraInit() {
        wb1 wb1Var = (wb1) this.b;
        HandlerThread handlerThread = wb1Var.e;
        handlerThread.start();
        wb1Var.f = new Handler(handlerThread.getLooper());
        bm.g3(wb1Var.f0, 0L);
        if (wb1Var.f0()) {
            fya fyaVar = wb1Var.F;
            if (fyaVar != null) {
                fyaVar.d();
                wb1Var.F = null;
            }
            fya fyaVar2 = new fya(new fo4(0.0f));
            wb1Var.F = fyaVar2;
            fyaVar2.b(new qb1(wb1Var, (byte) 1));
            wb1Var.F.a(new qx0(wb1Var, (byte) 3));
            wb1Var.F.m = new gya(500.0f);
            wb1Var.F.m.a(0.8f);
            wb1Var.F.m.b(250.0f);
            wb1Var.F.h();
        }
    }

    @Override
    public final void p(int i) {
        boolean z;
        nh0 nh0Var = (nh0) this.b;
        y35 y35Var = nh0Var.a;
        m35 m35Var = nh0Var.h;
        if (Build.VERSION.SDK_INT >= 31 && m35Var != null) {
            if (nh0Var.m || y35.f().a) {
                if (o2e.a(i, 4) || o2e.a(i, 2)) {
                    i45 e = y35Var.e();
                    ViewGroup viewGroup = nh0Var.o;
                    if (viewGroup != null) {
                        e.b(viewGroup.getY(), nh0Var.n.getWidth(), nh0Var.o.getY() + nh0Var.o.getHeight());
                    }
                    m35Var.g(e);
                }
                m35Var.c = nh0Var.p;
                m35Var.d = nh0Var.n;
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
                Runnable runnable = nh0Var.k;
                if (runnable != null) {
                    runnable.run();
                }
            }
        }
    }

    @Override
    public final boolean p0(View view) {
        return false;
    }

    @Override
    public final void q(RecyclerView recyclerView) {
        op9.d(recyclerView);
    }

    @Override
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        ((Switch) this.b).invalidate();
    }

    @Override
    public final void n() {
    }

    @Override
    public final void D(float f, int i) {
    }

    @Override
    public final void Q(View view, float f, float f2) {
    }
}
