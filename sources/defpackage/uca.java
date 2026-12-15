package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class uca extends dg9 {
    public final ArrayList c = new ArrayList();
    public final yca d;

    public uca(yca ycaVar) {
        this.d = ycaVar;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        if (fh9Var.f == 1) {
            return true;
        }
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        yca ycaVar = this.d;
        xca xcaVar = ycaVar.F;
        int i = 0;
        if (ycaVar.R) {
            arrayList.add(new rca(0));
            arrayList.add(new rca(6));
        } else {
            arrayList.add(new rca(0));
            if (xcaVar != null) {
                mca mcaVar = xcaVar.s;
                boolean z = xcaVar.j;
                if (xcaVar.b() <= 0 && (z || (!xcaVar.e && !xcaVar.m))) {
                    if (!TextUtils.isEmpty(mcaVar.c)) {
                        arrayList.add(new rca(7));
                    } else if (z) {
                        arrayList.add(new rca(5));
                    } else if (xcaVar.a > 0) {
                        if (mcaVar.b) {
                            arrayList.add(new rca(8));
                        } else {
                            arrayList.add(new rca(10));
                        }
                    } else {
                        arrayList.add(new rca(5));
                    }
                }
            }
            if (xcaVar != null) {
                ArrayList arrayList2 = xcaVar.g;
                ArrayList arrayList3 = xcaVar.i;
                if (xcaVar.f) {
                    while (i < arrayList3.size()) {
                        arrayList.add(new rca((TL_stories.StoryReaction) arrayList3.get(i)));
                        i++;
                    }
                } else {
                    while (i < arrayList2.size()) {
                        arrayList.add(new rca((TL_stories.StoryView) arrayList2.get(i)));
                        i++;
                    }
                }
            }
            if (xcaVar != null) {
                if (!xcaVar.e && !xcaVar.m) {
                    if (xcaVar.k) {
                        arrayList.add(new rca(11));
                    } else {
                        mca mcaVar2 = xcaVar.s;
                        if (xcaVar.b() < xcaVar.a && TextUtils.isEmpty(mcaVar2.c) && !mcaVar2.b) {
                            arrayList.add(new rca(12));
                        }
                    }
                } else if (xcaVar.b() <= 0) {
                    arrayList.add(new rca(6));
                } else {
                    arrayList.add(new rca(4));
                }
            }
        }
        arrayList.add(new rca(9));
        f();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int d(int i) {
        return ((rca) this.c.get(i)).a;
    }

    @Override
    public final void t(fh9 fh9Var, int i) {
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
        if (fh9Var.f == 1 && i >= 0) {
            ArrayList arrayList = this.c;
            if (i < arrayList.size()) {
                rca rcaVar = (rca) arrayList.get(i);
                gc9 gc9Var = (gc9) fh9Var.a;
                TL_stories.StoryView storyView = rcaVar.b;
                TL_stories.StoryReaction storyReaction = rcaVar.c;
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
                yca ycaVar = this.d;
                int i3 = ycaVar.w;
                if (i2 >= 0) {
                    user = mj7.s1(i3).X1(Long.valueOf(n));
                    j = n;
                    chat = null;
                } else {
                    TLRPC.Chat M0 = mj7.s1(i3).M0(Long.valueOf(-n));
                    j = n;
                    chat = M0;
                    user = null;
                }
                boolean remove = ycaVar.G.p.remove(Long.valueOf(j));
                if (storyView != null) {
                    TLRPC.Reaction reaction = storyView.reaction;
                    if (reaction != null && (str2 = yd9.d(reaction).f) != null && str2.equals("❤")) {
                        j3 = 0;
                        z3 = true;
                    } else {
                        j3 = 0;
                        z3 = false;
                    }
                    if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                        f = 1.0f;
                        b2 = 11;
                        gc9Var.c(user, null, null, z3, 0L, storyView.story, false, true, remove);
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
                            eda edaVar = ycaVar.E;
                            if (edaVar == null) {
                                storyItem2 = null;
                            } else {
                                storyItem2 = edaVar.a;
                            }
                            gc9Var.c(user2, null, null, z3, j4, storyItem2, true, true, remove);
                        } else {
                            if (!z3) {
                                reaction2 = storyView.reaction;
                            }
                            gc9Var.c(user2, null, reaction2, z3, storyView.date, null, false, true, remove);
                        }
                    }
                    if (i < arrayList.size() - 1) {
                        b3 = ((rca) arrayList.get(i + 1)).a;
                    } else {
                        b3 = -1;
                    }
                    if (b3 != 1 && b3 != b2 && b3 != 12) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    gc9Var.a = z4;
                    if (ycaVar.b(storyView)) {
                        f2 = f;
                    } else {
                        f2 = 0.5f;
                    }
                    gc9Var.a(false, f2);
                    return;
                }
                TLRPC.Reaction reaction3 = null;
                TLRPC.User user3 = user;
                if (storyReaction != null) {
                    if (storyReaction instanceof TL_stories.TL_storyReaction) {
                        TL_stories.TL_storyReaction tL_storyReaction = (TL_stories.TL_storyReaction) storyReaction;
                        TLRPC.Reaction reaction4 = tL_storyReaction.reaction;
                        if (reaction4 != null && (str = yd9.d(reaction4).f) != null && str.equals("❤")) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            reaction3 = tL_storyReaction.reaction;
                        }
                        gc9Var.c(user3, chat, reaction3, z2, tL_storyReaction.date, null, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                        gc9Var.c(user3, chat, null, false, 0L, ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                        TLRPC.Message message4 = storyReaction.message;
                        if (message4 != null) {
                            j2 = message4.date;
                        } else {
                            j2 = 0;
                        }
                        eda edaVar2 = ycaVar.E;
                        if (edaVar2 == null) {
                            storyItem = null;
                        } else {
                            storyItem = edaVar2.a;
                        }
                        gc9Var.c(user3, chat, null, false, j2, storyItem, true, true, remove);
                    }
                    if (i < arrayList.size() - 1) {
                        b = ((rca) arrayList.get(i + 1)).a;
                    } else {
                        b = -1;
                    }
                    if (b != 1 && b != 11 && b != 12) {
                        z = false;
                    } else {
                        z = true;
                    }
                    gc9Var.a = z;
                    gc9Var.a(false, 1.0f);
                }
            }
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        int i2;
        gd6 gd6Var;
        yca ycaVar = this.d;
        int i3 = ycaVar.w;
        s83 s83Var = ycaVar.s;
        switch (i) {
            case 0:
                gd6Var = new sca(this, ycaVar.getContext(), (byte) 0);
                break;
            case 1:
                ic7 ic7Var = gc9.I;
                gd6Var = new tca(i3, s83Var, this, ycaVar.getContext());
                break;
            case 2:
            case 9:
            default:
                gd6Var = new sca(this, ycaVar.getContext(), (byte) 1);
                break;
            case 3:
                gd6Var = new yn4(ycaVar.getContext(), 70, (byte) 0);
                break;
            case 4:
                ro4 ro4Var = new ro4(ycaVar.getContext(), s83Var);
                ro4Var.setIsSingleCell(true);
                ro4Var.setViewType(28);
                ro4Var.x = false;
                gd6Var = ro4Var;
                break;
            case 5:
            case 7:
            case 8:
            case 10:
                if (ycaVar.G.j) {
                    i2 = 12;
                } else if (i != 10 && i != 7 && i != 8 && i != 5) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                u42 u42Var = new u42(i2, s83Var, this, ycaVar.getContext());
                lza lzaVar = u42Var.d;
                if (i == 7) {
                    lzaVar.setVisibility(8);
                    u42Var.setSubtitle(ii6.M0(2131747813, null));
                } else if (i == 8) {
                    lzaVar.setVisibility(8);
                    u42Var.setSubtitle(ii6.M0(2131747868, null));
                } else if (i == 10) {
                    lzaVar.setVisibility(0);
                    lzaVar.setText(ii6.M0(2131745196, null));
                    u42Var.setSubtitle(ii6.M0(2131745198, null));
                } else if (ycaVar.G.j) {
                    lzaVar.setVisibility(8);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) bm.V2(ii6.M0(2131750830, null)));
                    boolean N3 = mj7.s1(i3).N3();
                    gd6 gd6Var2 = u42Var.e;
                    if (!N3) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) bm.Q2(ii6.M0(2131750829, null), -1, 0, new jv9(ycaVar, (byte) 27), null));
                        String M0 = ii6.M0(2131748728, null);
                        jv9 jv9Var = new jv9(ycaVar, (byte) 27);
                        ((LinearLayout.LayoutParams) gd6Var2.getLayoutParams()).topMargin = bm.M(12.0f);
                        TextView textView = new TextView(u42Var.getContext());
                        textView.setText(M0);
                        int i4 = eyb.Bi;
                        ayb aybVar = u42Var.n;
                        gzb.X(textView, i4, aybVar);
                        textView.setPadding(bm.M(45.0f), bm.M(12.0f), bm.M(45.0f), bm.M(12.0f));
                        textView.setGravity(17);
                        textView.setTypeface(bm.o());
                        textView.setTextSize(1, 15.0f);
                        k09 k09Var = new k09(u42Var.getContext(), (byte) 13);
                        k09Var.setOnClickListener(new nra(jv9Var, (byte) 13));
                        int M = bm.M(8.0f);
                        int i5 = eyb.xi;
                        int u0 = eyb.u0(i5, aybVar);
                        int o = hp2.o(eyb.u0(i4, aybVar), 30);
                        xv9 g0 = eyb.g0(M, M, M, M, u0, o, o);
                        czb M2 = gzb.M(i5);
                        czb g = gzb.g(i4, 30);
                        k09Var.setBackground(g0);
                        gzb.j(k09Var, g0, M2, g, aybVar);
                        t9f.b(k09Var, 0.05f, 1.5f);
                        k09Var.addView(textView);
                        syb sybVar = u42Var.a;
                        sybVar.setClipChildren(false);
                        sybVar.addView(k09Var, j3f.t(-2, -2, 1, 0, 28, 0, 4));
                    }
                    gd6Var2.setText(spannableStringBuilder);
                } else {
                    lzaVar.setVisibility(0);
                    if (ycaVar.G.f) {
                        lzaVar.setText(ii6.M0(2131747821, null));
                        u42Var.setSubtitle(ii6.M0(2131747819, null));
                    } else {
                        lzaVar.setText(ii6.M0(2131747778, null));
                        u42Var.setSubtitle(ii6.M0(2131747777, null));
                    }
                }
                u42Var.e(false, false);
                gd6Var = u42Var;
                break;
            case 6:
                ro4 ro4Var2 = new ro4(ycaVar.getContext(), s83Var);
                ro4Var2.setIsSingleCell(true);
                ro4Var2.setIgnoreHeightCheck(true);
                ro4Var2.setItemsCount(20);
                ro4Var2.setViewType(28);
                ro4Var2.x = false;
                gd6Var = ro4Var2;
                break;
            case 11:
            case 12:
                gd6 gd6Var3 = new gd6(ycaVar.getContext(), null);
                gd6Var3.setTextSize(1, 13.0f);
                gzb.X(gd6Var3, eyb.s6, s83Var);
                gzb.G(gd6Var3, eyb.D6, s83Var);
                int M3 = bm.M(16.0f);
                int M4 = bm.M(21.0f);
                gd6Var3.setPadding(M4, M3, M4, M3);
                gd6Var3.setMaxLines(Integer.MAX_VALUE);
                gd6Var3.setGravity(17);
                gd6Var3.setDisablePaddingsOffsetY(true);
                if (i == 11) {
                    gd6Var3.setText(bm.Q2(ii6.M0(2131744003, null), -1, 0, new jv9(this, (byte) 26), null));
                } else {
                    gd6Var3.setText(ii6.M0(2131745197, null));
                }
                gd6Var3.setLayoutParams(new rg9(-1, -2));
                gd6Var = gd6Var3;
                break;
        }
        return new fh9(gd6Var);
    }
}
