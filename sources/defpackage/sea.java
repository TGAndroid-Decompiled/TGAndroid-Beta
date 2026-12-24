package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class sea extends ai9 {
    public final ArrayList c = new ArrayList();
    public final wea d;

    public sea(wea weaVar) {
        this.d = weaVar;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        if (cj9Var.f == 1) {
            return true;
        }
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        wea weaVar = this.d;
        vea veaVar = weaVar.F;
        int i = 0;
        if (weaVar.R) {
            arrayList.add(new pea(0));
            arrayList.add(new pea(6));
        } else {
            arrayList.add(new pea(0));
            if (veaVar != null) {
                kea keaVar = veaVar.s;
                boolean z = veaVar.j;
                if (veaVar.b() <= 0 && (z || (!veaVar.e && !veaVar.m))) {
                    if (!TextUtils.isEmpty(keaVar.c)) {
                        arrayList.add(new pea(7));
                    } else if (z) {
                        arrayList.add(new pea(5));
                    } else if (veaVar.a > 0) {
                        if (keaVar.b) {
                            arrayList.add(new pea(8));
                        } else {
                            arrayList.add(new pea(10));
                        }
                    } else {
                        arrayList.add(new pea(5));
                    }
                }
            }
            if (veaVar != null) {
                ArrayList arrayList2 = veaVar.g;
                ArrayList arrayList3 = veaVar.i;
                if (veaVar.f) {
                    while (i < arrayList3.size()) {
                        arrayList.add(new pea((TL_stories.StoryReaction) arrayList3.get(i)));
                        i++;
                    }
                } else {
                    while (i < arrayList2.size()) {
                        arrayList.add(new pea((TL_stories.StoryView) arrayList2.get(i)));
                        i++;
                    }
                }
            }
            if (veaVar != null) {
                if (!veaVar.e && !veaVar.m) {
                    if (veaVar.k) {
                        arrayList.add(new pea(11));
                    } else {
                        kea keaVar2 = veaVar.s;
                        if (veaVar.b() < veaVar.a && TextUtils.isEmpty(keaVar2.c) && !keaVar2.b) {
                            arrayList.add(new pea(12));
                        }
                    }
                } else if (veaVar.b() <= 0) {
                    arrayList.add(new pea(6));
                } else {
                    arrayList.add(new pea(4));
                }
            }
        }
        arrayList.add(new pea(9));
        f();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int d(int i) {
        return ((pea) this.c.get(i)).a;
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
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
        if (cj9Var.f == 1 && i >= 0) {
            ArrayList arrayList = this.c;
            if (i < arrayList.size()) {
                pea peaVar = (pea) arrayList.get(i);
                ee9 ee9Var = (ee9) cj9Var.a;
                TL_stories.StoryView storyView = peaVar.b;
                TL_stories.StoryReaction storyReaction = peaVar.c;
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
                long n = qi3.n(peer);
                int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                wea weaVar = this.d;
                int i3 = weaVar.w;
                if (i2 >= 0) {
                    user = pk7.u1(i3).Z1(Long.valueOf(n));
                    j = n;
                    chat = null;
                } else {
                    TLRPC.Chat M0 = pk7.u1(i3).M0(Long.valueOf(-n));
                    j = n;
                    chat = M0;
                    user = null;
                }
                boolean remove = weaVar.G.p.remove(Long.valueOf(j));
                if (storyView != null) {
                    TLRPC.Reaction reaction = storyView.reaction;
                    if (reaction != null && (str2 = vf9.d(reaction).f) != null && str2.equals("❤")) {
                        j3 = 0;
                        z3 = true;
                    } else {
                        j3 = 0;
                        z3 = false;
                    }
                    if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                        f = 1.0f;
                        b2 = 11;
                        ee9Var.c(user, null, null, z3, 0L, storyView.story, false, true, remove);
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
                            cfa cfaVar = weaVar.E;
                            if (cfaVar == null) {
                                storyItem2 = null;
                            } else {
                                storyItem2 = cfaVar.a;
                            }
                            ee9Var.c(user2, null, null, z3, j4, storyItem2, true, true, remove);
                        } else {
                            if (!z3) {
                                reaction2 = storyView.reaction;
                            }
                            ee9Var.c(user2, null, reaction2, z3, storyView.date, null, false, true, remove);
                        }
                    }
                    if (i < arrayList.size() - 1) {
                        b3 = ((pea) arrayList.get(i + 1)).a;
                    } else {
                        b3 = -1;
                    }
                    if (b3 != 1 && b3 != b2 && b3 != 12) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    ee9Var.a = z4;
                    if (weaVar.b(storyView)) {
                        f2 = f;
                    } else {
                        f2 = 0.5f;
                    }
                    ee9Var.a(false, f2);
                    return;
                }
                TLRPC.Reaction reaction3 = null;
                TLRPC.User user3 = user;
                if (storyReaction != null) {
                    if (storyReaction instanceof TL_stories.TL_storyReaction) {
                        TL_stories.TL_storyReaction tL_storyReaction = (TL_stories.TL_storyReaction) storyReaction;
                        TLRPC.Reaction reaction4 = tL_storyReaction.reaction;
                        if (reaction4 != null && (str = vf9.d(reaction4).f) != null && str.equals("❤")) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            reaction3 = tL_storyReaction.reaction;
                        }
                        ee9Var.c(user3, chat, reaction3, z2, tL_storyReaction.date, null, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                        ee9Var.c(user3, chat, null, false, 0L, ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                        TLRPC.Message message4 = storyReaction.message;
                        if (message4 != null) {
                            j2 = message4.date;
                        } else {
                            j2 = 0;
                        }
                        cfa cfaVar2 = weaVar.E;
                        if (cfaVar2 == null) {
                            storyItem = null;
                        } else {
                            storyItem = cfaVar2.a;
                        }
                        ee9Var.c(user3, chat, null, false, j2, storyItem, true, true, remove);
                    }
                    if (i < arrayList.size() - 1) {
                        b = ((pea) arrayList.get(i + 1)).a;
                    } else {
                        b = -1;
                    }
                    if (b != 1 && b != 11 && b != 12) {
                        z = false;
                    } else {
                        z = true;
                    }
                    ee9Var.a = z;
                    ee9Var.a(false, 1.0f);
                }
            }
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        int i2;
        ud6 ud6Var;
        wea weaVar = this.d;
        int i3 = weaVar.w;
        n83 n83Var = weaVar.s;
        switch (i) {
            case 0:
                ud6Var = new qea(this, weaVar.getContext(), (byte) 0);
                break;
            case 1:
                ld7 ld7Var = ee9.I;
                ud6Var = new rea(i3, n83Var, this, weaVar.getContext());
                break;
            case 2:
            case 9:
            default:
                ud6Var = new qea(this, weaVar.getContext(), (byte) 1);
                break;
            case 3:
                ud6Var = new vn4(weaVar.getContext(), 70, (byte) 0);
                break;
            case 4:
                po4 po4Var = new po4(weaVar.getContext(), n83Var);
                po4Var.setIsSingleCell(true);
                po4Var.setViewType(28);
                po4Var.x = false;
                ud6Var = po4Var;
                break;
            case 5:
            case 7:
            case 8:
            case 10:
                if (weaVar.G.j) {
                    i2 = 12;
                } else if (i != 10 && i != 7 && i != 8 && i != 5) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                o42 o42Var = new o42(i2, n83Var, this, weaVar.getContext());
                j1b j1bVar = o42Var.d;
                if (i == 7) {
                    j1bVar.setVisibility(8);
                    o42Var.setSubtitle(wi6.M0(2131747764, null));
                } else if (i == 8) {
                    j1bVar.setVisibility(8);
                    o42Var.setSubtitle(wi6.M0(2131747819, null));
                } else if (i == 10) {
                    j1bVar.setVisibility(0);
                    j1bVar.setText(wi6.M0(2131745146, null));
                    o42Var.setSubtitle(wi6.M0(2131745148, null));
                } else if (weaVar.G.j) {
                    j1bVar.setVisibility(8);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) bm.W2(wi6.M0(2131750827, null)));
                    boolean P3 = pk7.u1(i3).P3();
                    ud6 ud6Var2 = o42Var.e;
                    if (!P3) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) bm.R2(wi6.M0(2131750826, null), -1, 0, new gx9(weaVar, (byte) 26), null));
                        String M0 = wi6.M0(2131748679, null);
                        gx9 gx9Var = new gx9(weaVar, (byte) 26);
                        ((LinearLayout.LayoutParams) ud6Var2.getLayoutParams()).topMargin = bm.M(12.0f);
                        TextView textView = new TextView(o42Var.getContext());
                        textView.setText(M0);
                        int i4 = p0c.Bi;
                        k0c k0cVar = o42Var.n;
                        r1c.X(textView, i4, k0cVar);
                        textView.setPadding(bm.M(45.0f), bm.M(12.0f), bm.M(45.0f), bm.M(12.0f));
                        textView.setGravity(17);
                        textView.setTypeface(bm.o());
                        textView.setTextSize(1, 15.0f);
                        y19 y19Var = new y19(o42Var.getContext(), (byte) 12);
                        y19Var.setOnClickListener(new wsa(gx9Var, (byte) 15));
                        int M = bm.M(8.0f);
                        int i5 = p0c.xi;
                        int u0 = p0c.u0(i5, k0cVar);
                        int p = fp2.p(p0c.u0(i4, k0cVar), 30);
                        tx9 h0 = p0c.h0(M, M, M, M, u0, p, p);
                        n1c M2 = r1c.M(i5);
                        n1c g = r1c.g(i4, 30);
                        y19Var.setBackground(h0);
                        r1c.j(y19Var, h0, M2, g, k0cVar);
                        bdf.b(y19Var, 0.05f, 1.5f);
                        y19Var.addView(textView);
                        d1c d1cVar = o42Var.a;
                        d1cVar.setClipChildren(false);
                        d1cVar.addView(y19Var, n6f.t(-2, -2, 1, 0, 28, 0, 4));
                    }
                    ud6Var2.setText(spannableStringBuilder);
                } else {
                    j1bVar.setVisibility(0);
                    if (weaVar.G.f) {
                        j1bVar.setText(wi6.M0(2131747772, null));
                        o42Var.setSubtitle(wi6.M0(2131747770, null));
                    } else {
                        j1bVar.setText(wi6.M0(2131747729, null));
                        o42Var.setSubtitle(wi6.M0(2131747728, null));
                    }
                }
                o42Var.e(false, false);
                ud6Var = o42Var;
                break;
            case 6:
                po4 po4Var2 = new po4(weaVar.getContext(), n83Var);
                po4Var2.setIsSingleCell(true);
                po4Var2.setIgnoreHeightCheck(true);
                po4Var2.setItemsCount(20);
                po4Var2.setViewType(28);
                po4Var2.x = false;
                ud6Var = po4Var2;
                break;
            case 11:
            case 12:
                ud6 ud6Var3 = new ud6(weaVar.getContext(), null);
                ud6Var3.setTextSize(1, 13.0f);
                r1c.X(ud6Var3, p0c.s6, n83Var);
                r1c.G(ud6Var3, p0c.D6, n83Var);
                int M3 = bm.M(16.0f);
                int M4 = bm.M(21.0f);
                ud6Var3.setPadding(M4, M3, M4, M3);
                ud6Var3.setMaxLines(Integer.MAX_VALUE);
                ud6Var3.setGravity(17);
                ud6Var3.setDisablePaddingsOffsetY(true);
                if (i == 11) {
                    ud6Var3.setText(bm.R2(wi6.M0(2131743924, null), -1, 0, new gx9(this, (byte) 25), null));
                } else {
                    ud6Var3.setText(wi6.M0(2131745147, null));
                }
                ud6Var3.setLayoutParams(new oi9(-1, -2));
                ud6Var = ud6Var3;
                break;
        }
        return new cj9(ud6Var);
    }
}
