package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ax1 implements Runnable {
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

    public ax1(xz1 xz1Var, Object obj, vt6 vt6Var, boolean z, int i, int i2, boolean z2, Long l, String str, Object obj2) {
        this.r = xz1Var;
        this.b = obj;
        this.s = vt6Var;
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
        ca7 threadMessage;
        ca7 threadMessage2;
        wmc wmcVar;
        CharSequence charSequence;
        ca7 threadMessage3;
        String str;
        ca7 threadMessage4;
        String str2;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        switch (b) {
            case 0:
                y97 y97Var = (y97) this.w;
                int i = ChatActivityEnterView.W7;
                ((ChatActivityEnterView) obj2).a1((TLRPC.Document) obj, this.n, y97Var, this.c, this.d, this.e, this.b, this.h, this.f);
                return;
            default:
                vt6 vt6Var = (vt6) obj;
                ChatActivityEnterView chatActivityEnterView = ((xz1) obj2).a;
                boolean z2 = chatActivityEnterView.o4;
                hw1 hw1Var = chatActivityEnterView.E3;
                boolean z3 = false;
                if (z2) {
                    if (chatActivityEnterView.G2 != 0) {
                        chatActivityEnterView.V0.z();
                    }
                    chatActivityEnterView.Z1(false, true, false, true);
                }
                e02 e02Var = chatActivityEnterView.O3;
                tca tcaVar = null;
                if (e02Var != null) {
                    storyItem = e02Var.L0();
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
                    if (vt6Var != null) {
                        wmcVar = vt6Var.s;
                    } else {
                        wmcVar = null;
                    }
                    if (wmcVar != null && vt6Var != null) {
                        wmcVar.s = true;
                        boolean b2 = wmcVar.b();
                        wmcVar.s = false;
                        wmcVar.t = true;
                        z3 = b2;
                    }
                    boolean z6 = this.f;
                    if (z3) {
                        ArrayList arrayList = new ArrayList();
                        ?? obj5 = new Object();
                        if (!vt6Var.b && (str2 = vt6Var.h) != null) {
                            obj5.c = str2;
                            if (vt6Var.c()) {
                                obj5.y = vt6Var.clone();
                            }
                        } else {
                            String str4 = vt6Var.I;
                            if (str4 != null) {
                                obj5.c = str4;
                            }
                        }
                        obj5.e = vt6Var.c;
                        obj5.f = vt6Var.g;
                        obj5.g = vt6Var.e;
                        obj5.p = vt6Var.d();
                        obj5.o = vt6Var.b;
                        obj5.q = vt6Var.i();
                        obj5.z = vt6Var.m;
                        obj5.A = vt6Var.P;
                        CharSequence charSequence2 = vt6Var.a;
                        if (charSequence2 != null) {
                            str = charSequence2.toString();
                        } else {
                            str = null;
                        }
                        obj5.d = str;
                        obj5.i = vt6Var.n;
                        obj5.j = vt6Var.r;
                        obj5.h = vt6Var.x;
                        obj5.k = vt6Var.s;
                        obj5.r = vt6Var.L;
                        obj5.t = ifa.h(vt6Var.a);
                        obj5.u = vt6Var.M;
                        obj5.w = vt6Var.N;
                        obj5.x = vt6Var.c();
                        arrayList.add(obj5);
                        vt6Var.e();
                        k5 a = k5.a(chatActivityEnterView.R);
                        long j = chatActivityEnterView.F3;
                        ca7 ca7Var = chatActivityEnterView.I3;
                        threadMessage4 = chatActivityEnterView.getThreadMessage();
                        wv1 wv1Var = chatActivityEnterView.K3;
                        ca7 ca7Var2 = chatActivityEnterView.O2;
                        if (hw1Var != null) {
                            tcaVar = hw1Var.Y6();
                        }
                        ifa.W(a, arrayList, j, ca7Var, threadMessage4, null, wv1Var, false, false, ca7Var2, null, z5, i4, i3, false, null, tcaVar, chatActivityEnterView.n7, z6, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), null, false);
                        z = z5;
                        i4 = i4;
                    } else {
                        ifa B = ifa.B(chatActivityEnterView.R);
                        long j2 = chatActivityEnterView.F3;
                        if (vt6Var != null) {
                            charSequence = vt6Var.a;
                        } else {
                            charSequence = null;
                        }
                        TL_stories.StoryItem storyItem2 = storyItem;
                        ca7 ca7Var3 = chatActivityEnterView.I3;
                        threadMessage3 = chatActivityEnterView.getThreadMessage();
                        wv1 wv1Var2 = chatActivityEnterView.K3;
                        if (hw1Var != null) {
                            tcaVar = hw1Var.Y6();
                        }
                        B.u0(document, str3, j2, charSequence, wmcVar, ca7Var3, threadMessage3, storyItem2, wv1Var2, null, z5, i4, i3, false, obj4, tcaVar, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), z6);
                        z = z5;
                        i4 = i4;
                        rx6.d0(chatActivityEnterView.R).c(document, (int) (System.currentTimeMillis() / 1000), true);
                        if (fi3.B(chatActivityEnterView.F3)) {
                            li7.s1(chatActivityEnterView.S.a).F4(obj4, document);
                        }
                    }
                } else {
                    z = z5;
                    TL_stories.StoryItem storyItem3 = storyItem;
                    if (obj3 instanceof TLRPC.BotInlineResult) {
                        TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj3;
                        if (botInlineResult.document != null) {
                            rx6.d0(chatActivityEnterView.R).c(botInlineResult.document, (int) (System.currentTimeMillis() / 1000), false);
                            if (fi3.B(chatActivityEnterView.F3)) {
                                li7.s1(chatActivityEnterView.S.a).F4(obj4, botInlineResult.document);
                            }
                        }
                        TLRPC.User user = (TLRPC.User) obj4;
                        HashMap hashMap = new HashMap();
                        hashMap.put("id", botInlineResult.id);
                        hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                        hashMap.put("force_gif", "1");
                        if (storyItem3 == null) {
                            hw1 hw1Var2 = chatActivityEnterView.E3;
                            k5 k5Var = chatActivityEnterView.S;
                            long j3 = chatActivityEnterView.F3;
                            ca7 ca7Var4 = chatActivityEnterView.I3;
                            threadMessage2 = chatActivityEnterView.getThreadMessage();
                            wv1 wv1Var3 = chatActivityEnterView.K3;
                            if (hw1Var != null) {
                                tcaVar = hw1Var.Y6();
                            }
                            ifa.R(i4, j3, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), k5Var, wv1Var3, ca7Var4, threadMessage2, tcaVar, hashMap, botInlineResult, null, hw1Var2, z);
                            i4 = i4;
                            z = z;
                        } else {
                            ifa B2 = ifa.B(chatActivityEnterView.R);
                            TLRPC.Document document2 = botInlineResult.document;
                            long j4 = chatActivityEnterView.F3;
                            ca7 ca7Var5 = chatActivityEnterView.I3;
                            threadMessage = chatActivityEnterView.getThreadMessage();
                            wv1 wv1Var4 = chatActivityEnterView.K3;
                            if (hw1Var != null) {
                                tcaVar = hw1Var.Y6();
                            }
                            B2.t0(document2, str3, j4, ca7Var5, threadMessage, storyItem3, wv1Var4, null, z, i4, i3, false, obj4, tcaVar, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
                        }
                        if (chatActivityEnterView.G2 != 0) {
                            chatActivityEnterView.Y1(0, true);
                            chatActivityEnterView.V0.s(true);
                            chatActivityEnterView.V0.z();
                        }
                    }
                }
                e02 e02Var2 = chatActivityEnterView.O3;
                if (e02Var2 != null) {
                    e02Var2.v(null, z, i4, 0, 0L);
                    return;
                }
                return;
        }
    }

    public ax1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, y97 y97Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        this.r = chatActivityEnterView;
        this.s = document;
        this.n = str;
        this.w = y97Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.h = l;
        this.f = z2;
    }
}
