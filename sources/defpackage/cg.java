package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.JsPromptResult;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.android.billingclient.api.Purchase;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.TwoStepVerificationActivity;
public final class cg implements o7, tv7, cb9, yt2, te, r88, ib9, s26, qk, i89, sd0, dl3, v42, qi7 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public cg(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        xxc xxcVar;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 11:
                ((wu1) obj3).I9((u77) obj2, (z77) obj, i, i2);
                return;
            case 12:
                wu1 wu1Var = (wu1) obj3;
                wu1Var.getClass();
                wu1Var.Kb((pmb) obj2, z, i, ((Long) obj).longValue());
                return;
            case 13:
                wu1 wu1Var2 = (wu1) obj3;
                b1d b1dVar = (b1d) obj2;
                z77 z77Var = (z77) obj;
                if (z) {
                    if (b1dVar != null) {
                        xxcVar = b1dVar.price;
                    } else {
                        xxcVar = null;
                    }
                    wk m = wk.m(xxcVar);
                    long j = i;
                    ?? tLObject = new TLObject();
                    if (m != null && !m.l()) {
                        tLObject.price = m.q();
                    }
                    if (j > 0) {
                        tLObject.schedule_date = (int) j;
                        tLObject.flags |= 1;
                    }
                    if (z77Var != null && z77Var.k != null) {
                        wu1Var2.getMessagesController().e(z77Var, tLObject);
                        return;
                    }
                    return;
                }
                return;
            case 23:
                x42 x42Var = (x42) obj3;
                x42Var.I0.c((xfc) obj2, x42Var.J0, z, i, ((Long) obj).longValue());
                x42Var.d.V(true);
                return;
            default:
                i72 i72Var = (i72) obj3;
                i72Var.y0.b((kgc) obj2, null, null, null, z, i, ((Long) obj).longValue());
                i72Var.d.V(true);
                return;
        }
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final void a(String str) {
        wu1 wu1Var = (wu1) this.b;
        sr0 sr0Var = (sr0) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        String language = rf6.D0().y.getLanguage();
        if (str != null && ((!str.equals(language) || str.equals("und")) && !mi9.j0().contains(str))) {
            sr0Var.setOnClickListener(new bj(wu1Var, str, language, charSequence, sr0Var, (byte) 4));
        } else {
            sr0Var.setClickable(false);
        }
    }

    @Override
    public final void b(zj0 zj0Var) {
        Object valueOf;
        Purchase purchase = (Purchase) this.c;
        Runnable runnable = (Runnable) this.d;
        StringBuilder sb = new StringBuilder("BillingController consumeGiftPurchase ");
        sb.append((h7c) this.b);
        sb.append(" ");
        sb.append(purchase.a());
        sb.append(" ");
        sb.append(purchase.b());
        sb.append(" done: ");
        int i = zj0Var.a;
        if (i == 0) {
            valueOf = "OK";
        } else {
            valueOf = Integer.valueOf(i);
        }
        sb.append(valueOf);
        sb.append(" ");
        dd8.q(zj0Var.c, sb);
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void c(mfc mfcVar, int i, boolean z, int i2, long j) {
        b82 b82Var = (b82) this.b;
        hm0 hm0Var = (hm0) this.c;
        s12 s12Var = (s12) this.d;
        om9 om9Var = b82Var.N;
        if (mfcVar != null && mfcVar.geo != null) {
            dl9 dl9Var = om9Var.U3;
            if (dl9Var != null) {
                dl9Var.d();
            }
            elc elcVar = (elc) hm0Var.b;
            elcVar.geo = mfcVar.geo;
            elcVar.zoom = 15;
            if (elcVar.w <= 0 || elcVar.h <= 0) {
                elcVar.w = 600;
                elcVar.h = 400;
            }
            dl9 dl9Var2 = om9Var.U3;
            if (dl9Var2 != null) {
                dl9Var2.h();
            }
            b82Var.r0(true);
            s12Var.V(true);
            om9Var.post(new o72(b82Var, hm0Var, (byte) 0));
        }
    }

    @Override
    public final void d(int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                xx0 xx0Var = (xx0) obj3;
                n08 n08Var = (n08) obj2;
                String str = (String) obj;
                if (i != 3) {
                    n08Var.dismiss();
                }
                xx0Var.d.H.D(str, zo6.B(i).toLowerCase(Locale.ROOT), false);
                return;
            default:
                n08 n08Var2 = (n08) obj3;
                m22 m22Var = (m22) obj2;
                String str2 = (String) obj;
                if (i != 3) {
                    n08Var2.dismiss();
                }
                m22Var.getWebViewContainer().D(str2, zo6.B(i).toLowerCase(Locale.ROOT), false);
                return;
        }
    }

    @Override
    public final boolean mo11e(float f, float f2, int i, final View view) {
        String str;
        int i2;
        final p81 p81Var = (p81) this.b;
        rb9 rb9Var = (rb9) this.c;
        e eVar = (e) this.d;
        e91 e91Var = p81Var.f;
        q81 q81Var = (q81) rb9Var.getAdapter();
        final x81 x81Var = (x81) q81Var.e.get(i);
        if (!(view instanceof v81) && !(view instanceof wla)) {
            t81 t81Var = e91Var.J;
            if (t81Var != null) {
                t81Var.l(x81Var.c, x81Var.d, true);
            }
            return true;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(e91Var.getContext(), null);
        if (view instanceof wla) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232435, rf6.M0(2131752591, null), false, null).setOnClickListener(new bj(p81Var, x81Var, q81Var, rb9Var, view, (byte) 2));
            str = null;
        } else if (((v81) view).b.getChildAt(0) instanceof mia) {
            str = null;
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232313, rf6.M0(2131746751, null), false, null).setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    View view3 = view;
                    x81 x81Var2 = x81Var;
                    p81 p81Var2 = p81Var;
                    switch (b) {
                        case 0:
                            p81Var2.f.b(x81Var2.d, (v81) view3);
                            o8 o8Var = p81Var2.a;
                            if (o8Var != null) {
                                o8Var.d(true);
                                return;
                            }
                            return;
                        default:
                            p81Var2.f.b(x81Var2.d, (v81) view3);
                            o8 o8Var2 = p81Var2.a;
                            if (o8Var2 != null) {
                                o8Var2.d(true);
                                return;
                            }
                            return;
                    }
                }
            });
        } else {
            str = null;
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232435, rf6.M0(2131752591, null), false, null).setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    View view3 = view;
                    x81 x81Var2 = x81Var;
                    p81 p81Var2 = p81Var;
                    switch (b) {
                        case 0:
                            p81Var2.f.b(x81Var2.d, (v81) view3);
                            o8 o8Var = p81Var2.a;
                            if (o8Var != null) {
                                o8Var.d(true);
                                return;
                            }
                            return;
                        default:
                            p81Var2.f.b(x81Var2.d, (v81) view3);
                            o8 o8Var2 = p81Var2.a;
                            if (o8Var2 != null) {
                                o8Var2.d(true);
                                return;
                            }
                            return;
                    }
                }
            });
        }
        k81 k81Var = x81Var.d;
        if (k81Var.b != 0 && k81Var.g != 0) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232437, rf6.M0(2131742961, str), false, null).setOnClickListener(new b0(p81Var, x81Var, eVar, (byte) 12));
        }
        if (!e91Var.h.j.contains(x81Var.d)) {
            i2 = 2131745195;
        } else {
            i2 = 2131751381;
        }
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232372, rf6.M0(i2, str), false, null).setOnClickListener(new s(p81Var, x81Var, (byte) 28));
        p81Var.a = sk.N(eVar, actionBarPopupWindow$ActionBarPopupWindowLayout, view, (int) f, (int) f2);
        e91Var.getRootView().dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        return true;
    }

    @Override
    public final void f(vv7 vv7Var, int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 1:
                sk.g(null, null, 0L, 0L, 0, (vv7) obj3, (sj) obj2, (uj) obj);
                return;
            default:
                sk.g(null, null, 0L, 0L, 0, (vv7) obj3, (ak) obj2, (bk) obj);
                return;
        }
    }

    @Override
    public final void i(k89 k89Var, int i) {
        int i2;
        FrameLayout frameLayout = (FrameLayout) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        int[] iArr = (int[]) this.d;
        if (frameLayout != null) {
            int measuredWidth = frameLayout.getMeasuredWidth();
            int measuredHeight = frameLayout.getMeasuredHeight();
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(k89Var.getMeasuredWidth(), 1073741824), 0);
            i2 = frameLayout.getMeasuredHeight() + pm.M(8.0f);
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
        } else {
            i2 = 0;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], dd8.v(52.0f, i2, i), true);
    }

    @Override
    public final void j(zd0 zd0Var) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        iu1 iu1Var = (iu1) this.b;
        switch (b) {
            case 15:
                hc2 hc2Var = (hc2) obj2;
                s8d s8dVar = (s8d) obj;
                int ordinal = zd0Var.ordinal();
                if (ordinal != 0) {
                    if (ordinal != 3) {
                        if (ordinal != 4) {
                            if (ordinal == 5) {
                                iu1Var.a.Na(s8dVar);
                                return;
                            }
                            return;
                        }
                        iu1Var.b(s8dVar);
                        return;
                    }
                    iu1Var.h(hc2Var, s8dVar);
                    return;
                }
                iu1Var.k(s8dVar, false);
                return;
            default:
                iqb iqbVar = (iqb) obj2;
                hc2 hc2Var2 = (hc2) obj;
                int ordinal2 = zd0Var.ordinal();
                if (ordinal2 != 0) {
                    if (ordinal2 != 1 && ordinal2 != 2) {
                        if (ordinal2 != 4) {
                            if (ordinal2 == 5) {
                                iu1Var.a.La(iqbVar);
                                return;
                            }
                            return;
                        }
                        iu1Var.a(iqbVar);
                        return;
                    }
                    iu1Var.g(hc2Var2, iqbVar, 0, false);
                    return;
                }
                iu1Var.j(iqbVar);
                return;
        }
    }

    @Override
    public final void l(int i) {
        qk qkVar = (qk) this.b;
        boolean[] zArr = (boolean[]) this.c;
        jt2 jt2Var = (jt2) this.d;
        if (i == 1) {
            qkVar.B(2147483646, 0, zArr[0]);
            ((sy0) jt2Var.b).z0.run();
        }
    }

    @Override
    public final void q(bf bfVar, int i) {
        String str = null;
        switch (this.a) {
            case 5:
                Activity activity = (Activity) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ev0 ev0Var = (ev0) this.d;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    activity.startActivity(intent);
                } catch (Exception e) {
                    qe4.g(e, true);
                }
                zArr[0] = true;
                Boolean bool = Boolean.FALSE;
                ev0Var.a(bool, bool);
                return;
            case 6:
                boolean[] zArr2 = (boolean[]) this.c;
                JsPromptResult jsPromptResult = (JsPromptResult) this.b;
                xv3 xv3Var = (xv3) this.d;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    jsPromptResult.confirm(xv3Var.getText().toString());
                    return;
                }
                return;
            case 8:
                ((boolean[]) this.c)[0] = true;
                ((yjf) this.b).a(Boolean.FALSE);
                ((bf[]) this.d)[0].dismiss();
                return;
            case 17:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                z77 z77Var = (z77) this.c;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.d;
                float f = ChatActivityEnterView.s9;
                Activity activity2 = chatActivityEnterView.G3;
                if (activity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                    activity2.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
                    chatActivityEnterView.a4 = z77Var;
                    chatActivityEnterView.b4 = keyboardButtonProto;
                    return;
                }
                hba.B(chatActivityEnterView.U).n0(z77Var, keyboardButtonProto);
                return;
            case 20:
                s12 s12Var = (s12) this.b;
                mkb mkbVar = (mkb) this.c;
                s8d s8dVar = (s8d) this.d;
                int i2 = s12Var.Q2;
                if (mkbVar != null) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.bot = gg7.w1(i2).u1(s8dVar);
                    tLMethod.enabled = false;
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new ym(s12Var, mkbVar, (byte) 19), 66);
                    return;
                }
                cw6.e0(i2).Q1(s8dVar.id);
                return;
            case 22:
                j42 j42Var = (j42) this.b;
                h42 h42Var = (h42) this.c;
                bh2 bh2Var = (bh2) this.d;
                TextView textView = j42Var.m0;
                if (h42Var.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                    int i3 = -j42Var.K0;
                    j42Var.K0 = i3;
                    pm.F3(i3, h42Var, null);
                    return;
                }
                String trim = h42Var.getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    str = trim;
                }
                j42Var.H0 = str;
                j42Var.I0 = !bh2Var.b();
                if (TextUtils.isEmpty(j42Var.H0)) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(j42Var.H0);
                    textView.setVisibility(0);
                }
                j42Var.y0();
                bfVar.dismiss();
                j42Var.m0();
                return;
            case 25:
                View view = (View) this.c;
                view.setTag(null);
                ((i72) this.b).l0(view, (in8) this.d, false);
                return;
            case 27:
                qf1 qf1Var = (qf1) this.b;
                sad sadVar = (sad) this.c;
                View view2 = (View) this.d;
                ga2 ga2Var = ((fa2) qf1Var.b).l3;
                if (sadVar.editable) {
                    if (ga2Var.w0 == null) {
                        ga2Var.w0 = Boolean.valueOf(sadVar.active);
                    }
                    sadVar.active = !sadVar.active;
                } else {
                    ?? tLMethod2 = new TLMethod();
                    ?? tLObject = new TLObject();
                    iqb iqbVar = ga2Var.b0;
                    tLObject.channel_id = iqbVar.id;
                    tLObject.access_hash = iqbVar.access_hash;
                    tLMethod2.channel = tLObject;
                    tLMethod2.username = sadVar.username;
                    boolean z = sadVar.active;
                    tLMethod2.active = !z;
                    ga2Var.getConnectionsManager().sendRequest(tLMethod2, new tj1(qf1Var, (Object) tLMethod2, sadVar, z, (byte) 2));
                    ga2Var.T.add(sadVar.username);
                    ((uf1) view2).setLoading(true);
                }
                ga2Var.i0();
                return;
            default:
                wa2 wa2Var = (wa2) this.b;
                iqb iqbVar2 = (iqb) this.d;
                if (((lqb) this.c).hidden_prehistory) {
                    wa2Var.getMessagesController().u5(iqbVar2.id, false);
                }
                wa2Var.k0(iqbVar2, null);
                return;
        }
    }

    @Override
    public final int run() {
        e eVar = (e) this.b;
        String str = (String) this.c;
        rb9 rb9Var = (rb9) this.d;
        int i = -1;
        try {
            Field declaredField = eVar.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            i = declaredField.getInt(eVar);
            ((l86) rb9Var.getLayoutManager()).g1(i, pm.M(60.0f));
            declaredField.setAccessible(false);
            return i;
        } catch (Throwable unused) {
            return i;
        }
    }

    @Override
    public final boolean t(jl3 jl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l6f l6fVar) {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
        TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) this.d;
        float f = ChatActivityEnterView.s9;
        wu1 wu1Var = chatActivityEnterView.H3;
        fac facVar = ((z77) this.c).k;
        long j = facVar.from_id.user_id;
        long j2 = facVar.via_bot_id;
        if (j2 != 0) {
            j = j2;
        }
        s8d b2 = gg7.w1(chatActivityEnterView.V.a).b2(Long.valueOf(j));
        if (b2 == null) {
            jl3Var.finishFragment();
            return true;
        }
        long j3 = ((vi7) arrayList.get(0)).a;
        cw6 e0 = cw6.e0(chatActivityEnterView.U);
        e0.W1(j3, 0L, "@" + iif.p(b2) + " " + tL_inlineButtonTypeSwitchInline.query, null, null, null, null, 0L, true, false, null);
        if (j3 != chatActivityEnterView.I3) {
            if (!nth.B(j3)) {
                Bundle bundle = new Bundle();
                if (nth.D(j3)) {
                    bundle.putLong("user_id", j3);
                } else {
                    bundle.putLong("chat_id", -j3);
                }
                if (gg7.w1(chatActivityEnterView.V.a).C(bundle, jl3Var, null, null)) {
                    if (wu1Var.presentFragment(new wu1(bundle), true)) {
                        if (!pm.S1()) {
                            wu1Var.removeSelfFromStack();
                        }
                    } else {
                        jl3Var.finishFragment();
                        return true;
                    }
                }
                return true;
            }
            jl3Var.finishFragment();
            return true;
        }
        jl3Var.finishFragment();
        return true;
    }

    @Override
    public final boolean w(jl3 jl3Var) {
        return false;
    }

    public cg(boolean[] zArr, Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = zArr;
        this.b = obj;
        this.d = obj2;
    }

    @Override
    public final void g() {
    }

    @Override
    public final void h(float f) {
    }

    @Override
    public final void run(long j) {
        ((ce2) this.b).r0((t0c) this.c, (TwoStepVerificationActivity) this.d, j);
    }
}
