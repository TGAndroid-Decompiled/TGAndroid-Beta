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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_channels_toggleUsername;
import org.telegram.tlgen.TLMethod_messages_toggleBotInAttachMenu;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.TwoStepVerificationActivity;
public final class eg implements o7, f68, fo9, my2, we, xj8, lo9, hc6, cl, hl9, qe0, aq3, f82, ys7 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public eg(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        TL_stars.StarsAmount starsAmount;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 11:
                ((yx1) obj3).E9((ai7) obj2, (fi7) obj, i, i2);
                return;
            case 12:
                yx1 yx1Var = (yx1) obj3;
                yx1Var.getClass();
                yx1Var.Gb((TLRPC.BotInlineResult) obj2, z, i, ((Long) obj).longValue());
                return;
            case 13:
                yx1 yx1Var2 = (yx1) obj3;
                TLRPC.SuggestedPost suggestedPost = (TLRPC.SuggestedPost) obj2;
                fi7 fi7Var = (fi7) obj;
                if (z) {
                    if (suggestedPost != null) {
                        starsAmount = suggestedPost.price;
                    } else {
                        starsAmount = null;
                    }
                    jl m = jl.m(starsAmount);
                    long j = i;
                    TLRPC.SuggestedPost suggestedPost2 = new TLRPC.SuggestedPost();
                    if (m != null && !m.l()) {
                        suggestedPost2.price = m.q();
                    }
                    if (j > 0) {
                        suggestedPost2.schedule_date = (int) j;
                        suggestedPost2.flags |= 1;
                    }
                    if (fi7Var != null && fi7Var.k != null) {
                        yx1Var2.getMessagesController().e(fi7Var, suggestedPost2);
                        return;
                    }
                    return;
                }
                return;
            case 23:
                h82 h82Var = (h82) obj3;
                h82Var.I0.b((TLRPC.TL_messageMediaGeo) obj2, h82Var.J0, z, i, ((Long) obj).longValue());
                h82Var.d.V(true);
                return;
            default:
                va2 va2Var = (va2) obj3;
                va2Var.y0.a((TLRPC.TL_messageMediaToDo) obj2, null, null, null, z, i, ((Long) obj).longValue());
                va2Var.d.V(true);
                return;
        }
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final void a(String str) {
        yx1 yx1Var = (yx1) this.b;
        dt0 dt0Var = (dt0) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        String language = xo6.D0().y.getLanguage();
        if (str != null && ((!str.equals(language) || str.equals("und")) && !rv9.j0().contains(str))) {
            dt0Var.setOnClickListener(new ij(yx1Var, str, language, charSequence, dt0Var, (byte) 4));
        } else {
            dt0Var.setClickable(false);
        }
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        qb2 qb2Var = (qb2) this.b;
        nn0 nn0Var = (nn0) this.c;
        a52 a52Var = (a52) this.d;
        b0a b0aVar = qb2Var.N;
        if (messageMedia != null && messageMedia.geo != null) {
            py9 py9Var = b0aVar.U3;
            if (py9Var != null) {
                py9Var.d();
            }
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) nn0Var.b;
            pageblockmap.geo = messageMedia.geo;
            pageblockmap.zoom = 15;
            if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
                pageblockmap.w = 600;
                pageblockmap.h = 400;
            }
            py9 py9Var2 = b0aVar.U3;
            if (py9Var2 != null) {
                py9Var2.h();
            }
            qb2Var.r0(true);
            a52Var.V(true);
            b0aVar.post(new bb2(qb2Var, nn0Var, (byte) 0));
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
                nz0 nz0Var = (nz0) obj3;
                bb8 bb8Var = (bb8) obj2;
                String str = (String) obj;
                if (i != 3) {
                    bb8Var.dismiss();
                }
                nz0Var.d.H.D(str, yz6.B(i).toLowerCase(Locale.ROOT), false);
                return;
            default:
                bb8 bb8Var2 = (bb8) obj3;
                u52 u52Var = (u52) obj2;
                String str2 = (String) obj;
                if (i != 3) {
                    bb8Var2.dismiss();
                }
                u52Var.getWebViewContainer().D(str2, yz6.B(i).toLowerCase(Locale.ROOT), false);
                return;
        }
    }

    @Override
    public final void d(bl0 bl0Var) {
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
        int i = bl0Var.a;
        if (i == 0) {
            valueOf = "OK";
        } else {
            valueOf = Integer.valueOf(i);
        }
        sb.append(valueOf);
        sb.append(" ");
        dg9.s(bl0Var.c, sb);
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final boolean mo4f(float f, float f2, int i, final View view) {
        String str;
        int i2;
        final la1 la1Var = (la1) this.b;
        uo9 uo9Var = (uo9) this.c;
        e eVar = (e) this.d;
        ab1 ab1Var = la1Var.f;
        ma1 ma1Var = (ma1) uo9Var.getAdapter();
        final ta1 ta1Var = (ta1) ma1Var.e.get(i);
        if (!(view instanceof ra1) && !(view instanceof d2b)) {
            pa1 pa1Var = ab1Var.J;
            if (pa1Var != null) {
                pa1Var.h(ta1Var.c, ta1Var.d, true);
            }
            return true;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(ab1Var.getContext(), null);
        if (view instanceof d2b) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232435, xo6.M0(2131752591, null), false, null).setOnClickListener(new ij(la1Var, ta1Var, ma1Var, uo9Var, view, (byte) 2));
            str = null;
        } else if (((ra1) view).b.getChildAt(0) instanceof wxa) {
            str = null;
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232313, xo6.M0(2131746781, null), false, null).setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    View view3 = view;
                    ta1 ta1Var2 = ta1Var;
                    la1 la1Var2 = la1Var;
                    switch (b) {
                        case 0:
                            la1Var2.f.b(ta1Var2.d, (ra1) view3);
                            o8 o8Var = la1Var2.a;
                            if (o8Var != null) {
                                o8Var.d(true);
                                return;
                            }
                            return;
                        default:
                            la1Var2.f.b(ta1Var2.d, (ra1) view3);
                            o8 o8Var2 = la1Var2.a;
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
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232435, xo6.M0(2131752591, null), false, null).setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    View view3 = view;
                    ta1 ta1Var2 = ta1Var;
                    la1 la1Var2 = la1Var;
                    switch (b) {
                        case 0:
                            la1Var2.f.b(ta1Var2.d, (ra1) view3);
                            o8 o8Var = la1Var2.a;
                            if (o8Var != null) {
                                o8Var.d(true);
                                return;
                            }
                            return;
                        default:
                            la1Var2.f.b(ta1Var2.d, (ra1) view3);
                            o8 o8Var2 = la1Var2.a;
                            if (o8Var2 != null) {
                                o8Var2.d(true);
                                return;
                            }
                            return;
                    }
                }
            });
        }
        ga1 ga1Var = ta1Var.d;
        if (ga1Var.b != 0 && ga1Var.g != 0) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232437, xo6.M0(2131742995, str), false, null).setOnClickListener(new b0(la1Var, ta1Var, eVar, (byte) 12));
        }
        if (!ab1Var.h.j.contains(ta1Var.d)) {
            i2 = 2131745225;
        } else {
            i2 = 2131751381;
        }
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232372, xo6.M0(i2, str), false, null).setOnClickListener(new s(la1Var, ta1Var, (byte) 28));
        la1Var.a = el.N(eVar, actionBarPopupWindow$ActionBarPopupWindowLayout, view, (int) f, (int) f2);
        ab1Var.getRootView().dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        return true;
    }

    @Override
    public final void g(h68 h68Var, int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 1:
                el.g(null, null, 0L, 0L, 0, (h68) obj3, (ak) obj2, (ck) obj);
                return;
            default:
                el.g(null, null, 0L, 0L, 0, (h68) obj3, (jk) obj2, (kk) obj);
                return;
        }
    }

    @Override
    public final void h(int i) {
        cl clVar = (cl) this.b;
        boolean[] zArr = (boolean[]) this.c;
        fxd fxdVar = (fxd) this.d;
        if (i == 1) {
            clVar.B(2147483646, 0, zArr[0]);
            ((i01) fxdVar.b).z0.run();
        }
    }

    @Override
    public final void i(ye0 ye0Var) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        ix1 ix1Var = (ix1) this.b;
        switch (b) {
            case 15:
                eg2 eg2Var = (eg2) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                int ordinal = ye0Var.ordinal();
                if (ordinal != 0) {
                    if (ordinal != 3) {
                        if (ordinal != 4) {
                            if (ordinal == 5) {
                                ix1Var.a.Ja(user);
                                return;
                            }
                            return;
                        }
                        ix1Var.c(user);
                        return;
                    }
                    ix1Var.i(eg2Var, user);
                    return;
                }
                ix1Var.m(user, false);
                return;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                eg2 eg2Var2 = (eg2) obj;
                int ordinal2 = ye0Var.ordinal();
                if (ordinal2 != 0) {
                    if (ordinal2 != 1 && ordinal2 != 2) {
                        if (ordinal2 != 4) {
                            if (ordinal2 == 5) {
                                ix1Var.a.Ha(chat);
                                return;
                            }
                            return;
                        }
                        ix1Var.a(chat);
                        return;
                    }
                    ix1Var.h(eg2Var2, chat, 0, false);
                    return;
                }
                ix1Var.l(chat);
                return;
        }
    }

    @Override
    public final void k(jl9 jl9Var, int i) {
        int i2;
        FrameLayout frameLayout = (FrameLayout) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        int[] iArr = (int[]) this.d;
        if (frameLayout != null) {
            int measuredWidth = frameLayout.getMeasuredWidth();
            int measuredHeight = frameLayout.getMeasuredHeight();
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(jl9Var.getMeasuredWidth(), 1073741824), 0);
            i2 = frameLayout.getMeasuredHeight() + cn.M(8.0f);
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
        } else {
            i2 = 0;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], dg9.w(52.0f, i2, i), true);
    }

    @Override
    public final int run() {
        e eVar = (e) this.b;
        String str = (String) this.c;
        uo9 uo9Var = (uo9) this.d;
        int i = -1;
        try {
            Field declaredField = eVar.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            i = declaredField.getInt(eVar);
            ((di6) uo9Var.getLayoutManager()).g1(i, cn.M(60.0f));
            declaredField.setAccessible(false);
            return i;
        } catch (Throwable unused) {
            return i;
        }
    }

    @Override
    public final boolean t(gq3 gq3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, qkc qkcVar) {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
        TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) this.d;
        float f = ChatActivityEnterView.s9;
        yx1 yx1Var = chatActivityEnterView.H3;
        TLRPC.Message message = ((fi7) this.c).k;
        long j = message.from_id.user_id;
        long j2 = message.via_bot_id;
        if (j2 != 0) {
            j = j2;
        }
        TLRPC.User a2 = pq7.v1(chatActivityEnterView.V.a).a2(Long.valueOf(j));
        if (a2 == null) {
            gq3Var.finishFragment();
            return true;
        }
        long j3 = ((dt7) arrayList.get(0)).a;
        x57 e0 = x57.e0(chatActivityEnterView.U);
        e0.V1(j3, 0L, "@" + uwc.p(a2) + " " + tL_inlineButtonTypeSwitchInline.query, null, null, null, null, 0L, true, false, null);
        if (j3 != chatActivityEnterView.I3) {
            if (!km3.B(j3)) {
                Bundle bundle = new Bundle();
                if (km3.D(j3)) {
                    bundle.putLong("user_id", j3);
                } else {
                    bundle.putLong("chat_id", -j3);
                }
                if (pq7.v1(chatActivityEnterView.V.a).C(bundle, gq3Var, null, null)) {
                    if (yx1Var.presentFragment(new yx1(bundle), true)) {
                        if (!cn.S1()) {
                            yx1Var.removeSelfFromStack();
                        }
                    } else {
                        gq3Var.finishFragment();
                        return true;
                    }
                }
                return true;
            }
            gq3Var.finishFragment();
            return true;
        }
        gq3Var.finishFragment();
        return true;
    }

    @Override
    public final boolean v(gq3 gq3Var) {
        return false;
    }

    @Override
    public final void y(ef efVar, int i) {
        String str = null;
        switch (this.a) {
            case 5:
                Activity activity = (Activity) this.b;
                boolean[] zArr = (boolean[]) this.c;
                uw0 uw0Var = (uw0) this.d;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    activity.startActivity(intent);
                } catch (Exception e) {
                    tk4.g(e, true);
                }
                zArr[0] = true;
                Boolean bool = Boolean.FALSE;
                uw0Var.a(bool, bool);
                return;
            case 6:
                boolean[] zArr2 = (boolean[]) this.c;
                JsPromptResult jsPromptResult = (JsPromptResult) this.b;
                t04 t04Var = (t04) this.d;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    jsPromptResult.confirm(t04Var.getText().toString());
                    return;
                }
                return;
            case 8:
                ((boolean[]) this.c)[0] = true;
                ((kyc) this.b).a(Boolean.FALSE);
                ((ef[]) this.d)[0].dismiss();
                return;
            case 17:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                fi7 fi7Var = (fi7) this.c;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.d;
                float f = ChatActivityEnterView.s9;
                Activity activity2 = chatActivityEnterView.G3;
                if (activity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                    activity2.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
                    chatActivityEnterView.a4 = fi7Var;
                    chatActivityEnterView.b4 = keyboardButtonProto;
                    return;
                }
                eqa.B(chatActivityEnterView.U).n0(fi7Var, keyboardButtonProto);
                return;
            case 20:
                a52 a52Var = (a52) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                int i2 = a52Var.Q2;
                if (tL_attachMenuBot != null) {
                    TLMethod_messages_toggleBotInAttachMenu tLMethod_messages_toggleBotInAttachMenu = new TLMethod_messages_toggleBotInAttachMenu();
                    tLMethod_messages_toggleBotInAttachMenu.bot = pq7.v1(i2).t1(user);
                    tLMethod_messages_toggleBotInAttachMenu.enabled = false;
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_messages_toggleBotInAttachMenu, new ln(a52Var, tL_attachMenuBot, (byte) 19), 66);
                    return;
                }
                x57.e0(i2).Q1(user.id);
                return;
            case 22:
                t72 t72Var = (t72) this.b;
                r72 r72Var = (r72) this.c;
                jl2 jl2Var = (jl2) this.d;
                TextView textView = t72Var.m0;
                if (r72Var.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                    int i3 = -t72Var.K0;
                    t72Var.K0 = i3;
                    cn.E3(i3, r72Var, null);
                    return;
                }
                String trim = r72Var.getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    str = trim;
                }
                t72Var.H0 = str;
                t72Var.I0 = !jl2Var.b();
                if (TextUtils.isEmpty(t72Var.H0)) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(t72Var.H0);
                    textView.setVisibility(0);
                }
                t72Var.z0();
                efVar.dismiss();
                t72Var.m0();
                return;
            case 25:
                View view = (View) this.c;
                view.setTag(null);
                ((va2) this.b).l0(view, (az8) this.d, false);
                return;
            case 27:
                vd2 vd2Var = (vd2) this.b;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.c;
                View view2 = (View) this.d;
                yd2 yd2Var = vd2Var.a.l3;
                if (tL_username.editable) {
                    if (yd2Var.w0 == null) {
                        yd2Var.w0 = Boolean.valueOf(tL_username.active);
                    }
                    tL_username.active = !tL_username.active;
                } else {
                    TLMethod_channels_toggleUsername tLMethod_channels_toggleUsername = new TLMethod_channels_toggleUsername();
                    TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                    TLRPC.Chat chat = yd2Var.b0;
                    tL_inputChannel.channel_id = chat.id;
                    tL_inputChannel.access_hash = chat.access_hash;
                    tLMethod_channels_toggleUsername.channel = tL_inputChannel;
                    tLMethod_channels_toggleUsername.username = tL_username.username;
                    boolean z = tL_username.active;
                    tLMethod_channels_toggleUsername.active = !z;
                    yd2Var.getConnectionsManager().sendRequest(tLMethod_channels_toggleUsername, new zl1(vd2Var, tLMethod_channels_toggleUsername, tL_username, z, (byte) 2));
                    yd2Var.T.add(tL_username.username);
                    ((wh1) view2).setLoading(true);
                }
                yd2Var.i0();
                return;
            default:
                te2 te2Var = (te2) this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.d;
                if (((TLRPC.ChatFull) this.c).hidden_prehistory) {
                    te2Var.getMessagesController().u5(chat2.id, false);
                }
                te2Var.k0(chat2, null);
                return;
        }
    }

    public eg(boolean[] zArr, Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = zArr;
        this.b = obj;
        this.d = obj2;
    }

    @Override
    public final void e() {
    }

    @Override
    public final void j(float f) {
    }

    @Override
    public final void run(long j) {
        ((di2) this.b).r0((TLRPC.TL_inputCheckPasswordSRP) this.c, (TwoStepVerificationActivity) this.d, j);
    }
}
