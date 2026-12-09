package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class tba extends gf9 {
    public final ArrayList c = new ArrayList();
    public final xba d;

    public tba(xba xbaVar) {
        this.d = xbaVar;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        if (ig9Var.f == 1) {
            return true;
        }
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        xba xbaVar = this.d;
        wba wbaVar = xbaVar.F;
        int i = 0;
        if (xbaVar.R) {
            arrayList.add(new qba(0));
            arrayList.add(new qba(6));
        } else {
            arrayList.add(new qba(0));
            if (wbaVar != null) {
                lba lbaVar = wbaVar.s;
                boolean z = wbaVar.j;
                if (wbaVar.b() <= 0 && (z || (!wbaVar.e && !wbaVar.m))) {
                    if (!TextUtils.isEmpty(lbaVar.c)) {
                        arrayList.add(new qba(7));
                    } else if (z) {
                        arrayList.add(new qba(5));
                    } else if (wbaVar.a > 0) {
                        if (lbaVar.b) {
                            arrayList.add(new qba(8));
                        } else {
                            arrayList.add(new qba(10));
                        }
                    } else {
                        arrayList.add(new qba(5));
                    }
                }
            }
            if (wbaVar != null) {
                ArrayList arrayList2 = wbaVar.g;
                ArrayList arrayList3 = wbaVar.i;
                if (wbaVar.f) {
                    while (i < arrayList3.size()) {
                        arrayList.add(new qba((TL_stories.StoryReaction) arrayList3.get(i)));
                        i++;
                    }
                } else {
                    while (i < arrayList2.size()) {
                        arrayList.add(new qba((TL_stories.StoryView) arrayList2.get(i)));
                        i++;
                    }
                }
            }
            if (wbaVar != null) {
                if (!wbaVar.e && !wbaVar.m) {
                    if (wbaVar.k) {
                        arrayList.add(new qba(11));
                    } else {
                        lba lbaVar2 = wbaVar.s;
                        if (wbaVar.b() < wbaVar.a && TextUtils.isEmpty(lbaVar2.c) && !lbaVar2.b) {
                            arrayList.add(new qba(12));
                        }
                    }
                } else if (wbaVar.b() <= 0) {
                    arrayList.add(new qba(6));
                } else {
                    arrayList.add(new qba(4));
                }
            }
        }
        arrayList.add(new qba(9));
        f();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int d(int i) {
        return ((qba) this.c.get(i)).a;
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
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
        if (ig9Var.f == 1 && i >= 0) {
            ArrayList arrayList = this.c;
            if (i < arrayList.size()) {
                qba qbaVar = (qba) arrayList.get(i);
                kb9 kb9Var = (kb9) ig9Var.a;
                TL_stories.StoryView storyView = qbaVar.b;
                TL_stories.StoryReaction storyReaction = qbaVar.c;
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
                long n = gi3.n(peer);
                int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                xba xbaVar = this.d;
                int i3 = xbaVar.w;
                if (i2 >= 0) {
                    user = xi7.s1(i3).X1(Long.valueOf(n));
                    j = n;
                    chat = null;
                } else {
                    TLRPC.Chat M0 = xi7.s1(i3).M0(Long.valueOf(-n));
                    j = n;
                    chat = M0;
                    user = null;
                }
                boolean remove = xbaVar.G.p.remove(Long.valueOf(j));
                if (storyView != null) {
                    TLRPC.Reaction reaction = storyView.reaction;
                    if (reaction != null && (str2 = bd9.d(reaction).f) != null && str2.equals("❤")) {
                        j3 = 0;
                        z3 = true;
                    } else {
                        j3 = 0;
                        z3 = false;
                    }
                    if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                        f = 1.0f;
                        b2 = 11;
                        kb9Var.c(user, null, null, z3, 0L, storyView.story, false, true, remove);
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
                            dca dcaVar = xbaVar.E;
                            if (dcaVar == null) {
                                storyItem2 = null;
                            } else {
                                storyItem2 = dcaVar.a;
                            }
                            kb9Var.c(user2, null, null, z3, j4, storyItem2, true, true, remove);
                        } else {
                            if (!z3) {
                                reaction2 = storyView.reaction;
                            }
                            kb9Var.c(user2, null, reaction2, z3, storyView.date, null, false, true, remove);
                        }
                    }
                    if (i < arrayList.size() - 1) {
                        b3 = ((qba) arrayList.get(i + 1)).a;
                    } else {
                        b3 = -1;
                    }
                    if (b3 != 1 && b3 != b2 && b3 != 12) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    kb9Var.a = z4;
                    if (xbaVar.b(storyView)) {
                        f2 = f;
                    } else {
                        f2 = 0.5f;
                    }
                    kb9Var.a(false, f2);
                    return;
                }
                TLRPC.Reaction reaction3 = null;
                TLRPC.User user3 = user;
                if (storyReaction != null) {
                    if (storyReaction instanceof TL_stories.TL_storyReaction) {
                        TL_stories.TL_storyReaction tL_storyReaction = (TL_stories.TL_storyReaction) storyReaction;
                        TLRPC.Reaction reaction4 = tL_storyReaction.reaction;
                        if (reaction4 != null && (str = bd9.d(reaction4).f) != null && str.equals("❤")) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            reaction3 = tL_storyReaction.reaction;
                        }
                        kb9Var.c(user3, chat, reaction3, z2, tL_storyReaction.date, null, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                        kb9Var.c(user3, chat, null, false, 0L, ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                        TLRPC.Message message4 = storyReaction.message;
                        if (message4 != null) {
                            j2 = message4.date;
                        } else {
                            j2 = 0;
                        }
                        dca dcaVar2 = xbaVar.E;
                        if (dcaVar2 == null) {
                            storyItem = null;
                        } else {
                            storyItem = dcaVar2.a;
                        }
                        kb9Var.c(user3, chat, null, false, j2, storyItem, true, true, remove);
                    }
                    if (i < arrayList.size() - 1) {
                        b = ((qba) arrayList.get(i + 1)).a;
                    } else {
                        b = -1;
                    }
                    if (b != 1 && b != 11 && b != 12) {
                        z = false;
                    } else {
                        z = true;
                    }
                    kb9Var.a = z;
                    kb9Var.a(false, 1.0f);
                }
            }
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        int i2;
        ic6 ic6Var;
        xba xbaVar = this.d;
        int i3 = xbaVar.w;
        g83 g83Var = xbaVar.s;
        switch (i) {
            case 0:
                ic6Var = new rba(this, xbaVar.getContext(), (byte) 0);
                break;
            case 1:
                vb7 vb7Var = kb9.I;
                ic6Var = new sba(i3, g83Var, this, xbaVar.getContext());
                break;
            case 2:
            case 9:
            default:
                ic6Var = new rba(this, xbaVar.getContext(), (byte) 1);
                break;
            case 3:
                ic6Var = new in4(xbaVar.getContext(), 70, (byte) 0);
                break;
            case 4:
                bo4 bo4Var = new bo4(xbaVar.getContext(), g83Var);
                bo4Var.setIsSingleCell(true);
                bo4Var.setViewType(28);
                bo4Var.x = false;
                ic6Var = bo4Var;
                break;
            case 5:
            case 7:
            case 8:
            case 10:
                if (xbaVar.G.j) {
                    i2 = 12;
                } else if (i != 10 && i != 7 && i != 8 && i != 5) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                y42 y42Var = new y42(i2, g83Var, this, xbaVar.getContext());
                dya dyaVar = y42Var.d;
                if (i == 7) {
                    dyaVar.setVisibility(8);
                    y42Var.setSubtitle(kh6.M0(2131747837, null));
                } else if (i == 8) {
                    dyaVar.setVisibility(8);
                    y42Var.setSubtitle(kh6.M0(2131747892, null));
                } else if (i == 10) {
                    dyaVar.setVisibility(0);
                    dyaVar.setText(kh6.M0(2131745226, null));
                    y42Var.setSubtitle(kh6.M0(2131745228, null));
                } else if (xbaVar.G.j) {
                    dyaVar.setVisibility(8);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) bm.V2(kh6.M0(2131750829, null)));
                    boolean N3 = xi7.s1(i3).N3();
                    ic6 ic6Var2 = y42Var.e;
                    if (!N3) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) bm.Q2(kh6.M0(2131750828, null), -1, 0, new ku9(xbaVar, (byte) 26), null));
                        String M0 = kh6.M0(2131748745, null);
                        ku9 ku9Var = new ku9(xbaVar, (byte) 26);
                        ((LinearLayout.LayoutParams) ic6Var2.getLayoutParams()).topMargin = bm.M(12.0f);
                        TextView textView = new TextView(y42Var.getContext());
                        textView.setText(M0);
                        int i4 = nwb.Hi;
                        iwb iwbVar = y42Var.n;
                        lxb.X(textView, i4, iwbVar);
                        textView.setPadding(bm.M(45.0f), bm.M(12.0f), bm.M(45.0f), bm.M(12.0f));
                        textView.setGravity(17);
                        textView.setTypeface(bm.o());
                        textView.setTextSize(1, 15.0f);
                        mz8 mz8Var = new mz8(y42Var.getContext(), (byte) 13);
                        mz8Var.setOnClickListener(new lra(ku9Var, (byte) 12));
                        int M = bm.M(8.0f);
                        int i5 = nwb.Di;
                        int w0 = nwb.w0(i5, iwbVar);
                        int o = vo2.o(nwb.w0(i4, iwbVar), 30);
                        pg0 i0 = nwb.i0(M, M, M, M, w0, o, o);
                        hxb M2 = lxb.M(i5);
                        hxb g = lxb.g(i4, 30);
                        mz8Var.setBackground(i0);
                        lxb.j(mz8Var, i0, M2, g, iwbVar);
                        w7f.b(mz8Var, 0.05f, 1.5f);
                        mz8Var.addView(textView);
                        bxb bxbVar = y42Var.a;
                        bxbVar.setClipChildren(false);
                        bxbVar.addView(mz8Var, k1f.t(-2, -2, 1, 0, 28, 0, 4));
                    }
                    ic6Var2.setText(spannableStringBuilder);
                } else {
                    dyaVar.setVisibility(0);
                    if (xbaVar.G.f) {
                        dyaVar.setText(kh6.M0(2131747845, null));
                        y42Var.setSubtitle(kh6.M0(2131747843, null));
                    } else {
                        dyaVar.setText(kh6.M0(2131747802, null));
                        y42Var.setSubtitle(kh6.M0(2131747801, null));
                    }
                }
                y42Var.e(false, false);
                ic6Var = y42Var;
                break;
            case 6:
                bo4 bo4Var2 = new bo4(xbaVar.getContext(), g83Var);
                bo4Var2.setIsSingleCell(true);
                bo4Var2.setIgnoreHeightCheck(true);
                bo4Var2.setItemsCount(20);
                bo4Var2.setViewType(28);
                bo4Var2.x = false;
                ic6Var = bo4Var2;
                break;
            case 11:
            case 12:
                ic6 ic6Var3 = new ic6(xbaVar.getContext(), null);
                ic6Var3.setTextSize(1, 13.0f);
                lxb.X(ic6Var3, nwb.y6, g83Var);
                lxb.G(ic6Var3, nwb.J6, g83Var);
                int M3 = bm.M(16.0f);
                int M4 = bm.M(21.0f);
                ic6Var3.setPadding(M4, M3, M4, M3);
                ic6Var3.setMaxLines(Integer.MAX_VALUE);
                ic6Var3.setGravity(17);
                ic6Var3.setDisablePaddingsOffsetY(true);
                if (i == 11) {
                    ic6Var3.setText(bm.Q2(kh6.M0(2131744033, null), -1, 0, new ku9(this, (byte) 25), null));
                } else {
                    ic6Var3.setText(kh6.M0(2131745227, null));
                }
                ic6Var3.setLayoutParams(new uf9(-1, -2));
                ic6Var = ic6Var3;
                break;
        }
        return new ig9(ic6Var);
    }
}
