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
public final class qe implements m7, dv7, xb9, kv2, nd, a88, dc9, c36, pj, w89, uc0, ml3, b62, jj7 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public qe(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final void a(String str) {
        cw1 cw1Var = (cw1) this.b;
        cr0 cr0Var = (cr0) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        String language = qf6.D0().y.getLanguage();
        if (str != null && ((!str.equals(language) || str.equals("und")) && !pj9.c0().contains(str))) {
            cr0Var.setOnClickListener(new vh(cw1Var, str, language, charSequence, cr0Var, (byte) 4));
        } else {
            cr0Var.setClickable(false);
        }
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        k92 k92Var = (k92) this.b;
        kl0 kl0Var = (kl0) this.c;
        x22 x22Var = (x22) this.d;
        xn9 xn9Var = k92Var.K;
        if (messageMedia != null && messageMedia.geo != null) {
            lm9 lm9Var = xn9Var.R3;
            if (lm9Var != null) {
                lm9Var.d();
            }
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) kl0Var.b;
            pageblockmap.geo = messageMedia.geo;
            pageblockmap.zoom = 15;
            if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
                pageblockmap.w = 600;
                pageblockmap.h = 400;
            }
            lm9 lm9Var2 = xn9Var.R3;
            if (lm9Var2 != null) {
                lm9Var2.h();
            }
            k92Var.r0(true);
            x22Var.W(true);
            xn9Var.post(new v82(k92Var, kl0Var, (byte) 0));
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
                qx0 qx0Var = (qx0) obj3;
                jz7 jz7Var = (jz7) obj2;
                String str = (String) obj;
                if (i != 3) {
                    jz7Var.dismiss();
                }
                qx0Var.d.E.D(str, x07.C(i).toLowerCase(Locale.ROOT), false);
                return;
            default:
                jz7 jz7Var2 = (jz7) obj3;
                s32 s32Var = (s32) obj2;
                String str2 = (String) obj;
                if (i != 3) {
                    jz7Var2.dismiss();
                }
                s32Var.getWebViewContainer().D(str2, x07.C(i).toLowerCase(Locale.ROOT), false);
                return;
        }
    }

    @Override
    public final void d(fj0 fj0Var) {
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
        int i = fj0Var.a;
        if (i == 0) {
            valueOf = "OK";
        } else {
            valueOf = Integer.valueOf(i);
        }
        sb.append(valueOf);
        sb.append(" ");
        ep9.r(fj0Var.c, sb);
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void e(fv7 fv7Var, int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 1:
                rj.g(null, null, 0L, 0L, 0, (fv7) obj3, (ni) obj2, (pi) obj);
                return;
            default:
                rj.g(null, null, 0L, 0L, 0, (fv7) obj3, (wi) obj2, (xi) obj);
                return;
        }
    }

    @Override
    public final void f(y89 y89Var, int i) {
        int i2;
        FrameLayout frameLayout = (FrameLayout) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        int[] iArr = (int[]) this.d;
        if (frameLayout != null) {
            int measuredWidth = frameLayout.getMeasuredWidth();
            int measuredHeight = frameLayout.getMeasuredHeight();
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(y89Var.getMeasuredWidth(), 1073741824), 0);
            i2 = frameLayout.getMeasuredHeight() + pl.M(8.0f);
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
        } else {
            i2 = 0;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], ep9.v(52.0f, i2, i), true);
    }

    @Override
    public final boolean mo17h(float f, float f2, int i, final View view) {
        String str;
        int i2;
        final g81 g81Var = (g81) this.b;
        mc9 mc9Var = (mc9) this.c;
        e eVar = (e) this.d;
        v81 v81Var = g81Var.f;
        h81 h81Var = (h81) mc9Var.getAdapter();
        final o81 o81Var = (o81) h81Var.e.get(i);
        if (!(view instanceof m81) && !(view instanceof yoa)) {
            k81 k81Var = v81Var.G;
            if (k81Var != null) {
                k81Var.h(o81Var.c, o81Var.d, true);
            }
            return true;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(v81Var.getContext(), null);
        if (view instanceof yoa) {
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232428, qf6.M0(2131752621, null), false, null).setOnClickListener(new vh(g81Var, o81Var, h81Var, mc9Var, view, (byte) 2));
            str = null;
        } else if (((m81) view).b.getChildAt(0) instanceof kka) {
            str = null;
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232306, qf6.M0(2131746934, null), false, null).setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    View view3 = view;
                    o81 o81Var2 = o81Var;
                    g81 g81Var2 = g81Var;
                    switch (b) {
                        case 0:
                            g81Var2.f.b(o81Var2.d, (m81) view3);
                            m8 m8Var = g81Var2.a;
                            if (m8Var != null) {
                                m8Var.d(true);
                                return;
                            }
                            return;
                        default:
                            g81Var2.f.b(o81Var2.d, (m81) view3);
                            m8 m8Var2 = g81Var2.a;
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
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232428, qf6.M0(2131752621, null), false, null).setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    View view3 = view;
                    o81 o81Var2 = o81Var;
                    g81 g81Var2 = g81Var;
                    switch (b) {
                        case 0:
                            g81Var2.f.b(o81Var2.d, (m81) view3);
                            m8 m8Var = g81Var2.a;
                            if (m8Var != null) {
                                m8Var.d(true);
                                return;
                            }
                            return;
                        default:
                            g81Var2.f.b(o81Var2.d, (m81) view3);
                            m8 m8Var2 = g81Var2.a;
                            if (m8Var2 != null) {
                                m8Var2.d(true);
                                return;
                            }
                            return;
                    }
                }
            });
        }
        b81 b81Var = o81Var.d;
        if (b81Var.b != 0 && b81Var.g != 0) {
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232430, qf6.M0(2131743188, str), false, null).setOnClickListener(new c0(g81Var, o81Var, eVar, (byte) 12));
        }
        if (!v81Var.h.j.contains(o81Var.d)) {
            i2 = 2131745385;
        } else {
            i2 = 2131751415;
        }
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232365, qf6.M0(i2, str), false, null).setOnClickListener(new t(g81Var, o81Var, (byte) 28));
        g81Var.a = rj.N(eVar, actionBarPopupWindow$ActionBarPopupWindowLayout, view, (int) f, (int) f2);
        v81Var.getRootView().dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        return true;
    }

    @Override
    public final void j(cd0 cd0Var) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        mv1 mv1Var = (mv1) this.b;
        switch (b) {
            case 15:
                md2 md2Var = (md2) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                int ordinal = cd0Var.ordinal();
                if (ordinal != 0) {
                    if (ordinal != 3) {
                        if (ordinal != 4) {
                            if (ordinal == 5) {
                                mv1Var.a.Ca(user);
                                return;
                            }
                            return;
                        }
                        mv1Var.c(user);
                        return;
                    }
                    mv1Var.k(md2Var, user);
                    return;
                }
                mv1Var.n(user, false);
                return;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                md2 md2Var2 = (md2) obj;
                int ordinal2 = cd0Var.ordinal();
                if (ordinal2 != 0) {
                    if (ordinal2 != 1 && ordinal2 != 2) {
                        if (ordinal2 != 4) {
                            if (ordinal2 == 5) {
                                mv1Var.a.Aa(chat);
                                return;
                            }
                            return;
                        }
                        mv1Var.a(chat);
                        return;
                    }
                    mv1Var.j(md2Var2, chat, 0, false);
                    return;
                }
                mv1Var.m(chat);
                return;
        }
    }

    @Override
    public final void k(int i) {
        pj pjVar = (pj) this.b;
        boolean[] zArr = (boolean[]) this.c;
        rfd rfdVar = (rfd) this.d;
        if (i == 1) {
            pjVar.y(2147483646, 0, zArr[0]);
            ((ly0) rfdVar.a).w0.run();
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        String str = null;
        switch (this.a) {
            case 5:
                Activity activity = (Activity) this.b;
                boolean[] zArr = (boolean[]) this.c;
                xu0 xu0Var = (xu0) this.d;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    activity.startActivity(intent);
                } catch (Exception e) {
                    ve4.g(e, true);
                }
                zArr[0] = true;
                Boolean bool = Boolean.FALSE;
                xu0Var.a(bool, bool);
                return;
            case 6:
                boolean[] zArr2 = (boolean[]) this.c;
                JsPromptResult jsPromptResult = (JsPromptResult) this.b;
                aw3 aw3Var = (aw3) this.d;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    jsPromptResult.confirm(aw3Var.getText().toString());
                    return;
                }
                return;
            case 8:
                ((boolean[]) this.c)[0] = true;
                ((qic) this.b).a(Boolean.FALSE);
                ((qd[]) this.d)[0].dismiss();
                return;
            case 17:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                u87 u87Var = (u87) this.c;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.d;
                int i2 = ChatActivityEnterView.Y7;
                Activity activity2 = chatActivityEnterView.D3;
                if (activity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                    activity2.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
                    chatActivityEnterView.X3 = u87Var;
                    chatActivityEnterView.Y3 = keyboardButtonProto;
                    return;
                }
                dda.B(chatActivityEnterView.R).n0(u87Var, keyboardButtonProto);
                return;
            case 20:
                x22 x22Var = (x22) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                int i3 = x22Var.N2;
                if (tL_attachMenuBot != null) {
                    TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
                    tL_messages_toggleBotInAttachMenu.bot = ah7.s1(i3).q1(user);
                    tL_messages_toggleBotInAttachMenu.enabled = false;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_toggleBotInAttachMenu, new yl(x22Var, tL_attachMenuBot, (byte) 19), 66);
                    return;
                }
                iw6.d0(i3).P1(user.id);
                return;
            case 22:
                q52 q52Var = (q52) this.b;
                o52 o52Var = (o52) this.c;
                ji2 ji2Var = (ji2) this.d;
                TextView textView = q52Var.j0;
                if (o52Var.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                    int i4 = -q52Var.H0;
                    q52Var.H0 = i4;
                    pl.C3(i4, o52Var, null);
                    return;
                }
                String trim = o52Var.getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    str = trim;
                }
                q52Var.E0 = str;
                q52Var.F0 = !ji2Var.b();
                if (TextUtils.isEmpty(q52Var.E0)) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(q52Var.E0);
                    textView.setVisibility(0);
                }
                q52Var.y0();
                qdVar.dismiss();
                q52Var.m0();
                return;
            case 25:
                View view = (View) this.c;
                view.setTag(null);
                ((p82) this.b).l0(view, (fn8) this.d, false);
                return;
            case 27:
                hb2 hb2Var = (hb2) this.b;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.c;
                View view2 = (View) this.d;
                kb2 kb2Var = hb2Var.a.i3;
                if (tL_username.editable) {
                    if (kb2Var.s0 == null) {
                        kb2Var.s0 = Boolean.valueOf(tL_username.active);
                    }
                    tL_username.active = !tL_username.active;
                } else {
                    TLRPC.TL_channels_toggleUsername tL_channels_toggleUsername = new TLRPC.TL_channels_toggleUsername();
                    TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                    TLRPC.Chat chat = kb2Var.Y;
                    tL_inputChannel.channel_id = chat.id;
                    tL_inputChannel.access_hash = chat.access_hash;
                    tL_channels_toggleUsername.channel = tL_inputChannel;
                    tL_channels_toggleUsername.username = tL_username.username;
                    boolean z = tL_username.active;
                    tL_channels_toggleUsername.active = !z;
                    kb2Var.getConnectionsManager().sendRequest(tL_channels_toggleUsername, new uj1(hb2Var, tL_channels_toggleUsername, tL_username, z, (byte) 2));
                    kb2Var.Q.add(tL_username.username);
                    ((tf1) view2).setLoading(true);
                }
                kb2Var.b0();
                return;
            default:
                dc2 dc2Var = (dc2) this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.d;
                if (((TLRPC.ChatFull) this.c).hidden_prehistory) {
                    dc2Var.getMessagesController().q5(chat2.id, false);
                }
                dc2Var.d0(chat2, null);
                return;
        }
    }

    @Override
    public final boolean r(sl3 sl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, r5c r5cVar) {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
        TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) this.d;
        int i3 = ChatActivityEnterView.Y7;
        cw1 cw1Var = chatActivityEnterView.E3;
        TLRPC.Message message = ((u87) this.c).k;
        long j = message.from_id.user_id;
        long j2 = message.via_bot_id;
        if (j2 != 0) {
            j = j2;
        }
        TLRPC.User X1 = ah7.s1(chatActivityEnterView.S.a).X1(Long.valueOf(j));
        if (X1 == null) {
            sl3Var.finishFragment();
            return true;
        }
        long j3 = ((oj7) arrayList.get(0)).a;
        iw6 d0 = iw6.d0(chatActivityEnterView.R);
        d0.U1(j3, 0L, "@" + mhc.p(X1) + " " + tL_inlineButtonTypeSwitchInline.query, null, null, null, null, 0L, true, false, null);
        if (j3 != chatActivityEnterView.F3) {
            if (!vh3.B(j3)) {
                Bundle bundle = new Bundle();
                if (vh3.D(j3)) {
                    bundle.putLong("user_id", j3);
                } else {
                    bundle.putLong("chat_id", -j3);
                }
                if (ah7.s1(chatActivityEnterView.S.a).C(bundle, sl3Var, null, null)) {
                    if (cw1Var.presentFragment(new cw1(bundle), true)) {
                        if (!pl.Q1()) {
                            cw1Var.removeSelfFromStack();
                        }
                    } else {
                        sl3Var.finishFragment();
                        return true;
                    }
                }
                return true;
            }
            sl3Var.finishFragment();
            return true;
        }
        sl3Var.finishFragment();
        return true;
    }

    @Override
    public final int run() {
        e eVar = (e) this.b;
        String str = (String) this.c;
        mc9 mc9Var = (mc9) this.d;
        int i = -1;
        try {
            Field declaredField = eVar.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            i = declaredField.getInt(eVar);
            ((w86) mc9Var.getLayoutManager()).g1(i, pl.M(60.0f));
            declaredField.setAccessible(false);
            return i;
        } catch (Throwable unused) {
            return i;
        }
    }

    @Override
    public final boolean t(sl3 sl3Var) {
        return false;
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
                ((cw1) obj3).x9((p87) obj2, (u87) obj, i, i2);
                return;
            case 12:
                cw1 cw1Var = (cw1) obj3;
                TLRPC.SuggestedPost suggestedPost = (TLRPC.SuggestedPost) obj2;
                u87 u87Var = (u87) obj;
                if (z) {
                    if (suggestedPost != null) {
                        starsAmount = suggestedPost.price;
                    } else {
                        starsAmount = null;
                    }
                    wj m = wj.m(starsAmount);
                    long j = i;
                    TLRPC.SuggestedPost suggestedPost2 = new TLRPC.SuggestedPost();
                    if (m != null && !m.l()) {
                        suggestedPost2.price = m.q();
                    }
                    if (j > 0) {
                        suggestedPost2.schedule_date = (int) j;
                        suggestedPost2.flags |= 1;
                    }
                    if (u87Var != null && u87Var.k != null) {
                        cw1Var.getMessagesController().e(u87Var, suggestedPost2);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                cw1 cw1Var2 = (cw1) obj3;
                cw1Var2.getClass();
                cw1Var2.zb((TLRPC.BotInlineResult) obj2, z, i, ((Long) obj).longValue());
                return;
            case 23:
                d62 d62Var = (d62) obj3;
                d62Var.F0.b((TLRPC.TL_messageMediaGeo) obj2, d62Var.G0, z, i, ((Long) obj).longValue());
                d62Var.d.W(true);
                return;
            default:
                p82 p82Var = (p82) obj3;
                p82Var.v0.a((TLRPC.TL_messageMediaToDo) obj2, null, null, null, z, i, ((Long) obj).longValue());
                p82Var.d.W(true);
                return;
        }
    }

    public qe(boolean[] zArr, Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = zArr;
        this.b = obj;
        this.d = obj2;
    }

    @Override
    public final void g() {
    }

    @Override
    public final void l(float f) {
    }

    @Override
    public final void run(long j) {
        ((hf2) this.b).k0((TLRPC.TL_inputCheckPasswordSRP) this.c, (TwoStepVerificationActivity) this.d, j);
    }
}
