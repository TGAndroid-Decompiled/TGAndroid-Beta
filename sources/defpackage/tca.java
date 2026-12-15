package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class tca extends cg9 {
    public final ArrayList c = new ArrayList();
    public final xca d;

    public tca(xca xcaVar) {
        this.d = xcaVar;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        if (eh9Var.f == 1) {
            return true;
        }
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        xca xcaVar = this.d;
        wca wcaVar = xcaVar.F;
        int i = 0;
        if (xcaVar.R) {
            arrayList.add(new qca(0));
            arrayList.add(new qca(6));
        } else {
            arrayList.add(new qca(0));
            if (wcaVar != null) {
                lca lcaVar = wcaVar.s;
                boolean z = wcaVar.j;
                if (wcaVar.b() <= 0 && (z || (!wcaVar.e && !wcaVar.m))) {
                    if (!TextUtils.isEmpty(lcaVar.c)) {
                        arrayList.add(new qca(7));
                    } else if (z) {
                        arrayList.add(new qca(5));
                    } else if (wcaVar.a > 0) {
                        if (lcaVar.b) {
                            arrayList.add(new qca(8));
                        } else {
                            arrayList.add(new qca(10));
                        }
                    } else {
                        arrayList.add(new qca(5));
                    }
                }
            }
            if (wcaVar != null) {
                ArrayList arrayList2 = wcaVar.g;
                ArrayList arrayList3 = wcaVar.i;
                if (wcaVar.f) {
                    while (i < arrayList3.size()) {
                        arrayList.add(new qca((TL_stories.StoryReaction) arrayList3.get(i)));
                        i++;
                    }
                } else {
                    while (i < arrayList2.size()) {
                        arrayList.add(new qca((TL_stories.StoryView) arrayList2.get(i)));
                        i++;
                    }
                }
            }
            if (wcaVar != null) {
                if (!wcaVar.e && !wcaVar.m) {
                    if (wcaVar.k) {
                        arrayList.add(new qca(11));
                    } else {
                        lca lcaVar2 = wcaVar.s;
                        if (wcaVar.b() < wcaVar.a && TextUtils.isEmpty(lcaVar2.c) && !lcaVar2.b) {
                            arrayList.add(new qca(12));
                        }
                    }
                } else if (wcaVar.b() <= 0) {
                    arrayList.add(new qca(6));
                } else {
                    arrayList.add(new qca(4));
                }
            }
        }
        arrayList.add(new qca(9));
        f();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int d(int i) {
        return ((qca) this.c.get(i)).a;
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        TLRPC.Peer peer;
        TLRPC.Message message;
        long j;
        TLRPC.Chat chat;
        TLRPC.User user;
        long j2;
        TL_stories.StoryItem storyItem;
        byte b;
        boolean z;
        boolean z2;
        String str;
        long j3;
        boolean z3;
        float f;
        byte b2;
        long j4;
        TL_stories.StoryItem storyItem2;
        byte b3;
        boolean z4;
        float f2;
        String str2;
        TLRPC.Message message2;
        if (eh9Var.f == 1 && i >= 0) {
            ArrayList arrayList = this.c;
            if (i < arrayList.size()) {
                qca qcaVar = (qca) arrayList.get(i);
                fc9 fc9Var = (fc9) eh9Var.a;
                TL_stories.StoryView storyView = qcaVar.b;
                TL_stories.StoryReaction storyReaction = qcaVar.c;
                if (storyView != null) {
                    if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                        peer = storyView.peer_id;
                    } else if ((storyView instanceof TL_stories.TL_storyViewPublicForward) && (message2 = storyView.message) != null) {
                        peer = message2.peer_id;
                    } else {
                        peer = new TLRPC.TL_peerUser();
                        peer.user_id = storyView.user_id;
                    }
                } else if (storyReaction != null) {
                    peer = storyReaction.peer_id;
                    if ((storyReaction instanceof TL_stories.TL_storyReactionPublicForward) && (message = storyReaction.message) != null) {
                        peer = message.peer_id;
                    }
                } else {
                    peer = null;
                }
                long n = si3.n(peer);
                int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                xca xcaVar = this.d;
                int i3 = xcaVar.w;
                if (i2 >= 0) {
                    user = lj7.s1(i3).X1(Long.valueOf(n));
                    j = n;
                    chat = null;
                } else {
                    TLRPC.Chat M0 = lj7.s1(i3).M0(Long.valueOf(-n));
                    j = n;
                    chat = M0;
                    user = null;
                }
                boolean remove = xcaVar.G.p.remove(Long.valueOf(j));
                if (storyView != null) {
                    TLRPC.Reaction reaction = storyView.reaction;
                    if (reaction != null && (str2 = xd9.d(reaction).f) != null && str2.equals("❤")) {
                        j3 = 0;
                        z3 = true;
                    } else {
                        j3 = 0;
                        z3 = false;
                    }
                    if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                        f = 1.0f;
                        b2 = 11;
                        fc9Var.c(user, null, null, z3, 0L, storyView.story, false, true, remove);
                    } else {
                        f = 1.0f;
                        b2 = 11;
                        TLRPC.Reaction reaction2 = null;
                        TLRPC.User user2 = user;
                        if (storyView instanceof TL_stories.TL_storyViewPublicForward) {
                            TLRPC.Message message3 = storyView.message;
                            if (message3 != null) {
                                j4 = message3.date;
                            } else {
                                j4 = j3;
                            }
                            dda ddaVar = xcaVar.E;
                            if (ddaVar == null) {
                                storyItem2 = null;
                            } else {
                                storyItem2 = ddaVar.a;
                            }
                            fc9Var.c(user2, null, null, z3, j4, storyItem2, true, true, remove);
                        } else {
                            if (!z3) {
                                reaction2 = storyView.reaction;
                            }
                            fc9Var.c(user2, null, reaction2, z3, storyView.date, null, false, true, remove);
                        }
                    }
                    if (i < arrayList.size() - 1) {
                        b3 = ((qca) arrayList.get(i + 1)).a;
                    } else {
                        b3 = -1;
                    }
                    if (b3 != 1 && b3 != b2 && b3 != 12) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    fc9Var.a = z4;
                    if (xcaVar.b(storyView)) {
                        f2 = f;
                    } else {
                        f2 = 0.5f;
                    }
                    fc9Var.a(false, f2);
                    return;
                }
                TLRPC.Reaction reaction3 = null;
                TLRPC.User user3 = user;
                if (storyReaction != null) {
                    if (storyReaction instanceof TL_stories.TL_storyReaction) {
                        TL_stories.TL_storyReaction tL_storyReaction = (TL_stories.TL_storyReaction) storyReaction;
                        TLRPC.Reaction reaction4 = tL_storyReaction.reaction;
                        if (reaction4 != null && (str = xd9.d(reaction4).f) != null && str.equals("❤")) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            reaction3 = tL_storyReaction.reaction;
                        }
                        fc9Var.c(user3, chat, reaction3, z2, tL_storyReaction.date, null, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                        fc9Var.c(user3, chat, null, false, 0L, ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                        TLRPC.Message message4 = storyReaction.message;
                        if (message4 != null) {
                            j2 = message4.date;
                        } else {
                            j2 = 0;
                        }
                        dda ddaVar2 = xcaVar.E;
                        if (ddaVar2 == null) {
                            storyItem = null;
                        } else {
                            storyItem = ddaVar2.a;
                        }
                        fc9Var.c(user3, chat, null, false, j2, storyItem, true, true, remove);
                    }
                    if (i < arrayList.size() - 1) {
                        b = ((qca) arrayList.get(i + 1)).a;
                    } else {
                        b = -1;
                    }
                    if (b != 1 && b != 11 && b != 12) {
                        z = false;
                    } else {
                        z = true;
                    }
                    fc9Var.a = z;
                    fc9Var.a(false, 1.0f);
                }
            }
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        int i2;
        fd6 fd6Var;
        xca xcaVar = this.d;
        int i3 = xcaVar.w;
        s83 s83Var = xcaVar.s;
        switch (i) {
            case 0:
                fd6Var = new rca(this, xcaVar.getContext(), (byte) 0);
                break;
            case 1:
                hc7 hc7Var = fc9.I;
                fd6Var = new sca(i3, s83Var, this, xcaVar.getContext());
                break;
            case 2:
            case 9:
            default:
                fd6Var = new rca(this, xcaVar.getContext(), (byte) 1);
                break;
            case 3:
                fd6Var = new xn4(xcaVar.getContext(), 70, (byte) 0);
                break;
            case 4:
                qo4 qo4Var = new qo4(xcaVar.getContext(), s83Var);
                qo4Var.setIsSingleCell(true);
                qo4Var.setViewType(28);
                qo4Var.x = false;
                fd6Var = qo4Var;
                break;
            case 5:
            case 7:
            case 8:
            case 10:
                if (xcaVar.G.j) {
                    i2 = 12;
                } else if (i != 10 && i != 7 && i != 8 && i != 5) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                u42 u42Var = new u42(i2, s83Var, this, xcaVar.getContext());
                kza kzaVar = u42Var.d;
                if (i == 7) {
                    kzaVar.setVisibility(8);
                    u42Var.setSubtitle(hi6.M0(2131747813, null));
                } else if (i == 8) {
                    kzaVar.setVisibility(8);
                    u42Var.setSubtitle(hi6.M0(2131747868, null));
                } else if (i == 10) {
                    kzaVar.setVisibility(0);
                    kzaVar.setText(hi6.M0(2131745196, null));
                    u42Var.setSubtitle(hi6.M0(2131745198, null));
                } else if (xcaVar.G.j) {
                    kzaVar.setVisibility(8);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) bm.V2(hi6.M0(2131750830, null)));
                    boolean N3 = lj7.s1(i3).N3();
                    fd6 fd6Var2 = u42Var.e;
                    if (!N3) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) bm.Q2(hi6.M0(2131750829, null), -1, 0, new iv9(xcaVar, (byte) 27), null));
                        String M0 = hi6.M0(2131748728, null);
                        iv9 iv9Var = new iv9(xcaVar, (byte) 27);
                        ((LinearLayout.LayoutParams) fd6Var2.getLayoutParams()).topMargin = bm.M(12.0f);
                        TextView textView = new TextView(u42Var.getContext());
                        textView.setText(M0);
                        int i4 = cyb.Bi;
                        yxb yxbVar = u42Var.n;
                        ezb.X(textView, i4, yxbVar);
                        textView.setPadding(bm.M(45.0f), bm.M(12.0f), bm.M(45.0f), bm.M(12.0f));
                        textView.setGravity(17);
                        textView.setTypeface(bm.o());
                        textView.setTextSize(1, 15.0f);
                        j09 j09Var = new j09(u42Var.getContext(), (byte) 13);
                        j09Var.setOnClickListener(new mra(iv9Var, (byte) 13));
                        int M = bm.M(8.0f);
                        int i5 = cyb.xi;
                        int u0 = cyb.u0(i5, yxbVar);
                        int o = hp2.o(cyb.u0(i4, yxbVar), 30);
                        wv9 g0 = cyb.g0(M, M, M, M, u0, o, o);
                        azb M2 = ezb.M(i5);
                        azb g = ezb.g(i4, 30);
                        j09Var.setBackground(g0);
                        ezb.j(j09Var, g0, M2, g, yxbVar);
                        r9f.b(j09Var, 0.05f, 1.5f);
                        j09Var.addView(textView);
                        qyb qybVar = u42Var.a;
                        qybVar.setClipChildren(false);
                        qybVar.addView(j09Var, h3f.t(-2, -2, 1, 0, 28, 0, 4));
                    }
                    fd6Var2.setText(spannableStringBuilder);
                } else {
                    kzaVar.setVisibility(0);
                    if (xcaVar.G.f) {
                        kzaVar.setText(hi6.M0(2131747821, null));
                        u42Var.setSubtitle(hi6.M0(2131747819, null));
                    } else {
                        kzaVar.setText(hi6.M0(2131747778, null));
                        u42Var.setSubtitle(hi6.M0(2131747777, null));
                    }
                }
                u42Var.e(false, false);
                fd6Var = u42Var;
                break;
            case 6:
                qo4 qo4Var2 = new qo4(xcaVar.getContext(), s83Var);
                qo4Var2.setIsSingleCell(true);
                qo4Var2.setIgnoreHeightCheck(true);
                qo4Var2.setItemsCount(20);
                qo4Var2.setViewType(28);
                qo4Var2.x = false;
                fd6Var = qo4Var2;
                break;
            case 11:
            case 12:
                fd6 fd6Var3 = new fd6(xcaVar.getContext(), null);
                fd6Var3.setTextSize(1, 13.0f);
                ezb.X(fd6Var3, cyb.s6, s83Var);
                ezb.G(fd6Var3, cyb.D6, s83Var);
                int M3 = bm.M(16.0f);
                int M4 = bm.M(21.0f);
                fd6Var3.setPadding(M4, M3, M4, M3);
                fd6Var3.setMaxLines(Integer.MAX_VALUE);
                fd6Var3.setGravity(17);
                fd6Var3.setDisablePaddingsOffsetY(true);
                if (i == 11) {
                    fd6Var3.setText(bm.Q2(hi6.M0(2131744003, null), -1, 0, new iv9(this, (byte) 26), null));
                } else {
                    fd6Var3.setText(hi6.M0(2131745197, null));
                }
                fd6Var3.setLayoutParams(new qg9(-1, -2));
                fd6Var = fd6Var3;
                break;
        }
        return new eh9(fd6Var);
    }
}
