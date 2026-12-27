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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.TwoStepVerificationActivity;
public final class dg implements o7, a68, zn9, ey2, ve, sj8, fo9, zb6, bl, bl9, oe0, tp3, y72, us7 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public dg(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void D(int i, int i2, boolean z) {
        TL_stars.StarsAmount starsAmount;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 11:
                ((rx1) obj3).I9((qh7) obj2, (vh7) obj, i, i2);
                return;
            case 12:
                rx1 rx1Var = (rx1) obj3;
                rx1Var.getClass();
                rx1Var.Kb((TLRPC.BotInlineResult) obj2, z, i, ((Long) obj).longValue());
                return;
            case 13:
                rx1 rx1Var2 = (rx1) obj3;
                TLRPC.SuggestedPost suggestedPost = (TLRPC.SuggestedPost) obj2;
                vh7 vh7Var = (vh7) obj;
                if (z) {
                    if (suggestedPost != null) {
                        starsAmount = suggestedPost.price;
                    } else {
                        starsAmount = null;
                    }
                    hl m = hl.m(starsAmount);
                    long j = i;
                    TLRPC.SuggestedPost suggestedPost2 = new TLRPC.SuggestedPost();
                    if (m != null && !m.l()) {
                        suggestedPost2.price = m.q();
                    }
                    if (j > 0) {
                        suggestedPost2.schedule_date = (int) j;
                        suggestedPost2.flags |= 1;
                    }
                    if (vh7Var != null && vh7Var.k != null) {
                        rx1Var2.getMessagesController().e(vh7Var, suggestedPost2);
                        return;
                    }
                    return;
                }
                return;
            case 23:
                a82 a82Var = (a82) obj3;
                a82Var.I0.b((TLRPC.TL_messageMediaGeo) obj2, a82Var.J0, z, i, ((Long) obj).longValue());
                a82Var.d.V(true);
                return;
            default:
                oa2 oa2Var = (oa2) obj3;
                oa2Var.y0.h((TLRPC.TL_messageMediaToDo) obj2, null, null, null, z, i, ((Long) obj).longValue());
                oa2Var.d.V(true);
                return;
        }
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final void a(String str) {
        rx1 rx1Var = (rx1) this.b;
        ys0 ys0Var = (ys0) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        String language = qo6.D0().y.getLanguage();
        if (str != null && ((!str.equals(language) || str.equals("und")) && !mv9.k0().contains(str))) {
            ys0Var.setOnClickListener(new hj(rx1Var, str, language, charSequence, ys0Var, (byte) 4));
        } else {
            ys0Var.setClickable(false);
        }
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        ib2 ib2Var = (ib2) this.b;
        jn0 jn0Var = (jn0) this.c;
        t42 t42Var = (t42) this.d;
        uz9 uz9Var = ib2Var.N;
        if (messageMedia != null && messageMedia.geo != null) {
            iy9 iy9Var = uz9Var.U3;
            if (iy9Var != null) {
                iy9Var.d();
            }
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) jn0Var.b;
            pageblockmap.geo = messageMedia.geo;
            pageblockmap.zoom = 15;
            if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
                pageblockmap.w = 600;
                pageblockmap.h = 400;
            }
            iy9 iy9Var2 = uz9Var.U3;
            if (iy9Var2 != null) {
                iy9Var2.h();
            }
            ib2Var.s0(true);
            t42Var.V(true);
            uz9Var.post(new ua2(ib2Var, jn0Var, (byte) 0));
        }
    }

    @Override
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                iz0 iz0Var = (iz0) obj3;
                xa8 xa8Var = (xa8) obj2;
                String str = (String) obj;
                if (i != 3) {
                    xa8Var.dismiss();
                }
                iz0Var.d.H.D(str, qz6.B(i).toLowerCase(Locale.ROOT), false);
                return;
            default:
                xa8 xa8Var2 = (xa8) obj3;
                n52 n52Var = (n52) obj2;
                String str2 = (String) obj;
                if (i != 3) {
                    xa8Var2.dismiss();
                }
                n52Var.getWebViewContainer().D(str2, qz6.B(i).toLowerCase(Locale.ROOT), false);
                return;
        }
    }

    @Override
    public final boolean mo9d(float f, float f2, int i, final View view) {
        String str;
        int i2;
        final fa1 fa1Var = (fa1) this.b;
        oo9 oo9Var = (oo9) this.c;
        e eVar = (e) this.d;
        ua1 ua1Var = fa1Var.f;
        ga1 ga1Var = (ga1) oo9Var.getAdapter();
        final na1 na1Var = (na1) ga1Var.e.get(i);
        if (!(view instanceof la1) && !(view instanceof v1b)) {
            ja1 ja1Var = ua1Var.J;
            if (ja1Var != null) {
                ja1Var.f(na1Var.c, na1Var.d, true);
            }
            return true;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(ua1Var.getContext(), null);
        if (view instanceof v1b) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232435, qo6.M0(2131752591, null), false, null).setOnClickListener(new hj(fa1Var, na1Var, ga1Var, oo9Var, view, (byte) 2));
            str = null;
        } else if (((la1) view).b.getChildAt(0) instanceof nxa) {
            str = null;
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232313, qo6.M0(2131746784, null), false, null).setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    View view3 = view;
                    na1 na1Var2 = na1Var;
                    fa1 fa1Var2 = fa1Var;
                    switch (b) {
                        case 0:
                            fa1Var2.f.b(na1Var2.d, (la1) view3);
                            o8 o8Var = fa1Var2.a;
                            if (o8Var != null) {
                                o8Var.d(true);
                                return;
                            }
                            return;
                        default:
                            fa1Var2.f.b(na1Var2.d, (la1) view3);
                            o8 o8Var2 = fa1Var2.a;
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
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232435, qo6.M0(2131752591, null), false, null).setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    View view3 = view;
                    na1 na1Var2 = na1Var;
                    fa1 fa1Var2 = fa1Var;
                    switch (b) {
                        case 0:
                            fa1Var2.f.b(na1Var2.d, (la1) view3);
                            o8 o8Var = fa1Var2.a;
                            if (o8Var != null) {
                                o8Var.d(true);
                                return;
                            }
                            return;
                        default:
                            fa1Var2.f.b(na1Var2.d, (la1) view3);
                            o8 o8Var2 = fa1Var2.a;
                            if (o8Var2 != null) {
                                o8Var2.d(true);
                                return;
                            }
                            return;
                    }
                }
            });
        }
        aa1 aa1Var = na1Var.d;
        if (aa1Var.b != 0 && aa1Var.g != 0) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232437, qo6.M0(2131742998, str), false, null).setOnClickListener(new b0(fa1Var, na1Var, eVar, (byte) 12));
        }
        if (!ua1Var.h.j.contains(na1Var.d)) {
            i2 = 2131745228;
        } else {
            i2 = 2131751381;
        }
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232372, qo6.M0(i2, str), false, null).setOnClickListener(new s(fa1Var, na1Var, (byte) 28));
        fa1Var.a = dl.N(eVar, actionBarPopupWindow$ActionBarPopupWindowLayout, view, (int) f, (int) f2);
        ua1Var.getRootView().dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        return true;
    }

    @Override
    public final void e(yk0 yk0Var) {
        Object valueOf;
        Purchase purchase = (Purchase) this.c;
        Runnable runnable = (Runnable) this.d;
        StringBuilder sb = new StringBuilder("BillingController consumeGiftPurchase ");
        sb.append((TLRPC.InputStorePaymentPurpose) this.b);
        sb.append(" ");
        sb.append(purchase.a());
        sb.append(" ");
        sb.append(purchase.b());
        sb.append(" done: ");
        int i = yk0Var.a;
        if (i == 0) {
            valueOf = "OK";
        } else {
            valueOf = Integer.valueOf(i);
        }
        sb.append(valueOf);
        sb.append(" ");
        de9.r(yk0Var.c, sb);
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void f(c68 c68Var, int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 1:
                dl.g(null, null, 0L, 0L, 0, (c68) obj3, (zj) obj2, (bk) obj);
                return;
            default:
                dl.g(null, null, 0L, 0L, 0, (c68) obj3, (ik) obj2, (jk) obj);
                return;
        }
    }

    @Override
    public final void h(we0 we0Var) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        bx1 bx1Var = (bx1) this.b;
        switch (b) {
            case 15:
                wf2 wf2Var = (wf2) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                int ordinal = we0Var.ordinal();
                if (ordinal != 0) {
                    if (ordinal != 3) {
                        if (ordinal != 4) {
                            if (ordinal == 5) {
                                bx1Var.a.Na(user);
                                return;
                            }
                            return;
                        }
                        bx1Var.c(user);
                        return;
                    }
                    bx1Var.h(wf2Var, user);
                    return;
                }
                bx1Var.l(user, false);
                return;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                wf2 wf2Var2 = (wf2) obj;
                int ordinal2 = we0Var.ordinal();
                if (ordinal2 != 0) {
                    if (ordinal2 != 1 && ordinal2 != 2) {
                        if (ordinal2 != 4) {
                            if (ordinal2 == 5) {
                                bx1Var.a.La(chat);
                                return;
                            }
                            return;
                        }
                        bx1Var.a(chat);
                        return;
                    }
                    bx1Var.g(wf2Var2, chat, 0, false);
                    return;
                }
                bx1Var.k(chat);
                return;
        }
    }

    @Override
    public final void i(dl9 dl9Var, int i) {
        int i2;
        FrameLayout frameLayout = (FrameLayout) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        int[] iArr = (int[]) this.d;
        if (frameLayout != null) {
            int measuredWidth = frameLayout.getMeasuredWidth();
            int measuredHeight = frameLayout.getMeasuredHeight();
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(dl9Var.getMeasuredWidth(), 1073741824), 0);
            i2 = frameLayout.getMeasuredHeight() + an.M(8.0f);
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
        } else {
            i2 = 0;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], de9.v(52.0f, i2, i), true);
    }

    @Override
    public final void l(int i) {
        bl blVar = (bl) this.b;
        boolean[] zArr = (boolean[]) this.c;
        mgf mgfVar = (mgf) this.d;
        if (i == 1) {
            blVar.D(2147483646, 0, zArr[0]);
            ((d01) mgfVar.b).z0.run();
        }
    }

    @Override
    public final void o(df dfVar, int i) {
        String str = null;
        switch (this.a) {
            case 5:
                Activity activity = (Activity) this.b;
                boolean[] zArr = (boolean[]) this.c;
                pw0 pw0Var = (pw0) this.d;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    activity.startActivity(intent);
                } catch (Exception e) {
                    mk4.g(e, true);
                }
                zArr[0] = true;
                Boolean bool = Boolean.FALSE;
                pw0Var.a(bool, bool);
                return;
            case 6:
                boolean[] zArr2 = (boolean[]) this.c;
                JsPromptResult jsPromptResult = (JsPromptResult) this.b;
                o04 o04Var = (o04) this.d;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    jsPromptResult.confirm(o04Var.getText().toString());
                    return;
                }
                return;
            case 8:
                ((boolean[]) this.c)[0] = true;
                ((qhe) this.b).a(Boolean.FALSE);
                ((df[]) this.d)[0].dismiss();
                return;
            case 17:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                vh7 vh7Var = (vh7) this.c;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.d;
                float f = ChatActivityEnterView.s9;
                Activity activity2 = chatActivityEnterView.G3;
                if (activity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                    activity2.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
                    chatActivityEnterView.a4 = vh7Var;
                    chatActivityEnterView.b4 = keyboardButtonProto;
                    return;
                }
                wpa.B(chatActivityEnterView.U).n0(vh7Var, keyboardButtonProto);
                return;
            case 20:
                t42 t42Var = (t42) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                int i2 = t42Var.Q2;
                if (tL_attachMenuBot != null) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.bot = kq7.w1(i2).u1(user);
                    tLMethod.enabled = false;
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new jn(t42Var, tL_attachMenuBot, (byte) 19), 66);
                    return;
                }
                q57.e0(i2).Q1(user.id);
                return;
            case 22:
                m72 m72Var = (m72) this.b;
                k72 k72Var = (k72) this.c;
                al2 al2Var = (al2) this.d;
                TextView textView = m72Var.m0;
                if (k72Var.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                    int i3 = -m72Var.K0;
                    m72Var.K0 = i3;
                    an.F3(i3, k72Var, null);
                    return;
                }
                String trim = k72Var.getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    str = trim;
                }
                m72Var.H0 = str;
                m72Var.I0 = !al2Var.b();
                if (TextUtils.isEmpty(m72Var.H0)) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(m72Var.H0);
                    textView.setVisibility(0);
                }
                m72Var.z0();
                dfVar.dismiss();
                m72Var.n0();
                return;
            case 25:
                View view = (View) this.c;
                view.setTag(null);
                ((oa2) this.b).m0(view, (vy8) this.d, false);
                return;
            case 27:
                od2 od2Var = (od2) this.b;
                cgc cgcVar = (cgc) this.c;
                View view2 = (View) this.d;
                qd2 qd2Var = od2Var.a.l3;
                if (cgcVar.editable) {
                    if (qd2Var.w0 == null) {
                        qd2Var.w0 = Boolean.valueOf(cgcVar.active);
                    }
                    cgcVar.active = !cgcVar.active;
                } else {
                    ?? tLMethod2 = new TLMethod();
                    TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                    TLRPC.Chat chat = qd2Var.b0;
                    tL_inputChannel.channel_id = chat.id;
                    tL_inputChannel.access_hash = chat.access_hash;
                    tLMethod2.channel = tL_inputChannel;
                    tLMethod2.username = cgcVar.username;
                    boolean z = cgcVar.active;
                    tLMethod2.active = !z;
                    qd2Var.getConnectionsManager().sendRequest(tLMethod2, new tl1(od2Var, (Object) tLMethod2, cgcVar, z, (byte) 2));
                    qd2Var.T.add(cgcVar.username);
                    ((qh1) view2).setLoading(true);
                }
                qd2Var.j0();
                return;
            default:
                le2 le2Var = (le2) this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.d;
                if (((TLRPC.ChatFull) this.c).hidden_prehistory) {
                    le2Var.getMessagesController().w5(chat2.id, false);
                }
                le2Var.l0(chat2, null);
                return;
        }
    }

    @Override
    public final int run() {
        e eVar = (e) this.b;
        String str = (String) this.c;
        oo9 oo9Var = (oo9) this.d;
        int i = -1;
        try {
            Field declaredField = eVar.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            i = declaredField.getInt(eVar);
            ((xh6) oo9Var.getLayoutManager()).g1(i, an.M(60.0f));
            declaredField.setAccessible(false);
            return i;
        } catch (Throwable unused) {
            return i;
        }
    }

    @Override
    public final boolean s(zp3 zp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, u3e u3eVar) {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
        TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) this.d;
        float f = ChatActivityEnterView.s9;
        rx1 rx1Var = chatActivityEnterView.H3;
        TLRPC.Message message = ((vh7) this.c).k;
        long j = message.from_id.user_id;
        long j2 = message.via_bot_id;
        if (j2 != 0) {
            j = j2;
        }
        TLRPC.User b2 = kq7.w1(chatActivityEnterView.V.a).b2(Long.valueOf(j));
        if (b2 == null) {
            zp3Var.finishFragment();
            return true;
        }
        long j3 = ((zs7) arrayList.get(0)).a;
        q57 e0 = q57.e0(chatActivityEnterView.U);
        e0.V1(j3, 0L, "@" + zfe.p(b2) + " " + tL_inlineButtonTypeSwitchInline.query, null, null, null, null, 0L, true, false, null);
        if (j3 != chatActivityEnterView.I3) {
            if (!dm3.B(j3)) {
                Bundle bundle = new Bundle();
                if (dm3.D(j3)) {
                    bundle.putLong("user_id", j3);
                } else {
                    bundle.putLong("chat_id", -j3);
                }
                if (kq7.w1(chatActivityEnterView.V.a).C(bundle, zp3Var, null, null)) {
                    if (rx1Var.presentFragment(new rx1(bundle), true)) {
                        if (!an.S1()) {
                            rx1Var.removeSelfFromStack();
                        }
                    } else {
                        zp3Var.finishFragment();
                        return true;
                    }
                }
                return true;
            }
            zp3Var.finishFragment();
            return true;
        }
        zp3Var.finishFragment();
        return true;
    }

    @Override
    public final boolean w(zp3 zp3Var) {
        return false;
    }

    public dg(boolean[] zArr, Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = zArr;
        this.b = obj;
        this.d = obj2;
    }

    @Override
    public final void g() {
    }

    @Override
    public final void j(float f) {
    }

    @Override
    public final void run(long j) {
        ((uh2) this.b).s0((d4c) this.c, (TwoStepVerificationActivity) this.d, j);
    }
}
