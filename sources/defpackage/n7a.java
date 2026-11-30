package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class n7a extends qa9 {
    public final ArrayList c = new ArrayList();
    public final r7a d;

    public n7a(r7a r7aVar) {
        this.d = r7aVar;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        if (ub9Var.f == 1) {
            return true;
        }
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        r7a r7aVar = this.d;
        q7a q7aVar = r7aVar.F;
        int i = 0;
        if (r7aVar.R) {
            arrayList.add(new k7a(0));
            arrayList.add(new k7a(6));
        } else {
            arrayList.add(new k7a(0));
            if (q7aVar != null) {
                f7a f7aVar = q7aVar.s;
                boolean z = q7aVar.j;
                if (q7aVar.b() <= 0 && (z || (!q7aVar.e && !q7aVar.m))) {
                    if (!TextUtils.isEmpty(f7aVar.c)) {
                        arrayList.add(new k7a(7));
                    } else if (z) {
                        arrayList.add(new k7a(5));
                    } else if (q7aVar.a > 0) {
                        if (f7aVar.b) {
                            arrayList.add(new k7a(8));
                        } else {
                            arrayList.add(new k7a(10));
                        }
                    } else {
                        arrayList.add(new k7a(5));
                    }
                }
            }
            if (q7aVar != null) {
                ArrayList arrayList2 = q7aVar.g;
                ArrayList arrayList3 = q7aVar.i;
                if (q7aVar.f) {
                    while (i < arrayList3.size()) {
                        arrayList.add(new k7a((TL_stories.StoryReaction) arrayList3.get(i)));
                        i++;
                    }
                } else {
                    while (i < arrayList2.size()) {
                        arrayList.add(new k7a((TL_stories.StoryView) arrayList2.get(i)));
                        i++;
                    }
                }
            }
            if (q7aVar != null) {
                if (!q7aVar.e && !q7aVar.m) {
                    if (q7aVar.k) {
                        arrayList.add(new k7a(11));
                    } else {
                        f7a f7aVar2 = q7aVar.s;
                        if (q7aVar.b() < q7aVar.a && TextUtils.isEmpty(f7aVar2.c) && !f7aVar2.b) {
                            arrayList.add(new k7a(12));
                        }
                    }
                } else if (q7aVar.b() <= 0) {
                    arrayList.add(new k7a(6));
                } else {
                    arrayList.add(new k7a(4));
                }
            }
        }
        arrayList.add(new k7a(9));
        f();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int d(int i) {
        return ((k7a) this.c.get(i)).a;
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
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
        if (ub9Var.f == 1 && i >= 0) {
            ArrayList arrayList = this.c;
            if (i < arrayList.size()) {
                k7a k7aVar = (k7a) arrayList.get(i);
                s69 s69Var = (s69) ub9Var.a;
                TL_stories.StoryView storyView = k7aVar.b;
                TL_stories.StoryReaction storyReaction = k7aVar.c;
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
                long n = ig3.n(peer);
                int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                r7a r7aVar = this.d;
                int i3 = r7aVar.w;
                if (i2 >= 0) {
                    user = ef7.s1(i3).X1(Long.valueOf(n));
                    j = n;
                    chat = null;
                } else {
                    TLRPC.Chat M0 = ef7.s1(i3).M0(Long.valueOf(-n));
                    j = n;
                    chat = M0;
                    user = null;
                }
                boolean remove = r7aVar.G.p.remove(Long.valueOf(j));
                if (storyView != null) {
                    TLRPC.Reaction reaction = storyView.reaction;
                    if (reaction != null && (str2 = k89.d(reaction).f) != null && str2.equals("❤")) {
                        j3 = 0;
                        z3 = true;
                    } else {
                        j3 = 0;
                        z3 = false;
                    }
                    if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                        f = 1.0f;
                        b2 = 11;
                        s69Var.c(user, null, null, z3, 0L, storyView.story, false, true, remove);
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
                            x7a x7aVar = r7aVar.E;
                            if (x7aVar == null) {
                                storyItem2 = null;
                            } else {
                                storyItem2 = x7aVar.a;
                            }
                            s69Var.c(user2, null, null, z3, j4, storyItem2, true, true, remove);
                        } else {
                            if (!z3) {
                                reaction2 = storyView.reaction;
                            }
                            s69Var.c(user2, null, reaction2, z3, storyView.date, null, false, true, remove);
                        }
                    }
                    if (i < arrayList.size() - 1) {
                        b3 = ((k7a) arrayList.get(i + 1)).a;
                    } else {
                        b3 = -1;
                    }
                    if (b3 != 1 && b3 != b2 && b3 != 12) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    s69Var.a = z4;
                    if (r7aVar.b(storyView)) {
                        f2 = f;
                    } else {
                        f2 = 0.5f;
                    }
                    s69Var.a(false, f2);
                    return;
                }
                TLRPC.Reaction reaction3 = null;
                TLRPC.User user3 = user;
                if (storyReaction != null) {
                    if (storyReaction instanceof TL_stories.TL_storyReaction) {
                        TL_stories.TL_storyReaction tL_storyReaction = (TL_stories.TL_storyReaction) storyReaction;
                        TLRPC.Reaction reaction4 = tL_storyReaction.reaction;
                        if (reaction4 != null && (str = k89.d(reaction4).f) != null && str.equals("❤")) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            reaction3 = tL_storyReaction.reaction;
                        }
                        s69Var.c(user3, chat, reaction3, z2, tL_storyReaction.date, null, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                        s69Var.c(user3, chat, null, false, 0L, ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                        TLRPC.Message message4 = storyReaction.message;
                        if (message4 != null) {
                            j2 = message4.date;
                        } else {
                            j2 = 0;
                        }
                        x7a x7aVar2 = r7aVar.E;
                        if (x7aVar2 == null) {
                            storyItem = null;
                        } else {
                            storyItem = x7aVar2.a;
                        }
                        s69Var.c(user3, chat, null, false, j2, storyItem, true, true, remove);
                    }
                    if (i < arrayList.size() - 1) {
                        b = ((k7a) arrayList.get(i + 1)).a;
                    } else {
                        b = -1;
                    }
                    if (b != 1 && b != 11 && b != 12) {
                        z = false;
                    } else {
                        z = true;
                    }
                    s69Var.a = z;
                    s69Var.a(false, 1.0f);
                }
            }
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        int i2;
        v86 v86Var;
        r7a r7aVar = this.d;
        int i3 = r7aVar.w;
        j63 j63Var = r7aVar.s;
        switch (i) {
            case 0:
                v86Var = new l7a(this, r7aVar.getContext(), (byte) 0);
                break;
            case 1:
                f87 f87Var = s69.I;
                v86Var = new m7a(i3, j63Var, this, r7aVar.getContext());
                break;
            case 2:
            case 9:
            default:
                v86Var = new l7a(this, r7aVar.getContext(), (byte) 1);
                break;
            case 3:
                v86Var = new bl4(r7aVar.getContext(), 70, (byte) 0);
                break;
            case 4:
                ul4 ul4Var = new ul4(r7aVar.getContext(), j63Var);
                ul4Var.setIsSingleCell(true);
                ul4Var.setViewType(28);
                ul4Var.x = false;
                v86Var = ul4Var;
                break;
            case 5:
            case 7:
            case 8:
            case 10:
                if (r7aVar.G.j) {
                    i2 = 12;
                } else if (i != 10 && i != 7 && i != 8 && i != 5) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                m32 m32Var = new m32(i2, j63Var, this, r7aVar.getContext());
                nta ntaVar = m32Var.d;
                if (i == 7) {
                    ntaVar.setVisibility(8);
                    m32Var.setSubtitle(xd6.M0(2131747890, null));
                } else if (i == 8) {
                    ntaVar.setVisibility(8);
                    m32Var.setSubtitle(xd6.M0(2131747945, null));
                } else if (i == 10) {
                    ntaVar.setVisibility(0);
                    ntaVar.setText(xd6.M0(2131745282, null));
                    m32Var.setSubtitle(xd6.M0(2131745284, null));
                } else if (r7aVar.G.j) {
                    ntaVar.setVisibility(8);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) hl.T2(xd6.M0(2131750828, null)));
                    boolean M3 = ef7.s1(i3).M3();
                    v86 v86Var2 = m32Var.e;
                    if (!M3) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) hl.O2(xd6.M0(2131750827, null), -1, 0, new q0a(r7aVar, (byte) 12), null));
                        String M0 = xd6.M0(2131748756, null);
                        q0a q0aVar = new q0a(r7aVar, (byte) 12);
                        ((LinearLayout.LayoutParams) v86Var2.getLayoutParams()).topMargin = hl.M(12.0f);
                        TextView textView = new TextView(m32Var.getContext());
                        textView.setText(M0);
                        int i4 = xrb.Ji;
                        trb trbVar = m32Var.n;
                        vsb.X(textView, i4, trbVar);
                        textView.setPadding(hl.M(45.0f), hl.M(12.0f), hl.M(45.0f), hl.M(12.0f));
                        textView.setGravity(17);
                        textView.setTypeface(hl.o());
                        textView.setTextSize(1, 15.0f);
                        xu8 xu8Var = new xu8(m32Var.getContext(), (byte) 13);
                        xu8Var.setOnClickListener(new iwa(q0aVar, (byte) 8));
                        int M = hl.M(8.0f);
                        int i5 = xrb.Fi;
                        int v0 = xrb.v0(i5, trbVar);
                        int o = fn2.o(xrb.v0(i4, trbVar), 30);
                        hf0 i0 = xrb.i0(M, M, M, M, v0, o, o);
                        rsb M2 = vsb.M(i5);
                        rsb g = vsb.g(i4, 30);
                        xu8Var.setBackground(i0);
                        vsb.j(xu8Var, i0, M2, g, trbVar);
                        c3f.b(xu8Var, 0.05f, 1.5f);
                        xu8Var.addView(textView);
                        lsb lsbVar = m32Var.a;
                        lsbVar.setClipChildren(false);
                        lsbVar.addView(xu8Var, rwe.t(-2, -2, 1, 0, 28, 0, 4));
                    }
                    v86Var2.setText(spannableStringBuilder);
                } else {
                    ntaVar.setVisibility(0);
                    if (r7aVar.G.f) {
                        ntaVar.setText(xd6.M0(2131747898, null));
                        m32Var.setSubtitle(xd6.M0(2131747896, null));
                    } else {
                        ntaVar.setText(xd6.M0(2131747855, null));
                        m32Var.setSubtitle(xd6.M0(2131747854, null));
                    }
                }
                m32Var.e(false, false);
                v86Var = m32Var;
                break;
            case 6:
                ul4 ul4Var2 = new ul4(r7aVar.getContext(), j63Var);
                ul4Var2.setIsSingleCell(true);
                ul4Var2.setIgnoreHeightCheck(true);
                ul4Var2.setItemsCount(20);
                ul4Var2.setViewType(28);
                ul4Var2.x = false;
                v86Var = ul4Var2;
                break;
            case 11:
            case 12:
                v86 v86Var3 = new v86(r7aVar.getContext(), null);
                v86Var3.setTextSize(1, 13.0f);
                vsb.X(v86Var3, xrb.y6, j63Var);
                vsb.G(v86Var3, xrb.J6, j63Var);
                int M4 = hl.M(16.0f);
                int M5 = hl.M(21.0f);
                v86Var3.setPadding(M5, M4, M5, M4);
                v86Var3.setMaxLines(Integer.MAX_VALUE);
                v86Var3.setGravity(17);
                v86Var3.setDisablePaddingsOffsetY(true);
                if (i == 11) {
                    v86Var3.setText(hl.O2(xd6.M0(2131744092, null), -1, 0, new q0a(this, (byte) 11), null));
                } else {
                    v86Var3.setText(xd6.M0(2131745283, null));
                }
                v86Var3.setLayoutParams(new gb9(-1, -2));
                v86Var = v86Var3;
                break;
        }
        return new ub9(v86Var);
    }
}
