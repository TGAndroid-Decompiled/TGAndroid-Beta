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
import org.telegram.tlgen.TLMethod_messages_sendScheduledMessages;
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
        jtc jtcVar;
        ao1 ao1Var;
        m6c m6cVar;
        int[] iArr;
        ss5 ss5Var;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        String str;
        String a0;
        TLRPC.Chat O0;
        rz1 rz1Var;
        byte b = this.a;
        qh7 qh7Var = null;
        boolean z = true;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((jl1) obj2).k0((String) obj);
                return;
            case 1:
                nm1 nm1Var = (nm1) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                nm1Var.t0 = tL_premium_boostsStatus;
                if (tL_premium_boostsStatus != null) {
                    nm1Var.u0 = tL_premium_boostsStatus.level;
                }
                ptc ptcVar = nm1Var.a1;
                if (ptcVar != null && (jtcVar = ptcVar.j3) != null) {
                    jtcVar.O(true);
                    return;
                }
                return;
            case 2:
                ((nm1) obj2).E((TLRPC.TL_payments_starsRevenueStats) obj);
                return;
            case 3:
                qm1 qm1Var = (qm1) obj2;
                pm1 pm1Var = (pm1) obj;
                dg2 dg2Var = qm1Var.a;
                pm1 pm1Var2 = qm1Var.E;
                if (pm1Var == pm1Var2) {
                    pm1Var2.n.c(false);
                    pm1 pm1Var3 = qm1Var.E;
                    if (pm1Var3.g) {
                        if (dg2Var.getDelegate() != null) {
                            dg2Var.getDelegate().g2();
                        }
                    } else {
                        TLObject tLObject = pm1Var3.o;
                        dg2 dg2Var2 = qm1Var.a;
                        if (dg2Var2.getDelegate() != null) {
                            dg2Var2.getDelegate().B1(dg2Var2, tLObject, true);
                        }
                    }
                }
                qm1Var.E = null;
                qm1Var.F = null;
                qm1Var.A = false;
                qm1Var.z = false;
                qm1Var.x.c(false);
                VelocityTracker velocityTracker = qm1Var.C;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    qm1Var.C = null;
                    return;
                }
                return;
            case 4:
                do1 do1Var = (do1) obj2;
                if (do1Var.g0 == ((qh7) obj) && (ao1Var = do1Var.o0) != null) {
                    ao1Var.y0(do1Var);
                    return;
                }
                return;
            case 5:
                wx1 wx1Var = (wx1) obj2;
                m6c[] m6cVarArr = (m6c[]) obj;
                if (!wx1Var.rc && (m6cVar = m6cVarArr[0]) != null) {
                    m6cVarArr[0] = null;
                    if (wx1Var.C0 == m6cVar) {
                        wx1Var.C0 = null;
                    }
                    cn.F2(m6cVar);
                    return;
                }
                return;
            case 6:
                wx1 wx1Var2 = (wx1) obj2;
                dg2 dg2Var3 = (dg2) obj;
                dg2Var3.getLocationInWindow(new int[2]);
                wx1Var2.S1.setTranslationY(dg2Var3.getTimeY() + ((iArr[1] - ss5Var.getTop()) - cn.M(120.0f)));
                wx1Var2.S1.q(0.0f, ((((-cn.M(16.0f)) + iArr[0]) + dg2Var3.X9) + dg2Var3.V9) - (dg2Var3.Y9 / 2.0f));
                wx1Var2.S1.y();
                return;
            case 7:
                ((cx0) obj2).a((TLRPC.User) obj);
                return;
            case 8:
                wx1 wx1Var3 = (wx1) obj2;
                wx1Var3.getClass();
                wx1Var3.presentFragment(ProfileActivity.m3(((TLRPC.User[]) obj)[0].id));
                return;
            case 9:
                ((wx1) obj2).y9((TLRPC.TL_inlineBotWebView) obj);
                return;
            case 10:
                ((wx1) obj2).La((d76) obj);
                return;
            case 11:
                wx1 wx1Var4 = (wx1) obj2;
                Activity parentActivity = wx1Var4.getParentActivity();
                String str2 = ((TLRPC.TL_bankCardOpenUrl) obj).url;
                if (wx1Var4.D8 != 0) {
                    z = false;
                }
                k31.r(parentActivity, Uri.parse(str2), z, false);
                return;
            case 12:
                ((wx1) obj2).D9((TLMethod_messages_sendScheduledMessages) obj);
                return;
            case 13:
                wx1 wx1Var5 = (wx1) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                wx1Var5.getClass();
                if (tL_error.text.startsWith("SLOWMODE_WAIT_")) {
                    el.t0(uo6.M0(2131744829, null), wx1Var5);
                    return;
                } else if (tL_error.text.equals("CHAT_SEND_MEDIA_FORBIDDEN")) {
                    el.t0(uo6.M0(2131753908, null), wx1Var5);
                    return;
                } else {
                    el.t0(tL_error.text, wx1Var5);
                    return;
                }
            case 14:
                wx1 wx1Var6 = (wx1) obj2;
                int[] iArr2 = (int[]) obj;
                if (iArr2[0] != 0) {
                    wx1Var6.getConnectionsManager().cancelRequest(iArr2[0], true);
                    iArr2[0] = 0;
                    return;
                }
                return;
            case 15:
                ((wx1) obj2).F6((jr1) obj);
                return;
            case 16:
                ((wx1) obj2).Ia((TLRPC.Chat) obj);
                return;
            case 17:
                jv6 jv6Var = (jv6) obj2;
                o oVar = (o) obj;
                if (jv6Var.m() == 1 && jv6Var.n(0) != null && ((ArrayList) jv6Var.n(0)).size() == 1) {
                    qh7Var = (qh7) ((ArrayList) jv6Var.n(0)).get(0);
                }
                if (qh7Var != null && (message = qh7Var.k) != null && (messageMedia = message.media) != null && (webPage = messageMedia.webpage) != null && webPage.attributes != null) {
                    for (int i = 0; i < qh7Var.k.media.webpage.attributes.size(); i++) {
                        TLRPC.WebPageAttribute webPageAttribute = qh7Var.k.media.webpage.attributes.get(i);
                        if ((webPageAttribute instanceof TLRPC.TL_webPageAttributeStory) && ((TLRPC.TL_webPageAttributeStory) webPageAttribute).storyItem != null) {
                            cn.g3(new bl1(oVar, qh7Var.k.media.webpage, (byte) 18));
                            return;
                        }
                    }
                }
                cn.g3(new xq1(oVar, (byte) 4));
                return;
            case 18:
                ((o) obj2).a(Boolean.TRUE, (TLRPC.WebPage) obj);
                return;
            case 19:
                wx1 wx1Var7 = (wx1) obj2;
                View view = (View) obj;
                if (wx1Var7.getParentActivity() != null) {
                    wx1Var7.d1.setPadding(cn.M(7.33f), 0, cn.M(7.33f), 0);
                    wx1Var7.d1.l(wx1Var7.P, null);
                    wx1Var7.d1.s(16.0f);
                    wx1Var7.d1.r(true);
                    wx1Var7.d1.v(uo6.M0(2131753057, null));
                    wx1Var7.d1.p(0.0f, 96.0f);
                    wx1Var7.d1.setTranslationY(cn.M(10.0f) + ((view.getTop() - wx1Var7.ib) - wx1Var7.q1.getHeight()));
                    wx1Var7.q1.addView(wx1Var7.d1, eff.e(-1, 100, 87));
                    ss5 ss5Var2 = wx1Var7.d1;
                    ss5Var2.u0 = new d10(wx1Var7, (byte) 2);
                    ss5Var2.y();
                    us5.x.b();
                    return;
                }
                return;
            case 20:
                ((wx1) obj2).q1.removeView((bv1) obj);
                return;
            case 21:
                qh7 qh7Var2 = (qh7) obj;
                wx1 wx1Var8 = ((xs1) obj2).s;
                SparseArray[] sparseArrayArr = wx1Var8.K6;
                qh7 qh7Var3 = (qh7) sparseArrayArr[0].get(qh7Var2.i1());
                if (qh7Var3 != null && qh7Var3 != qh7Var2) {
                    qh7 qh7Var4 = (qh7) sparseArrayArr[0].get(qh7Var2.i1());
                    qh7Var4.k.reactions = qh7Var2.k.reactions;
                    qh7Var2 = qh7Var4;
                }
                wx1Var8.nd(qh7Var2, true);
                ll9.f();
                return;
            case 22:
                do1 do1Var2 = (do1) obj;
                wx1 wx1Var9 = ((yv1) ((vv1) obj2).f).a.U;
                int i2 = wx1.Xd;
                wx1Var9.pb();
                do1Var2.getMessageObject().r = false;
                do1Var2.invalidate();
                return;
            case 23:
                ss5 ss5Var3 = (ss5) obj;
                wx1 wx1Var10 = ((gx1) obj2).a;
                wx1Var10.q1.removeView(ss5Var3);
                if (ss5Var3 == wx1Var10.T1) {
                    wx1Var10.T1 = null;
                    return;
                }
                return;
            case 24:
                Long l = (Long) obj;
                wx1 wx1Var11 = ((ax1) obj2).U2.a;
                if (l.longValue() < 0 && (O0 = wx1Var11.getMessagesController().O0(Long.valueOf(-l.longValue()))) != null) {
                    str = O0.title;
                } else {
                    str = "";
                }
                b61 b0 = b61.b0(wx1Var11);
                if (TextUtils.isEmpty(str)) {
                    a0 = uo6.M0(2131745744, null);
                } else {
                    a0 = uo6.a0(null, null, 2131745745, str);
                }
                y50.w(a0, b0, 2131623990, 36);
                return;
            case 25:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                float f = ChatActivityEnterView.s9;
                ((ky1) obj).run();
                fmf.c(chatActivityEnterView.U, chatActivityEnterView.I3);
                return;
            case 26:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) obj2;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj;
                float f2 = ChatActivityEnterView.s9;
                if (chatActivityEnterView2.T3 == tL_document && (rz1Var = chatActivityEnterView2.i1) != null && rz1Var.getVisibility() == 0) {
                    chatActivityEnterView2.C5 = true;
                    chatActivityEnterView2.H1();
                    chatActivityEnterView2.C5 = false;
                    return;
                }
                return;
            case 27:
                ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) obj2;
                float f3 = ChatActivityEnterView.s9;
                el.I(chatActivityEnterView3.G3, chatActivityEnterView3.H3.a(), new wvd((dz1) obj, (byte) 17), chatActivityEnterView3.N4);
                return;
            case 28:
                ChatActivityEnterView chatActivityEnterView4 = (ChatActivityEnterView) obj2;
                d76 d76Var = (d76) obj;
                float f4 = ChatActivityEnterView.s9;
                if (chatActivityEnterView4.Q8 == d76Var) {
                    chatActivityEnterView4.Q8 = null;
                    return;
                }
                return;
            default:
                ChatActivityEnterView chatActivityEnterView5 = (ChatActivityEnterView) obj2;
                float f5 = ChatActivityEnterView.s9;
                chatActivityEnterView5.setFieldText((CharSequence) obj);
                chatActivityEnterView5.d0 = null;
                return;
        }
    }
}
