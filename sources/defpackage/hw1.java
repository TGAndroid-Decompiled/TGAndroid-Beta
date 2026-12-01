package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class hw1 implements Runnable {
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

    public hw1(fz1 fz1Var, Object obj, rr6 rr6Var, boolean z, int i, int i2, boolean z2, Long l, String str, Object obj2) {
        this.r = fz1Var;
        this.b = obj;
        this.s = rr6Var;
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
        z77 threadMessage;
        z77 threadMessage2;
        vjc vjcVar;
        CharSequence charSequence;
        z77 threadMessage3;
        String str;
        z77 threadMessage4;
        String str2;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        switch (b) {
            case 0:
                v77 v77Var = (v77) this.w;
                int i = ChatActivityEnterView.X7;
                ((ChatActivityEnterView) obj2).b1((TLRPC.Document) obj, this.n, v77Var, this.c, this.d, this.e, this.b, this.h, this.f);
                return;
            default:
                rr6 rr6Var = (rr6) obj;
                ChatActivityEnterView chatActivityEnterView = ((fz1) obj2).a;
                boolean z2 = chatActivityEnterView.o4;
                ov1 ov1Var = chatActivityEnterView.E3;
                boolean z3 = false;
                if (z2) {
                    if (chatActivityEnterView.G2 != 0) {
                        chatActivityEnterView.V0.z();
                    }
                    chatActivityEnterView.b2(false, true, false, true);
                }
                mz1 mz1Var = chatActivityEnterView.O3;
                y9a y9aVar = null;
                if (mz1Var != null) {
                    storyItem = mz1Var.C0();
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
                    if (rr6Var != null) {
                        vjcVar = rr6Var.s;
                    } else {
                        vjcVar = null;
                    }
                    if (vjcVar != null && rr6Var != null) {
                        vjcVar.s = true;
                        boolean b2 = vjcVar.b();
                        vjcVar.s = false;
                        vjcVar.t = true;
                        z3 = b2;
                    }
                    boolean z6 = this.f;
                    if (z3) {
                        ArrayList arrayList = new ArrayList();
                        ?? obj5 = new Object();
                        if (!rr6Var.b && (str2 = rr6Var.h) != null) {
                            obj5.c = str2;
                            if (rr6Var.c()) {
                                obj5.y = rr6Var.clone();
                            }
                        } else {
                            String str4 = rr6Var.I;
                            if (str4 != null) {
                                obj5.c = str4;
                            }
                        }
                        obj5.e = rr6Var.c;
                        obj5.f = rr6Var.g;
                        obj5.g = rr6Var.e;
                        obj5.p = rr6Var.d();
                        obj5.o = rr6Var.b;
                        obj5.q = rr6Var.i();
                        obj5.z = rr6Var.m;
                        obj5.A = rr6Var.P;
                        CharSequence charSequence2 = rr6Var.a;
                        if (charSequence2 != null) {
                            str = charSequence2.toString();
                        } else {
                            str = null;
                        }
                        obj5.d = str;
                        obj5.i = rr6Var.n;
                        obj5.j = rr6Var.r;
                        obj5.h = rr6Var.x;
                        obj5.k = rr6Var.s;
                        obj5.r = rr6Var.L;
                        obj5.t = oca.h(rr6Var.a);
                        obj5.u = rr6Var.M;
                        obj5.w = rr6Var.N;
                        obj5.x = rr6Var.c();
                        arrayList.add(obj5);
                        rr6Var.e();
                        k5 a = k5.a(chatActivityEnterView.R);
                        long j = chatActivityEnterView.F3;
                        z77 z77Var = chatActivityEnterView.I3;
                        threadMessage4 = chatActivityEnterView.getThreadMessage();
                        dv1 dv1Var = chatActivityEnterView.K3;
                        z77 z77Var2 = chatActivityEnterView.O2;
                        if (ov1Var != null) {
                            y9aVar = ov1Var.X6();
                        }
                        oca.W(a, arrayList, j, z77Var, threadMessage4, null, dv1Var, false, false, z77Var2, null, z5, i4, i3, false, null, y9aVar, chatActivityEnterView.o7, z6, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), null, false);
                        z = z5;
                        i4 = i4;
                    } else {
                        oca B = oca.B(chatActivityEnterView.R);
                        long j2 = chatActivityEnterView.F3;
                        if (rr6Var != null) {
                            charSequence = rr6Var.a;
                        } else {
                            charSequence = null;
                        }
                        TL_stories.StoryItem storyItem2 = storyItem;
                        z77 z77Var3 = chatActivityEnterView.I3;
                        threadMessage3 = chatActivityEnterView.getThreadMessage();
                        dv1 dv1Var2 = chatActivityEnterView.K3;
                        if (ov1Var != null) {
                            y9aVar = ov1Var.X6();
                        }
                        B.u0(document, str3, j2, charSequence, vjcVar, z77Var3, threadMessage3, storyItem2, dv1Var2, null, z5, i4, i3, false, obj4, y9aVar, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), z6);
                        z = z5;
                        i4 = i4;
                        nv6.d0(chatActivityEnterView.R).c(document, (int) (System.currentTimeMillis() / 1000), true);
                        if (bh3.B(chatActivityEnterView.F3)) {
                            fg7.s1(chatActivityEnterView.S.a).E4(obj4, document);
                        }
                    }
                } else {
                    z = z5;
                    TL_stories.StoryItem storyItem3 = storyItem;
                    if (obj3 instanceof TLRPC.BotInlineResult) {
                        TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj3;
                        if (botInlineResult.document != null) {
                            nv6.d0(chatActivityEnterView.R).c(botInlineResult.document, (int) (System.currentTimeMillis() / 1000), false);
                            if (bh3.B(chatActivityEnterView.F3)) {
                                fg7.s1(chatActivityEnterView.S.a).E4(obj4, botInlineResult.document);
                            }
                        }
                        TLRPC.User user = (TLRPC.User) obj4;
                        HashMap hashMap = new HashMap();
                        hashMap.put("id", botInlineResult.id);
                        hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                        hashMap.put("force_gif", "1");
                        if (storyItem3 == null) {
                            ov1 ov1Var2 = chatActivityEnterView.E3;
                            k5 k5Var = chatActivityEnterView.S;
                            long j3 = chatActivityEnterView.F3;
                            z77 z77Var4 = chatActivityEnterView.I3;
                            threadMessage2 = chatActivityEnterView.getThreadMessage();
                            dv1 dv1Var3 = chatActivityEnterView.K3;
                            if (ov1Var != null) {
                                y9aVar = ov1Var.X6();
                            }
                            oca.R(i4, j3, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), k5Var, dv1Var3, z77Var4, threadMessage2, y9aVar, hashMap, botInlineResult, null, ov1Var2, z);
                            i4 = i4;
                            z = z;
                        } else {
                            oca B2 = oca.B(chatActivityEnterView.R);
                            TLRPC.Document document2 = botInlineResult.document;
                            long j4 = chatActivityEnterView.F3;
                            z77 z77Var5 = chatActivityEnterView.I3;
                            threadMessage = chatActivityEnterView.getThreadMessage();
                            dv1 dv1Var4 = chatActivityEnterView.K3;
                            if (ov1Var != null) {
                                y9aVar = ov1Var.X6();
                            }
                            B2.t0(document2, str3, j4, z77Var5, threadMessage, storyItem3, dv1Var4, null, z, i4, i3, false, obj4, y9aVar, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
                        }
                        if (chatActivityEnterView.G2 != 0) {
                            chatActivityEnterView.Z1(0, true);
                            chatActivityEnterView.V0.r(true);
                            chatActivityEnterView.V0.z();
                        }
                    }
                }
                mz1 mz1Var2 = chatActivityEnterView.O3;
                if (mz1Var2 != null) {
                    mz1Var2.w(null, z, i4, 0, 0L);
                    return;
                }
                return;
        }
    }

    public hw1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, v77 v77Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        this.r = chatActivityEnterView;
        this.s = document;
        this.n = str;
        this.w = v77Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.h = l;
        this.f = z2;
    }
}
