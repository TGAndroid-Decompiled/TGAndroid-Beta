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
public final class ie implements m7, it7, ca9, wt2, fd, g68, ia9, j16, hj, a79, wb0, ak3, w42, ph7 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ie(Object obj, Object obj2, Object obj3, byte b) {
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
        cv1 cv1Var = (cv1) this.b;
        eq0 eq0Var = (eq0) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        String language = xd6.D0().y.getLanguage();
        if (str != null && ((!str.equals(language) || str.equals("und")) && !vh9.b0().contains(str))) {
            eq0Var.setOnClickListener(new nh(cv1Var, str, language, charSequence, eq0Var, (byte) 4));
        } else {
            eq0Var.setClickable(false);
        }
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        c82 c82Var = (c82) this.b;
        mk0 mk0Var = (mk0) this.c;
        s12 s12Var = (s12) this.d;
        em9 em9Var = c82Var.r;
        if (messageMedia != null && messageMedia.geo != null) {
            rk9 rk9Var = em9Var.R3;
            if (rk9Var != null) {
                rk9Var.d();
            }
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) mk0Var.b;
            pageblockmap.geo = messageMedia.geo;
            pageblockmap.zoom = 15;
            if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
                pageblockmap.w = 600;
                pageblockmap.h = 400;
            }
            rk9 rk9Var2 = em9Var.R3;
            if (rk9Var2 != null) {
                rk9Var2.h();
            }
            c82Var.Z(true);
            s12Var.a(true);
            em9Var.post(new n72(c82Var, mk0Var, (byte) 0));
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
                sw0 sw0Var = (sw0) obj3;
                ox7 ox7Var = (ox7) obj2;
                String str = (String) obj;
                if (i != 3) {
                    ox7Var.dismiss();
                }
                sw0Var.d.E.D(str, uv6.C(i).toLowerCase(Locale.ROOT), false);
                return;
            default:
                ox7 ox7Var2 = (ox7) obj3;
                o22 o22Var = (o22) obj2;
                String str2 = (String) obj;
                if (i != 3) {
                    ox7Var2.dismiss();
                }
                o22Var.getWebViewContainer().D(str2, uv6.C(i).toLowerCase(Locale.ROOT), false);
                return;
        }
    }

    @Override
    public final void d(gi0 gi0Var) {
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
        int i = gi0Var.a;
        if (i == 0) {
            valueOf = "OK";
        } else {
            valueOf = Integer.valueOf(i);
        }
        sb.append(valueOf);
        sb.append(" ");
        jl9.r(gi0Var.c, sb);
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void e(kt7 kt7Var, int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 1:
                jj.g(null, null, 0L, 0L, 0, (kt7) obj3, (fi) obj2, (hi) obj);
                return;
            default:
                jj.g(null, null, 0L, 0L, 0, (kt7) obj3, (oi) obj2, (pi) obj);
                return;
        }
    }

    @Override
    public final void f(c79 c79Var, int i) {
        int i2;
        FrameLayout frameLayout = (FrameLayout) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        int[] iArr = (int[]) this.d;
        if (frameLayout != null) {
            int measuredWidth = frameLayout.getMeasuredWidth();
            int measuredHeight = frameLayout.getMeasuredHeight();
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(c79Var.getMeasuredWidth(), 1073741824), 0);
            i2 = frameLayout.getMeasuredHeight() + hl.M(8.0f);
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
        } else {
            i2 = 0;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], jl9.v(52.0f, i2, i), true);
    }

    @Override
    public final boolean mo20h(float f, float f2, int i, final View view) {
        String str;
        int i2;
        final i71 i71Var = (i71) this.b;
        ra9 ra9Var = (ra9) this.c;
        e eVar = (e) this.d;
        x71 x71Var = i71Var.f;
        j71 j71Var = (j71) ra9Var.getAdapter();
        final q71 q71Var = (q71) j71Var.e.get(i);
        if (!(view instanceof o71) && !(view instanceof cna)) {
            m71 m71Var = x71Var.G;
            if (m71Var != null) {
                m71Var.g(q71Var.c, q71Var.d, true);
            }
            return true;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(x71Var.getContext(), null);
        if (view instanceof cna) {
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232428, xd6.M0(2131752621, null), false, null).setOnClickListener(new nh(i71Var, q71Var, j71Var, ra9Var, view, (byte) 2));
            str = null;
        } else if (((o71) view).b.getChildAt(0) instanceof oia) {
            str = null;
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232306, xd6.M0(2131746939, null), false, null).setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    View view3 = view;
                    q71 q71Var2 = q71Var;
                    i71 i71Var2 = i71Var;
                    switch (b) {
                        case 0:
                            i71Var2.f.b(q71Var2.d, (o71) view3);
                            m8 m8Var = i71Var2.a;
                            if (m8Var != null) {
                                m8Var.d(true);
                                return;
                            }
                            return;
                        default:
                            i71Var2.f.b(q71Var2.d, (o71) view3);
                            m8 m8Var2 = i71Var2.a;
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
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232428, xd6.M0(2131752621, null), false, null).setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    View view3 = view;
                    q71 q71Var2 = q71Var;
                    i71 i71Var2 = i71Var;
                    switch (b) {
                        case 0:
                            i71Var2.f.b(q71Var2.d, (o71) view3);
                            m8 m8Var = i71Var2.a;
                            if (m8Var != null) {
                                m8Var.d(true);
                                return;
                            }
                            return;
                        default:
                            i71Var2.f.b(q71Var2.d, (o71) view3);
                            m8 m8Var2 = i71Var2.a;
                            if (m8Var2 != null) {
                                m8Var2.d(true);
                                return;
                            }
                            return;
                    }
                }
            });
        }
        d71 d71Var = q71Var.d;
        if (d71Var.b != 0 && d71Var.g != 0) {
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232430, xd6.M0(2131743196, str), false, null).setOnClickListener(new c0(i71Var, q71Var, eVar, (byte) 12));
        }
        if (!x71Var.h.j.contains(q71Var.d)) {
            i2 = 2131745392;
        } else {
            i2 = 2131751415;
        }
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232365, xd6.M0(i2, str), false, null).setOnClickListener(new t(i71Var, q71Var, (byte) 28));
        i71Var.a = jj.N(eVar, actionBarPopupWindow$ActionBarPopupWindowLayout, view, (int) f, (int) f2);
        x71Var.getRootView().dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        return true;
    }

    @Override
    public final void j(ec0 ec0Var) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        mu1 mu1Var = (mu1) this.b;
        switch (b) {
            case 15:
                fc2 fc2Var = (fc2) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                int ordinal = ec0Var.ordinal();
                if (ordinal != 0) {
                    if (ordinal != 3) {
                        if (ordinal != 4) {
                            if (ordinal == 5) {
                                mu1Var.a.Ba(user);
                                return;
                            }
                            return;
                        }
                        mu1Var.c(user);
                        return;
                    }
                    mu1Var.l(fc2Var, user);
                    return;
                }
                mu1Var.o(user, false);
                return;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                fc2 fc2Var2 = (fc2) obj;
                int ordinal2 = ec0Var.ordinal();
                if (ordinal2 != 0) {
                    if (ordinal2 != 1 && ordinal2 != 2) {
                        if (ordinal2 != 4) {
                            if (ordinal2 == 5) {
                                mu1Var.a.za(chat);
                                return;
                            }
                            return;
                        }
                        mu1Var.a(chat);
                        return;
                    }
                    mu1Var.j(fc2Var2, chat, 0, false);
                    return;
                }
                mu1Var.n(chat);
                return;
        }
    }

    @Override
    public final void m(int i) {
        hj hjVar = (hj) this.b;
        boolean[] zArr = (boolean[]) this.c;
        pdd pddVar = (pdd) this.d;
        if (i == 1) {
            hjVar.y(2147483646, 0, zArr[0]);
            ((nx0) pddVar.b).y0.run();
        }
    }

    @Override
    public final boolean q(gk3 gk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, r3c r3cVar) {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
        TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) this.d;
        int i3 = ChatActivityEnterView.X7;
        cv1 cv1Var = chatActivityEnterView.E3;
        TLRPC.Message message = ((a77) this.c).k;
        long j = message.from_id.user_id;
        long j2 = message.via_bot_id;
        if (j2 != 0) {
            j = j2;
        }
        TLRPC.User X1 = ef7.s1(chatActivityEnterView.S.a).X1(Long.valueOf(j));
        if (X1 == null) {
            gk3Var.finishFragment();
            return true;
        }
        long j3 = ((th7) arrayList.get(0)).a;
        qu6 d0 = qu6.d0(chatActivityEnterView.R);
        d0.U1(j3, 0L, "@" + jfc.p(X1) + " " + tL_inlineButtonTypeSwitchInline.query, null, null, null, null, 0L, true, false, null);
        if (j3 != chatActivityEnterView.F3) {
            if (!ig3.B(j3)) {
                Bundle bundle = new Bundle();
                if (ig3.D(j3)) {
                    bundle.putLong("user_id", j3);
                } else {
                    bundle.putLong("chat_id", -j3);
                }
                if (ef7.s1(chatActivityEnterView.S.a).C(bundle, gk3Var, null, null)) {
                    if (cv1Var.presentFragment(new cv1(bundle), true)) {
                        if (!hl.P1()) {
                            cv1Var.removeSelfFromStack();
                        }
                    } else {
                        gk3Var.finishFragment();
                        return true;
                    }
                }
                return true;
            }
            gk3Var.finishFragment();
            return true;
        }
        gk3Var.finishFragment();
        return true;
    }

    @Override
    public final int run() {
        e eVar = (e) this.b;
        String str = (String) this.c;
        ra9 ra9Var = (ra9) this.d;
        int i = -1;
        try {
            Field declaredField = eVar.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            i = declaredField.getInt(eVar);
            ((e76) ra9Var.getLayoutManager()).g1(i, hl.M(60.0f));
            declaredField.setAccessible(false);
            return i;
        } catch (Throwable unused) {
            return i;
        }
    }

    @Override
    public final boolean s(gk3 gk3Var) {
        return false;
    }

    @Override
    public final void u(id idVar, int i) {
        String str = null;
        switch (this.a) {
            case 5:
                Activity activity = (Activity) this.b;
                boolean[] zArr = (boolean[]) this.c;
                yt0 yt0Var = (yt0) this.d;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    activity.startActivity(intent);
                } catch (Exception e) {
                    ed4.g(e, true);
                }
                zArr[0] = true;
                Boolean bool = Boolean.FALSE;
                yt0Var.a(bool, bool);
                return;
            case 6:
                boolean[] zArr2 = (boolean[]) this.c;
                JsPromptResult jsPromptResult = (JsPromptResult) this.b;
                lu3 lu3Var = (lu3) this.d;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    jsPromptResult.confirm(lu3Var.getText().toString());
                    return;
                }
                return;
            case 8:
                ((boolean[]) this.c)[0] = true;
                ((ngc) this.b).a(Boolean.FALSE);
                ((id[]) this.d)[0].dismiss();
                return;
            case 17:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                a77 a77Var = (a77) this.c;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.d;
                int i2 = ChatActivityEnterView.X7;
                Activity activity2 = chatActivityEnterView.D3;
                if (activity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                    activity2.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
                    chatActivityEnterView.X3 = a77Var;
                    chatActivityEnterView.Y3 = keyboardButtonProto;
                    return;
                }
                kba.B(chatActivityEnterView.R).n0(a77Var, keyboardButtonProto);
                return;
            case 20:
                s12 s12Var = (s12) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                int i3 = s12Var.G3;
                if (tL_attachMenuBot != null) {
                    TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
                    tL_messages_toggleBotInAttachMenu.bot = ef7.s1(i3).q1(user);
                    tL_messages_toggleBotInAttachMenu.enabled = false;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_toggleBotInAttachMenu, new ql(s12Var, tL_attachMenuBot, (byte) 19), 66);
                    return;
                }
                qu6.d0(i3).P1(user.id);
                return;
            case 22:
                m42 m42Var = (m42) this.b;
                k42 k42Var = (k42) this.c;
                ch2 ch2Var = (ch2) this.d;
                TextView textView = m42Var.V;
                if (k42Var.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                    int i4 = -m42Var.w0;
                    m42Var.w0 = i4;
                    hl.B3(i4, k42Var, null);
                    return;
                }
                String trim = k42Var.getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    str = trim;
                }
                m42Var.t0 = str;
                m42Var.u0 = !ch2Var.b();
                if (TextUtils.isEmpty(m42Var.t0)) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(m42Var.t0);
                    textView.setVisibility(0);
                }
                m42Var.k0();
                idVar.dismiss();
                m42Var.Y();
                return;
            case 25:
                View view = (View) this.c;
                view.setTag(null);
                ((h72) this.b).W(view, (kl8) this.d, false);
                return;
            case 27:
                z92 z92Var = (z92) this.b;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.c;
                View view2 = (View) this.d;
                ca2 ca2Var = z92Var.a.i3;
                if (tL_username.editable) {
                    if (ca2Var.s0 == null) {
                        ca2Var.s0 = Boolean.valueOf(tL_username.active);
                    }
                    tL_username.active = !tL_username.active;
                } else {
                    TLRPC.TL_channels_toggleUsername tL_channels_toggleUsername = new TLRPC.TL_channels_toggleUsername();
                    TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                    TLRPC.Chat chat = ca2Var.Y;
                    tL_inputChannel.channel_id = chat.id;
                    tL_inputChannel.access_hash = chat.access_hash;
                    tL_channels_toggleUsername.channel = tL_inputChannel;
                    tL_channels_toggleUsername.username = tL_username.username;
                    boolean z = tL_username.active;
                    tL_channels_toggleUsername.active = !z;
                    ca2Var.getConnectionsManager().sendRequest(tL_channels_toggleUsername, new ui1(z92Var, tL_channels_toggleUsername, tL_username, z, (byte) 2));
                    ca2Var.Q.add(tL_username.username);
                    ((te1) view2).setLoading(true);
                }
                ca2Var.a0();
                return;
            default:
                va2 va2Var = (va2) this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.d;
                if (((TLRPC.ChatFull) this.c).hidden_prehistory) {
                    va2Var.getMessagesController().p5(chat2.id, false);
                }
                va2Var.c0(chat2, null);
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
                ((cv1) obj3).w9((v67) obj2, (a77) obj, i, i2);
                return;
            case 12:
                cv1 cv1Var = (cv1) obj3;
                cv1Var.getClass();
                cv1Var.yb((TLRPC.BotInlineResult) obj2, z, i, ((Long) obj).longValue());
                return;
            case 13:
                cv1 cv1Var2 = (cv1) obj3;
                TLRPC.SuggestedPost suggestedPost = (TLRPC.SuggestedPost) obj2;
                a77 a77Var = (a77) obj;
                if (z) {
                    if (suggestedPost != null) {
                        starsAmount = suggestedPost.price;
                    } else {
                        starsAmount = null;
                    }
                    oj m = oj.m(starsAmount);
                    long j = i;
                    TLRPC.SuggestedPost suggestedPost2 = new TLRPC.SuggestedPost();
                    if (m != null && !m.l()) {
                        suggestedPost2.price = m.q();
                    }
                    if (j > 0) {
                        suggestedPost2.schedule_date = (int) j;
                        suggestedPost2.flags |= 1;
                    }
                    if (a77Var != null && a77Var.k != null) {
                        cv1Var2.getMessagesController().e(a77Var, suggestedPost2);
                        return;
                    }
                    return;
                }
                return;
            case 23:
                x42 x42Var = (x42) obj3;
                x42Var.o0.b((TLRPC.TL_messageMediaGeo) obj2, x42Var.p0, z, i, ((Long) obj).longValue());
                x42Var.b.a(true);
                return;
            default:
                h72 h72Var = (h72) obj3;
                h72Var.k0.a((TLRPC.TL_messageMediaToDo) obj2, null, null, null, z, i, ((Long) obj).longValue());
                h72Var.b.a(true);
                return;
        }
    }

    public ie(boolean[] zArr, Object obj, Object obj2, byte b) {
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
        ((zd2) this.b).j0((TLRPC.TL_inputCheckPasswordSRP) this.c, (TwoStepVerificationActivity) this.d, j);
    }
}
