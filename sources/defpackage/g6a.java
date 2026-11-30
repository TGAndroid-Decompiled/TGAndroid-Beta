package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class g6a extends k99 {
    public final ArrayList c = new ArrayList();
    public final k6a d;

    public g6a(k6a k6aVar) {
        this.d = k6aVar;
    }

    @Override
    public final boolean D(na9 na9Var) {
        if (na9Var.f == 1) {
            return true;
        }
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        k6a k6aVar = this.d;
        j6a j6aVar = k6aVar.F;
        int i = 0;
        if (k6aVar.R) {
            arrayList.add(new d6a(0));
            arrayList.add(new d6a(6));
        } else {
            arrayList.add(new d6a(0));
            if (j6aVar != null) {
                y5a y5aVar = j6aVar.s;
                boolean z = j6aVar.j;
                if (j6aVar.b() <= 0 && (z || (!j6aVar.e && !j6aVar.m))) {
                    if (!TextUtils.isEmpty(y5aVar.c)) {
                        arrayList.add(new d6a(7));
                    } else if (z) {
                        arrayList.add(new d6a(5));
                    } else if (j6aVar.a > 0) {
                        if (y5aVar.b) {
                            arrayList.add(new d6a(8));
                        } else {
                            arrayList.add(new d6a(10));
                        }
                    } else {
                        arrayList.add(new d6a(5));
                    }
                }
            }
            if (j6aVar != null) {
                ArrayList arrayList2 = j6aVar.g;
                ArrayList arrayList3 = j6aVar.i;
                if (j6aVar.f) {
                    while (i < arrayList3.size()) {
                        arrayList.add(new d6a((TL_stories.StoryReaction) arrayList3.get(i)));
                        i++;
                    }
                } else {
                    while (i < arrayList2.size()) {
                        arrayList.add(new d6a((TL_stories.StoryView) arrayList2.get(i)));
                        i++;
                    }
                }
            }
            if (j6aVar != null) {
                if (!j6aVar.e && !j6aVar.m) {
                    if (j6aVar.k) {
                        arrayList.add(new d6a(11));
                    } else {
                        y5a y5aVar2 = j6aVar.s;
                        if (j6aVar.b() < j6aVar.a && TextUtils.isEmpty(y5aVar2.c) && !y5aVar2.b) {
                            arrayList.add(new d6a(12));
                        }
                    }
                } else if (j6aVar.b() <= 0) {
                    arrayList.add(new d6a(6));
                } else {
                    arrayList.add(new d6a(4));
                }
            }
        }
        arrayList.add(new d6a(9));
        f();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int d(int i) {
        return ((d6a) this.c.get(i)).a;
    }

    @Override
    public final void t(na9 na9Var, int i) {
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
        if (na9Var.f == 1 && i >= 0) {
            ArrayList arrayList = this.c;
            if (i < arrayList.size()) {
                d6a d6aVar = (d6a) arrayList.get(i);
                m59 m59Var = (m59) na9Var.a;
                TL_stories.StoryView storyView = d6aVar.b;
                TL_stories.StoryReaction storyReaction = d6aVar.c;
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
                long n = fg3.n(peer);
                int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                k6a k6aVar = this.d;
                int i3 = k6aVar.w;
                if (i2 >= 0) {
                    user = ce7.s1(i3).X1(Long.valueOf(n));
                    j = n;
                    chat = null;
                } else {
                    TLRPC.Chat M0 = ce7.s1(i3).M0(Long.valueOf(-n));
                    j = n;
                    chat = M0;
                    user = null;
                }
                boolean remove = k6aVar.G.p.remove(Long.valueOf(j));
                if (storyView != null) {
                    TLRPC.Reaction reaction = storyView.reaction;
                    if (reaction != null && (str2 = e79.d(reaction).f) != null && str2.equals("❤")) {
                        j3 = 0;
                        z3 = true;
                    } else {
                        j3 = 0;
                        z3 = false;
                    }
                    if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                        f = 1.0f;
                        b2 = 11;
                        m59Var.c(user, null, null, z3, 0L, storyView.story, false, true, remove);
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
                            q6a q6aVar = k6aVar.E;
                            if (q6aVar == null) {
                                storyItem2 = null;
                            } else {
                                storyItem2 = q6aVar.a;
                            }
                            m59Var.c(user2, null, null, z3, j4, storyItem2, true, true, remove);
                        } else {
                            if (!z3) {
                                reaction2 = storyView.reaction;
                            }
                            m59Var.c(user2, null, reaction2, z3, storyView.date, null, false, true, remove);
                        }
                    }
                    if (i < arrayList.size() - 1) {
                        b3 = ((d6a) arrayList.get(i + 1)).a;
                    } else {
                        b3 = -1;
                    }
                    if (b3 != 1 && b3 != b2 && b3 != 12) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    m59Var.a = z4;
                    if (k6aVar.b(storyView)) {
                        f2 = f;
                    } else {
                        f2 = 0.5f;
                    }
                    m59Var.a(false, f2);
                    return;
                }
                TLRPC.Reaction reaction3 = null;
                TLRPC.User user3 = user;
                if (storyReaction != null) {
                    if (storyReaction instanceof TL_stories.TL_storyReaction) {
                        TL_stories.TL_storyReaction tL_storyReaction = (TL_stories.TL_storyReaction) storyReaction;
                        TLRPC.Reaction reaction4 = tL_storyReaction.reaction;
                        if (reaction4 != null && (str = e79.d(reaction4).f) != null && str.equals("❤")) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            reaction3 = tL_storyReaction.reaction;
                        }
                        m59Var.c(user3, chat, reaction3, z2, tL_storyReaction.date, null, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                        m59Var.c(user3, chat, null, false, 0L, ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                        TLRPC.Message message4 = storyReaction.message;
                        if (message4 != null) {
                            j2 = message4.date;
                        } else {
                            j2 = 0;
                        }
                        q6a q6aVar2 = k6aVar.E;
                        if (q6aVar2 == null) {
                            storyItem = null;
                        } else {
                            storyItem = q6aVar2.a;
                        }
                        m59Var.c(user3, chat, null, false, j2, storyItem, true, true, remove);
                    }
                    if (i < arrayList.size() - 1) {
                        b = ((d6a) arrayList.get(i + 1)).a;
                    } else {
                        b = -1;
                    }
                    if (b != 1 && b != 11 && b != 12) {
                        z = false;
                    } else {
                        z = true;
                    }
                    m59Var.a = z;
                    m59Var.a(false, 1.0f);
                }
            }
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        int i2;
        s76 s76Var;
        k6a k6aVar = this.d;
        int i3 = k6aVar.w;
        g63 g63Var = k6aVar.s;
        switch (i) {
            case 0:
                s76Var = new e6a(this, k6aVar.getContext(), (byte) 0);
                break;
            case 1:
                d77 d77Var = m59.I;
                s76Var = new f6a(i3, g63Var, this, k6aVar.getContext());
                break;
            case 2:
            case 9:
            default:
                s76Var = new e6a(this, k6aVar.getContext(), (byte) 1);
                break;
            case 3:
                s76Var = new wk4(k6aVar.getContext(), 70, (byte) 0);
                break;
            case 4:
                pl4 pl4Var = new pl4(k6aVar.getContext(), g63Var);
                pl4Var.setIsSingleCell(true);
                pl4Var.setViewType(28);
                pl4Var.x = false;
                s76Var = pl4Var;
                break;
            case 5:
            case 7:
            case 8:
            case 10:
                if (k6aVar.G.j) {
                    i2 = 12;
                } else if (i != 10 && i != 7 && i != 8 && i != 5) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                m32 m32Var = new m32(i2, g63Var, this, k6aVar.getContext());
                fsa fsaVar = m32Var.d;
                if (i == 7) {
                    fsaVar.setVisibility(8);
                    m32Var.setSubtitle(sc6.M0(2131747890, null));
                } else if (i == 8) {
                    fsaVar.setVisibility(8);
                    m32Var.setSubtitle(sc6.M0(2131747945, null));
                } else if (i == 10) {
                    fsaVar.setVisibility(0);
                    fsaVar.setText(sc6.M0(2131745282, null));
                    m32Var.setSubtitle(sc6.M0(2131745284, null));
                } else if (k6aVar.G.j) {
                    fsaVar.setVisibility(8);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) gl.T2(sc6.M0(2131750828, null)));
                    boolean M3 = ce7.s1(i3).M3();
                    s76 s76Var2 = m32Var.e;
                    if (!M3) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) gl.O2(sc6.M0(2131750827, null), -1, 0, new jz9(k6aVar, (byte) 12), null));
                        String M0 = sc6.M0(2131748756, null);
                        jz9 jz9Var = new jz9(k6aVar, (byte) 12);
                        ((LinearLayout.LayoutParams) s76Var2.getLayoutParams()).topMargin = gl.M(12.0f);
                        TextView textView = new TextView(m32Var.getContext());
                        textView.setText(M0);
                        int i4 = pqb.Ji;
                        kqb kqbVar = m32Var.n;
                        nrb.X(textView, i4, kqbVar);
                        textView.setPadding(gl.M(45.0f), gl.M(12.0f), gl.M(45.0f), gl.M(12.0f));
                        textView.setGravity(17);
                        textView.setTypeface(gl.o());
                        textView.setTextSize(1, 15.0f);
                        ot8 ot8Var = new ot8(m32Var.getContext(), (byte) 13);
                        ot8Var.setOnClickListener(new ava(jz9Var, (byte) 8));
                        int M = gl.M(8.0f);
                        int i5 = pqb.Fi;
                        int v0 = pqb.v0(i5, kqbVar);
                        int o = en2.o(pqb.v0(i4, kqbVar), 30);
                        hf0 i0 = pqb.i0(M, M, M, M, v0, o, o);
                        jrb M2 = nrb.M(i5);
                        jrb g = nrb.g(i4, 30);
                        ot8Var.setBackground(i0);
                        nrb.j(ot8Var, i0, M2, g, kqbVar);
                        g1f.b(ot8Var, 0.05f, 1.5f);
                        ot8Var.addView(textView);
                        drb drbVar = m32Var.a;
                        drbVar.setClipChildren(false);
                        drbVar.addView(ot8Var, que.t(-2, -2, 1, 0, 28, 0, 4));
                    }
                    s76Var2.setText(spannableStringBuilder);
                } else {
                    fsaVar.setVisibility(0);
                    if (k6aVar.G.f) {
                        fsaVar.setText(sc6.M0(2131747898, null));
                        m32Var.setSubtitle(sc6.M0(2131747896, null));
                    } else {
                        fsaVar.setText(sc6.M0(2131747855, null));
                        m32Var.setSubtitle(sc6.M0(2131747854, null));
                    }
                }
                m32Var.e(false, false);
                s76Var = m32Var;
                break;
            case 6:
                pl4 pl4Var2 = new pl4(k6aVar.getContext(), g63Var);
                pl4Var2.setIsSingleCell(true);
                pl4Var2.setIgnoreHeightCheck(true);
                pl4Var2.setItemsCount(20);
                pl4Var2.setViewType(28);
                pl4Var2.x = false;
                s76Var = pl4Var2;
                break;
            case 11:
            case 12:
                s76 s76Var3 = new s76(k6aVar.getContext(), null);
                s76Var3.setTextSize(1, 13.0f);
                nrb.X(s76Var3, pqb.y6, g63Var);
                nrb.G(s76Var3, pqb.J6, g63Var);
                int M4 = gl.M(16.0f);
                int M5 = gl.M(21.0f);
                s76Var3.setPadding(M5, M4, M5, M4);
                s76Var3.setMaxLines(Integer.MAX_VALUE);
                s76Var3.setGravity(17);
                s76Var3.setDisablePaddingsOffsetY(true);
                if (i == 11) {
                    s76Var3.setText(gl.O2(sc6.M0(2131744092, null), -1, 0, new jz9(this, (byte) 11), null));
                } else {
                    s76Var3.setText(sc6.M0(2131745283, null));
                }
                s76Var3.setLayoutParams(new z99(-1, -2));
                s76Var = s76Var3;
                break;
        }
        return new na9(s76Var);
    }
}
