package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ProfileActivity;
public final class bl1 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public bl1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        ksc kscVar;
        en1 en1Var;
        r5c r5cVar;
        int[] iArr;
        pr5 pr5Var;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        String str;
        String a0;
        TLRPC.Chat M0;
        vy1 vy1Var;
        byte b = this.a;
        ug7 ug7Var = null;
        boolean z = true;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                rl1 rl1Var = (rl1) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                rl1Var.t0 = tL_premium_boostsStatus;
                if (tL_premium_boostsStatus != null) {
                    rl1Var.u0 = tL_premium_boostsStatus.level;
                }
                qsc qscVar = rl1Var.a1;
                if (qscVar != null && (kscVar = qscVar.k3) != null) {
                    kscVar.O(true);
                    return;
                }
                return;
            case 1:
                ((rl1) obj2).E((TLRPC.TL_payments_starsRevenueStats) obj);
                return;
            case 2:
                ul1 ul1Var = (ul1) obj2;
                tl1 tl1Var = (tl1) obj;
                bf2 bf2Var = ul1Var.a;
                tl1 tl1Var2 = ul1Var.E;
                if (tl1Var == tl1Var2) {
                    tl1Var2.n.c(false);
                    tl1 tl1Var3 = ul1Var.E;
                    if (tl1Var3.g) {
                        if (bf2Var.getDelegate() != null) {
                            bf2Var.getDelegate().d2();
                        }
                    } else {
                        TLObject tLObject = tl1Var3.o;
                        bf2 bf2Var2 = ul1Var.a;
                        if (bf2Var2.getDelegate() != null) {
                            bf2Var2.getDelegate().D1(bf2Var2, tLObject, true);
                        }
                    }
                }
                ul1Var.E = null;
                ul1Var.F = null;
                ul1Var.A = false;
                ul1Var.z = false;
                ul1Var.x.c(false);
                VelocityTracker velocityTracker = ul1Var.C;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    ul1Var.C = null;
                    return;
                }
                return;
            case 3:
                hn1 hn1Var = (hn1) obj2;
                if (hn1Var.g0 == ((ug7) obj) && (en1Var = hn1Var.o0) != null) {
                    en1Var.F0(hn1Var);
                    return;
                }
                return;
            case 4:
                zw1 zw1Var = (zw1) obj2;
                r5c[] r5cVarArr = (r5c[]) obj;
                if (!zw1Var.pc && (r5cVar = r5cVarArr[0]) != null) {
                    r5cVarArr[0] = null;
                    if (zw1Var.B0 == r5cVar) {
                        zw1Var.B0 = null;
                    }
                    cm.E2(r5cVar);
                    return;
                }
                return;
            case 5:
                zw1 zw1Var2 = (zw1) obj2;
                bf2 bf2Var3 = (bf2) obj;
                bf2Var3.getLocationInWindow(new int[2]);
                zw1Var2.R1.setTranslationY(bf2Var3.getTimeY() + ((iArr[1] - pr5Var.getTop()) - cm.M(120.0f)));
                zw1Var2.R1.q(0.0f, ((((-cm.M(16.0f)) + iArr[0]) + bf2Var3.X9) + bf2Var3.V9) - (bf2Var3.Y9 / 2.0f));
                zw1Var2.R1.x();
                return;
            case 6:
                ((ew0) obj2).a((TLRPC.User) obj);
                return;
            case 7:
                zw1 zw1Var3 = (zw1) obj2;
                zw1Var3.getClass();
                zw1Var3.presentFragment(ProfileActivity.i3(((TLRPC.User[]) obj)[0].id));
                return;
            case 8:
                ((zw1) obj2).u9((TLRPC.TL_inlineBotWebView) obj);
                return;
            case 9:
                ((zw1) obj2).Ha((y56) obj);
                return;
            case 10:
                ((zw1) obj2).F6((gq1) obj);
                return;
            case 11:
                zw1 zw1Var4 = (zw1) obj2;
                Activity parentActivity = zw1Var4.getParentActivity();
                String str2 = ((TLRPC.TL_bankCardOpenUrl) obj).url;
                if (zw1Var4.B8 != 0) {
                    z = false;
                }
                l21.r(parentActivity, Uri.parse(str2), z, false);
                return;
            case 12:
                ((zw1) obj2).z9((TLRPC.TL_messages_sendScheduledMessages) obj);
                return;
            case 13:
                zw1 zw1Var5 = (zw1) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                zw1Var5.getClass();
                if (tL_error.text.startsWith("SLOWMODE_WAIT_")) {
                    ek.t0(on6.M0(2131744900, null), zw1Var5);
                    return;
                } else if (tL_error.text.equals("CHAT_SEND_MEDIA_FORBIDDEN")) {
                    ek.t0(on6.M0(2131753940, null), zw1Var5);
                    return;
                } else {
                    ek.t0(tL_error.text, zw1Var5);
                    return;
                }
            case 14:
                zw1 zw1Var6 = (zw1) obj2;
                int[] iArr2 = (int[]) obj;
                if (iArr2[0] != 0) {
                    zw1Var6.getConnectionsManager().cancelRequest(iArr2[0], true);
                    iArr2[0] = 0;
                    return;
                }
                return;
            case 15:
                ((zw1) obj2).Ea((TLRPC.Chat) obj);
                return;
            case 16:
                cu6 cu6Var = (cu6) obj2;
                o oVar = (o) obj;
                if (cu6Var.m() == 1 && cu6Var.n(0) != null && ((ArrayList) cu6Var.n(0)).size() == 1) {
                    ug7Var = (ug7) ((ArrayList) cu6Var.n(0)).get(0);
                }
                if (ug7Var != null && (message = ug7Var.k) != null && (messageMedia = message.media) != null && (webPage = messageMedia.webpage) != null && webPage.attributes != null) {
                    for (int i = 0; i < ug7Var.k.media.webpage.attributes.size(); i++) {
                        TLRPC.WebPageAttribute webPageAttribute = ug7Var.k.media.webpage.attributes.get(i);
                        if ((webPageAttribute instanceof TLRPC.TL_webPageAttributeStory) && ((TLRPC.TL_webPageAttributeStory) webPageAttribute).storyItem != null) {
                            cm.f3(new bl1(oVar, ug7Var.k.media.webpage, (byte) 17));
                            return;
                        }
                    }
                }
                cm.f3(new fq1(oVar, (byte) 2));
                return;
            case 17:
                ((o) obj2).a(Boolean.TRUE, (TLRPC.WebPage) obj);
                return;
            case 18:
                zw1 zw1Var7 = (zw1) obj2;
                View view = (View) obj;
                if (zw1Var7.getParentActivity() != null) {
                    zw1Var7.c1.setPadding(cm.M(7.33f), 0, cm.M(7.33f), 0);
                    zw1Var7.c1.l(zw1Var7.O, null);
                    zw1Var7.c1.s(16.0f);
                    zw1Var7.c1.r(true);
                    zw1Var7.c1.v(on6.M0(2131753089, null));
                    zw1Var7.c1.p(0.0f, 96.0f);
                    zw1Var7.c1.setTranslationY(cm.M(10.0f) + ((view.getTop() - zw1Var7.gb) - zw1Var7.p1.getHeight()));
                    zw1Var7.p1.addView(zw1Var7.c1, zdf.e(-1, 100, 87));
                    pr5 pr5Var2 = zw1Var7.c1;
                    pr5Var2.u0 = new d00(zw1Var7, (byte) 2);
                    pr5Var2.x();
                    rr5.x.b();
                    return;
                }
                return;
            case 19:
                ((zw1) obj2).p1.removeView((fu1) obj);
                return;
            case 20:
                ug7 ug7Var2 = (ug7) obj;
                zw1 zw1Var8 = ((as1) obj2).s;
                SparseArray[] sparseArrayArr = zw1Var8.J6;
                ug7 ug7Var3 = (ug7) sparseArrayArr[0].get(ug7Var2.f1());
                if (ug7Var3 != null && ug7Var3 != ug7Var2) {
                    ug7 ug7Var4 = (ug7) sparseArrayArr[0].get(ug7Var2.f1());
                    ug7Var4.k.reactions = ug7Var2.k.reactions;
                    ug7Var2 = ug7Var4;
                }
                zw1Var8.gd(ug7Var2, true);
                rk9.f();
                return;
            case 21:
                hn1 hn1Var2 = (hn1) obj;
                zw1 zw1Var9 = ((cv1) ((zu1) obj2).f).a.U;
                int i2 = zw1.Td;
                zw1Var9.lb();
                hn1Var2.getMessageObject().r = false;
                hn1Var2.invalidate();
                return;
            case 22:
                pr5 pr5Var3 = (pr5) obj;
                zw1 zw1Var10 = ((jw1) obj2).a;
                zw1Var10.p1.removeView(pr5Var3);
                if (pr5Var3 == zw1Var10.S1) {
                    zw1Var10.S1 = null;
                    return;
                }
                return;
            case 23:
                Long l = (Long) obj;
                zw1 zw1Var11 = ((dw1) obj2).U2.a;
                if (l.longValue() < 0 && (M0 = zw1Var11.getMessagesController().M0(Long.valueOf(-l.longValue()))) != null) {
                    str = M0.title;
                } else {
                    str = "";
                }
                d51 b0 = d51.b0(zw1Var11);
                if (TextUtils.isEmpty(str)) {
                    a0 = on6.M0(2131745786, null);
                } else {
                    a0 = on6.a0(null, null, 2131745787, str);
                }
                y40.w(a0, b0, 2131623990, 36);
                return;
            case 24:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                float f = ChatActivityEnterView.j9;
                ((ox1) obj).run();
                alf.c(chatActivityEnterView.U, chatActivityEnterView.I3);
                return;
            case 25:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) obj2;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj;
                float f2 = ChatActivityEnterView.j9;
                if (chatActivityEnterView2.T3 == tL_document && (vy1Var = chatActivityEnterView2.i1) != null && vy1Var.getVisibility() == 0) {
                    chatActivityEnterView2.C5 = true;
                    chatActivityEnterView2.D1();
                    chatActivityEnterView2.C5 = false;
                    return;
                }
                return;
            case 26:
                ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) obj2;
                float f3 = ChatActivityEnterView.j9;
                ek.I(chatActivityEnterView3.G3, chatActivityEnterView3.H3.a(), new sud((ey1) obj, (byte) 17), chatActivityEnterView3.N4);
                return;
            case 27:
                ChatActivityEnterView chatActivityEnterView4 = (ChatActivityEnterView) obj2;
                y56 y56Var = (y56) obj;
                float f4 = ChatActivityEnterView.j9;
                if (chatActivityEnterView4.H8 == y56Var) {
                    chatActivityEnterView4.H8 = null;
                    return;
                }
                return;
            case 28:
                ChatActivityEnterView chatActivityEnterView5 = (ChatActivityEnterView) obj2;
                float f5 = ChatActivityEnterView.j9;
                chatActivityEnterView5.setFieldText((CharSequence) obj);
                chatActivityEnterView5.d0 = null;
                return;
            default:
                ((l8d) obj2).a((jr3) obj);
                return;
        }
    }
}
