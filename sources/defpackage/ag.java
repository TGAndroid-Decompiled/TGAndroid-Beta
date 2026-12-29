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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.TwoStepVerificationActivity;
public final class ag implements m7, a08, ng9, nv2, re, gd8, tg9, d66, ok, td9, xd0, um3, z52, wm7 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ag(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void C(int i, int i2, boolean z) {
        TL_stars.StarsAmount starsAmount;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 11:
                ((yv1) obj3).I9((xb7) obj2, (dc7) obj, i, i2);
                return;
            case 12:
                yv1 yv1Var = (yv1) obj3;
                yv1Var.getClass();
                yv1Var.Kb((ntb) obj2, z, i, ((Long) obj).longValue());
                return;
            case 13:
                yv1 yv1Var2 = (yv1) obj3;
                zuc zucVar = (zuc) obj2;
                dc7 dc7Var = (dc7) obj;
                if (z) {
                    if (zucVar != null) {
                        starsAmount = zucVar.price;
                    } else {
                        starsAmount = null;
                    }
                    uk m = uk.m(starsAmount);
                    long j = i;
                    ?? tLObject = new TLObject();
                    if (m != null && !m.l()) {
                        tLObject.price = m.q();
                    }
                    if (j > 0) {
                        tLObject.schedule_date = (int) j;
                        tLObject.flags |= 1;
                    }
                    if (dc7Var != null && dc7Var.k != null) {
                        yv1Var2.getMessagesController().e(dc7Var, tLObject);
                        return;
                    }
                    return;
                }
                return;
            case 23:
                b62 b62Var = (b62) obj3;
                b62Var.I0.c((TLRPC.TL_messageMediaGeo) obj2, b62Var.J0, z, i, ((Long) obj).longValue());
                b62Var.d.W(true);
                return;
            default:
                p82 p82Var = (p82) obj3;
                p82Var.y0.a((TLRPC.TL_messageMediaToDo) obj2, null, null, null, z, i, ((Long) obj).longValue());
                p82Var.d.W(true);
                return;
        }
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final void a(String str) {
        yv1 yv1Var = (yv1) this.b;
        as0 as0Var = (as0) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        String language = fj6.D0().y.getLanguage();
        if (str != null && ((!str.equals(language) || str.equals("und")) && !zn9.k0().contains(str))) {
            as0Var.setOnClickListener(new yi(yv1Var, str, language, charSequence, as0Var, (byte) 4));
        } else {
            as0Var.setClickable(false);
        }
    }

    @Override
    public final void b(fk0 fk0Var) {
        Object valueOf;
        Purchase purchase = (Purchase) this.c;
        Runnable runnable = (Runnable) this.d;
        StringBuilder sb = new StringBuilder("BillingController consumeGiftPurchase ");
        sb.append((dbc) this.b);
        sb.append(" ");
        sb.append(purchase.a());
        sb.append(" ");
        sb.append(purchase.b());
        sb.append(" done: ");
        int i = fk0Var.a;
        if (i == 0) {
            valueOf = "OK";
        } else {
            valueOf = Integer.valueOf(i);
        }
        sb.append(valueOf);
        sb.append(" ");
        y69.r(fk0Var.c, sb);
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void c(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        i92 i92Var = (i92) this.b;
        nm0 nm0Var = (nm0) this.c;
        w22 w22Var = (w22) this.d;
        fs9 fs9Var = i92Var.N;
        if (messageMedia != null && messageMedia.geo != null) {
            uq9 uq9Var = fs9Var.U3;
            if (uq9Var != null) {
                uq9Var.d();
            }
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) nm0Var.b;
            pageblockmap.geo = messageMedia.geo;
            pageblockmap.zoom = 15;
            if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
                pageblockmap.w = 600;
                pageblockmap.h = 400;
            }
            uq9 uq9Var2 = fs9Var.U3;
            if (uq9Var2 != null) {
                uq9Var2.h();
            }
            i92Var.s0(true);
            w22Var.W(true);
            fs9Var.post(new v82(i92Var, nm0Var, (byte) 0));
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
                iy0 iy0Var = (iy0) obj3;
                x48 x48Var = (x48) obj2;
                String str = (String) obj;
                if (i != 3) {
                    x48Var.dismiss();
                }
                iy0Var.d.H.D(str, zt6.C(i).toLowerCase(Locale.ROOT), false);
                return;
            default:
                x48 x48Var2 = (x48) obj3;
                q32 q32Var = (q32) obj2;
                String str2 = (String) obj;
                if (i != 3) {
                    x48Var2.dismiss();
                }
                q32Var.getWebViewContainer().D(str2, zt6.C(i).toLowerCase(Locale.ROOT), false);
                return;
        }
    }

    @Override
    public final boolean mo5e(float f, float f2, int i, final View view) {
        String str;
        int i2;
        final b91 b91Var = (b91) this.b;
        ch9 ch9Var = (ch9) this.c;
        e eVar = (e) this.d;
        q91 q91Var = b91Var.f;
        c91 c91Var = (c91) ch9Var.getAdapter();
        final j91 j91Var = (j91) c91Var.e.get(i);
        if (!(view instanceof h91) && !(view instanceof qsa)) {
            f91 f91Var = q91Var.J;
            if (f91Var != null) {
                f91Var.a(j91Var.c, j91Var.d, true);
            }
            return true;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(q91Var.getContext(), null);
        if (view instanceof qsa) {
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232435, fj6.M0(2131752591, null), false, null).setOnClickListener(new yi(b91Var, j91Var, c91Var, ch9Var, view, (byte) 2));
            str = null;
        } else if (((h91) view).b.getChildAt(0) instanceof yoa) {
            str = null;
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232313, fj6.M0(2131746751, null), false, null).setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    View view3 = view;
                    j91 j91Var2 = j91Var;
                    b91 b91Var2 = b91Var;
                    switch (b) {
                        case 0:
                            b91Var2.f.b(j91Var2.d, (h91) view3);
                            m8 m8Var = b91Var2.a;
                            if (m8Var != null) {
                                m8Var.d(true);
                                return;
                            }
                            return;
                        default:
                            b91Var2.f.b(j91Var2.d, (h91) view3);
                            m8 m8Var2 = b91Var2.a;
                            if (m8Var2 != null) {
                                m8Var2.d(true);
                                return;
                            }
                            return;
                    }
                }
            });
        } else {
            str = null;
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232435, fj6.M0(2131752591, null), false, null).setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    View view3 = view;
                    j91 j91Var2 = j91Var;
                    b91 b91Var2 = b91Var;
                    switch (b) {
                        case 0:
                            b91Var2.f.b(j91Var2.d, (h91) view3);
                            m8 m8Var = b91Var2.a;
                            if (m8Var != null) {
                                m8Var.d(true);
                                return;
                            }
                            return;
                        default:
                            b91Var2.f.b(j91Var2.d, (h91) view3);
                            m8 m8Var2 = b91Var2.a;
                            if (m8Var2 != null) {
                                m8Var2.d(true);
                                return;
                            }
                            return;
                    }
                }
            });
        }
        w81 w81Var = j91Var.d;
        if (w81Var.b != 0 && w81Var.g != 0) {
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232437, fj6.M0(2131742963, str), false, null).setOnClickListener(new b0(b91Var, j91Var, eVar, (byte) 12));
        }
        if (!q91Var.h.j.contains(j91Var.d)) {
            i2 = 2131745195;
        } else {
            i2 = 2131751381;
        }
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232372, fj6.M0(i2, str), false, null).setOnClickListener(new s(b91Var, j91Var, (byte) 28));
        b91Var.a = qk.N(eVar, actionBarPopupWindow$ActionBarPopupWindowLayout, view, (int) f, (int) f2);
        q91Var.getRootView().dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        return true;
    }

    @Override
    public final void f(c08 c08Var, int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 1:
                qk.g(null, null, 0L, 0L, 0, (c08) obj3, (qj) obj2, (sj) obj);
                return;
            default:
                qk.g(null, null, 0L, 0L, 0, (c08) obj3, (yj) obj2, (zj) obj);
                return;
        }
    }

    @Override
    public final void g(ee0 ee0Var) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        kv1 kv1Var = (kv1) this.b;
        switch (b) {
            case 15:
                pd2 pd2Var = (pd2) obj2;
                k2d k2dVar = (k2d) obj;
                int ordinal = ee0Var.ordinal();
                if (ordinal != 0) {
                    if (ordinal != 3) {
                        if (ordinal != 4) {
                            if (ordinal == 5) {
                                kv1Var.a.Na(k2dVar);
                                return;
                            }
                            return;
                        }
                        kv1Var.b(k2dVar);
                        return;
                    }
                    kv1Var.h(pd2Var, k2dVar);
                    return;
                }
                kv1Var.k(k2dVar, false);
                return;
            default:
                bxb bxbVar = (bxb) obj2;
                pd2 pd2Var2 = (pd2) obj;
                int ordinal2 = ee0Var.ordinal();
                if (ordinal2 != 0) {
                    if (ordinal2 != 1 && ordinal2 != 2) {
                        if (ordinal2 != 4) {
                            if (ordinal2 == 5) {
                                kv1Var.a.La(bxbVar);
                                return;
                            }
                            return;
                        }
                        kv1Var.a(bxbVar);
                        return;
                    }
                    kv1Var.g(pd2Var2, bxbVar, 0, false);
                    return;
                }
                kv1Var.i(bxbVar);
                return;
        }
    }

    @Override
    public final void h(int i) {
        ok okVar = (ok) this.b;
        boolean[] zArr = (boolean[]) this.c;
        j75 j75Var = (j75) this.d;
        if (i == 1) {
            okVar.C(2147483646, 0, zArr[0]);
            ((dz0) j75Var.b).z0.run();
        }
    }

    @Override
    public final void i(vd9 vd9Var, int i) {
        int i2;
        FrameLayout frameLayout = (FrameLayout) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        int[] iArr = (int[]) this.d;
        if (frameLayout != null) {
            int measuredWidth = frameLayout.getMeasuredWidth();
            int measuredHeight = frameLayout.getMeasuredHeight();
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(vd9Var.getMeasuredWidth(), 1073741824), 0);
            i2 = frameLayout.getMeasuredHeight() + nm.M(8.0f);
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
        } else {
            i2 = 0;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], y69.v(52.0f, i2, i), true);
    }

    @Override
    public final int run() {
        e eVar = (e) this.b;
        String str = (String) this.c;
        ch9 ch9Var = (ch9) this.d;
        int i = -1;
        try {
            Field declaredField = eVar.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            i = declaredField.getInt(eVar);
            ((xb6) ch9Var.getLayoutManager()).g1(i, nm.M(60.0f));
            declaredField.setAccessible(false);
            return i;
        } catch (Throwable unused) {
            return i;
        }
    }

    @Override
    public final boolean t(an3 an3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, xxe xxeVar) {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
        TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) this.d;
        float f = ChatActivityEnterView.s9;
        yv1 yv1Var = chatActivityEnterView.H3;
        TLRPC.Message message = ((dc7) this.c).k;
        long j = message.from_id.user_id;
        long j2 = message.via_bot_id;
        if (j2 != 0) {
            j = j2;
        }
        k2d b2 = mk7.w1(chatActivityEnterView.V.a).b2(Long.valueOf(j));
        if (b2 == null) {
            an3Var.finishFragment();
            return true;
        }
        long j3 = ((bn7) arrayList.get(0)).a;
        zz6 e0 = zz6.e0(chatActivityEnterView.U);
        e0.W1(j3, 0L, "@" + faf.p(b2) + " " + tL_inlineButtonTypeSwitchInline.query, null, null, null, null, 0L, true, false, null);
        if (j3 != chatActivityEnterView.I3) {
            if (!gj3.B(j3)) {
                Bundle bundle = new Bundle();
                if (gj3.D(j3)) {
                    bundle.putLong("user_id", j3);
                } else {
                    bundle.putLong("chat_id", -j3);
                }
                if (mk7.w1(chatActivityEnterView.V.a).C(bundle, an3Var, null, null)) {
                    if (yv1Var.presentFragment(new yv1(bundle), true)) {
                        if (!nm.S1()) {
                            yv1Var.removeSelfFromStack();
                        }
                    } else {
                        an3Var.finishFragment();
                        return true;
                    }
                }
                return true;
            }
            an3Var.finishFragment();
            return true;
        }
        an3Var.finishFragment();
        return true;
    }

    @Override
    public final void u(ze zeVar, int i) {
        String str = null;
        switch (this.a) {
            case 5:
                Activity activity = (Activity) this.b;
                boolean[] zArr = (boolean[]) this.c;
                pv0 pv0Var = (pv0) this.d;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    activity.startActivity(intent);
                } catch (Exception e) {
                    ug4.g(e, true);
                }
                zArr[0] = true;
                Boolean bool = Boolean.FALSE;
                pv0Var.a(bool, bool);
                return;
            case 6:
                boolean[] zArr2 = (boolean[]) this.c;
                JsPromptResult jsPromptResult = (JsPromptResult) this.b;
                ox3 ox3Var = (ox3) this.d;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    jsPromptResult.confirm(ox3Var.getText().toString());
                    return;
                }
                return;
            case 8:
                ((boolean[]) this.c)[0] = true;
                ((ubf) this.b).a(Boolean.FALSE);
                ((ze[]) this.d)[0].dismiss();
                return;
            case 17:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                dc7 dc7Var = (dc7) this.c;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.d;
                float f = ChatActivityEnterView.s9;
                Activity activity2 = chatActivityEnterView.G3;
                if (activity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                    activity2.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
                    chatActivityEnterView.a4 = dc7Var;
                    chatActivityEnterView.b4 = keyboardButtonProto;
                    return;
                }
                oha.B(chatActivityEnterView.U).n0(dc7Var, keyboardButtonProto);
                return;
            case 20:
                w22 w22Var = (w22) this.b;
                wrb wrbVar = (wrb) this.c;
                k2d k2dVar = (k2d) this.d;
                int i2 = w22Var.Q2;
                if (wrbVar != null) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.bot = mk7.w1(i2).u1(k2dVar);
                    tLMethod.enabled = false;
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new wm(w22Var, wrbVar, (byte) 19), 66);
                    return;
                }
                zz6.e0(i2).Q1(k2dVar.id);
                return;
            case 22:
                n52 n52Var = (n52) this.b;
                l52 l52Var = (l52) this.c;
                oi2 oi2Var = (oi2) this.d;
                TextView textView = n52Var.m0;
                if (l52Var.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                    int i3 = -n52Var.K0;
                    n52Var.K0 = i3;
                    nm.F3(i3, l52Var, null);
                    return;
                }
                String trim = l52Var.getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    str = trim;
                }
                n52Var.H0 = str;
                n52Var.I0 = !oi2Var.b();
                if (TextUtils.isEmpty(n52Var.H0)) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(n52Var.H0);
                    textView.setVisibility(0);
                }
                n52Var.z0();
                zeVar.dismiss();
                n52Var.n0();
                return;
            case 25:
                View view = (View) this.c;
                view.setTag(null);
                ((p82) this.b).m0(view, (ds8) this.d, false);
                return;
            case 27:
                mb2 mb2Var = (mb2) this.b;
                a4d a4dVar = (a4d) this.c;
                View view2 = (View) this.d;
                ob2 ob2Var = mb2Var.a.l3;
                if (a4dVar.editable) {
                    if (ob2Var.w0 == null) {
                        ob2Var.w0 = Boolean.valueOf(a4dVar.active);
                    }
                    a4dVar.active = !a4dVar.active;
                } else {
                    ?? tLMethod2 = new TLMethod();
                    ?? tLObject = new TLObject();
                    bxb bxbVar = ob2Var.b0;
                    tLObject.channel_id = bxbVar.id;
                    tLObject.access_hash = bxbVar.access_hash;
                    tLMethod2.channel = tLObject;
                    tLMethod2.username = a4dVar.username;
                    boolean z = a4dVar.active;
                    tLMethod2.active = !z;
                    ob2Var.getConnectionsManager().sendRequest(tLMethod2, new jk1(mb2Var, (Object) tLMethod2, a4dVar, z, (byte) 2));
                    ob2Var.T.add(a4dVar.username);
                    ((jg1) view2).setLoading(true);
                }
                ob2Var.j0();
                return;
            default:
                ec2 ec2Var = (ec2) this.b;
                bxb bxbVar2 = (bxb) this.d;
                if (((dxb) this.c).hidden_prehistory) {
                    ec2Var.getMessagesController().u5(bxbVar2.id, false);
                }
                ec2Var.l0(bxbVar2, null);
                return;
        }
    }

    @Override
    public final boolean w(an3 an3Var) {
        return false;
    }

    public ag(boolean[] zArr, Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = zArr;
        this.b = obj;
        this.d = obj2;
    }

    @Override
    public final void j() {
    }

    @Override
    public final void p(float f) {
    }

    @Override
    public final void run(long j) {
        ((mf2) this.b).s0((p5c) this.c, (TwoStepVerificationActivity) this.d, j);
    }
}
