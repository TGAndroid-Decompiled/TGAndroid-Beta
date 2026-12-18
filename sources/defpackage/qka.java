package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class qka extends an9 {
    public final ArrayList c = new ArrayList();
    public final uka d;

    public qka(uka ukaVar) {
        this.d = ukaVar;
    }

    @Override
    public final boolean D(co9 co9Var) {
        if (co9Var.f == 1) {
            return true;
        }
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        uka ukaVar = this.d;
        tka tkaVar = ukaVar.I;
        int i = 0;
        if (ukaVar.U) {
            arrayList.add(new nka(0));
            arrayList.add(new nka(6));
        } else {
            arrayList.add(new nka(0));
            if (tkaVar != null) {
                ika ikaVar = tkaVar.s;
                boolean z = tkaVar.j;
                if (tkaVar.b() <= 0 && (z || (!tkaVar.e && !tkaVar.m))) {
                    if (!TextUtils.isEmpty(ikaVar.c)) {
                        arrayList.add(new nka(7));
                    } else if (z) {
                        arrayList.add(new nka(5));
                    } else if (tkaVar.a > 0) {
                        if (ikaVar.b) {
                            arrayList.add(new nka(8));
                        } else {
                            arrayList.add(new nka(10));
                        }
                    } else {
                        arrayList.add(new nka(5));
                    }
                }
            }
            if (tkaVar != null) {
                ArrayList arrayList2 = tkaVar.g;
                ArrayList arrayList3 = tkaVar.i;
                if (tkaVar.f) {
                    while (i < arrayList3.size()) {
                        arrayList.add(new nka((TL_stories.StoryReaction) arrayList3.get(i)));
                        i++;
                    }
                } else {
                    while (i < arrayList2.size()) {
                        arrayList.add(new nka((TL_stories.StoryView) arrayList2.get(i)));
                        i++;
                    }
                }
            }
            if (tkaVar != null) {
                if (!tkaVar.e && !tkaVar.m) {
                    if (tkaVar.k) {
                        arrayList.add(new nka(11));
                    } else {
                        ika ikaVar2 = tkaVar.s;
                        if (tkaVar.b() < tkaVar.a && TextUtils.isEmpty(ikaVar2.c) && !ikaVar2.b) {
                            arrayList.add(new nka(12));
                        }
                    }
                } else if (tkaVar.b() <= 0) {
                    arrayList.add(new nka(6));
                } else {
                    arrayList.add(new nka(4));
                }
            }
        }
        arrayList.add(new nka(9));
        f();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int d(int i) {
        return ((nka) this.c.get(i)).a;
    }

    @Override
    public final void t(co9 co9Var, int i) {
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
        if (co9Var.f == 1 && i >= 0) {
            ArrayList arrayList = this.c;
            if (i < arrayList.size()) {
                nka nkaVar = (nka) arrayList.get(i);
                ej9 ej9Var = (ej9) co9Var.a;
                TL_stories.StoryView storyView = nkaVar.b;
                TL_stories.StoryReaction storyReaction = nkaVar.c;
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
                long n = gl3.n(peer);
                int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                uka ukaVar = this.d;
                int i3 = ukaVar.w;
                if (i2 >= 0) {
                    user = ep7.s1(i3).X1(Long.valueOf(n));
                    j = n;
                    chat = null;
                } else {
                    TLRPC.Chat M0 = ep7.s1(i3).M0(Long.valueOf(-n));
                    j = n;
                    chat = M0;
                    user = null;
                }
                boolean remove = ukaVar.J.p.remove(Long.valueOf(j));
                if (storyView != null) {
                    TLRPC.Reaction reaction = storyView.reaction;
                    if (reaction != null && (str2 = vk9.d(reaction).f) != null && str2.equals("❤")) {
                        j3 = 0;
                        z3 = true;
                    } else {
                        j3 = 0;
                        z3 = false;
                    }
                    if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                        f = 1.0f;
                        b2 = 11;
                        ej9Var.c(user, null, null, z3, 0L, storyView.story, false, true, remove);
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
                            ala alaVar = ukaVar.H;
                            if (alaVar == null) {
                                storyItem2 = null;
                            } else {
                                storyItem2 = alaVar.a;
                            }
                            ej9Var.c(user2, null, null, z3, j4, storyItem2, true, true, remove);
                        } else {
                            if (!z3) {
                                reaction2 = storyView.reaction;
                            }
                            ej9Var.c(user2, null, reaction2, z3, storyView.date, null, false, true, remove);
                        }
                    }
                    if (i < arrayList.size() - 1) {
                        b3 = ((nka) arrayList.get(i + 1)).a;
                    } else {
                        b3 = -1;
                    }
                    if (b3 != 1 && b3 != b2 && b3 != 12) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    ej9Var.a = z4;
                    if (ukaVar.b(storyView)) {
                        f2 = f;
                    } else {
                        f2 = 0.5f;
                    }
                    ej9Var.a(false, f2);
                    return;
                }
                TLRPC.Reaction reaction3 = null;
                TLRPC.User user3 = user;
                if (storyReaction != null) {
                    if (storyReaction instanceof TL_stories.TL_storyReaction) {
                        TL_stories.TL_storyReaction tL_storyReaction = (TL_stories.TL_storyReaction) storyReaction;
                        TLRPC.Reaction reaction4 = tL_storyReaction.reaction;
                        if (reaction4 != null && (str = vk9.d(reaction4).f) != null && str.equals("❤")) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            reaction3 = tL_storyReaction.reaction;
                        }
                        ej9Var.c(user3, chat, reaction3, z2, tL_storyReaction.date, null, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                        ej9Var.c(user3, chat, null, false, 0L, ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                        TLRPC.Message message4 = storyReaction.message;
                        if (message4 != null) {
                            j2 = message4.date;
                        } else {
                            j2 = 0;
                        }
                        ala alaVar2 = ukaVar.H;
                        if (alaVar2 == null) {
                            storyItem = null;
                        } else {
                            storyItem = alaVar2.a;
                        }
                        ej9Var.c(user3, chat, null, false, j2, storyItem, true, true, remove);
                    }
                    if (i < arrayList.size() - 1) {
                        b = ((nka) arrayList.get(i + 1)).a;
                    } else {
                        b = -1;
                    }
                    if (b != 1 && b != 11 && b != 12) {
                        z = false;
                    } else {
                        z = true;
                    }
                    ej9Var.a = z;
                    ej9Var.a(false, 1.0f);
                }
            }
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        int i2;
        mi6 mi6Var;
        uka ukaVar = this.d;
        int i3 = ukaVar.w;
        y93 y93Var = ukaVar.s;
        switch (i) {
            case 0:
                mi6Var = new oka(this, ukaVar.getContext(), (byte) 0);
                break;
            case 1:
                zh7 zh7Var = ej9.L;
                mi6Var = new pka(i3, y93Var, this, ukaVar.getContext());
                break;
            case 2:
            case 9:
            default:
                mi6Var = new oka(this, ukaVar.getContext(), (byte) 1);
                break;
            case 3:
                mi6Var = new qr4(ukaVar.getContext(), 70, (byte) 0);
                break;
            case 4:
                js4 js4Var = new js4(ukaVar.getContext(), y93Var);
                js4Var.setIsSingleCell(true);
                js4Var.setViewType(28);
                js4Var.x = false;
                mi6Var = js4Var;
                break;
            case 5:
            case 7:
            case 8:
            case 10:
                if (ukaVar.J.j) {
                    i2 = 12;
                } else if (i != 10 && i != 7 && i != 8 && i != 5) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                w52 w52Var = new w52(i2, y93Var, this, ukaVar.getContext());
                h7b h7bVar = w52Var.d;
                if (i == 7) {
                    h7bVar.setVisibility(8);
                    w52Var.setSubtitle(on6.M0(2131747777, null));
                } else if (i == 8) {
                    h7bVar.setVisibility(8);
                    w52Var.setSubtitle(on6.M0(2131747832, null));
                } else if (i == 10) {
                    h7bVar.setVisibility(0);
                    h7bVar.setText(on6.M0(2131745160, null));
                    w52Var.setSubtitle(on6.M0(2131745162, null));
                } else if (ukaVar.J.j) {
                    h7bVar.setVisibility(8);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) cm.V2(on6.M0(2131750830, null)));
                    boolean N3 = ep7.s1(i3).N3();
                    mi6 mi6Var2 = w52Var.e;
                    if (!N3) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) cm.Q2(on6.M0(2131750829, null), -1, 0, new w0a(ukaVar, (byte) 29), null));
                        String M0 = on6.M0(2131748692, null);
                        w0a w0aVar = new w0a(ukaVar, (byte) 29);
                        ((LinearLayout.LayoutParams) mi6Var2.getLayoutParams()).topMargin = cm.M(12.0f);
                        TextView textView = new TextView(w52Var.getContext());
                        textView.setText(M0);
                        int i4 = j6c.Bi;
                        f6c f6cVar = w52Var.n;
                        m7c.X(textView, i4, f6cVar);
                        textView.setPadding(cm.M(45.0f), cm.M(12.0f), cm.M(45.0f), cm.M(12.0f));
                        textView.setGravity(17);
                        textView.setTypeface(cm.o());
                        textView.setTextSize(1, 15.0f);
                        d79 d79Var = new d79(w52Var.getContext(), (byte) 12);
                        d79Var.setOnClickListener(new wya(w0aVar, (byte) 14));
                        int M = cm.M(8.0f);
                        int i5 = j6c.xi;
                        int u0 = j6c.u0(i5, f6cVar);
                        int o = lq2.o(j6c.u0(i4, f6cVar), 30);
                        w2a g0 = j6c.g0(M, M, M, M, u0, o, o);
                        i7c M2 = m7c.M(i5);
                        i7c g = m7c.g(i4, 30);
                        d79Var.setBackground(g0);
                        m7c.j(d79Var, g0, M2, g, f6cVar);
                        nkf.b(d79Var, 0.05f, 1.5f);
                        d79Var.addView(textView);
                        y6c y6cVar = w52Var.a;
                        y6cVar.setClipChildren(false);
                        y6cVar.addView(d79Var, zdf.t(-2, -2, 1, 0, 28, 0, 4));
                    }
                    mi6Var2.setText(spannableStringBuilder);
                } else {
                    h7bVar.setVisibility(0);
                    if (ukaVar.J.f) {
                        h7bVar.setText(on6.M0(2131747785, null));
                        w52Var.setSubtitle(on6.M0(2131747783, null));
                    } else {
                        h7bVar.setText(on6.M0(2131747742, null));
                        w52Var.setSubtitle(on6.M0(2131747741, null));
                    }
                }
                w52Var.e(false, false);
                mi6Var = w52Var;
                break;
            case 6:
                js4 js4Var2 = new js4(ukaVar.getContext(), y93Var);
                js4Var2.setIsSingleCell(true);
                js4Var2.setIgnoreHeightCheck(true);
                js4Var2.setItemsCount(20);
                js4Var2.setViewType(28);
                js4Var2.x = false;
                mi6Var = js4Var2;
                break;
            case 11:
            case 12:
                mi6 mi6Var3 = new mi6(ukaVar.getContext(), null);
                mi6Var3.setTextSize(1, 13.0f);
                m7c.X(mi6Var3, j6c.s6, y93Var);
                m7c.G(mi6Var3, j6c.D6, y93Var);
                int M3 = cm.M(16.0f);
                int M4 = cm.M(21.0f);
                mi6Var3.setPadding(M4, M3, M4, M3);
                mi6Var3.setMaxLines(Integer.MAX_VALUE);
                mi6Var3.setGravity(17);
                mi6Var3.setDisablePaddingsOffsetY(true);
                if (i == 11) {
                    mi6Var3.setText(cm.Q2(on6.M0(2131743967, null), -1, 0, new w0a(this, (byte) 28), null));
                } else {
                    mi6Var3.setText(on6.M0(2131745161, null));
                }
                mi6Var3.setLayoutParams(new on9(-1, -2));
                mi6Var = mi6Var3;
                break;
        }
        return new co9(mi6Var);
    }
}
