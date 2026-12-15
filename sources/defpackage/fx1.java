package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class fx1 implements Runnable {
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

    public fx1(xz1 xz1Var, Object obj, wu6 wu6Var, boolean z, int i, int i2, boolean z2, Long l, String str, Object obj2) {
        this.r = xz1Var;
        this.b = obj;
        this.s = wu6Var;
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
        db7 threadMessage;
        db7 threadMessage2;
        bpc bpcVar;
        CharSequence charSequence;
        db7 threadMessage3;
        String str;
        db7 threadMessage4;
        String str2;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        switch (b) {
            case 0:
                za7 za7Var = (za7) this.w;
                int i = ChatActivityEnterView.U7;
                ((ChatActivityEnterView) obj2).a1((TLRPC.Document) obj, this.n, za7Var, this.c, this.d, this.e, this.b, this.h, this.f);
                return;
            default:
                wu6 wu6Var = (wu6) obj;
                ChatActivityEnterView chatActivityEnterView = ((xz1) obj2).a;
                boolean z2 = chatActivityEnterView.o4;
                gw1 gw1Var = chatActivityEnterView.E3;
                boolean z3 = false;
                if (z2) {
                    if (chatActivityEnterView.G2 != 0) {
                        chatActivityEnterView.V0.z();
                    }
                    chatActivityEnterView.Z1(false, true, false, true);
                }
                e02 e02Var = chatActivityEnterView.O3;
                dea deaVar = null;
                if (e02Var != null) {
                    storyItem = e02Var.q0();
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
                    if (wu6Var != null) {
                        bpcVar = wu6Var.s;
                    } else {
                        bpcVar = null;
                    }
                    if (bpcVar != null && wu6Var != null) {
                        bpcVar.s = true;
                        boolean b2 = bpcVar.b();
                        bpcVar.s = false;
                        bpcVar.t = true;
                        z3 = b2;
                    }
                    boolean z6 = this.f;
                    if (z3) {
                        ArrayList arrayList = new ArrayList();
                        ?? obj5 = new Object();
                        if (!wu6Var.b && (str2 = wu6Var.h) != null) {
                            obj5.c = str2;
                            if (wu6Var.c()) {
                                obj5.y = wu6Var.clone();
                            }
                        } else {
                            String str4 = wu6Var.I;
                            if (str4 != null) {
                                obj5.c = str4;
                            }
                        }
                        obj5.e = wu6Var.c;
                        obj5.f = wu6Var.g;
                        obj5.g = wu6Var.e;
                        obj5.p = wu6Var.d();
                        obj5.o = wu6Var.b;
                        obj5.q = wu6Var.i();
                        obj5.z = wu6Var.m;
                        obj5.A = wu6Var.P;
                        CharSequence charSequence2 = wu6Var.a;
                        if (charSequence2 != null) {
                            str = charSequence2.toString();
                        } else {
                            str = null;
                        }
                        obj5.d = str;
                        obj5.i = wu6Var.n;
                        obj5.j = wu6Var.r;
                        obj5.h = wu6Var.x;
                        obj5.k = wu6Var.s;
                        obj5.r = wu6Var.L;
                        obj5.t = tga.h(wu6Var.a);
                        obj5.u = wu6Var.M;
                        obj5.w = wu6Var.N;
                        obj5.x = wu6Var.c();
                        arrayList.add(obj5);
                        wu6Var.e();
                        k5 a = k5.a(chatActivityEnterView.R);
                        long j = chatActivityEnterView.F3;
                        db7 db7Var = chatActivityEnterView.I3;
                        threadMessage4 = chatActivityEnterView.getThreadMessage();
                        vv1 vv1Var = chatActivityEnterView.K3;
                        db7 db7Var2 = chatActivityEnterView.O2;
                        if (gw1Var != null) {
                            deaVar = gw1Var.W6();
                        }
                        tga.W(a, arrayList, j, db7Var, threadMessage4, null, vv1Var, false, false, db7Var2, null, z5, i4, i3, false, null, deaVar, chatActivityEnterView.l7, z6, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), null, false);
                        z = z5;
                        i4 = i4;
                    } else {
                        tga B = tga.B(chatActivityEnterView.R);
                        long j2 = chatActivityEnterView.F3;
                        if (wu6Var != null) {
                            charSequence = wu6Var.a;
                        } else {
                            charSequence = null;
                        }
                        TL_stories.StoryItem storyItem2 = storyItem;
                        db7 db7Var3 = chatActivityEnterView.I3;
                        threadMessage3 = chatActivityEnterView.getThreadMessage();
                        vv1 vv1Var2 = chatActivityEnterView.K3;
                        if (gw1Var != null) {
                            deaVar = gw1Var.W6();
                        }
                        B.u0(document, str3, j2, charSequence, bpcVar, db7Var3, threadMessage3, storyItem2, vv1Var2, null, z5, i4, i3, false, obj4, deaVar, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), z6);
                        z = z5;
                        i4 = i4;
                        sy6.d0(chatActivityEnterView.R).c(document, (int) (System.currentTimeMillis() / 1000), true);
                        if (si3.B(chatActivityEnterView.F3)) {
                            oj7.s1(chatActivityEnterView.S.a).F4(obj4, document);
                        }
                    }
                } else {
                    z = z5;
                    TL_stories.StoryItem storyItem3 = storyItem;
                    if (obj3 instanceof TLRPC.BotInlineResult) {
                        TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj3;
                        if (botInlineResult.document != null) {
                            sy6.d0(chatActivityEnterView.R).c(botInlineResult.document, (int) (System.currentTimeMillis() / 1000), false);
                            if (si3.B(chatActivityEnterView.F3)) {
                                oj7.s1(chatActivityEnterView.S.a).F4(obj4, botInlineResult.document);
                            }
                        }
                        TLRPC.User user = (TLRPC.User) obj4;
                        HashMap hashMap = new HashMap();
                        hashMap.put("id", botInlineResult.id);
                        hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                        hashMap.put("force_gif", "1");
                        if (storyItem3 == null) {
                            gw1 gw1Var2 = chatActivityEnterView.E3;
                            k5 k5Var = chatActivityEnterView.S;
                            long j3 = chatActivityEnterView.F3;
                            db7 db7Var4 = chatActivityEnterView.I3;
                            threadMessage2 = chatActivityEnterView.getThreadMessage();
                            vv1 vv1Var3 = chatActivityEnterView.K3;
                            if (gw1Var != null) {
                                deaVar = gw1Var.W6();
                            }
                            tga.R(i4, j3, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), k5Var, vv1Var3, db7Var4, threadMessage2, deaVar, hashMap, botInlineResult, null, gw1Var2, z);
                            i4 = i4;
                            z = z;
                        } else {
                            tga B2 = tga.B(chatActivityEnterView.R);
                            TLRPC.Document document2 = botInlineResult.document;
                            long j4 = chatActivityEnterView.F3;
                            db7 db7Var5 = chatActivityEnterView.I3;
                            threadMessage = chatActivityEnterView.getThreadMessage();
                            vv1 vv1Var4 = chatActivityEnterView.K3;
                            if (gw1Var != null) {
                                deaVar = gw1Var.W6();
                            }
                            B2.t0(document2, str3, j4, db7Var5, threadMessage, storyItem3, vv1Var4, null, z, i4, i3, false, obj4, deaVar, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
                        }
                        if (chatActivityEnterView.G2 != 0) {
                            chatActivityEnterView.Y1(0, true);
                            chatActivityEnterView.V0.r(true);
                            chatActivityEnterView.V0.z();
                        }
                    }
                }
                e02 e02Var2 = chatActivityEnterView.O3;
                if (e02Var2 != null) {
                    e02Var2.p(null, z, i4, 0, 0L);
                    return;
                }
                return;
        }
    }

    public fx1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, za7 za7Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        this.r = chatActivityEnterView;
        this.s = document;
        this.n = str;
        this.w = za7Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.h = l;
        this.f = z2;
    }
}
