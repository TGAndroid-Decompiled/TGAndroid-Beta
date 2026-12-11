package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ProfileActivity;
public final class ek1 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public ek1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        rvb rvbVar;
        int[] iArr;
        xl5 xl5Var;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        String str;
        String a0;
        TLRPC.Chat M0;
        zx1 zx1Var;
        byte b = this.a;
        ca7 ca7Var = null;
        boolean z = true;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((sk1) obj2).E((TLRPC.TL_payments_starsRevenueStats) obj);
                return;
            case 1:
                vk1 vk1Var = (vk1) obj2;
                uk1 uk1Var = (uk1) obj;
                td2 td2Var = vk1Var.a;
                uk1 uk1Var2 = vk1Var.E;
                if (uk1Var == uk1Var2) {
                    uk1Var2.n.c(false);
                    uk1 uk1Var3 = vk1Var.E;
                    if (uk1Var3.g) {
                        if (td2Var.getDelegate() != null) {
                            td2Var.getDelegate().k2();
                        }
                    } else {
                        TLObject tLObject = uk1Var3.o;
                        td2 td2Var2 = vk1Var.a;
                        if (td2Var2.getDelegate() != null) {
                            td2Var2.getDelegate().G1(td2Var2, tLObject, true);
                        }
                    }
                }
                vk1Var.E = null;
                vk1Var.F = null;
                vk1Var.A = false;
                vk1Var.z = false;
                vk1Var.x.c(false);
                VelocityTracker velocityTracker = vk1Var.C;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    vk1Var.C = null;
                    return;
                }
                return;
            case 2:
                mm1 mm1Var = (mm1) obj2;
                mm1Var.f1.j(mm1Var, ((TLRPC.TL_messageActionGiftCode) obj).slug);
                return;
            case 3:
                mm1 mm1Var2 = (mm1) obj2;
                TL_payments.TL_resolveStarGiftOffer tL_resolveStarGiftOffer = new TL_payments.TL_resolveStarGiftOffer();
                tL_resolveStarGiftOffer.offer_msg_id = mm1Var2.getMessageObject().f1();
                tL_resolveStarGiftOffer.decline = true;
                ConnectionsManager.getInstance(mm1Var2.H).sendRequestTyped(tL_resolveStarGiftOffer, new og2(mm1Var2, (e) obj, (byte) 4));
                return;
            case 4:
                m41.b0((e) obj2).g0((TLRPC.TL_error) obj, false);
                return;
            case 5:
                hw1 hw1Var = (hw1) obj2;
                rvb[] rvbVarArr = (rvb[]) obj;
                if (!hw1Var.mc && (rvbVar = rvbVarArr[0]) != null) {
                    rvbVarArr[0] = null;
                    if (hw1Var.y0 == rvbVar) {
                        hw1Var.y0 = null;
                    }
                    am.E2(rvbVar);
                    return;
                }
                return;
            case 6:
                hw1 hw1Var2 = (hw1) obj2;
                td2 td2Var3 = (td2) obj;
                td2Var3.getLocationInWindow(new int[2]);
                hw1Var2.O1.setTranslationY(td2Var3.getTimeY() + ((iArr[1] - xl5Var.getTop()) - am.M(120.0f)));
                hw1Var2.O1.p(0.0f, ((((-am.M(16.0f)) + iArr[0]) + td2Var3.R9) + td2Var3.P9) - (td2Var3.S9 / 2.0f));
                hw1Var2.O1.w();
                return;
            case 7:
                ((qv0) obj2).a((TLRPC.User) obj);
                return;
            case 8:
                ((hw1) obj2).r9((TLRPC.TL_inlineBotWebView) obj);
                return;
            case 9:
                hw1 hw1Var3 = (hw1) obj2;
                hw1Var3.getClass();
                hw1Var3.presentFragment(ProfileActivity.b3(((TLRPC.User[]) obj)[0].id));
                return;
            case 10:
                ((hw1) obj2).Ea((uz5) obj);
                return;
            case 11:
                hw1 hw1Var4 = (hw1) obj2;
                Activity parentActivity = hw1Var4.getParentActivity();
                String str2 = ((TLRPC.TL_bankCardOpenUrl) obj).url;
                if (hw1Var4.y8 != 0) {
                    z = false;
                }
                v11.r(parentActivity, Uri.parse(str2), z, false);
                return;
            case 12:
                ((hw1) obj2).w9((TLRPC.TL_messages_sendScheduledMessages) obj);
                return;
            case 13:
                hw1 hw1Var5 = (hw1) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                hw1Var5.getClass();
                if (tL_error.text.startsWith("SLOWMODE_WAIT_")) {
                    ck.t0(jh6.M0(2131744952, null), hw1Var5);
                    return;
                } else if (tL_error.text.equals("CHAT_SEND_MEDIA_FORBIDDEN")) {
                    ck.t0(jh6.M0(2131753940, null), hw1Var5);
                    return;
                } else {
                    ck.t0(tL_error.text, hw1Var5);
                    return;
                }
            case 14:
                ((hw1) obj2).A6((sp1) obj);
                return;
            case 15:
                hw1 hw1Var6 = (hw1) obj2;
                int[] iArr2 = (int[]) obj;
                if (iArr2[0] != 0) {
                    hw1Var6.getConnectionsManager().cancelRequest(iArr2[0], true);
                    iArr2[0] = 0;
                    return;
                }
                return;
            case 16:
                ((hw1) obj2).Ba((TLRPC.Chat) obj);
                return;
            case 17:
                vn6 vn6Var = (vn6) obj2;
                p pVar = (p) obj;
                if (vn6Var.m() == 1 && vn6Var.n(0) != null && ((ArrayList) vn6Var.n(0)).size() == 1) {
                    ca7Var = (ca7) ((ArrayList) vn6Var.n(0)).get(0);
                }
                if (ca7Var != null && (message = ca7Var.k) != null && (messageMedia = message.media) != null && (webPage = messageMedia.webpage) != null && webPage.attributes != null) {
                    for (int i = 0; i < ca7Var.k.media.webpage.attributes.size(); i++) {
                        TLRPC.WebPageAttribute webPageAttribute = ca7Var.k.media.webpage.attributes.get(i);
                        if ((webPageAttribute instanceof TLRPC.TL_webPageAttributeStory) && ((TLRPC.TL_webPageAttributeStory) webPageAttribute).storyItem != null) {
                            am.f3(new ek1(pVar, ca7Var.k.media.webpage, (byte) 18));
                            return;
                        }
                    }
                }
                am.f3(new jp1(pVar, (byte) 3));
                return;
            case 18:
                ((p) obj2).a(Boolean.TRUE, (TLRPC.WebPage) obj);
                return;
            case 19:
                hw1 hw1Var7 = (hw1) obj2;
                View view = (View) obj;
                if (hw1Var7.getParentActivity() != null) {
                    hw1Var7.Z0.setPadding(am.M(7.33f), 0, am.M(7.33f), 0);
                    hw1Var7.Z0.l(hw1Var7.L);
                    hw1Var7.Z0.r(16.0f);
                    hw1Var7.Z0.q(true);
                    hw1Var7.Z0.u(jh6.M0(2131753089, null));
                    hw1Var7.Z0.o(0.0f, 96.0f);
                    hw1Var7.Z0.setTranslationY(am.M(10.0f) + ((view.getTop() - hw1Var7.db) - hw1Var7.m1.getHeight()));
                    hw1Var7.m1.addView(hw1Var7.Z0, b1f.e(-1, 100, 87));
                    xl5 xl5Var2 = hw1Var7.Z0;
                    xl5Var2.r0 = new wz(hw1Var7, (byte) 2);
                    xl5Var2.w();
                    zl5.x.b();
                    return;
                }
                return;
            case 20:
                ((hw1) obj2).m1.removeView((nt1) obj);
                return;
            case 21:
                ca7 ca7Var2 = (ca7) obj;
                hw1 hw1Var8 = ((ir1) obj2).s;
                SparseArray[] sparseArrayArr = hw1Var8.G6;
                ca7 ca7Var3 = (ca7) sparseArrayArr[0].get(ca7Var2.f1());
                if (ca7Var3 != null && ca7Var3 != ca7Var2) {
                    ca7 ca7Var4 = (ca7) sparseArrayArr[0].get(ca7Var2.f1());
                    ca7Var4.k.reactions = ca7Var2.k.reactions;
                    ca7Var2 = ca7Var4;
                }
                hw1Var8.bd(ca7Var2, true);
                oc9.f();
                return;
            case 22:
                mm1 mm1Var3 = (mm1) obj;
                hw1 hw1Var9 = ((lu1) ((iu1) obj2).f).a.R;
                int i2 = hw1.Qd;
                hw1Var9.ib();
                mm1Var3.getMessageObject().r = false;
                mm1Var3.invalidate();
                return;
            case 23:
                xl5 xl5Var3 = (xl5) obj;
                hw1 hw1Var10 = ((rv1) obj2).a;
                hw1Var10.m1.removeView(xl5Var3);
                if (xl5Var3 == hw1Var10.P1) {
                    hw1Var10.P1 = null;
                    return;
                }
                return;
            case 24:
                Long l = (Long) obj;
                hw1 hw1Var11 = ((lv1) obj2).R2.a;
                if (l.longValue() < 0 && (M0 = hw1Var11.getMessagesController().M0(Long.valueOf(-l.longValue()))) != null) {
                    str = M0.title;
                } else {
                    str = "";
                }
                m41 b0 = m41.b0(hw1Var11);
                if (TextUtils.isEmpty(str)) {
                    a0 = jh6.M0(2131745838, null);
                } else {
                    a0 = jh6.a0(null, null, 2131745839, str);
                }
                j10.v(a0, b0, 2131623990, 36);
                return;
            case 25:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                int i3 = ChatActivityEnterView.W7;
                ((uw1) obj).run();
                a8f.c(chatActivityEnterView.R, chatActivityEnterView.F3);
                return;
            case 26:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) obj2;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj;
                int i4 = ChatActivityEnterView.W7;
                if (chatActivityEnterView2.Q3 == tL_document && (zx1Var = chatActivityEnterView2.f1) != null && zx1Var.getVisibility() == 0) {
                    chatActivityEnterView2.z5 = true;
                    chatActivityEnterView2.A1();
                    chatActivityEnterView2.z5 = false;
                    return;
                }
                return;
            case 27:
                ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) obj2;
                int i5 = ChatActivityEnterView.W7;
                ck.I(chatActivityEnterView3.D3, chatActivityEnterView3.E3.a(), new xhd((ix1) obj), chatActivityEnterView3.K4);
                return;
            case 28:
                ChatActivityEnterView chatActivityEnterView4 = (ChatActivityEnterView) obj2;
                uz5 uz5Var = (uz5) obj;
                int i6 = ChatActivityEnterView.W7;
                if (chatActivityEnterView4.w7 == uz5Var) {
                    chatActivityEnterView4.w7 = null;
                    return;
                }
                return;
            default:
                ChatActivityEnterView chatActivityEnterView5 = (ChatActivityEnterView) obj2;
                int i7 = ChatActivityEnterView.W7;
                chatActivityEnterView5.setFieldText((CharSequence) obj);
                chatActivityEnterView5.a0 = null;
                return;
        }
    }
}
