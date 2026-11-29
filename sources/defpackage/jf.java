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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.TwoStepVerificationActivity;
public final class jf implements m7, ls7, f99, su2, fe, i58, l99, b16, hk, c69, wc0, vk3, s52, ih7 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public jf(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final boolean E() {
        return false;
    }

    @Override
    public final void a(String str) {
        zv1 zv1Var = (zv1) this.b;
        er0 er0Var = (er0) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        String language = nd6.D0().y.getLanguage();
        if (str != null && ((!str.equals(language) || str.equals("und")) && !yg9.c0().contains(str))) {
            er0Var.setOnClickListener(new ni(zv1Var, str, language, charSequence, er0Var, (byte) 4));
        } else {
            er0Var.setClickable(false);
        }
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        y82 y82Var = (y82) this.b;
        ml0 ml0Var = (ml0) this.c;
        o22 o22Var = (o22) this.d;
        hl9 hl9Var = y82Var.r;
        if (messageMedia != null && messageMedia.geo != null) {
            uj9 uj9Var = hl9Var.R3;
            if (uj9Var != null) {
                uj9Var.d();
            }
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) ml0Var.b;
            pageblockmap.geo = messageMedia.geo;
            pageblockmap.zoom = 15;
            if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
                pageblockmap.w = 600;
                pageblockmap.h = 400;
            }
            uj9 uj9Var2 = hl9Var.R3;
            if (uj9Var2 != null) {
                uj9Var2.h();
            }
            y82Var.Z(true);
            o22Var.a(true);
            hl9Var.post(new j82(y82Var, ml0Var, (byte) 0));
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
                rx0 rx0Var = (rx0) obj3;
                rw7 rw7Var = (rw7) obj2;
                String str = (String) obj;
                if (i != 3) {
                    rw7Var.dismiss();
                }
                rx0Var.d.E.D(str, ow6.C(i).toLowerCase(Locale.ROOT), false);
                return;
            default:
                rw7 rw7Var2 = (rw7) obj3;
                k32 k32Var = (k32) obj2;
                String str2 = (String) obj;
                if (i != 3) {
                    rw7Var2.dismiss();
                }
                k32Var.getWebViewContainer().D(str2, ow6.C(i).toLowerCase(Locale.ROOT), false);
                return;
        }
    }

    @Override
    public final void d(gj0 gj0Var) {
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
        int i = gj0Var.a;
        if (i == 0) {
            valueOf = "OK";
        } else {
            valueOf = Integer.valueOf(i);
        }
        sb.append(valueOf);
        sb.append(" ");
        mk9.s(gj0Var.c, sb);
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void e(ns7 ns7Var, int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 1:
                jk.g(null, null, 0L, 0L, 0, (ns7) obj3, (fj) obj2, (hj) obj);
                return;
            default:
                jk.g(null, null, 0L, 0L, 0, (ns7) obj3, (oj) obj2, (pj) obj);
                return;
        }
    }

    @Override
    public final void f(e69 e69Var, int i) {
        int i2;
        FrameLayout frameLayout = (FrameLayout) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        int[] iArr = (int[]) this.d;
        if (frameLayout != null) {
            int measuredWidth = frameLayout.getMeasuredWidth();
            int measuredHeight = frameLayout.getMeasuredHeight();
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(e69Var.getMeasuredWidth(), 1073741824), 0);
            i2 = frameLayout.getMeasuredHeight() + hm.L(8.0f);
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
        } else {
            i2 = 0;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], mk9.w(52.0f, i2, i), true);
    }

    @Override
    public final boolean mo22h(float f, float f2, int i, final View view) {
        String str;
        int i2;
        final h81 h81Var = (h81) this.b;
        u99 u99Var = (u99) this.c;
        e eVar = (e) this.d;
        x81 x81Var = h81Var.f;
        i81 i81Var = (i81) u99Var.getAdapter();
        final q81 q81Var = (q81) i81Var.e.get(i);
        if (!(view instanceof o81) && !(view instanceof dma)) {
            m81 m81Var = x81Var.G;
            if (m81Var != null) {
                m81Var.g(q81Var.c, q81Var.d, true);
            }
            return true;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(x81Var.getContext(), null);
        if (view instanceof dma) {
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232426, nd6.M0(2131752597, null), false, null).setOnClickListener(new ni(h81Var, q81Var, i81Var, u99Var, view, (byte) 2));
            str = null;
        } else if (((o81) view).b.getChildAt(0) instanceof pha) {
            str = null;
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232304, nd6.M0(2131746915, null), false, null).setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    View view3 = view;
                    q81 q81Var2 = q81Var;
                    h81 h81Var2 = h81Var;
                    switch (b) {
                        case 0:
                            h81Var2.f.b(q81Var2.d, (o81) view3);
                            m8 m8Var = h81Var2.a;
                            if (m8Var != null) {
                                m8Var.d(true);
                                return;
                            }
                            return;
                        default:
                            h81Var2.f.b(q81Var2.d, (o81) view3);
                            m8 m8Var2 = h81Var2.a;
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
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232426, nd6.M0(2131752597, null), false, null).setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    View view3 = view;
                    q81 q81Var2 = q81Var;
                    h81 h81Var2 = h81Var;
                    switch (b) {
                        case 0:
                            h81Var2.f.b(q81Var2.d, (o81) view3);
                            m8 m8Var = h81Var2.a;
                            if (m8Var != null) {
                                m8Var.d(true);
                                return;
                            }
                            return;
                        default:
                            h81Var2.f.b(q81Var2.d, (o81) view3);
                            m8 m8Var2 = h81Var2.a;
                            if (m8Var2 != null) {
                                m8Var2.d(true);
                                return;
                            }
                            return;
                    }
                }
            });
        }
        c81 c81Var = q81Var.d;
        if (c81Var.b != 0 && c81Var.g != 0) {
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232428, nd6.M0(2131743172, str), false, null).setOnClickListener(new c0(h81Var, q81Var, eVar, (byte) 12));
        }
        if (!x81Var.h.j.contains(q81Var.d)) {
            i2 = 2131745368;
        } else {
            i2 = 2131751391;
        }
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232363, nd6.M0(i2, str), false, null).setOnClickListener(new t(h81Var, q81Var, (byte) 28));
        h81Var.a = jk.N(eVar, actionBarPopupWindow$ActionBarPopupWindowLayout, view, (int) f, (int) f2);
        x81Var.getRootView().dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        return true;
    }

    @Override
    public final void j(int i) {
        hk hkVar = (hk) this.b;
        boolean[] zArr = (boolean[]) this.c;
        jcd jcdVar = (jcd) this.d;
        if (i == 1) {
            hkVar.y(2147483646, 0, zArr[0]);
            ((my0) jcdVar.b).y0.run();
        }
    }

    @Override
    public final void k(ed0 ed0Var) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        jv1 jv1Var = (jv1) this.b;
        switch (b) {
            case 15:
                bd2 bd2Var = (bd2) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                int ordinal = ed0Var.ordinal();
                if (ordinal != 0) {
                    if (ordinal != 3) {
                        if (ordinal != 4) {
                            if (ordinal == 5) {
                                jv1Var.a.Da(user);
                                return;
                            }
                            return;
                        }
                        jv1Var.c(user);
                        return;
                    }
                    jv1Var.l(bd2Var, user);
                    return;
                }
                jv1Var.o(user, false);
                return;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                bd2 bd2Var2 = (bd2) obj;
                int ordinal2 = ed0Var.ordinal();
                if (ordinal2 != 0) {
                    if (ordinal2 != 1 && ordinal2 != 2) {
                        if (ordinal2 != 4) {
                            if (ordinal2 == 5) {
                                jv1Var.a.Ba(chat);
                                return;
                            }
                            return;
                        }
                        jv1Var.a(chat);
                        return;
                    }
                    jv1Var.j(bd2Var2, chat, 0, false);
                    return;
                }
                jv1Var.n(chat);
                return;
        }
    }

    @Override
    public final boolean q(bl3 bl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, u2c u2cVar) {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
        TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) this.d;
        int i3 = ChatActivityEnterView.f8;
        zv1 zv1Var = chatActivityEnterView.E3;
        TLRPC.Message message = ((s67) this.c).k;
        long j = message.from_id.user_id;
        long j2 = message.via_bot_id;
        if (j2 != 0) {
            j = j2;
        }
        TLRPC.User Y1 = ye7.t1(chatActivityEnterView.S.a).Y1(Long.valueOf(j));
        if (Y1 == null) {
            bl3Var.finishFragment();
            return true;
        }
        long j3 = ((mh7) arrayList.get(0)).a;
        iu6 d0 = iu6.d0(chatActivityEnterView.R);
        d0.U1(j3, 0L, "@" + nec.p(Y1) + " " + tL_inlineButtonTypeSwitchInline.query, null, null, null, null, 0L, true, false, null);
        if (j3 != chatActivityEnterView.F3) {
            if (!fh3.B(j3)) {
                Bundle bundle = new Bundle();
                if (fh3.D(j3)) {
                    bundle.putLong("user_id", j3);
                } else {
                    bundle.putLong("chat_id", -j3);
                }
                if (ye7.t1(chatActivityEnterView.S.a).C(bundle, bl3Var, null, null)) {
                    if (zv1Var.presentFragment(new zv1(bundle), true)) {
                        if (!hm.O1()) {
                            zv1Var.removeSelfFromStack();
                        }
                    } else {
                        bl3Var.finishFragment();
                        return true;
                    }
                }
                return true;
            }
            bl3Var.finishFragment();
            return true;
        }
        bl3Var.finishFragment();
        return true;
    }

    @Override
    public final int run() {
        e eVar = (e) this.b;
        String str = (String) this.c;
        u99 u99Var = (u99) this.d;
        int i = -1;
        try {
            Field declaredField = eVar.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            i = declaredField.getInt(eVar);
            ((v66) u99Var.getLayoutManager()).g1(i, hm.L(60.0f));
            declaredField.setAccessible(false);
            return i;
        } catch (Throwable unused) {
            return i;
        }
    }

    @Override
    public final boolean s(bl3 bl3Var) {
        return false;
    }

    @Override
    public final void v(ie ieVar, int i) {
        String str = null;
        switch (this.a) {
            case 5:
                Activity activity = (Activity) this.b;
                boolean[] zArr = (boolean[]) this.c;
                yu0 yu0Var = (yu0) this.d;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    activity.startActivity(intent);
                } catch (Exception e) {
                    fd4.g(e, true);
                }
                zArr[0] = true;
                Boolean bool = Boolean.FALSE;
                yu0Var.a(bool, bool);
                return;
            case 6:
                boolean[] zArr2 = (boolean[]) this.c;
                JsPromptResult jsPromptResult = (JsPromptResult) this.b;
                gv3 gv3Var = (gv3) this.d;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    jsPromptResult.confirm(gv3Var.getText().toString());
                    return;
                }
                return;
            case 8:
                ((boolean[]) this.c)[0] = true;
                ((rfc) this.b).a(Boolean.FALSE);
                ((ie[]) this.d)[0].dismiss();
                return;
            case 17:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                s67 s67Var = (s67) this.c;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.d;
                int i2 = ChatActivityEnterView.f8;
                Activity activity2 = chatActivityEnterView.D3;
                if (activity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                    activity2.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
                    chatActivityEnterView.X3 = s67Var;
                    chatActivityEnterView.Y3 = keyboardButtonProto;
                    return;
                }
                jaa.B(chatActivityEnterView.R).n0(s67Var, keyboardButtonProto);
                return;
            case 20:
                o22 o22Var = (o22) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                int i3 = o22Var.G3;
                if (tL_attachMenuBot != null) {
                    TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
                    tL_messages_toggleBotInAttachMenu.bot = ye7.t1(i3).r1(user);
                    tL_messages_toggleBotInAttachMenu.enabled = false;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_toggleBotInAttachMenu, new qm(o22Var, tL_attachMenuBot, (byte) 19), 66);
                    return;
                }
                iu6.d0(i3).P1(user.id);
                return;
            case 22:
                i52 i52Var = (i52) this.b;
                g52 g52Var = (g52) this.c;
                ai2 ai2Var = (ai2) this.d;
                TextView textView = i52Var.V;
                if (g52Var.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                    int i4 = -i52Var.w0;
                    i52Var.w0 = i4;
                    hm.A3(i4, g52Var, null);
                    return;
                }
                String trim = g52Var.getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    str = trim;
                }
                i52Var.t0 = str;
                i52Var.u0 = !ai2Var.b();
                if (TextUtils.isEmpty(i52Var.t0)) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(i52Var.t0);
                    textView.setVisibility(0);
                }
                i52Var.k0();
                ieVar.dismiss();
                i52Var.Y();
                return;
            case 25:
                View view = (View) this.c;
                view.setTag(null);
                ((d82) this.b).W(view, (lk8) this.d, false);
                return;
            case 27:
                va2 va2Var = (va2) this.b;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.c;
                View view2 = (View) this.d;
                ya2 ya2Var = va2Var.a.i3;
                if (tL_username.editable) {
                    if (ya2Var.s0 == null) {
                        ya2Var.s0 = Boolean.valueOf(tL_username.active);
                    }
                    tL_username.active = !tL_username.active;
                } else {
                    TLRPC.TL_channels_toggleUsername tL_channels_toggleUsername = new TLRPC.TL_channels_toggleUsername();
                    TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                    TLRPC.Chat chat = ya2Var.Y;
                    tL_inputChannel.channel_id = chat.id;
                    tL_inputChannel.access_hash = chat.access_hash;
                    tL_channels_toggleUsername.channel = tL_inputChannel;
                    tL_channels_toggleUsername.username = tL_username.username;
                    boolean z = tL_username.active;
                    tL_channels_toggleUsername.active = !z;
                    ya2Var.getConnectionsManager().sendRequest(tL_channels_toggleUsername, new sj1(va2Var, tL_channels_toggleUsername, tL_username, z, (byte) 2));
                    ya2Var.Q.add(tL_username.username);
                    ((rf1) view2).setLoading(true);
                }
                ya2Var.b0();
                return;
            default:
                rb2 rb2Var = (rb2) this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.d;
                if (((TLRPC.ChatFull) this.c).hidden_prehistory) {
                    rb2Var.getMessagesController().q5(chat2.id, false);
                }
                rb2Var.d0(chat2, null);
                return;
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        TL_stars.StarsAmount starsAmount;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 11:
                ((zv1) obj3).y9((n67) obj2, (s67) obj, i, i2);
                return;
            case 12:
                zv1 zv1Var = (zv1) obj3;
                zv1Var.getClass();
                zv1Var.zb((TLRPC.BotInlineResult) obj2, z, i, ((Long) obj).longValue());
                return;
            case 13:
                zv1 zv1Var2 = (zv1) obj3;
                TLRPC.SuggestedPost suggestedPost = (TLRPC.SuggestedPost) obj2;
                s67 s67Var = (s67) obj;
                if (z) {
                    if (suggestedPost != null) {
                        starsAmount = suggestedPost.price;
                    } else {
                        starsAmount = null;
                    }
                    ok m = ok.m(starsAmount);
                    long j = i;
                    TLRPC.SuggestedPost suggestedPost2 = new TLRPC.SuggestedPost();
                    if (m != null && !m.l()) {
                        suggestedPost2.price = m.q();
                    }
                    if (j > 0) {
                        suggestedPost2.schedule_date = (int) j;
                        suggestedPost2.flags |= 1;
                    }
                    if (s67Var != null && s67Var.k != null) {
                        zv1Var2.getMessagesController().e(s67Var, suggestedPost2);
                        return;
                    }
                    return;
                }
                return;
            case 23:
                t52 t52Var = (t52) obj3;
                t52Var.o0.b((TLRPC.TL_messageMediaGeo) obj2, t52Var.p0, z, i, ((Long) obj).longValue());
                t52Var.b.a(true);
                return;
            default:
                d82 d82Var = (d82) obj3;
                d82Var.k0.a((TLRPC.TL_messageMediaToDo) obj2, null, null, null, z, i, ((Long) obj).longValue());
                d82Var.b.a(true);
                return;
        }
    }

    public jf(boolean[] zArr, Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = zArr;
        this.b = obj;
        this.d = obj2;
    }

    @Override
    public final void g() {
    }

    @Override
    public final void i(float f) {
    }

    @Override
    public final void run(long j) {
        ((we2) this.b).k0((TLRPC.TL_inputCheckPasswordSRP) this.c, (TwoStepVerificationActivity) this.d, j);
    }
}
