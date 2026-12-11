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
public final class bf implements o7, mx7, je9, rv2, ud, la8, pe9, t46, ak, kb9, ed0, ul3, g62, tk7 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public bf(Object obj, Object obj2, Object obj3, byte b) {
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
        hw1 hw1Var = (hw1) this.b;
        nr0 nr0Var = (nr0) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        String language = jh6.D0().y.getLanguage();
        if (str != null && ((!str.equals(language) || str.equals("und")) && !sl9.d0().contains(str))) {
            nr0Var.setOnClickListener(new gi(hw1Var, str, language, charSequence, nr0Var, (byte) 4));
        } else {
            nr0Var.setClickable(false);
        }
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        q92 q92Var = (q92) this.b;
        wl0 wl0Var = (wl0) this.c;
        b32 b32Var = (b32) this.d;
        cq9 cq9Var = q92Var.K;
        if (messageMedia != null && messageMedia.geo != null) {
            oo9 oo9Var = cq9Var.S3;
            if (oo9Var != null) {
                oo9Var.d();
            }
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) wl0Var.b;
            pageblockmap.geo = messageMedia.geo;
            pageblockmap.zoom = 15;
            if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
                pageblockmap.w = 600;
                pageblockmap.h = 400;
            }
            oo9 oo9Var2 = cq9Var.S3;
            if (oo9Var2 != null) {
                oo9Var2.h();
            }
            q92Var.r0(true);
            b32Var.W(true);
            cq9Var.post(new b92(q92Var, wl0Var, (byte) 0));
        }
    }

    @Override
    public final boolean mo14c(float f, float f2, int i, final View view) {
        String str;
        int i2;
        final q81 q81Var = (q81) this.b;
        ye9 ye9Var = (ye9) this.c;
        e eVar = (e) this.d;
        g91 g91Var = q81Var.f;
        r81 r81Var = (r81) ye9Var.getAdapter();
        final z81 z81Var = (z81) r81Var.e.get(i);
        if (!(view instanceof x81) && !(view instanceof hra)) {
            v81 v81Var = g91Var.G;
            if (v81Var != null) {
                v81Var.k(z81Var.c, z81Var.d, true);
            }
            return true;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(g91Var.getContext(), null);
        if (view instanceof hra) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232430, jh6.M0(2131752623, null), false, null).setOnClickListener(new gi(q81Var, z81Var, r81Var, ye9Var, view, (byte) 2));
            str = null;
        } else if (((x81) view).b.getChildAt(0) instanceof rma) {
            str = null;
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232308, jh6.M0(2131746878, null), false, null).setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    View view3 = view;
                    z81 z81Var2 = z81Var;
                    q81 q81Var2 = q81Var;
                    switch (b) {
                        case 0:
                            q81Var2.f.b(z81Var2.d, (x81) view3);
                            o8 o8Var = q81Var2.a;
                            if (o8Var != null) {
                                o8Var.d(true);
                                return;
                            }
                            return;
                        default:
                            q81Var2.f.b(z81Var2.d, (x81) view3);
                            o8 o8Var2 = q81Var2.a;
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
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232430, jh6.M0(2131752623, null), false, null).setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    View view3 = view;
                    z81 z81Var2 = z81Var;
                    q81 q81Var2 = q81Var;
                    switch (b) {
                        case 0:
                            q81Var2.f.b(z81Var2.d, (x81) view3);
                            o8 o8Var = q81Var2.a;
                            if (o8Var != null) {
                                o8Var.d(true);
                                return;
                            }
                            return;
                        default:
                            q81Var2.f.b(z81Var2.d, (x81) view3);
                            o8 o8Var2 = q81Var2.a;
                            if (o8Var2 != null) {
                                o8Var2.d(true);
                                return;
                            }
                            return;
                    }
                }
            });
        }
        l81 l81Var = z81Var.d;
        if (l81Var.b != 0 && l81Var.g != 0) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232432, jh6.M0(2131743123, str), false, null).setOnClickListener(new c0(q81Var, z81Var, eVar, (byte) 12));
        }
        if (!g91Var.h.j.contains(z81Var.d)) {
            i2 = 2131745322;
        } else {
            i2 = 2131751417;
        }
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232367, jh6.M0(i2, str), false, null).setOnClickListener(new t(q81Var, z81Var, (byte) 28));
        q81Var.a = ck.N(eVar, actionBarPopupWindow$ActionBarPopupWindowLayout, view, (int) f, (int) f2);
        g91Var.getRootView().dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        return true;
    }

    @Override
    public final void d(int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                ay0 ay0Var = (ay0) obj3;
                s18 s18Var = (s18) obj2;
                String str = (String) obj;
                if (i != 3) {
                    s18Var.dismiss();
                }
                ay0Var.d.E.D(str, xz6.C(i).toLowerCase(Locale.ROOT), false);
                return;
            default:
                s18 s18Var2 = (s18) obj3;
                w32 w32Var = (w32) obj2;
                String str2 = (String) obj;
                if (i != 3) {
                    s18Var2.dismiss();
                }
                w32Var.getWebViewContainer().D(str2, xz6.C(i).toLowerCase(Locale.ROOT), false);
                return;
        }
    }

    @Override
    public final void e(qj0 qj0Var) {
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
        int i = qj0Var.a;
        if (i == 0) {
            valueOf = "OK";
        } else {
            valueOf = Integer.valueOf(i);
        }
        sb.append(valueOf);
        sb.append(" ");
        gp9.s(qj0Var.c, sb);
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void f(mb9 mb9Var, int i) {
        int i2;
        FrameLayout frameLayout = (FrameLayout) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        int[] iArr = (int[]) this.d;
        if (frameLayout != null) {
            int measuredWidth = frameLayout.getMeasuredWidth();
            int measuredHeight = frameLayout.getMeasuredHeight();
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(mb9Var.getMeasuredWidth(), 1073741824), 0);
            i2 = frameLayout.getMeasuredHeight() + am.M(8.0f);
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
        } else {
            i2 = 0;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], gp9.w(52.0f, i2, i), true);
    }

    @Override
    public final void h(md0 md0Var) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        rv1 rv1Var = (rv1) this.b;
        switch (b) {
            case 15:
                td2 td2Var = (td2) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                int ordinal = md0Var.ordinal();
                if (ordinal != 0) {
                    if (ordinal != 3) {
                        if (ordinal != 4) {
                            if (ordinal == 5) {
                                rv1Var.a.Da(user);
                                return;
                            }
                            return;
                        }
                        rv1Var.c(user);
                        return;
                    }
                    rv1Var.j(td2Var, user);
                    return;
                }
                rv1Var.m(user, false);
                return;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                td2 td2Var2 = (td2) obj;
                int ordinal2 = md0Var.ordinal();
                if (ordinal2 != 0) {
                    if (ordinal2 != 1 && ordinal2 != 2) {
                        if (ordinal2 != 4) {
                            if (ordinal2 == 5) {
                                rv1Var.a.Ba(chat);
                                return;
                            }
                            return;
                        }
                        rv1Var.a(chat);
                        return;
                    }
                    rv1Var.i(td2Var2, chat, 0, false);
                    return;
                }
                rv1Var.l(chat);
                return;
        }
    }

    @Override
    public final void i(ox7 ox7Var, int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 1:
                ck.g(null, null, 0L, 0L, 0, (ox7) obj3, (yi) obj2, (aj) obj);
                return;
            default:
                ck.g(null, null, 0L, 0L, 0, (ox7) obj3, (hj) obj2, (ij) obj);
                return;
        }
    }

    @Override
    public final void j(int i) {
        ak akVar = (ak) this.b;
        boolean[] zArr = (boolean[]) this.c;
        xhd xhdVar = (xhd) this.d;
        if (i == 1) {
            akVar.s(2147483646, 0, zArr[0]);
            ((vy0) xhdVar.a).w0.run();
        }
    }

    @Override
    public final void p(ce ceVar, int i) {
        String str = null;
        switch (this.a) {
            case 5:
                Activity activity = (Activity) this.b;
                boolean[] zArr = (boolean[]) this.c;
                hv0 hv0Var = (hv0) this.d;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    activity.startActivity(intent);
                } catch (Exception e) {
                    lf4.g(e, true);
                }
                zArr[0] = true;
                Boolean bool = Boolean.FALSE;
                hv0Var.a(bool, bool);
                return;
            case 6:
                boolean[] zArr2 = (boolean[]) this.c;
                JsPromptResult jsPromptResult = (JsPromptResult) this.b;
                hw3 hw3Var = (hw3) this.d;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    jsPromptResult.confirm(hw3Var.getText().toString());
                    return;
                }
                return;
            case 8:
                ((boolean[]) this.c)[0] = true;
                ((xkc) this.b).a(Boolean.FALSE);
                ((ce[]) this.d)[0].dismiss();
                return;
            case 17:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                ca7 ca7Var = (ca7) this.c;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.d;
                int i2 = ChatActivityEnterView.W7;
                Activity activity2 = chatActivityEnterView.D3;
                if (activity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                    activity2.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
                    chatActivityEnterView.X3 = ca7Var;
                    chatActivityEnterView.Y3 = keyboardButtonProto;
                    return;
                }
                ifa.B(chatActivityEnterView.R).n0(ca7Var, keyboardButtonProto);
                return;
            case 20:
                b32 b32Var = (b32) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                int i3 = b32Var.N2;
                if (tL_attachMenuBot != null) {
                    TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
                    tL_messages_toggleBotInAttachMenu.bot = li7.s1(i3).q1(user);
                    tL_messages_toggleBotInAttachMenu.enabled = false;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_toggleBotInAttachMenu, new jm(b32Var, tL_attachMenuBot, (byte) 19), 66);
                    return;
                }
                rx6.d0(i3).P1(user.id);
                return;
            case 22:
                u52 u52Var = (u52) this.b;
                s52 s52Var = (s52) this.c;
                ri2 ri2Var = (ri2) this.d;
                TextView textView = u52Var.j0;
                if (s52Var.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                    int i4 = -u52Var.H0;
                    u52Var.H0 = i4;
                    am.D3(i4, s52Var, null);
                    return;
                }
                String trim = s52Var.getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    str = trim;
                }
                u52Var.E0 = str;
                u52Var.F0 = !ri2Var.b();
                if (TextUtils.isEmpty(u52Var.E0)) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(u52Var.E0);
                    textView.setVisibility(0);
                }
                u52Var.y0();
                ceVar.dismiss();
                u52Var.m0();
                return;
            case 25:
                View view = (View) this.c;
                view.setTag(null);
                ((v82) this.b).l0(view, (qp8) this.d, false);
                return;
            case 27:
                ob2 ob2Var = (ob2) this.b;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.c;
                View view2 = (View) this.d;
                rb2 rb2Var = ob2Var.a.j3;
                if (tL_username.editable) {
                    if (rb2Var.s0 == null) {
                        rb2Var.s0 = Boolean.valueOf(tL_username.active);
                    }
                    tL_username.active = !tL_username.active;
                } else {
                    TLRPC.TL_channels_toggleUsername tL_channels_toggleUsername = new TLRPC.TL_channels_toggleUsername();
                    TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                    TLRPC.Chat chat = rb2Var.Y;
                    tL_inputChannel.channel_id = chat.id;
                    tL_inputChannel.access_hash = chat.access_hash;
                    tL_channels_toggleUsername.channel = tL_inputChannel;
                    tL_channels_toggleUsername.username = tL_username.username;
                    boolean z = tL_username.active;
                    tL_channels_toggleUsername.active = !z;
                    rb2Var.getConnectionsManager().sendRequest(tL_channels_toggleUsername, new bk1(ob2Var, tL_channels_toggleUsername, tL_username, z, (byte) 2));
                    rb2Var.Q.add(tL_username.username);
                    ((ag1) view2).setLoading(true);
                }
                rb2Var.c0();
                return;
            default:
                kc2 kc2Var = (kc2) this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.d;
                if (((TLRPC.ChatFull) this.c).hidden_prehistory) {
                    kc2Var.getMessagesController().q5(chat2.id, false);
                }
                kc2Var.e0(chat2, null);
                return;
        }
    }

    @Override
    public final int run() {
        e eVar = (e) this.b;
        String str = (String) this.c;
        ye9 ye9Var = (ye9) this.d;
        int i = -1;
        try {
            Field declaredField = eVar.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            i = declaredField.getInt(eVar);
            ((pa6) ye9Var.getLayoutManager()).g1(i, am.M(60.0f));
            declaredField.setAccessible(false);
            return i;
        } catch (Throwable unused) {
            return i;
        }
    }

    @Override
    public final void s(int i, int i2, boolean z) {
        TL_stars.StarsAmount starsAmount;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 11:
                ((hw1) obj3).y9((x97) obj2, (ca7) obj, i, i2);
                return;
            case 12:
                hw1 hw1Var = (hw1) obj3;
                hw1Var.getClass();
                hw1Var.Ab((TLRPC.BotInlineResult) obj2, z, i, ((Long) obj).longValue());
                return;
            case 13:
                hw1 hw1Var2 = (hw1) obj3;
                TLRPC.SuggestedPost suggestedPost = (TLRPC.SuggestedPost) obj2;
                ca7 ca7Var = (ca7) obj;
                if (z) {
                    if (suggestedPost != null) {
                        starsAmount = suggestedPost.price;
                    } else {
                        starsAmount = null;
                    }
                    hk m = hk.m(starsAmount);
                    long j = i;
                    TLRPC.SuggestedPost suggestedPost2 = new TLRPC.SuggestedPost();
                    if (m != null && !m.l()) {
                        suggestedPost2.price = m.q();
                    }
                    if (j > 0) {
                        suggestedPost2.schedule_date = (int) j;
                        suggestedPost2.flags |= 1;
                    }
                    if (ca7Var != null && ca7Var.k != null) {
                        hw1Var2.getMessagesController().e(ca7Var, suggestedPost2);
                        return;
                    }
                    return;
                }
                return;
            case 23:
                i62 i62Var = (i62) obj3;
                i62Var.F0.b((TLRPC.TL_messageMediaGeo) obj2, i62Var.G0, z, i, ((Long) obj).longValue());
                i62Var.d.W(true);
                return;
            default:
                v82 v82Var = (v82) obj3;
                v82Var.v0.c((TLRPC.TL_messageMediaToDo) obj2, null, null, null, z, i, ((Long) obj).longValue());
                v82Var.d.W(true);
                return;
        }
    }

    @Override
    public final boolean t(am3 am3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, z7c z7cVar) {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
        TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) this.d;
        int i3 = ChatActivityEnterView.W7;
        hw1 hw1Var = chatActivityEnterView.E3;
        TLRPC.Message message = ((ca7) this.c).k;
        long j = message.from_id.user_id;
        long j2 = message.via_bot_id;
        if (j2 != 0) {
            j = j2;
        }
        TLRPC.User X1 = li7.s1(chatActivityEnterView.S.a).X1(Long.valueOf(j));
        if (X1 == null) {
            am3Var.finishFragment();
            return true;
        }
        long j3 = ((yk7) arrayList.get(0)).a;
        rx6 d0 = rx6.d0(chatActivityEnterView.R);
        d0.U1(j3, 0L, "@" + rjc.p(X1) + " " + tL_inlineButtonTypeSwitchInline.query, null, null, null, null, 0L, true, false, null);
        if (j3 != chatActivityEnterView.F3) {
            if (!fi3.B(j3)) {
                Bundle bundle = new Bundle();
                if (fi3.D(j3)) {
                    bundle.putLong("user_id", j3);
                } else {
                    bundle.putLong("chat_id", -j3);
                }
                if (li7.s1(chatActivityEnterView.S.a).C(bundle, am3Var, null, null)) {
                    if (hw1Var.presentFragment(new hw1(bundle), true)) {
                        if (!am.R1()) {
                            hw1Var.removeSelfFromStack();
                        }
                    } else {
                        am3Var.finishFragment();
                        return true;
                    }
                }
                return true;
            }
            am3Var.finishFragment();
            return true;
        }
        am3Var.finishFragment();
        return true;
    }

    @Override
    public final boolean u(am3 am3Var) {
        return false;
    }

    public bf(boolean[] zArr, Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = zArr;
        this.b = obj;
        this.d = obj2;
    }

    @Override
    public final void g() {
    }

    @Override
    public final void n(float f) {
    }

    @Override
    public final void run(long j) {
        ((of2) this.b).l0((TLRPC.TL_inputCheckPasswordSRP) this.c, (TwoStepVerificationActivity) this.d, j);
    }
}
