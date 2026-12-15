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

    public fx1(xz1 xz1Var, Object obj, uu6 uu6Var, boolean z, int i, int i2, boolean z2, Long l, String str, Object obj2) {
        this.r = xz1Var;
        this.b = obj;
        this.s = uu6Var;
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
        bb7 threadMessage;
        bb7 threadMessage2;
        zoc zocVar;
        CharSequence charSequence;
        bb7 threadMessage3;
        String str;
        bb7 threadMessage4;
        String str2;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        switch (b) {
            case 0:
                xa7 xa7Var = (xa7) this.w;
                int i = ChatActivityEnterView.U7;
                ((ChatActivityEnterView) obj2).a1((TLRPC.Document) obj, this.n, xa7Var, this.c, this.d, this.e, this.b, this.h, this.f);
                return;
            default:
                uu6 uu6Var = (uu6) obj;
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
                bea beaVar = null;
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
                    if (uu6Var != null) {
                        zocVar = uu6Var.s;
                    } else {
                        zocVar = null;
                    }
                    if (zocVar != null && uu6Var != null) {
                        zocVar.s = true;
                        boolean b2 = zocVar.b();
                        zocVar.s = false;
                        zocVar.t = true;
                        z3 = b2;
                    }
                    boolean z6 = this.f;
                    if (z3) {
                        ArrayList arrayList = new ArrayList();
                        ?? obj5 = new Object();
                        if (!uu6Var.b && (str2 = uu6Var.h) != null) {
                            obj5.c = str2;
                            if (uu6Var.c()) {
                                obj5.y = uu6Var.clone();
                            }
                        } else {
                            String str4 = uu6Var.I;
                            if (str4 != null) {
                                obj5.c = str4;
                            }
                        }
                        obj5.e = uu6Var.c;
                        obj5.f = uu6Var.g;
                        obj5.g = uu6Var.e;
                        obj5.p = uu6Var.d();
                        obj5.o = uu6Var.b;
                        obj5.q = uu6Var.i();
                        obj5.z = uu6Var.m;
                        obj5.A = uu6Var.P;
                        CharSequence charSequence2 = uu6Var.a;
                        if (charSequence2 != null) {
                            str = charSequence2.toString();
                        } else {
                            str = null;
                        }
                        obj5.d = str;
                        obj5.i = uu6Var.n;
                        obj5.j = uu6Var.r;
                        obj5.h = uu6Var.x;
                        obj5.k = uu6Var.s;
                        obj5.r = uu6Var.L;
                        obj5.t = rga.h(uu6Var.a);
                        obj5.u = uu6Var.M;
                        obj5.w = uu6Var.N;
                        obj5.x = uu6Var.c();
                        arrayList.add(obj5);
                        uu6Var.e();
                        k5 a = k5.a(chatActivityEnterView.R);
                        long j = chatActivityEnterView.F3;
                        bb7 bb7Var = chatActivityEnterView.I3;
                        threadMessage4 = chatActivityEnterView.getThreadMessage();
                        vv1 vv1Var = chatActivityEnterView.K3;
                        bb7 bb7Var2 = chatActivityEnterView.O2;
                        if (gw1Var != null) {
                            beaVar = gw1Var.W6();
                        }
                        rga.W(a, arrayList, j, bb7Var, threadMessage4, null, vv1Var, false, false, bb7Var2, null, z5, i4, i3, false, null, beaVar, chatActivityEnterView.l7, z6, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), null, false);
                        z = z5;
                        i4 = i4;
                    } else {
                        rga B = rga.B(chatActivityEnterView.R);
                        long j2 = chatActivityEnterView.F3;
                        if (uu6Var != null) {
                            charSequence = uu6Var.a;
                        } else {
                            charSequence = null;
                        }
                        TL_stories.StoryItem storyItem2 = storyItem;
                        bb7 bb7Var3 = chatActivityEnterView.I3;
                        threadMessage3 = chatActivityEnterView.getThreadMessage();
                        vv1 vv1Var2 = chatActivityEnterView.K3;
                        if (gw1Var != null) {
                            beaVar = gw1Var.W6();
                        }
                        B.u0(document, str3, j2, charSequence, zocVar, bb7Var3, threadMessage3, storyItem2, vv1Var2, null, z5, i4, i3, false, obj4, beaVar, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), z6);
                        z = z5;
                        i4 = i4;
                        qy6.d0(chatActivityEnterView.R).c(document, (int) (System.currentTimeMillis() / 1000), true);
                        if (si3.B(chatActivityEnterView.F3)) {
                            mj7.s1(chatActivityEnterView.S.a).F4(obj4, document);
                        }
                    }
                } else {
                    z = z5;
                    TL_stories.StoryItem storyItem3 = storyItem;
                    if (obj3 instanceof TLRPC.BotInlineResult) {
                        TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj3;
                        if (botInlineResult.document != null) {
                            qy6.d0(chatActivityEnterView.R).c(botInlineResult.document, (int) (System.currentTimeMillis() / 1000), false);
                            if (si3.B(chatActivityEnterView.F3)) {
                                mj7.s1(chatActivityEnterView.S.a).F4(obj4, botInlineResult.document);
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
                            bb7 bb7Var4 = chatActivityEnterView.I3;
                            threadMessage2 = chatActivityEnterView.getThreadMessage();
                            vv1 vv1Var3 = chatActivityEnterView.K3;
                            if (gw1Var != null) {
                                beaVar = gw1Var.W6();
                            }
                            rga.R(i4, j3, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), k5Var, vv1Var3, bb7Var4, threadMessage2, beaVar, hashMap, botInlineResult, null, gw1Var2, z);
                            i4 = i4;
                            z = z;
                        } else {
                            rga B2 = rga.B(chatActivityEnterView.R);
                            TLRPC.Document document2 = botInlineResult.document;
                            long j4 = chatActivityEnterView.F3;
                            bb7 bb7Var5 = chatActivityEnterView.I3;
                            threadMessage = chatActivityEnterView.getThreadMessage();
                            vv1 vv1Var4 = chatActivityEnterView.K3;
                            if (gw1Var != null) {
                                beaVar = gw1Var.W6();
                            }
                            B2.t0(document2, str3, j4, bb7Var5, threadMessage, storyItem3, vv1Var4, null, z, i4, i3, false, obj4, beaVar, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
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

    public fx1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, xa7 xa7Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        this.r = chatActivityEnterView;
        this.s = document;
        this.n = str;
        this.w = xa7Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.h = l;
        this.f = z2;
    }
}
