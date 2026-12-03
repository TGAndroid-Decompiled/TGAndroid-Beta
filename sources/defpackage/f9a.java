package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class f9a extends kc9 {
    public final ArrayList c = new ArrayList();
    public final j9a d;

    public f9a(j9a j9aVar) {
        this.d = j9aVar;
    }

    @Override
    public final boolean D(od9 od9Var) {
        if (od9Var.f == 1) {
            return true;
        }
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        j9a j9aVar = this.d;
        i9a i9aVar = j9aVar.F;
        int i = 0;
        if (j9aVar.R) {
            arrayList.add(new c9a(0));
            arrayList.add(new c9a(6));
        } else {
            arrayList.add(new c9a(0));
            if (i9aVar != null) {
                x8a x8aVar = i9aVar.s;
                boolean z = i9aVar.j;
                if (i9aVar.b() <= 0 && (z || (!i9aVar.e && !i9aVar.m))) {
                    if (!TextUtils.isEmpty(x8aVar.c)) {
                        arrayList.add(new c9a(7));
                    } else if (z) {
                        arrayList.add(new c9a(5));
                    } else if (i9aVar.a > 0) {
                        if (x8aVar.b) {
                            arrayList.add(new c9a(8));
                        } else {
                            arrayList.add(new c9a(10));
                        }
                    } else {
                        arrayList.add(new c9a(5));
                    }
                }
            }
            if (i9aVar != null) {
                ArrayList arrayList2 = i9aVar.g;
                ArrayList arrayList3 = i9aVar.i;
                if (i9aVar.f) {
                    while (i < arrayList3.size()) {
                        arrayList.add(new c9a((TL_stories.StoryReaction) arrayList3.get(i)));
                        i++;
                    }
                } else {
                    while (i < arrayList2.size()) {
                        arrayList.add(new c9a((TL_stories.StoryView) arrayList2.get(i)));
                        i++;
                    }
                }
            }
            if (i9aVar != null) {
                if (!i9aVar.e && !i9aVar.m) {
                    if (i9aVar.k) {
                        arrayList.add(new c9a(11));
                    } else {
                        x8a x8aVar2 = i9aVar.s;
                        if (i9aVar.b() < i9aVar.a && TextUtils.isEmpty(x8aVar2.c) && !x8aVar2.b) {
                            arrayList.add(new c9a(12));
                        }
                    }
                } else if (i9aVar.b() <= 0) {
                    arrayList.add(new c9a(6));
                } else {
                    arrayList.add(new c9a(4));
                }
            }
        }
        arrayList.add(new c9a(9));
        f();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int d(int i) {
        return ((c9a) this.c.get(i)).a;
    }

    @Override
    public final void t(od9 od9Var, int i) {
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
        if (od9Var.f == 1 && i >= 0) {
            ArrayList arrayList = this.c;
            if (i < arrayList.size()) {
                c9a c9aVar = (c9a) arrayList.get(i);
                m89 m89Var = (m89) od9Var.a;
                TL_stories.StoryView storyView = c9aVar.b;
                TL_stories.StoryReaction storyReaction = c9aVar.c;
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
                long n = uh3.n(peer);
                int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                j9a j9aVar = this.d;
                int i3 = j9aVar.w;
                if (i2 >= 0) {
                    user = yg7.s1(i3).X1(Long.valueOf(n));
                    j = n;
                    chat = null;
                } else {
                    TLRPC.Chat M0 = yg7.s1(i3).M0(Long.valueOf(-n));
                    j = n;
                    chat = M0;
                    user = null;
                }
                boolean remove = j9aVar.G.p.remove(Long.valueOf(j));
                if (storyView != null) {
                    TLRPC.Reaction reaction = storyView.reaction;
                    if (reaction != null && (str2 = ea9.d(reaction).f) != null && str2.equals("❤")) {
                        j3 = 0;
                        z3 = true;
                    } else {
                        j3 = 0;
                        z3 = false;
                    }
                    if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                        f = 1.0f;
                        b2 = 11;
                        m89Var.c(user, null, null, z3, 0L, storyView.story, false, true, remove);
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
                            p9a p9aVar = j9aVar.E;
                            if (p9aVar == null) {
                                storyItem2 = null;
                            } else {
                                storyItem2 = p9aVar.a;
                            }
                            m89Var.c(user2, null, null, z3, j4, storyItem2, true, true, remove);
                        } else {
                            if (!z3) {
                                reaction2 = storyView.reaction;
                            }
                            m89Var.c(user2, null, reaction2, z3, storyView.date, null, false, true, remove);
                        }
                    }
                    if (i < arrayList.size() - 1) {
                        b3 = ((c9a) arrayList.get(i + 1)).a;
                    } else {
                        b3 = -1;
                    }
                    if (b3 != 1 && b3 != b2 && b3 != 12) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    m89Var.a = z4;
                    if (j9aVar.b(storyView)) {
                        f2 = f;
                    } else {
                        f2 = 0.5f;
                    }
                    m89Var.a(false, f2);
                    return;
                }
                TLRPC.Reaction reaction3 = null;
                TLRPC.User user3 = user;
                if (storyReaction != null) {
                    if (storyReaction instanceof TL_stories.TL_storyReaction) {
                        TL_stories.TL_storyReaction tL_storyReaction = (TL_stories.TL_storyReaction) storyReaction;
                        TLRPC.Reaction reaction4 = tL_storyReaction.reaction;
                        if (reaction4 != null && (str = ea9.d(reaction4).f) != null && str.equals("❤")) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            reaction3 = tL_storyReaction.reaction;
                        }
                        m89Var.c(user3, chat, reaction3, z2, tL_storyReaction.date, null, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                        m89Var.c(user3, chat, null, false, 0L, ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                        TLRPC.Message message4 = storyReaction.message;
                        if (message4 != null) {
                            j2 = message4.date;
                        } else {
                            j2 = 0;
                        }
                        p9a p9aVar2 = j9aVar.E;
                        if (p9aVar2 == null) {
                            storyItem = null;
                        } else {
                            storyItem = p9aVar2.a;
                        }
                        m89Var.c(user3, chat, null, false, j2, storyItem, true, true, remove);
                    }
                    if (i < arrayList.size() - 1) {
                        b = ((c9a) arrayList.get(i + 1)).a;
                    } else {
                        b = -1;
                    }
                    if (b != 1 && b != 11 && b != 12) {
                        z = false;
                    } else {
                        z = true;
                    }
                    m89Var.a = z;
                    m89Var.a(false, 1.0f);
                }
            }
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        int i2;
        ma6 ma6Var;
        j9a j9aVar = this.d;
        int i3 = j9aVar.w;
        w73 w73Var = j9aVar.s;
        switch (i) {
            case 0:
                ma6Var = new d9a(this, j9aVar.getContext(), (byte) 0);
                break;
            case 1:
                y97 y97Var = m89.I;
                ma6Var = new e9a(i3, w73Var, this, j9aVar.getContext());
                break;
            case 2:
            case 9:
            default:
                ma6Var = new d9a(this, j9aVar.getContext(), (byte) 1);
                break;
            case 3:
                ma6Var = new sm4(j9aVar.getContext(), 70, (byte) 0);
                break;
            case 4:
                kn4 kn4Var = new kn4(j9aVar.getContext(), w73Var);
                kn4Var.setIsSingleCell(true);
                kn4Var.setViewType(28);
                kn4Var.x = false;
                ma6Var = kn4Var;
                break;
            case 5:
            case 7:
            case 8:
            case 10:
                if (j9aVar.G.j) {
                    i2 = 12;
                } else if (i != 10 && i != 7 && i != 8 && i != 5) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                p42 p42Var = new p42(i2, w73Var, this, j9aVar.getContext());
                kva kvaVar = p42Var.d;
                if (i == 7) {
                    kvaVar.setVisibility(8);
                    p42Var.setSubtitle(of6.M0(2131747885, null));
                } else if (i == 8) {
                    kvaVar.setVisibility(8);
                    p42Var.setSubtitle(of6.M0(2131747940, null));
                } else if (i == 10) {
                    kvaVar.setVisibility(0);
                    kvaVar.setText(of6.M0(2131745277, null));
                    p42Var.setSubtitle(of6.M0(2131745279, null));
                } else if (j9aVar.G.j) {
                    kvaVar.setVisibility(8);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) ol.T2(of6.M0(2131750828, null)));
                    boolean L3 = yg7.s1(i3).L3();
                    ma6 ma6Var2 = p42Var.e;
                    if (!L3) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) ol.O2(of6.M0(2131750827, null), -1, 0, new e1a(j9aVar, (byte) 15), null));
                        String M0 = of6.M0(2131748753, null);
                        e1a e1aVar = new e1a(j9aVar, (byte) 15);
                        ((LinearLayout.LayoutParams) ma6Var2.getLayoutParams()).topMargin = ol.M(12.0f);
                        TextView textView = new TextView(p42Var.getContext());
                        textView.setText(M0);
                        int i4 = wtb.Ji;
                        rtb rtbVar = p42Var.n;
                        uub.X(textView, i4, rtbVar);
                        textView.setPadding(ol.M(45.0f), ol.M(12.0f), ol.M(45.0f), ol.M(12.0f));
                        textView.setGravity(17);
                        textView.setTypeface(ol.o());
                        textView.setTextSize(1, 15.0f);
                        rw8 rw8Var = new rw8(p42Var.getContext(), (byte) 13);
                        rw8Var.setOnClickListener(new fya(e1aVar, (byte) 8));
                        int M = ol.M(8.0f);
                        int i5 = wtb.Fi;
                        int v0 = wtb.v0(i5, rtbVar);
                        int o = lo2.o(wtb.v0(i4, rtbVar), 30);
                        eg0 i0 = wtb.i0(M, M, M, M, v0, o, o);
                        qub M2 = uub.M(i5);
                        qub g = uub.g(i4, 30);
                        rw8Var.setBackground(i0);
                        uub.j(rw8Var, i0, M2, g, rtbVar);
                        d5f.b(rw8Var, 0.05f, 1.5f);
                        rw8Var.addView(textView);
                        kub kubVar = p42Var.a;
                        kubVar.setClipChildren(false);
                        kubVar.addView(rw8Var, sye.t(-2, -2, 1, 0, 28, 0, 4));
                    }
                    ma6Var2.setText(spannableStringBuilder);
                } else {
                    kvaVar.setVisibility(0);
                    if (j9aVar.G.f) {
                        kvaVar.setText(of6.M0(2131747893, null));
                        p42Var.setSubtitle(of6.M0(2131747891, null));
                    } else {
                        kvaVar.setText(of6.M0(2131747850, null));
                        p42Var.setSubtitle(of6.M0(2131747849, null));
                    }
                }
                p42Var.e(false, false);
                ma6Var = p42Var;
                break;
            case 6:
                kn4 kn4Var2 = new kn4(j9aVar.getContext(), w73Var);
                kn4Var2.setIsSingleCell(true);
                kn4Var2.setIgnoreHeightCheck(true);
                kn4Var2.setItemsCount(20);
                kn4Var2.setViewType(28);
                kn4Var2.x = false;
                ma6Var = kn4Var2;
                break;
            case 11:
            case 12:
                ma6 ma6Var3 = new ma6(j9aVar.getContext(), null);
                ma6Var3.setTextSize(1, 13.0f);
                uub.X(ma6Var3, wtb.y6, w73Var);
                uub.G(ma6Var3, wtb.J6, w73Var);
                int M3 = ol.M(16.0f);
                int M4 = ol.M(21.0f);
                ma6Var3.setPadding(M4, M3, M4, M3);
                ma6Var3.setMaxLines(Integer.MAX_VALUE);
                ma6Var3.setGravity(17);
                ma6Var3.setDisablePaddingsOffsetY(true);
                if (i == 11) {
                    ma6Var3.setText(ol.O2(of6.M0(2131744086, null), -1, 0, new e1a(this, (byte) 14), null));
                } else {
                    ma6Var3.setText(of6.M0(2131745278, null));
                }
                ma6Var3.setLayoutParams(new ad9(-1, -2));
                ma6Var = ma6Var3;
                break;
        }
        return new od9(ma6Var);
    }
}
