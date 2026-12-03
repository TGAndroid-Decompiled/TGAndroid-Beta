package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class uw1 implements Runnable {
    public final byte a = 0;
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

    public uw1(sz1 sz1Var, Object obj, ks6 ks6Var, boolean z, int i, int i2, boolean z2, Long l, String str, Object obj2) {
        this.r = sz1Var;
        this.b = obj;
        this.s = ks6Var;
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
        s87 threadMessage;
        s87 threadMessage2;
        okc okcVar;
        CharSequence charSequence;
        s87 threadMessage3;
        String str;
        s87 threadMessage4;
        String str2;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        switch (b) {
            case 0:
                o87 o87Var = (o87) this.w;
                int i = ChatActivityEnterView.Y7;
                ((ChatActivityEnterView) obj2).b1((TLRPC.Document) obj, this.n, o87Var, this.c, this.d, this.e, this.b, this.h, this.f);
                return;
            default:
                ks6 ks6Var = (ks6) obj;
                ChatActivityEnterView chatActivityEnterView = ((sz1) obj2).a;
                boolean z2 = chatActivityEnterView.o4;
                bw1 bw1Var = chatActivityEnterView.E3;
                boolean z3 = false;
                if (z2) {
                    if (chatActivityEnterView.G2 != 0) {
                        chatActivityEnterView.V0.y();
                    }
                    chatActivityEnterView.a2(false, true, false, true);
                }
                zz1 zz1Var = chatActivityEnterView.O3;
                maa maaVar = null;
                if (zz1Var != null) {
                    storyItem = zz1Var.E0();
                } else {
                    storyItem = null;
                }
                Object obj3 = this.b;
                boolean z4 = obj3 instanceof TLRPC.Document;
                boolean z5 = this.c;
                int i2 = this.d;
                int i3 = this.e;
                Long l = this.h;
                int i4 = i2;
                String str3 = this.n;
                Object obj4 = this.w;
                if (z4) {
                    TLRPC.Document document = (TLRPC.Document) obj3;
                    if (ks6Var != null) {
                        okcVar = ks6Var.s;
                    } else {
                        okcVar = null;
                    }
                    if (okcVar != null && ks6Var != null) {
                        okcVar.s = true;
                        boolean b2 = okcVar.b();
                        okcVar.s = false;
                        okcVar.t = true;
                        z3 = b2;
                    }
                    boolean z6 = this.f;
                    if (z3) {
                        ArrayList arrayList = new ArrayList();
                        ?? obj5 = new Object();
                        if (!ks6Var.b && (str2 = ks6Var.h) != null) {
                            obj5.c = str2;
                            if (ks6Var.c()) {
                                obj5.y = ks6Var.clone();
                            }
                        } else {
                            String str4 = ks6Var.I;
                            if (str4 != null) {
                                obj5.c = str4;
                            }
                        }
                        obj5.e = ks6Var.c;
                        obj5.f = ks6Var.g;
                        obj5.g = ks6Var.e;
                        obj5.p = ks6Var.d();
                        obj5.o = ks6Var.b;
                        obj5.q = ks6Var.i();
                        obj5.z = ks6Var.m;
                        obj5.A = ks6Var.P;
                        CharSequence charSequence2 = ks6Var.a;
                        if (charSequence2 != null) {
                            str = charSequence2.toString();
                        } else {
                            str = null;
                        }
                        obj5.d = str;
                        obj5.i = ks6Var.n;
                        obj5.j = ks6Var.r;
                        obj5.h = ks6Var.x;
                        obj5.k = ks6Var.s;
                        obj5.r = ks6Var.L;
                        obj5.t = cda.h(ks6Var.a);
                        obj5.u = ks6Var.M;
                        obj5.w = ks6Var.N;
                        obj5.x = ks6Var.c();
                        arrayList.add(obj5);
                        ks6Var.e();
                        k5 a = k5.a(chatActivityEnterView.R);
                        long j = chatActivityEnterView.F3;
                        s87 s87Var = chatActivityEnterView.I3;
                        threadMessage4 = chatActivityEnterView.getThreadMessage();
                        qv1 qv1Var = chatActivityEnterView.K3;
                        s87 s87Var2 = chatActivityEnterView.O2;
                        if (bw1Var != null) {
                            maaVar = bw1Var.X6();
                        }
                        cda.W(a, arrayList, j, s87Var, threadMessage4, null, qv1Var, false, false, s87Var2, null, z5, i4, i3, false, null, maaVar, chatActivityEnterView.p7, z6, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), null, false);
                        z = z5;
                        i4 = i4;
                    } else {
                        cda B = cda.B(chatActivityEnterView.R);
                        long j2 = chatActivityEnterView.F3;
                        if (ks6Var != null) {
                            charSequence = ks6Var.a;
                        } else {
                            charSequence = null;
                        }
                        TL_stories.StoryItem storyItem2 = storyItem;
                        s87 s87Var3 = chatActivityEnterView.I3;
                        threadMessage3 = chatActivityEnterView.getThreadMessage();
                        qv1 qv1Var2 = chatActivityEnterView.K3;
                        if (bw1Var != null) {
                            maaVar = bw1Var.X6();
                        }
                        B.u0(document, str3, j2, charSequence, okcVar, s87Var3, threadMessage3, storyItem2, qv1Var2, null, z5, i4, i3, false, obj4, maaVar, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), z6);
                        z = z5;
                        i4 = i4;
                        gw6.d0(chatActivityEnterView.R).c(document, (int) (System.currentTimeMillis() / 1000), true);
                        if (uh3.B(chatActivityEnterView.F3)) {
                            yg7.s1(chatActivityEnterView.S.a).D4(obj4, document);
                        }
                    }
                } else {
                    z = z5;
                    TL_stories.StoryItem storyItem3 = storyItem;
                    if (obj3 instanceof TLRPC.BotInlineResult) {
                        TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj3;
                        if (botInlineResult.document != null) {
                            gw6.d0(chatActivityEnterView.R).c(botInlineResult.document, (int) (System.currentTimeMillis() / 1000), false);
                            if (uh3.B(chatActivityEnterView.F3)) {
                                yg7.s1(chatActivityEnterView.S.a).D4(obj4, botInlineResult.document);
                            }
                        }
                        TLRPC.User user = (TLRPC.User) obj4;
                        HashMap hashMap = new HashMap();
                        hashMap.put("id", botInlineResult.id);
                        hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                        hashMap.put("force_gif", "1");
                        if (storyItem3 == null) {
                            bw1 bw1Var2 = chatActivityEnterView.E3;
                            k5 k5Var = chatActivityEnterView.S;
                            long j3 = chatActivityEnterView.F3;
                            s87 s87Var4 = chatActivityEnterView.I3;
                            threadMessage2 = chatActivityEnterView.getThreadMessage();
                            qv1 qv1Var3 = chatActivityEnterView.K3;
                            if (bw1Var != null) {
                                maaVar = bw1Var.X6();
                            }
                            cda.R(i4, j3, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), k5Var, qv1Var3, s87Var4, threadMessage2, maaVar, hashMap, botInlineResult, null, bw1Var2, z);
                            i4 = i4;
                            z = z;
                        } else {
                            cda B2 = cda.B(chatActivityEnterView.R);
                            TLRPC.Document document2 = botInlineResult.document;
                            long j4 = chatActivityEnterView.F3;
                            s87 s87Var5 = chatActivityEnterView.I3;
                            threadMessage = chatActivityEnterView.getThreadMessage();
                            qv1 qv1Var4 = chatActivityEnterView.K3;
                            if (bw1Var != null) {
                                maaVar = bw1Var.X6();
                            }
                            B2.t0(document2, str3, j4, s87Var5, threadMessage, storyItem3, qv1Var4, null, z, i4, i3, false, obj4, maaVar, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
                        }
                        if (chatActivityEnterView.G2 != 0) {
                            chatActivityEnterView.Z1(0, true);
                            chatActivityEnterView.V0.r(true);
                            chatActivityEnterView.V0.y();
                        }
                    }
                }
                zz1 zz1Var2 = chatActivityEnterView.O3;
                if (zz1Var2 != null) {
                    zz1Var2.w(null, z, i4, 0, 0L);
                    return;
                }
                return;
        }
    }

    public uw1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, o87 o87Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        this.r = chatActivityEnterView;
        this.s = document;
        this.n = str;
        this.w = o87Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.h = l;
        this.f = z2;
    }
}
