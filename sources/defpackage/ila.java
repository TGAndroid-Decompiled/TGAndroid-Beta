package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class ila extends tn9 {
    public final ArrayList c = new ArrayList();
    public final mla d;

    public ila(mla mlaVar) {
        this.d = mlaVar;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        if (vo9Var.f == 1) {
            return true;
        }
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        mla mlaVar = this.d;
        lla llaVar = mlaVar.I;
        int i = 0;
        if (mlaVar.U) {
            arrayList.add(new fla(0));
            arrayList.add(new fla(6));
        } else {
            arrayList.add(new fla(0));
            if (llaVar != null) {
                ala alaVar = llaVar.s;
                boolean z = llaVar.j;
                if (llaVar.b() <= 0 && (z || (!llaVar.e && !llaVar.m))) {
                    if (!TextUtils.isEmpty(alaVar.c)) {
                        arrayList.add(new fla(7));
                    } else if (z) {
                        arrayList.add(new fla(5));
                    } else if (llaVar.a > 0) {
                        if (alaVar.b) {
                            arrayList.add(new fla(8));
                        } else {
                            arrayList.add(new fla(10));
                        }
                    } else {
                        arrayList.add(new fla(5));
                    }
                }
            }
            if (llaVar != null) {
                ArrayList arrayList2 = llaVar.g;
                ArrayList arrayList3 = llaVar.i;
                if (llaVar.f) {
                    while (i < arrayList3.size()) {
                        arrayList.add(new fla((TL_stories.StoryReaction) arrayList3.get(i)));
                        i++;
                    }
                } else {
                    while (i < arrayList2.size()) {
                        arrayList.add(new fla((TL_stories.StoryView) arrayList2.get(i)));
                        i++;
                    }
                }
            }
            if (llaVar != null) {
                if (!llaVar.e && !llaVar.m) {
                    if (llaVar.k) {
                        arrayList.add(new fla(11));
                    } else {
                        ala alaVar2 = llaVar.s;
                        if (llaVar.b() < llaVar.a && TextUtils.isEmpty(alaVar2.c) && !alaVar2.b) {
                            arrayList.add(new fla(12));
                        }
                    }
                } else if (llaVar.b() <= 0) {
                    arrayList.add(new fla(6));
                } else {
                    arrayList.add(new fla(4));
                }
            }
        }
        arrayList.add(new fla(9));
        f();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int d(int i) {
        return ((fla) this.c.get(i)).a;
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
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
        if (vo9Var.f == 1 && i >= 0) {
            ArrayList arrayList = this.c;
            if (i < arrayList.size()) {
                fla flaVar = (fla) arrayList.get(i);
                yj9 yj9Var = (yj9) vo9Var.a;
                TL_stories.StoryView storyView = flaVar.b;
                TL_stories.StoryReaction storyReaction = flaVar.c;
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
                long n = im3.n(peer);
                int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                mla mlaVar = this.d;
                int i3 = mlaVar.w;
                if (i2 >= 0) {
                    user = cq7.w1(i3).b2(Long.valueOf(n));
                    j = n;
                    chat = null;
                } else {
                    TLRPC.Chat O0 = cq7.w1(i3).O0(Long.valueOf(-n));
                    j = n;
                    chat = O0;
                    user = null;
                }
                boolean remove = mlaVar.J.p.remove(Long.valueOf(j));
                if (storyView != null) {
                    TLRPC.Reaction reaction = storyView.reaction;
                    if (reaction != null && (str2 = pl9.d(reaction).f) != null && str2.equals("❤")) {
                        j3 = 0;
                        z3 = true;
                    } else {
                        j3 = 0;
                        z3 = false;
                    }
                    if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                        f = 1.0f;
                        b2 = 11;
                        yj9Var.c(user, null, null, z3, 0L, storyView.story, false, true, remove);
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
                            sla slaVar = mlaVar.H;
                            if (slaVar == null) {
                                storyItem2 = null;
                            } else {
                                storyItem2 = slaVar.a;
                            }
                            yj9Var.c(user2, null, null, z3, j4, storyItem2, true, true, remove);
                        } else {
                            if (!z3) {
                                reaction2 = storyView.reaction;
                            }
                            yj9Var.c(user2, null, reaction2, z3, storyView.date, null, false, true, remove);
                        }
                    }
                    if (i < arrayList.size() - 1) {
                        b3 = ((fla) arrayList.get(i + 1)).a;
                    } else {
                        b3 = -1;
                    }
                    if (b3 != 1 && b3 != b2 && b3 != 12) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    yj9Var.a = z4;
                    if (mlaVar.b(storyView)) {
                        f2 = f;
                    } else {
                        f2 = 0.5f;
                    }
                    yj9Var.a(false, f2);
                    return;
                }
                TLRPC.Reaction reaction3 = null;
                TLRPC.User user3 = user;
                if (storyReaction != null) {
                    if (storyReaction instanceof TL_stories.TL_storyReaction) {
                        TL_stories.TL_storyReaction tL_storyReaction = (TL_stories.TL_storyReaction) storyReaction;
                        TLRPC.Reaction reaction4 = tL_storyReaction.reaction;
                        if (reaction4 != null && (str = pl9.d(reaction4).f) != null && str.equals("❤")) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            reaction3 = tL_storyReaction.reaction;
                        }
                        yj9Var.c(user3, chat, reaction3, z2, tL_storyReaction.date, null, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                        yj9Var.c(user3, chat, null, false, 0L, ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                        TLRPC.Message message4 = storyReaction.message;
                        if (message4 != null) {
                            j2 = message4.date;
                        } else {
                            j2 = 0;
                        }
                        sla slaVar2 = mlaVar.H;
                        if (slaVar2 == null) {
                            storyItem = null;
                        } else {
                            storyItem = slaVar2.a;
                        }
                        yj9Var.c(user3, chat, null, false, j2, storyItem, true, true, remove);
                    }
                    if (i < arrayList.size() - 1) {
                        b = ((fla) arrayList.get(i + 1)).a;
                    } else {
                        b = -1;
                    }
                    if (b != 1 && b != 11 && b != 12) {
                        z = false;
                    } else {
                        z = true;
                    }
                    yj9Var.a = z;
                    yj9Var.a(false, 1.0f);
                }
            }
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        int i2;
        tj6 tj6Var;
        mla mlaVar = this.d;
        int i3 = mlaVar.w;
        ab3 ab3Var = mlaVar.s;
        switch (i) {
            case 0:
                tj6Var = new gla(this, mlaVar.getContext(), (byte) 0);
                break;
            case 1:
                wi7 wi7Var = yj9.L;
                tj6Var = new hla(i3, ab3Var, this, mlaVar.getContext());
                break;
            case 2:
            case 9:
            default:
                tj6Var = new gla(this, mlaVar.getContext(), (byte) 1);
                break;
            case 3:
                tj6Var = new us4(mlaVar.getContext(), 70, (byte) 0);
                break;
            case 4:
                nt4 nt4Var = new nt4(mlaVar.getContext(), ab3Var);
                nt4Var.setIsSingleCell(true);
                nt4Var.setViewType(28);
                nt4Var.x = false;
                tj6Var = nt4Var;
                break;
            case 5:
            case 7:
            case 8:
            case 10:
                if (mlaVar.J.j) {
                    i2 = 12;
                } else if (i != 10 && i != 7 && i != 8 && i != 5) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                r62 r62Var = new r62(i2, ab3Var, this, mlaVar.getContext());
                f8b f8bVar = r62Var.d;
                if (i == 7) {
                    f8bVar.setVisibility(8);
                    r62Var.setSubtitle(uo6.M0(2131747736, null));
                } else if (i == 8) {
                    f8bVar.setVisibility(8);
                    r62Var.setSubtitle(uo6.M0(2131747791, null));
                } else if (i == 10) {
                    f8bVar.setVisibility(0);
                    f8bVar.setText(uo6.M0(2131745118, null));
                    r62Var.setSubtitle(uo6.M0(2131745120, null));
                } else if (mlaVar.J.j) {
                    f8bVar.setVisibility(8);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) cn.W2(uo6.M0(2131750794, null)));
                    boolean S3 = cq7.w1(i3).S3();
                    tj6 tj6Var2 = r62Var.e;
                    if (!S3) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) cn.R2(uo6.M0(2131750793, null), -1, 0, new kia(mlaVar, (byte) 5), null));
                        String M0 = uo6.M0(2131748649, null);
                        kia kiaVar = new kia(mlaVar, (byte) 5);
                        ((LinearLayout.LayoutParams) tj6Var2.getLayoutParams()).topMargin = cn.M(12.0f);
                        TextView textView = new TextView(r62Var.getContext());
                        textView.setText(M0);
                        int i4 = d7c.Bi;
                        z6c z6cVar = r62Var.n;
                        f8c.X(textView, i4, z6cVar);
                        textView.setPadding(cn.M(45.0f), cn.M(12.0f), cn.M(45.0f), cn.M(12.0f));
                        textView.setGravity(17);
                        textView.setTypeface(cn.o());
                        textView.setTextSize(1, 15.0f);
                        s79 s79Var = new s79(r62Var.getContext(), (byte) 12);
                        s79Var.setOnClickListener(new usa(kiaVar, (byte) 17));
                        int M = cn.M(8.0f);
                        int i5 = d7c.xi;
                        int u0 = d7c.u0(i5, z6cVar);
                        int p = mr2.p(d7c.u0(i4, z6cVar), 30);
                        k3a h0 = d7c.h0(M, M, M, M, u0, p, p);
                        b8c M2 = f8c.M(i5);
                        b8c g = f8c.g(i4, 30);
                        s79Var.setBackground(h0);
                        f8c.j(s79Var, h0, M2, g, z6cVar);
                        slf.b(s79Var, 0.05f, 1.5f);
                        s79Var.addView(textView);
                        r7c r7cVar = r62Var.a;
                        r7cVar.setClipChildren(false);
                        r7cVar.addView(s79Var, eff.t(-2, -2, 1, 0, 28, 0, 4));
                    }
                    tj6Var2.setText(spannableStringBuilder);
                } else {
                    f8bVar.setVisibility(0);
                    if (mlaVar.J.f) {
                        f8bVar.setText(uo6.M0(2131747744, null));
                        r62Var.setSubtitle(uo6.M0(2131747742, null));
                    } else {
                        f8bVar.setText(uo6.M0(2131747701, null));
                        r62Var.setSubtitle(uo6.M0(2131747700, null));
                    }
                }
                r62Var.e(false, false);
                tj6Var = r62Var;
                break;
            case 6:
                nt4 nt4Var2 = new nt4(mlaVar.getContext(), ab3Var);
                nt4Var2.setIsSingleCell(true);
                nt4Var2.setIgnoreHeightCheck(true);
                nt4Var2.setItemsCount(20);
                nt4Var2.setViewType(28);
                nt4Var2.x = false;
                tj6Var = nt4Var2;
                break;
            case 11:
            case 12:
                tj6 tj6Var3 = new tj6(mlaVar.getContext(), null);
                tj6Var3.setTextSize(1, 13.0f);
                f8c.X(tj6Var3, d7c.s6, ab3Var);
                f8c.G(tj6Var3, d7c.D6, ab3Var);
                int M3 = cn.M(16.0f);
                int M4 = cn.M(21.0f);
                tj6Var3.setPadding(M4, M3, M4, M3);
                tj6Var3.setMaxLines(Integer.MAX_VALUE);
                tj6Var3.setGravity(17);
                tj6Var3.setDisablePaddingsOffsetY(true);
                if (i == 11) {
                    tj6Var3.setText(cn.R2(uo6.M0(2131743896, null), -1, 0, new kia(this, (byte) 4), null));
                } else {
                    tj6Var3.setText(uo6.M0(2131745119, null));
                }
                tj6Var3.setLayoutParams(new ho9(-1, -2));
                tj6Var = tj6Var3;
                break;
        }
        return new vo9(tj6Var);
    }
}
