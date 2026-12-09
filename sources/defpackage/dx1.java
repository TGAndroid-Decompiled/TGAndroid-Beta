package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class dx1 implements Runnable {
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

    public dx1(b02 b02Var, Object obj, hu6 hu6Var, boolean z, int i, int i2, boolean z2, Long l, String str, Object obj2) {
        this.r = b02Var;
        this.b = obj;
        this.s = hu6Var;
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
        pa7 threadMessage;
        pa7 threadMessage2;
        gnc gncVar;
        CharSequence charSequence;
        pa7 threadMessage3;
        String str;
        pa7 threadMessage4;
        String str2;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        switch (b) {
            case 0:
                la7 la7Var = (la7) this.w;
                int i = ChatActivityEnterView.W7;
                ((ChatActivityEnterView) obj2).a1((TLRPC.Document) obj, this.n, la7Var, this.c, this.d, this.e, this.b, this.h, this.f);
                return;
            default:
                hu6 hu6Var = (hu6) obj;
                ChatActivityEnterView chatActivityEnterView = ((b02) obj2).a;
                boolean z2 = chatActivityEnterView.o4;
                kw1 kw1Var = chatActivityEnterView.E3;
                boolean z3 = false;
                if (z2) {
                    if (chatActivityEnterView.G2 != 0) {
                        chatActivityEnterView.V0.z();
                    }
                    chatActivityEnterView.Z1(false, true, false, true);
                }
                i02 i02Var = chatActivityEnterView.O3;
                ada adaVar = null;
                if (i02Var != null) {
                    storyItem = i02Var.F0();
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
                    if (hu6Var != null) {
                        gncVar = hu6Var.s;
                    } else {
                        gncVar = null;
                    }
                    if (gncVar != null && hu6Var != null) {
                        gncVar.s = true;
                        boolean b2 = gncVar.b();
                        gncVar.s = false;
                        gncVar.t = true;
                        z3 = b2;
                    }
                    boolean z6 = this.f;
                    if (z3) {
                        ArrayList arrayList = new ArrayList();
                        ?? obj5 = new Object();
                        if (!hu6Var.b && (str2 = hu6Var.h) != null) {
                            obj5.c = str2;
                            if (hu6Var.c()) {
                                obj5.y = hu6Var.clone();
                            }
                        } else {
                            String str4 = hu6Var.I;
                            if (str4 != null) {
                                obj5.c = str4;
                            }
                        }
                        obj5.e = hu6Var.c;
                        obj5.f = hu6Var.g;
                        obj5.g = hu6Var.e;
                        obj5.p = hu6Var.d();
                        obj5.o = hu6Var.b;
                        obj5.q = hu6Var.i();
                        obj5.z = hu6Var.m;
                        obj5.A = hu6Var.P;
                        CharSequence charSequence2 = hu6Var.a;
                        if (charSequence2 != null) {
                            str = charSequence2.toString();
                        } else {
                            str = null;
                        }
                        obj5.d = str;
                        obj5.i = hu6Var.n;
                        obj5.j = hu6Var.r;
                        obj5.h = hu6Var.x;
                        obj5.k = hu6Var.s;
                        obj5.r = hu6Var.L;
                        obj5.t = qfa.h(hu6Var.a);
                        obj5.u = hu6Var.M;
                        obj5.w = hu6Var.N;
                        obj5.x = hu6Var.c();
                        arrayList.add(obj5);
                        hu6Var.e();
                        k5 a = k5.a(chatActivityEnterView.R);
                        long j = chatActivityEnterView.F3;
                        pa7 pa7Var = chatActivityEnterView.I3;
                        threadMessage4 = chatActivityEnterView.getThreadMessage();
                        zv1 zv1Var = chatActivityEnterView.K3;
                        pa7 pa7Var2 = chatActivityEnterView.O2;
                        if (kw1Var != null) {
                            adaVar = kw1Var.X6();
                        }
                        qfa.W(a, arrayList, j, pa7Var, threadMessage4, null, zv1Var, false, false, pa7Var2, null, z5, i4, i3, false, null, adaVar, chatActivityEnterView.n7, z6, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), null, false);
                        z = z5;
                        i4 = i4;
                    } else {
                        qfa B = qfa.B(chatActivityEnterView.R);
                        long j2 = chatActivityEnterView.F3;
                        if (hu6Var != null) {
                            charSequence = hu6Var.a;
                        } else {
                            charSequence = null;
                        }
                        TL_stories.StoryItem storyItem2 = storyItem;
                        pa7 pa7Var3 = chatActivityEnterView.I3;
                        threadMessage3 = chatActivityEnterView.getThreadMessage();
                        zv1 zv1Var2 = chatActivityEnterView.K3;
                        if (kw1Var != null) {
                            adaVar = kw1Var.X6();
                        }
                        B.u0(document, str3, j2, charSequence, gncVar, pa7Var3, threadMessage3, storyItem2, zv1Var2, null, z5, i4, i3, false, obj4, adaVar, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), z6);
                        z = z5;
                        i4 = i4;
                        dy6.d0(chatActivityEnterView.R).c(document, (int) (System.currentTimeMillis() / 1000), true);
                        if (gi3.B(chatActivityEnterView.F3)) {
                            xi7.s1(chatActivityEnterView.S.a).F4(obj4, document);
                        }
                    }
                } else {
                    z = z5;
                    TL_stories.StoryItem storyItem3 = storyItem;
                    if (obj3 instanceof TLRPC.BotInlineResult) {
                        TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj3;
                        if (botInlineResult.document != null) {
                            dy6.d0(chatActivityEnterView.R).c(botInlineResult.document, (int) (System.currentTimeMillis() / 1000), false);
                            if (gi3.B(chatActivityEnterView.F3)) {
                                xi7.s1(chatActivityEnterView.S.a).F4(obj4, botInlineResult.document);
                            }
                        }
                        TLRPC.User user = (TLRPC.User) obj4;
                        HashMap hashMap = new HashMap();
                        hashMap.put("id", botInlineResult.id);
                        hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                        hashMap.put("force_gif", "1");
                        if (storyItem3 == null) {
                            kw1 kw1Var2 = chatActivityEnterView.E3;
                            k5 k5Var = chatActivityEnterView.S;
                            long j3 = chatActivityEnterView.F3;
                            pa7 pa7Var4 = chatActivityEnterView.I3;
                            threadMessage2 = chatActivityEnterView.getThreadMessage();
                            zv1 zv1Var3 = chatActivityEnterView.K3;
                            if (kw1Var != null) {
                                adaVar = kw1Var.X6();
                            }
                            qfa.R(i4, j3, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), k5Var, zv1Var3, pa7Var4, threadMessage2, adaVar, hashMap, botInlineResult, null, kw1Var2, z);
                            i4 = i4;
                            z = z;
                        } else {
                            qfa B2 = qfa.B(chatActivityEnterView.R);
                            TLRPC.Document document2 = botInlineResult.document;
                            long j4 = chatActivityEnterView.F3;
                            pa7 pa7Var5 = chatActivityEnterView.I3;
                            threadMessage = chatActivityEnterView.getThreadMessage();
                            zv1 zv1Var4 = chatActivityEnterView.K3;
                            if (kw1Var != null) {
                                adaVar = kw1Var.X6();
                            }
                            B2.t0(document2, str3, j4, pa7Var5, threadMessage, storyItem3, zv1Var4, null, z, i4, i3, false, obj4, adaVar, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
                        }
                        if (chatActivityEnterView.G2 != 0) {
                            chatActivityEnterView.Y1(0, true);
                            chatActivityEnterView.V0.r(true);
                            chatActivityEnterView.V0.z();
                        }
                    }
                }
                i02 i02Var2 = chatActivityEnterView.O3;
                if (i02Var2 != null) {
                    i02Var2.v(null, z, i4, 0, 0L);
                    return;
                }
                return;
        }
    }

    public dx1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, la7 la7Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        this.r = chatActivityEnterView;
        this.s = document;
        this.n = str;
        this.w = la7Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.h = l;
        this.f = z2;
    }
}
