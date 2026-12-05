package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class naa extends sd9 {
    public final ArrayList c = new ArrayList();
    public final raa d;

    public naa(raa raaVar) {
        this.d = raaVar;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        if (ue9Var.f == 1) {
            return true;
        }
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        raa raaVar = this.d;
        qaa qaaVar = raaVar.F;
        int i = 0;
        if (raaVar.R) {
            arrayList.add(new kaa(0));
            arrayList.add(new kaa(6));
        } else {
            arrayList.add(new kaa(0));
            if (qaaVar != null) {
                faa faaVar = qaaVar.s;
                boolean z = qaaVar.j;
                if (qaaVar.b() <= 0 && (z || (!qaaVar.e && !qaaVar.m))) {
                    if (!TextUtils.isEmpty(faaVar.c)) {
                        arrayList.add(new kaa(7));
                    } else if (z) {
                        arrayList.add(new kaa(5));
                    } else if (qaaVar.a > 0) {
                        if (faaVar.b) {
                            arrayList.add(new kaa(8));
                        } else {
                            arrayList.add(new kaa(10));
                        }
                    } else {
                        arrayList.add(new kaa(5));
                    }
                }
            }
            if (qaaVar != null) {
                ArrayList arrayList2 = qaaVar.g;
                ArrayList arrayList3 = qaaVar.i;
                if (qaaVar.f) {
                    while (i < arrayList3.size()) {
                        arrayList.add(new kaa((TL_stories.StoryReaction) arrayList3.get(i)));
                        i++;
                    }
                } else {
                    while (i < arrayList2.size()) {
                        arrayList.add(new kaa((TL_stories.StoryView) arrayList2.get(i)));
                        i++;
                    }
                }
            }
            if (qaaVar != null) {
                if (!qaaVar.e && !qaaVar.m) {
                    if (qaaVar.k) {
                        arrayList.add(new kaa(11));
                    } else {
                        faa faaVar2 = qaaVar.s;
                        if (qaaVar.b() < qaaVar.a && TextUtils.isEmpty(faaVar2.c) && !faaVar2.b) {
                            arrayList.add(new kaa(12));
                        }
                    }
                } else if (qaaVar.b() <= 0) {
                    arrayList.add(new kaa(6));
                } else {
                    arrayList.add(new kaa(4));
                }
            }
        }
        arrayList.add(new kaa(9));
        f();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int d(int i) {
        return ((kaa) this.c.get(i)).a;
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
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
        if (ue9Var.f == 1 && i >= 0) {
            ArrayList arrayList = this.c;
            if (i < arrayList.size()) {
                kaa kaaVar = (kaa) arrayList.get(i);
                w99 w99Var = (w99) ue9Var.a;
                TL_stories.StoryView storyView = kaaVar.b;
                TL_stories.StoryReaction storyReaction = kaaVar.c;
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
                raa raaVar = this.d;
                int i3 = raaVar.w;
                if (i2 >= 0) {
                    user = kh7.s1(i3).X1(Long.valueOf(n));
                    j = n;
                    chat = null;
                } else {
                    TLRPC.Chat M0 = kh7.s1(i3).M0(Long.valueOf(-n));
                    j = n;
                    chat = M0;
                    user = null;
                }
                boolean remove = raaVar.G.p.remove(Long.valueOf(j));
                if (storyView != null) {
                    TLRPC.Reaction reaction = storyView.reaction;
                    if (reaction != null && (str2 = nb9.d(reaction).f) != null && str2.equals("❤")) {
                        j3 = 0;
                        z3 = true;
                    } else {
                        j3 = 0;
                        z3 = false;
                    }
                    if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                        f = 1.0f;
                        b2 = 11;
                        w99Var.c(user, null, null, z3, 0L, storyView.story, false, true, remove);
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
                            yaa yaaVar = raaVar.E;
                            if (yaaVar == null) {
                                storyItem2 = null;
                            } else {
                                storyItem2 = yaaVar.a;
                            }
                            w99Var.c(user2, null, null, z3, j4, storyItem2, true, true, remove);
                        } else {
                            if (!z3) {
                                reaction2 = storyView.reaction;
                            }
                            w99Var.c(user2, null, reaction2, z3, storyView.date, null, false, true, remove);
                        }
                    }
                    if (i < arrayList.size() - 1) {
                        b3 = ((kaa) arrayList.get(i + 1)).a;
                    } else {
                        b3 = -1;
                    }
                    if (b3 != 1 && b3 != b2 && b3 != 12) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    w99Var.a = z4;
                    if (raaVar.b(storyView)) {
                        f2 = f;
                    } else {
                        f2 = 0.5f;
                    }
                    w99Var.a(false, f2);
                    return;
                }
                TLRPC.Reaction reaction3 = null;
                TLRPC.User user3 = user;
                if (storyReaction != null) {
                    if (storyReaction instanceof TL_stories.TL_storyReaction) {
                        TL_stories.TL_storyReaction tL_storyReaction = (TL_stories.TL_storyReaction) storyReaction;
                        TLRPC.Reaction reaction4 = tL_storyReaction.reaction;
                        if (reaction4 != null && (str = nb9.d(reaction4).f) != null && str.equals("❤")) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            reaction3 = tL_storyReaction.reaction;
                        }
                        w99Var.c(user3, chat, reaction3, z2, tL_storyReaction.date, null, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                        w99Var.c(user3, chat, null, false, 0L, ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                        TLRPC.Message message4 = storyReaction.message;
                        if (message4 != null) {
                            j2 = message4.date;
                        } else {
                            j2 = 0;
                        }
                        yaa yaaVar2 = raaVar.E;
                        if (yaaVar2 == null) {
                            storyItem = null;
                        } else {
                            storyItem = yaaVar2.a;
                        }
                        w99Var.c(user3, chat, null, false, j2, storyItem, true, true, remove);
                    }
                    if (i < arrayList.size() - 1) {
                        b = ((kaa) arrayList.get(i + 1)).a;
                    } else {
                        b = -1;
                    }
                    if (b != 1 && b != 11 && b != 12) {
                        z = false;
                    } else {
                        z = true;
                    }
                    w99Var.a = z;
                    w99Var.a(false, 1.0f);
                }
            }
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        int i2;
        ya6 ya6Var;
        raa raaVar = this.d;
        int i3 = raaVar.w;
        w73 w73Var = raaVar.s;
        switch (i) {
            case 0:
                ya6Var = new laa(this, raaVar.getContext(), (byte) 0);
                break;
            case 1:
                ka7 ka7Var = w99.I;
                ya6Var = new maa(i3, w73Var, this, raaVar.getContext());
                break;
            case 2:
            case 9:
            default:
                ya6Var = new laa(this, raaVar.getContext(), (byte) 1);
                break;
            case 3:
                ya6Var = new cn4(raaVar.getContext(), 70, (byte) 0);
                break;
            case 4:
                vn4 vn4Var = new vn4(raaVar.getContext(), w73Var);
                vn4Var.setIsSingleCell(true);
                vn4Var.setViewType(28);
                vn4Var.x = false;
                ya6Var = vn4Var;
                break;
            case 5:
            case 7:
            case 8:
            case 10:
                if (raaVar.G.j) {
                    i2 = 12;
                } else if (i != 10 && i != 7 && i != 8 && i != 5) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                p42 p42Var = new p42(i2, w73Var, this, raaVar.getContext());
                ywa ywaVar = p42Var.d;
                if (i == 7) {
                    ywaVar.setVisibility(8);
                    p42Var.setSubtitle(ag6.M0(2131747845, null));
                } else if (i == 8) {
                    ywaVar.setVisibility(8);
                    p42Var.setSubtitle(ag6.M0(2131747900, null));
                } else if (i == 10) {
                    ywaVar.setVisibility(0);
                    ywaVar.setText(ag6.M0(2131745234, null));
                    p42Var.setSubtitle(ag6.M0(2131745236, null));
                } else if (raaVar.G.j) {
                    ywaVar.setVisibility(8);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) pl.U2(ag6.M0(2131750828, null)));
                    boolean N3 = kh7.s1(i3).N3();
                    ya6 ya6Var2 = p42Var.e;
                    if (!N3) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) pl.P2(ag6.M0(2131750827, null), -1, 0, new ax9(raaVar, (byte) 20), null));
                        String M0 = ag6.M0(2131748753, null);
                        ax9 ax9Var = new ax9(raaVar, (byte) 20);
                        ((LinearLayout.LayoutParams) ya6Var2.getLayoutParams()).topMargin = pl.M(12.0f);
                        TextView textView = new TextView(p42Var.getContext());
                        textView.setText(M0);
                        int i4 = lvb.Ji;
                        hvb hvbVar = p42Var.n;
                        jwb.X(textView, i4, hvbVar);
                        textView.setPadding(pl.M(45.0f), pl.M(12.0f), pl.M(45.0f), pl.M(12.0f));
                        textView.setGravity(17);
                        textView.setTypeface(pl.o());
                        textView.setTextSize(1, 15.0f);
                        yx8 yx8Var = new yx8(p42Var.getContext(), (byte) 13);
                        yx8Var.setOnClickListener(new dya(ax9Var, (byte) 9));
                        int M = pl.M(8.0f);
                        int i5 = lvb.Fi;
                        int v0 = lvb.v0(i5, hvbVar);
                        int o = mo2.o(lvb.v0(i4, hvbVar), 30);
                        fg0 i0 = lvb.i0(M, M, M, M, v0, o, o);
                        fwb M2 = jwb.M(i5);
                        fwb g = jwb.g(i4, 30);
                        yx8Var.setBackground(i0);
                        jwb.j(yx8Var, i0, M2, g, hvbVar);
                        x6f.b(yx8Var, 0.05f, 1.5f);
                        yx8Var.addView(textView);
                        zvb zvbVar = p42Var.a;
                        zvbVar.setClipChildren(false);
                        zvbVar.addView(yx8Var, j0f.t(-2, -2, 1, 0, 28, 0, 4));
                    }
                    ya6Var2.setText(spannableStringBuilder);
                } else {
                    ywaVar.setVisibility(0);
                    if (raaVar.G.f) {
                        ywaVar.setText(ag6.M0(2131747853, null));
                        p42Var.setSubtitle(ag6.M0(2131747851, null));
                    } else {
                        ywaVar.setText(ag6.M0(2131747810, null));
                        p42Var.setSubtitle(ag6.M0(2131747809, null));
                    }
                }
                p42Var.e(false, false);
                ya6Var = p42Var;
                break;
            case 6:
                vn4 vn4Var2 = new vn4(raaVar.getContext(), w73Var);
                vn4Var2.setIsSingleCell(true);
                vn4Var2.setIgnoreHeightCheck(true);
                vn4Var2.setItemsCount(20);
                vn4Var2.setViewType(28);
                vn4Var2.x = false;
                ya6Var = vn4Var2;
                break;
            case 11:
            case 12:
                ya6 ya6Var3 = new ya6(raaVar.getContext(), null);
                ya6Var3.setTextSize(1, 13.0f);
                jwb.X(ya6Var3, lvb.y6, w73Var);
                jwb.G(ya6Var3, lvb.J6, w73Var);
                int M3 = pl.M(16.0f);
                int M4 = pl.M(21.0f);
                ya6Var3.setPadding(M4, M3, M4, M3);
                ya6Var3.setMaxLines(Integer.MAX_VALUE);
                ya6Var3.setGravity(17);
                ya6Var3.setDisablePaddingsOffsetY(true);
                if (i == 11) {
                    ya6Var3.setText(pl.P2(ag6.M0(2131744041, null), -1, 0, new ax9(this, (byte) 19), null));
                } else {
                    ya6Var3.setText(ag6.M0(2131745235, null));
                }
                ya6Var3.setLayoutParams(new ge9(-1, -2));
                ya6Var = ya6Var3;
                break;
        }
        return new ue9(ya6Var);
    }
}
