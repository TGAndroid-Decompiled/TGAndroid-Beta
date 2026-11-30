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
public final class he implements m7, as7, w89, wt2, ed, y48, c99, g06, gj, u59, wb0, xj3, w42, mg7 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public he(Object obj, Object obj2, Object obj3, byte b) {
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
        String language = sc6.D0().y.getLanguage();
        if (str != null && ((!str.equals(language) || str.equals("und")) && !og9.a0().contains(str))) {
            eq0Var.setOnClickListener(new mh(cv1Var, str, language, charSequence, eq0Var, (byte) 4));
        } else {
            eq0Var.setClickable(false);
        }
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        b82 b82Var = (b82) this.b;
        mk0 mk0Var = (mk0) this.c;
        s12 s12Var = (s12) this.d;
        xk9 xk9Var = b82Var.r;
        if (messageMedia != null && messageMedia.geo != null) {
            kj9 kj9Var = xk9Var.R3;
            if (kj9Var != null) {
                kj9Var.d();
            }
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) mk0Var.b;
            pageblockmap.geo = messageMedia.geo;
            pageblockmap.zoom = 15;
            if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
                pageblockmap.w = 600;
                pageblockmap.h = 400;
            }
            kj9 kj9Var2 = xk9Var.R3;
            if (kj9Var2 != null) {
                kj9Var2.h();
            }
            b82Var.Y(true);
            s12Var.a(true);
            xk9Var.post(new m72(b82Var, mk0Var, (byte) 0));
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
                iw7 iw7Var = (iw7) obj2;
                String str = (String) obj;
                if (i != 3) {
                    iw7Var.dismiss();
                }
                sw0Var.d.E.D(str, uv6.C(i).toLowerCase(Locale.ROOT), false);
                return;
            default:
                iw7 iw7Var2 = (iw7) obj3;
                o22 o22Var = (o22) obj2;
                String str2 = (String) obj;
                if (i != 3) {
                    iw7Var2.dismiss();
                }
                o22Var.getWebViewContainer().D(str2, uv6.C(i).toLowerCase(Locale.ROOT), false);
                return;
        }
    }

    @Override
    public final boolean mo8d(float f, float f2, int i, final View view) {
        String str;
        int i2;
        final i71 i71Var = (i71) this.b;
        l99 l99Var = (l99) this.c;
        e eVar = (e) this.d;
        x71 x71Var = i71Var.f;
        j71 j71Var = (j71) l99Var.getAdapter();
        final q71 q71Var = (q71) j71Var.e.get(i);
        if (!(view instanceof o71) && !(view instanceof vla)) {
            m71 m71Var = x71Var.G;
            if (m71Var != null) {
                m71Var.g(q71Var.c, q71Var.d, true);
            }
            return true;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(x71Var.getContext(), null);
        if (view instanceof vla) {
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232428, sc6.M0(2131752621, null), false, null).setOnClickListener(new mh(i71Var, q71Var, j71Var, l99Var, view, (byte) 2));
            str = null;
        } else if (((o71) view).b.getChildAt(0) instanceof iha) {
            str = null;
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232306, sc6.M0(2131746939, null), false, null).setOnClickListener(new View.OnClickListener() {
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
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232428, sc6.M0(2131752621, null), false, null).setOnClickListener(new View.OnClickListener() {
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
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232430, sc6.M0(2131743196, str), false, null).setOnClickListener(new c0(i71Var, q71Var, eVar, (byte) 12));
        }
        if (!x71Var.h.j.contains(q71Var.d)) {
            i2 = 2131745392;
        } else {
            i2 = 2131751415;
        }
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232365, sc6.M0(i2, str), false, null).setOnClickListener(new t(i71Var, q71Var, (byte) 28));
        i71Var.a = ij.N(eVar, actionBarPopupWindow$ActionBarPopupWindowLayout, view, (int) f, (int) f2);
        x71Var.getRootView().dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        return true;
    }

    @Override
    public final void e(gi0 gi0Var) {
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
        ck9.s(gi0Var.c, sb);
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void g(int i) {
        gj gjVar = (gj) this.b;
        boolean[] zArr = (boolean[]) this.c;
        wbd wbdVar = (wbd) this.d;
        if (i == 1) {
            gjVar.y(2147483646, 0, zArr[0]);
            ((nx0) wbdVar.b).y0.run();
        }
    }

    @Override
    public final void i(cs7 cs7Var, int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 1:
                ij.g(null, null, 0L, 0L, 0, (cs7) obj3, (ei) obj2, (gi) obj);
                return;
            default:
                ij.g(null, null, 0L, 0L, 0, (cs7) obj3, (ni) obj2, (oi) obj);
                return;
        }
    }

    @Override
    public final void j(ec0 ec0Var) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        mu1 mu1Var = (mu1) this.b;
        switch (b) {
            case 15:
                ec2 ec2Var = (ec2) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                int ordinal = ec0Var.ordinal();
                if (ordinal != 0) {
                    if (ordinal != 3) {
                        if (ordinal != 4) {
                            if (ordinal == 5) {
                                mu1Var.a.Ca(user);
                                return;
                            }
                            return;
                        }
                        mu1Var.c(user);
                        return;
                    }
                    mu1Var.k(ec2Var, user);
                    return;
                }
                mu1Var.o(user, false);
                return;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                ec2 ec2Var2 = (ec2) obj;
                int ordinal2 = ec0Var.ordinal();
                if (ordinal2 != 0) {
                    if (ordinal2 != 1 && ordinal2 != 2) {
                        if (ordinal2 != 4) {
                            if (ordinal2 == 5) {
                                mu1Var.a.Aa(chat);
                                return;
                            }
                            return;
                        }
                        mu1Var.a(chat);
                        return;
                    }
                    mu1Var.j(ec2Var2, chat, 0, false);
                    return;
                }
                mu1Var.n(chat);
                return;
        }
    }

    @Override
    public final void k(w59 w59Var, int i) {
        int i2;
        FrameLayout frameLayout = (FrameLayout) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        int[] iArr = (int[]) this.d;
        if (frameLayout != null) {
            int measuredWidth = frameLayout.getMeasuredWidth();
            int measuredHeight = frameLayout.getMeasuredHeight();
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(w59Var.getMeasuredWidth(), 1073741824), 0);
            i2 = frameLayout.getMeasuredHeight() + gl.M(8.0f);
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
        } else {
            i2 = 0;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], ck9.w(52.0f, i2, i), true);
    }

    @Override
    public final boolean q(dk3 dk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, k2c k2cVar) {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
        TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) this.d;
        int i3 = ChatActivityEnterView.X7;
        cv1 cv1Var = chatActivityEnterView.E3;
        TLRPC.Message message = ((y57) this.c).k;
        long j = message.from_id.user_id;
        long j2 = message.via_bot_id;
        if (j2 != 0) {
            j = j2;
        }
        TLRPC.User X1 = ce7.s1(chatActivityEnterView.S.a).X1(Long.valueOf(j));
        if (X1 == null) {
            dk3Var.finishFragment();
            return true;
        }
        long j3 = ((qg7) arrayList.get(0)).a;
        ot6 d0 = ot6.d0(chatActivityEnterView.R);
        d0.U1(j3, 0L, "@" + cec.p(X1) + " " + tL_inlineButtonTypeSwitchInline.query, null, null, null, null, 0L, true, false, null);
        if (j3 != chatActivityEnterView.F3) {
            if (!fg3.B(j3)) {
                Bundle bundle = new Bundle();
                if (fg3.D(j3)) {
                    bundle.putLong("user_id", j3);
                } else {
                    bundle.putLong("chat_id", -j3);
                }
                if (ce7.s1(chatActivityEnterView.S.a).C(bundle, dk3Var, null, null)) {
                    if (cv1Var.presentFragment(new cv1(bundle), true)) {
                        if (!gl.P1()) {
                            cv1Var.removeSelfFromStack();
                        }
                    } else {
                        dk3Var.finishFragment();
                        return true;
                    }
                }
                return true;
            }
            dk3Var.finishFragment();
            return true;
        }
        dk3Var.finishFragment();
        return true;
    }

    @Override
    public final int run() {
        e eVar = (e) this.b;
        String str = (String) this.c;
        l99 l99Var = (l99) this.d;
        int i = -1;
        try {
            Field declaredField = eVar.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            i = declaredField.getInt(eVar);
            ((a66) l99Var.getLayoutManager()).g1(i, gl.M(60.0f));
            declaredField.setAccessible(false);
            return i;
        } catch (Throwable unused) {
            return i;
        }
    }

    @Override
    public final boolean s(dk3 dk3Var) {
        return false;
    }

    @Override
    public final void w(hd hdVar, int i) {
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
                    yc4.g(e, true);
                }
                zArr[0] = true;
                Boolean bool = Boolean.FALSE;
                yt0Var.a(bool, bool);
                return;
            case 6:
                boolean[] zArr2 = (boolean[]) this.c;
                JsPromptResult jsPromptResult = (JsPromptResult) this.b;
                hu3 hu3Var = (hu3) this.d;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    jsPromptResult.confirm(hu3Var.getText().toString());
                    return;
                }
                return;
            case 8:
                ((boolean[]) this.c)[0] = true;
                ((gfc) this.b).a(Boolean.FALSE);
                ((hd[]) this.d)[0].dismiss();
                return;
            case 17:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                y57 y57Var = (y57) this.c;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.d;
                int i2 = ChatActivityEnterView.X7;
                Activity activity2 = chatActivityEnterView.D3;
                if (activity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                    activity2.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
                    chatActivityEnterView.X3 = y57Var;
                    chatActivityEnterView.Y3 = keyboardButtonProto;
                    return;
                }
                eaa.B(chatActivityEnterView.R).n0(y57Var, keyboardButtonProto);
                return;
            case 20:
                s12 s12Var = (s12) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                int i3 = s12Var.G3;
                if (tL_attachMenuBot != null) {
                    TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
                    tL_messages_toggleBotInAttachMenu.bot = ce7.s1(i3).q1(user);
                    tL_messages_toggleBotInAttachMenu.enabled = false;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_toggleBotInAttachMenu, new pl(s12Var, tL_attachMenuBot, (byte) 19), 66);
                    return;
                }
                ot6.d0(i3).P1(user.id);
                return;
            case 22:
                m42 m42Var = (m42) this.b;
                k42 k42Var = (k42) this.c;
                bh2 bh2Var = (bh2) this.d;
                TextView textView = m42Var.V;
                if (k42Var.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                    int i4 = -m42Var.w0;
                    m42Var.w0 = i4;
                    gl.B3(i4, k42Var, null);
                    return;
                }
                String trim = k42Var.getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    str = trim;
                }
                m42Var.t0 = str;
                m42Var.u0 = !bh2Var.b();
                if (TextUtils.isEmpty(m42Var.t0)) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(m42Var.t0);
                    textView.setVisibility(0);
                }
                m42Var.j0();
                hdVar.dismiss();
                m42Var.X();
                return;
            case 25:
                View view = (View) this.c;
                view.setTag(null);
                ((g72) this.b).W(view, (bk8) this.d, false);
                return;
            case 27:
                y92 y92Var = (y92) this.b;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.c;
                View view2 = (View) this.d;
                ba2 ba2Var = y92Var.a.i3;
                if (tL_username.editable) {
                    if (ba2Var.s0 == null) {
                        ba2Var.s0 = Boolean.valueOf(tL_username.active);
                    }
                    tL_username.active = !tL_username.active;
                } else {
                    TLRPC.TL_channels_toggleUsername tL_channels_toggleUsername = new TLRPC.TL_channels_toggleUsername();
                    TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                    TLRPC.Chat chat = ba2Var.Y;
                    tL_inputChannel.channel_id = chat.id;
                    tL_inputChannel.access_hash = chat.access_hash;
                    tL_channels_toggleUsername.channel = tL_inputChannel;
                    tL_channels_toggleUsername.username = tL_username.username;
                    boolean z = tL_username.active;
                    tL_channels_toggleUsername.active = !z;
                    ba2Var.getConnectionsManager().sendRequest(tL_channels_toggleUsername, new ui1(y92Var, tL_channels_toggleUsername, tL_username, z, (byte) 2));
                    ba2Var.Q.add(tL_username.username);
                    ((te1) view2).setLoading(true);
                }
                ba2Var.Z();
                return;
            default:
                ua2 ua2Var = (ua2) this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.d;
                if (((TLRPC.ChatFull) this.c).hidden_prehistory) {
                    ua2Var.getMessagesController().p5(chat2.id, false);
                }
                ua2Var.b0(chat2, null);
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
                ((cv1) obj3).x9((t57) obj2, (y57) obj, i, i2);
                return;
            case 12:
                cv1 cv1Var = (cv1) obj3;
                cv1Var.getClass();
                cv1Var.yb((TLRPC.BotInlineResult) obj2, z, i, ((Long) obj).longValue());
                return;
            case 13:
                cv1 cv1Var2 = (cv1) obj3;
                TLRPC.SuggestedPost suggestedPost = (TLRPC.SuggestedPost) obj2;
                y57 y57Var = (y57) obj;
                if (z) {
                    if (suggestedPost != null) {
                        starsAmount = suggestedPost.price;
                    } else {
                        starsAmount = null;
                    }
                    nj m = nj.m(starsAmount);
                    long j = i;
                    TLRPC.SuggestedPost suggestedPost2 = new TLRPC.SuggestedPost();
                    if (m != null && !m.l()) {
                        suggestedPost2.price = m.q();
                    }
                    if (j > 0) {
                        suggestedPost2.schedule_date = (int) j;
                        suggestedPost2.flags |= 1;
                    }
                    if (y57Var != null && y57Var.k != null) {
                        cv1Var2.getMessagesController().e(y57Var, suggestedPost2);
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
                g72 g72Var = (g72) obj3;
                g72Var.k0.a((TLRPC.TL_messageMediaToDo) obj2, null, null, null, z, i, ((Long) obj).longValue());
                g72Var.b.a(true);
                return;
        }
    }

    public he(boolean[] zArr, Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = zArr;
        this.b = obj;
        this.d = obj2;
    }

    @Override
    public final void f() {
    }

    @Override
    public final void h(float f) {
    }

    @Override
    public final void run(long j) {
        ((yd2) this.b).i0((TLRPC.TL_inputCheckPasswordSRP) this.c, (TwoStepVerificationActivity) this.d, j);
    }
}
