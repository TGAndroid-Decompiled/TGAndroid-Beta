package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class qca extends zf9 {
    public final ArrayList c = new ArrayList();
    public final uca d;

    public qca(uca ucaVar) {
        this.d = ucaVar;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        if (bh9Var.f == 1) {
            return true;
        }
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        uca ucaVar = this.d;
        tca tcaVar = ucaVar.F;
        int i = 0;
        if (ucaVar.R) {
            arrayList.add(new nca(0));
            arrayList.add(new nca(6));
        } else {
            arrayList.add(new nca(0));
            if (tcaVar != null) {
                ica icaVar = tcaVar.s;
                boolean z = tcaVar.j;
                if (tcaVar.b() <= 0 && (z || (!tcaVar.e && !tcaVar.m))) {
                    if (!TextUtils.isEmpty(icaVar.c)) {
                        arrayList.add(new nca(7));
                    } else if (z) {
                        arrayList.add(new nca(5));
                    } else if (tcaVar.a > 0) {
                        if (icaVar.b) {
                            arrayList.add(new nca(8));
                        } else {
                            arrayList.add(new nca(10));
                        }
                    } else {
                        arrayList.add(new nca(5));
                    }
                }
            }
            if (tcaVar != null) {
                ArrayList arrayList2 = tcaVar.g;
                ArrayList arrayList3 = tcaVar.i;
                if (tcaVar.f) {
                    while (i < arrayList3.size()) {
                        arrayList.add(new nca((TL_stories.StoryReaction) arrayList3.get(i)));
                        i++;
                    }
                } else {
                    while (i < arrayList2.size()) {
                        arrayList.add(new nca((TL_stories.StoryView) arrayList2.get(i)));
                        i++;
                    }
                }
            }
            if (tcaVar != null) {
                if (!tcaVar.e && !tcaVar.m) {
                    if (tcaVar.k) {
                        arrayList.add(new nca(11));
                    } else {
                        ica icaVar2 = tcaVar.s;
                        if (tcaVar.b() < tcaVar.a && TextUtils.isEmpty(icaVar2.c) && !icaVar2.b) {
                            arrayList.add(new nca(12));
                        }
                    }
                } else if (tcaVar.b() <= 0) {
                    arrayList.add(new nca(6));
                } else {
                    arrayList.add(new nca(4));
                }
            }
        }
        arrayList.add(new nca(9));
        f();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int d(int i) {
        return ((nca) this.c.get(i)).a;
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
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
        if (bh9Var.f == 1 && i >= 0) {
            ArrayList arrayList = this.c;
            if (i < arrayList.size()) {
                nca ncaVar = (nca) arrayList.get(i);
                cc9 cc9Var = (cc9) bh9Var.a;
                TL_stories.StoryView storyView = ncaVar.b;
                TL_stories.StoryReaction storyReaction = ncaVar.c;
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
                long n = ri3.n(peer);
                int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                uca ucaVar = this.d;
                int i3 = ucaVar.w;
                if (i2 >= 0) {
                    user = ij7.s1(i3).X1(Long.valueOf(n));
                    j = n;
                    chat = null;
                } else {
                    TLRPC.Chat M0 = ij7.s1(i3).M0(Long.valueOf(-n));
                    j = n;
                    chat = M0;
                    user = null;
                }
                boolean remove = ucaVar.G.p.remove(Long.valueOf(j));
                if (storyView != null) {
                    TLRPC.Reaction reaction = storyView.reaction;
                    if (reaction != null && (str2 = ud9.d(reaction).f) != null && str2.equals("❤")) {
                        j3 = 0;
                        z3 = true;
                    } else {
                        j3 = 0;
                        z3 = false;
                    }
                    if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                        f = 1.0f;
                        b2 = 11;
                        cc9Var.c(user, null, null, z3, 0L, storyView.story, false, true, remove);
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
                            ada adaVar = ucaVar.E;
                            if (adaVar == null) {
                                storyItem2 = null;
                            } else {
                                storyItem2 = adaVar.a;
                            }
                            cc9Var.c(user2, null, null, z3, j4, storyItem2, true, true, remove);
                        } else {
                            if (!z3) {
                                reaction2 = storyView.reaction;
                            }
                            cc9Var.c(user2, null, reaction2, z3, storyView.date, null, false, true, remove);
                        }
                    }
                    if (i < arrayList.size() - 1) {
                        b3 = ((nca) arrayList.get(i + 1)).a;
                    } else {
                        b3 = -1;
                    }
                    if (b3 != 1 && b3 != b2 && b3 != 12) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    cc9Var.a = z4;
                    if (ucaVar.b(storyView)) {
                        f2 = f;
                    } else {
                        f2 = 0.5f;
                    }
                    cc9Var.a(false, f2);
                    return;
                }
                TLRPC.Reaction reaction3 = null;
                TLRPC.User user3 = user;
                if (storyReaction != null) {
                    if (storyReaction instanceof TL_stories.TL_storyReaction) {
                        TL_stories.TL_storyReaction tL_storyReaction = (TL_stories.TL_storyReaction) storyReaction;
                        TLRPC.Reaction reaction4 = tL_storyReaction.reaction;
                        if (reaction4 != null && (str = ud9.d(reaction4).f) != null && str.equals("❤")) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            reaction3 = tL_storyReaction.reaction;
                        }
                        cc9Var.c(user3, chat, reaction3, z2, tL_storyReaction.date, null, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                        cc9Var.c(user3, chat, null, false, 0L, ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                        TLRPC.Message message4 = storyReaction.message;
                        if (message4 != null) {
                            j2 = message4.date;
                        } else {
                            j2 = 0;
                        }
                        ada adaVar2 = ucaVar.E;
                        if (adaVar2 == null) {
                            storyItem = null;
                        } else {
                            storyItem = adaVar2.a;
                        }
                        cc9Var.c(user3, chat, null, false, j2, storyItem, true, true, remove);
                    }
                    if (i < arrayList.size() - 1) {
                        b = ((nca) arrayList.get(i + 1)).a;
                    } else {
                        b = -1;
                    }
                    if (b != 1 && b != 11 && b != 12) {
                        z = false;
                    } else {
                        z = true;
                    }
                    cc9Var.a = z;
                    cc9Var.a(false, 1.0f);
                }
            }
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        int i2;
        dd6 dd6Var;
        uca ucaVar = this.d;
        int i3 = ucaVar.w;
        s83 s83Var = ucaVar.s;
        switch (i) {
            case 0:
                dd6Var = new oca(this, ucaVar.getContext(), (byte) 0);
                break;
            case 1:
                dc7 dc7Var = cc9.I;
                dd6Var = new pca(i3, s83Var, this, ucaVar.getContext());
                break;
            case 2:
            case 9:
            default:
                dd6Var = new oca(this, ucaVar.getContext(), (byte) 1);
                break;
            case 3:
                dd6Var = new vn4(ucaVar.getContext(), 70, (byte) 0);
                break;
            case 4:
                oo4 oo4Var = new oo4(ucaVar.getContext(), s83Var);
                oo4Var.setIsSingleCell(true);
                oo4Var.setViewType(28);
                oo4Var.x = false;
                dd6Var = oo4Var;
                break;
            case 5:
            case 7:
            case 8:
            case 10:
                if (ucaVar.G.j) {
                    i2 = 12;
                } else if (i != 10 && i != 7 && i != 8 && i != 5) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                u42 u42Var = new u42(i2, s83Var, this, ucaVar.getContext());
                hza hzaVar = u42Var.d;
                if (i == 7) {
                    hzaVar.setVisibility(8);
                    u42Var.setSubtitle(fi6.M0(2131747813, null));
                } else if (i == 8) {
                    hzaVar.setVisibility(8);
                    u42Var.setSubtitle(fi6.M0(2131747868, null));
                } else if (i == 10) {
                    hzaVar.setVisibility(0);
                    hzaVar.setText(fi6.M0(2131745196, null));
                    u42Var.setSubtitle(fi6.M0(2131745198, null));
                } else if (ucaVar.G.j) {
                    hzaVar.setVisibility(8);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) bm.V2(fi6.M0(2131750830, null)));
                    boolean N3 = ij7.s1(i3).N3();
                    dd6 dd6Var2 = u42Var.e;
                    if (!N3) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) bm.Q2(fi6.M0(2131750829, null), -1, 0, new fv9(ucaVar, (byte) 27), null));
                        String M0 = fi6.M0(2131748728, null);
                        fv9 fv9Var = new fv9(ucaVar, (byte) 27);
                        ((LinearLayout.LayoutParams) dd6Var2.getLayoutParams()).topMargin = bm.M(12.0f);
                        TextView textView = new TextView(u42Var.getContext());
                        textView.setText(M0);
                        int i4 = vxb.Bi;
                        rxb rxbVar = u42Var.n;
                        xyb.X(textView, i4, rxbVar);
                        textView.setPadding(bm.M(45.0f), bm.M(12.0f), bm.M(45.0f), bm.M(12.0f));
                        textView.setGravity(17);
                        textView.setTypeface(bm.o());
                        textView.setTextSize(1, 15.0f);
                        e09 e09Var = new e09(u42Var.getContext(), (byte) 13);
                        e09Var.setOnClickListener(new jra(fv9Var, (byte) 13));
                        int M = bm.M(8.0f);
                        int i5 = vxb.xi;
                        int u0 = vxb.u0(i5, rxbVar);
                        int o = hp2.o(vxb.u0(i4, rxbVar), 30);
                        tv9 g0 = vxb.g0(M, M, M, M, u0, o, o);
                        tyb M2 = xyb.M(i5);
                        tyb g = xyb.g(i4, 30);
                        e09Var.setBackground(g0);
                        xyb.j(e09Var, g0, M2, g, rxbVar);
                        h9f.b(e09Var, 0.05f, 1.5f);
                        e09Var.addView(textView);
                        jyb jybVar = u42Var.a;
                        jybVar.setClipChildren(false);
                        jybVar.addView(e09Var, x2f.t(-2, -2, 1, 0, 28, 0, 4));
                    }
                    dd6Var2.setText(spannableStringBuilder);
                } else {
                    hzaVar.setVisibility(0);
                    if (ucaVar.G.f) {
                        hzaVar.setText(fi6.M0(2131747821, null));
                        u42Var.setSubtitle(fi6.M0(2131747819, null));
                    } else {
                        hzaVar.setText(fi6.M0(2131747778, null));
                        u42Var.setSubtitle(fi6.M0(2131747777, null));
                    }
                }
                u42Var.e(false, false);
                dd6Var = u42Var;
                break;
            case 6:
                oo4 oo4Var2 = new oo4(ucaVar.getContext(), s83Var);
                oo4Var2.setIsSingleCell(true);
                oo4Var2.setIgnoreHeightCheck(true);
                oo4Var2.setItemsCount(20);
                oo4Var2.setViewType(28);
                oo4Var2.x = false;
                dd6Var = oo4Var2;
                break;
            case 11:
            case 12:
                dd6 dd6Var3 = new dd6(ucaVar.getContext(), null);
                dd6Var3.setTextSize(1, 13.0f);
                xyb.X(dd6Var3, vxb.s6, s83Var);
                xyb.G(dd6Var3, vxb.D6, s83Var);
                int M3 = bm.M(16.0f);
                int M4 = bm.M(21.0f);
                dd6Var3.setPadding(M4, M3, M4, M3);
                dd6Var3.setMaxLines(Integer.MAX_VALUE);
                dd6Var3.setGravity(17);
                dd6Var3.setDisablePaddingsOffsetY(true);
                if (i == 11) {
                    dd6Var3.setText(bm.Q2(fi6.M0(2131744003, null), -1, 0, new fv9(this, (byte) 26), null));
                } else {
                    dd6Var3.setText(fi6.M0(2131745197, null));
                }
                dd6Var3.setLayoutParams(new ng9(-1, -2));
                dd6Var = dd6Var3;
                break;
        }
        return new bh9(dd6Var);
    }
}
