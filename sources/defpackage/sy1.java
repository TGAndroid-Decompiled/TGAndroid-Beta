package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class sy1 implements Runnable {
    public final byte a = 1;
    public final Object b;
    public final boolean c;
    public final int d;
    public final int e;
    public final boolean f;
    public final Long h;
    public final String n;
    public final Object r;
    public final Object s;
    public final Object w;

    public sy1(n12 n12Var, Object obj, t17 t17Var, boolean z, int i, int i2, boolean z2, Long l, String str, Object obj2) {
        this.r = n12Var;
        this.b = obj;
        this.s = t17Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.f = z2;
        this.h = l;
        this.n = str;
        this.w = obj2;
    }

    @Override
    public final void run() {
        TL_stories.StoryItem storyItem;
        boolean z;
        vh7 threadMessage;
        vh7 threadMessage2;
        sje sjeVar;
        CharSequence charSequence;
        vh7 threadMessage3;
        String str;
        vh7 threadMessage4;
        String str2;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        switch (b) {
            case 0:
                rh7 rh7Var = (rh7) this.w;
                float f = ChatActivityEnterView.s9;
                ((ChatActivityEnterView) obj2).h1((TLRPC.Document) obj, this.n, rh7Var, this.c, this.d, this.e, this.b, this.h, this.f);
                return;
            default:
                t17 t17Var = (t17) obj;
                ChatActivityEnterView chatActivityEnterView = ((n12) obj2).a;
                boolean z2 = chatActivityEnterView.r4;
                rx1 rx1Var = chatActivityEnterView.H3;
                boolean z3 = false;
                if (z2) {
                    if (chatActivityEnterView.J2 != 0) {
                        chatActivityEnterView.Y0.y();
                    }
                    chatActivityEnterView.g2(false, true, false, true);
                }
                t12 t12Var = chatActivityEnterView.R3;
                hna hnaVar = null;
                if (t12Var != null) {
                    storyItem = t12Var.w0();
                } else {
                    storyItem = null;
                }
                Object obj3 = this.b;
                boolean z4 = obj3 instanceof TLRPC.Document;
                boolean z5 = this.c;
                int i = this.d;
                int i2 = this.e;
                Long l = this.h;
                int i3 = i;
                String str3 = this.n;
                Object obj4 = this.w;
                if (z4) {
                    TLRPC.Document document = (TLRPC.Document) obj3;
                    if (t17Var != null) {
                        sjeVar = t17Var.s;
                    } else {
                        sjeVar = null;
                    }
                    if (sjeVar != null && t17Var != null) {
                        sjeVar.s = true;
                        boolean b2 = sjeVar.b();
                        sjeVar.s = false;
                        sjeVar.u = true;
                        z3 = b2;
                    }
                    boolean z6 = this.f;
                    if (z3) {
                        ArrayList arrayList = new ArrayList();
                        ?? obj5 = new Object();
                        if (!t17Var.b && (str2 = t17Var.h) != null) {
                            obj5.c = str2;
                            if (t17Var.c()) {
                                obj5.y = t17Var.clone();
                            }
                        } else {
                            String str4 = t17Var.I;
                            if (str4 != null) {
                                obj5.c = str4;
                            }
                        }
                        obj5.e = t17Var.c;
                        obj5.f = t17Var.g;
                        obj5.g = t17Var.e;
                        obj5.p = t17Var.d();
                        obj5.o = t17Var.b;
                        obj5.q = t17Var.i();
                        obj5.z = t17Var.m;
                        obj5.A = t17Var.P;
                        CharSequence charSequence2 = t17Var.a;
                        if (charSequence2 != null) {
                            str = charSequence2.toString();
                        } else {
                            str = null;
                        }
                        obj5.d = str;
                        obj5.i = t17Var.n;
                        obj5.j = t17Var.r;
                        obj5.h = t17Var.x;
                        obj5.k = t17Var.s;
                        obj5.r = t17Var.L;
                        obj5.t = wpa.h(t17Var.a);
                        obj5.u = t17Var.M;
                        obj5.w = t17Var.N;
                        obj5.x = t17Var.c();
                        arrayList.add(obj5);
                        t17Var.e();
                        k5 a = k5.a(chatActivityEnterView.U);
                        long j = chatActivityEnterView.I3;
                        vh7 vh7Var = chatActivityEnterView.L3;
                        threadMessage4 = chatActivityEnterView.getThreadMessage();
                        gx1 gx1Var = chatActivityEnterView.N3;
                        vh7 vh7Var2 = chatActivityEnterView.R2;
                        if (rx1Var != null) {
                            hnaVar = rx1Var.h7();
                        }
                        wpa.W(a, arrayList, j, vh7Var, threadMessage4, null, gx1Var, false, false, vh7Var2, null, z5, i3, i2, false, null, hnaVar, chatActivityEnterView.G8, z6, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), null, false);
                        z = z5;
                        i3 = i3;
                    } else {
                        wpa B = wpa.B(chatActivityEnterView.U);
                        long j2 = chatActivityEnterView.I3;
                        if (t17Var != null) {
                            charSequence = t17Var.a;
                        } else {
                            charSequence = null;
                        }
                        TL_stories.StoryItem storyItem2 = storyItem;
                        vh7 vh7Var3 = chatActivityEnterView.L3;
                        threadMessage3 = chatActivityEnterView.getThreadMessage();
                        gx1 gx1Var2 = chatActivityEnterView.N3;
                        if (rx1Var != null) {
                            hnaVar = rx1Var.h7();
                        }
                        B.u0(document, str3, j2, charSequence, sjeVar, vh7Var3, threadMessage3, storyItem2, gx1Var2, null, z5, i3, i2, false, obj4, hnaVar, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), z6);
                        z = z5;
                        i3 = i3;
                        q57.e0(chatActivityEnterView.U).c(document, (int) (System.currentTimeMillis() / 1000), true);
                        if (dm3.B(chatActivityEnterView.I3)) {
                            kq7.w1(chatActivityEnterView.V.a).L4(obj4, document);
                        }
                    }
                } else {
                    z = z5;
                    TL_stories.StoryItem storyItem3 = storyItem;
                    if (obj3 instanceof TLRPC.BotInlineResult) {
                        TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj3;
                        if (botInlineResult.document != null) {
                            q57.e0(chatActivityEnterView.U).c(botInlineResult.document, (int) (System.currentTimeMillis() / 1000), false);
                            if (dm3.B(chatActivityEnterView.I3)) {
                                kq7.w1(chatActivityEnterView.V.a).L4(obj4, botInlineResult.document);
                            }
                        }
                        TLRPC.User user = (TLRPC.User) obj4;
                        HashMap hashMap = new HashMap();
                        hashMap.put("id", botInlineResult.id);
                        hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                        hashMap.put("force_gif", "1");
                        if (storyItem3 == null) {
                            rx1 rx1Var2 = chatActivityEnterView.H3;
                            k5 k5Var = chatActivityEnterView.V;
                            long j3 = chatActivityEnterView.I3;
                            vh7 vh7Var4 = chatActivityEnterView.L3;
                            threadMessage2 = chatActivityEnterView.getThreadMessage();
                            gx1 gx1Var3 = chatActivityEnterView.N3;
                            if (rx1Var != null) {
                                hnaVar = rx1Var.h7();
                            }
                            wpa.R(i3, j3, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), k5Var, gx1Var3, vh7Var4, threadMessage2, hnaVar, hashMap, botInlineResult, null, rx1Var2, z);
                            i3 = i3;
                            z = z;
                        } else {
                            wpa B2 = wpa.B(chatActivityEnterView.U);
                            TLRPC.Document document2 = botInlineResult.document;
                            long j4 = chatActivityEnterView.I3;
                            vh7 vh7Var5 = chatActivityEnterView.L3;
                            threadMessage = chatActivityEnterView.getThreadMessage();
                            gx1 gx1Var4 = chatActivityEnterView.N3;
                            if (rx1Var != null) {
                                hnaVar = rx1Var.h7();
                            }
                            B2.t0(document2, str3, j4, vh7Var5, threadMessage, storyItem3, gx1Var4, null, z, i3, i2, false, obj4, hnaVar, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
                        }
                        if (chatActivityEnterView.J2 != 0) {
                            chatActivityEnterView.f2(0, true);
                            chatActivityEnterView.Y0.r(true);
                            chatActivityEnterView.Y0.y();
                        }
                    }
                }
                t12 t12Var2 = chatActivityEnterView.R3;
                if (t12Var2 != null) {
                    t12Var2.o(null, z, i3, 0, 0L);
                    return;
                }
                return;
        }
    }

    public sy1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, rh7 rh7Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        this.r = chatActivityEnterView;
        this.s = document;
        this.n = str;
        this.w = rh7Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.h = l;
        this.f = z2;
    }
}
