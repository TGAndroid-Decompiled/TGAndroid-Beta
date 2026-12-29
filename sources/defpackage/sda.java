package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class sda extends bh9 {
    public final ArrayList c = new ArrayList();
    public final wda d;

    public sda(wda wdaVar) {
        this.d = wdaVar;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        if (ci9Var.f == 1) {
            return true;
        }
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        wda wdaVar = this.d;
        vda vdaVar = wdaVar.I;
        int i = 0;
        if (wdaVar.U) {
            arrayList.add(new pda(0));
            arrayList.add(new pda(6));
        } else {
            arrayList.add(new pda(0));
            if (vdaVar != null) {
                kda kdaVar = vdaVar.s;
                boolean z = vdaVar.j;
                if (vdaVar.b() <= 0 && (z || (!vdaVar.e && !vdaVar.m))) {
                    if (!TextUtils.isEmpty(kdaVar.c)) {
                        arrayList.add(new pda(7));
                    } else if (z) {
                        arrayList.add(new pda(5));
                    } else if (vdaVar.a > 0) {
                        if (kdaVar.b) {
                            arrayList.add(new pda(8));
                        } else {
                            arrayList.add(new pda(10));
                        }
                    } else {
                        arrayList.add(new pda(5));
                    }
                }
            }
            if (vdaVar != null) {
                ArrayList arrayList2 = vdaVar.g;
                ArrayList arrayList3 = vdaVar.i;
                if (vdaVar.f) {
                    while (i < arrayList3.size()) {
                        arrayList.add(new pda((TL_stories.StoryReaction) arrayList3.get(i)));
                        i++;
                    }
                } else {
                    while (i < arrayList2.size()) {
                        arrayList.add(new pda((ruc) arrayList2.get(i)));
                        i++;
                    }
                }
            }
            if (vdaVar != null) {
                if (!vdaVar.e && !vdaVar.m) {
                    if (vdaVar.k) {
                        arrayList.add(new pda(11));
                    } else {
                        kda kdaVar2 = vdaVar.s;
                        if (vdaVar.b() < vdaVar.a && TextUtils.isEmpty(kdaVar2.c) && !kdaVar2.b) {
                            arrayList.add(new pda(12));
                        }
                    }
                } else if (vdaVar.b() <= 0) {
                    arrayList.add(new pda(6));
                } else {
                    arrayList.add(new pda(4));
                }
            }
        }
        arrayList.add(new pda(9));
        f();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int d(int i) {
        return ((pda) this.c.get(i)).a;
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        ukc ukcVar;
        long j;
        bxb bxbVar;
        k2d k2dVar;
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
        TLRPC.Message message;
        if (ci9Var.f == 1 && i >= 0) {
            ArrayList arrayList = this.c;
            if (i < arrayList.size()) {
                pda pdaVar = (pda) arrayList.get(i);
                ld9 ld9Var = (ld9) ci9Var.a;
                ruc rucVar = pdaVar.b;
                TL_stories.StoryReaction storyReaction = pdaVar.c;
                if (rucVar != null) {
                    if (rucVar instanceof uuc) {
                        ukcVar = rucVar.peer_id;
                    } else if ((rucVar instanceof tuc) && (message = rucVar.message) != null) {
                        ukcVar = message.peer_id;
                    } else {
                        ?? tLObject = new TLObject();
                        tLObject.user_id = rucVar.user_id;
                        ukcVar = tLObject;
                    }
                } else if (storyReaction != null) {
                    ukc ukcVar2 = storyReaction.peer_id;
                    ukcVar = ukcVar2;
                    if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                        TLRPC.Message message2 = storyReaction.message;
                        ukcVar = ukcVar2;
                        if (message2 != null) {
                            ukcVar = message2.peer_id;
                        }
                    }
                } else {
                    ukcVar = null;
                }
                long n = gj3.n(ukcVar);
                int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                wda wdaVar = this.d;
                int i3 = wdaVar.w;
                if (i2 >= 0) {
                    k2dVar = mk7.w1(i3).b2(Long.valueOf(n));
                    j = n;
                    bxbVar = null;
                } else {
                    bxb O0 = mk7.w1(i3).O0(Long.valueOf(-n));
                    j = n;
                    bxbVar = O0;
                    k2dVar = null;
                }
                boolean remove = wdaVar.J.p.remove(Long.valueOf(j));
                if (rucVar != null) {
                    TLRPC.Reaction reaction = rucVar.reaction;
                    if (reaction != null && (str2 = af9.e(reaction).f) != null && str2.equals("❤")) {
                        j3 = 0;
                        z3 = true;
                    } else {
                        j3 = 0;
                        z3 = false;
                    }
                    if (rucVar instanceof uuc) {
                        f = 1.0f;
                        b2 = 11;
                        ld9Var.c(k2dVar, null, null, z3, 0L, rucVar.story, false, true, remove);
                    } else {
                        f = 1.0f;
                        b2 = 11;
                        TLRPC.Reaction reaction2 = null;
                        k2d k2dVar2 = k2dVar;
                        if (rucVar instanceof tuc) {
                            TLRPC.Message message3 = rucVar.message;
                            if (message3 != null) {
                                j4 = message3.date;
                            } else {
                                j4 = j3;
                            }
                            cea ceaVar = wdaVar.H;
                            if (ceaVar == null) {
                                storyItem2 = null;
                            } else {
                                storyItem2 = ceaVar.a;
                            }
                            ld9Var.c(k2dVar2, null, null, z3, j4, storyItem2, true, true, remove);
                        } else {
                            if (!z3) {
                                reaction2 = rucVar.reaction;
                            }
                            ld9Var.c(k2dVar2, null, reaction2, z3, rucVar.date, null, false, true, remove);
                        }
                    }
                    if (i < arrayList.size() - 1) {
                        b3 = ((pda) arrayList.get(i + 1)).a;
                    } else {
                        b3 = -1;
                    }
                    if (b3 != 1 && b3 != b2 && b3 != 12) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    ld9Var.a = z4;
                    if (wdaVar.b(rucVar)) {
                        f2 = f;
                    } else {
                        f2 = 0.5f;
                    }
                    ld9Var.a(false, f2);
                    return;
                }
                TLRPC.Reaction reaction3 = null;
                k2d k2dVar3 = k2dVar;
                if (storyReaction != null) {
                    if (storyReaction instanceof TL_stories.TL_storyReaction) {
                        TL_stories.TL_storyReaction tL_storyReaction = (TL_stories.TL_storyReaction) storyReaction;
                        TLRPC.Reaction reaction4 = tL_storyReaction.reaction;
                        if (reaction4 != null && (str = af9.e(reaction4).f) != null && str.equals("❤")) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            reaction3 = tL_storyReaction.reaction;
                        }
                        ld9Var.c(k2dVar3, bxbVar, reaction3, z2, tL_storyReaction.date, null, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                        ld9Var.c(k2dVar3, bxbVar, null, false, 0L, ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                        TLRPC.Message message4 = storyReaction.message;
                        if (message4 != null) {
                            j2 = message4.date;
                        } else {
                            j2 = 0;
                        }
                        cea ceaVar2 = wdaVar.H;
                        if (ceaVar2 == null) {
                            storyItem = null;
                        } else {
                            storyItem = ceaVar2.a;
                        }
                        ld9Var.c(k2dVar3, bxbVar, null, false, j2, storyItem, true, true, remove);
                    }
                    if (i < arrayList.size() - 1) {
                        b = ((pda) arrayList.get(i + 1)).a;
                    } else {
                        b = -1;
                    }
                    if (b != 1 && b != 11 && b != 12) {
                        z = false;
                    } else {
                        z = true;
                    }
                    ld9Var.a = z;
                    ld9Var.a(false, 1.0f);
                }
            }
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        int i2;
        od6 od6Var;
        wda wdaVar = this.d;
        int i3 = wdaVar.w;
        y73 y73Var = wdaVar.s;
        switch (i) {
            case 0:
                od6Var = new qda(this, wdaVar.getContext(), (byte) 0);
                break;
            case 1:
                gd7 gd7Var = ld9.L;
                od6Var = new rda(i3, y73Var, this, wdaVar.getContext());
                break;
            case 2:
            case 9:
            default:
                od6Var = new qda(this, wdaVar.getContext(), (byte) 1);
                break;
            case 3:
                od6Var = new to4(wdaVar.getContext(), 70, (byte) 0);
                break;
            case 4:
                lp4 lp4Var = new lp4(wdaVar.getContext(), y73Var);
                lp4Var.setIsSingleCell(true);
                lp4Var.setViewType(28);
                lp4Var.x = false;
                od6Var = lp4Var;
                break;
            case 5:
            case 7:
            case 8:
            case 10:
                if (wdaVar.J.j) {
                    i2 = 12;
                } else if (i != 10 && i != 7 && i != 8 && i != 5) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                p42 p42Var = new p42(i2, y73Var, this, wdaVar.getContext());
                qza qzaVar = p42Var.d;
                if (i == 7) {
                    qzaVar.setVisibility(8);
                    p42Var.setSubtitle(fj6.M0(2131747703, null));
                } else if (i == 8) {
                    qzaVar.setVisibility(8);
                    p42Var.setSubtitle(fj6.M0(2131747758, null));
                } else if (i == 10) {
                    qzaVar.setVisibility(0);
                    qzaVar.setText(fj6.M0(2131745085, null));
                    p42Var.setSubtitle(fj6.M0(2131745087, null));
                } else if (wdaVar.J.j) {
                    qzaVar.setVisibility(8);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) nm.X2(fj6.M0(2131750794, null)));
                    boolean R3 = mk7.w1(i3).R3();
                    od6 od6Var2 = p42Var.e;
                    if (!R3) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) nm.S2(fj6.M0(2131750793, null), -1, 0, new l8a(wdaVar, (byte) 8), null));
                        String M0 = fj6.M0(2131748646, null);
                        l8a l8aVar = new l8a(wdaVar, (byte) 8);
                        ((LinearLayout.LayoutParams) od6Var2.getLayoutParams()).topMargin = nm.M(12.0f);
                        TextView textView = new TextView(p42Var.getContext());
                        textView.setText(M0);
                        int i4 = yle.Bi;
                        ule uleVar = p42Var.n;
                        ane.X(textView, i4, uleVar);
                        textView.setPadding(nm.M(45.0f), nm.M(12.0f), nm.M(45.0f), nm.M(12.0f));
                        textView.setGravity(17);
                        textView.setTypeface(nm.o());
                        textView.setTextSize(1, 15.0f);
                        sn8 sn8Var = new sn8(p42Var.getContext(), (byte) 18);
                        sn8Var.setOnClickListener(new yka(l8aVar, (byte) 17));
                        int M = nm.M(8.0f);
                        int i5 = yle.xi;
                        int u0 = yle.u0(i5, uleVar);
                        int p = so2.p(yle.u0(i4, uleVar), 30);
                        qw9 h0 = yle.h0(M, M, M, M, u0, p, p);
                        wme M2 = ane.M(i5);
                        wme g = ane.g(i4, 30);
                        sn8Var.setBackground(h0);
                        ane.j(sn8Var, h0, M2, g, uleVar);
                        u0i.b(sn8Var, 0.05f, 1.5f);
                        sn8Var.addView(textView);
                        mme mmeVar = p42Var.a;
                        mmeVar.setClipChildren(false);
                        mmeVar.addView(sn8Var, euh.t(-2, -2, 1, 0, 28, 0, 4));
                    }
                    od6Var2.setText(spannableStringBuilder);
                } else {
                    qzaVar.setVisibility(0);
                    if (wdaVar.J.f) {
                        qzaVar.setText(fj6.M0(2131747711, null));
                        p42Var.setSubtitle(fj6.M0(2131747709, null));
                    } else {
                        qzaVar.setText(fj6.M0(2131747668, null));
                        p42Var.setSubtitle(fj6.M0(2131747667, null));
                    }
                }
                p42Var.e(false, false);
                od6Var = p42Var;
                break;
            case 6:
                lp4 lp4Var2 = new lp4(wdaVar.getContext(), y73Var);
                lp4Var2.setIsSingleCell(true);
                lp4Var2.setIgnoreHeightCheck(true);
                lp4Var2.setItemsCount(20);
                lp4Var2.setViewType(28);
                lp4Var2.x = false;
                od6Var = lp4Var2;
                break;
            case 11:
            case 12:
                od6 od6Var3 = new od6(wdaVar.getContext(), null);
                od6Var3.setTextSize(1, 13.0f);
                ane.X(od6Var3, yle.s6, y73Var);
                ane.G(od6Var3, yle.D6, y73Var);
                int M3 = nm.M(16.0f);
                int M4 = nm.M(21.0f);
                od6Var3.setPadding(M4, M3, M4, M3);
                od6Var3.setMaxLines(Integer.MAX_VALUE);
                od6Var3.setGravity(17);
                od6Var3.setDisablePaddingsOffsetY(true);
                if (i == 11) {
                    od6Var3.setText(nm.S2(fj6.M0(2131743862, null), -1, 0, new l8a(this, (byte) 7), null));
                } else {
                    od6Var3.setText(fj6.M0(2131745086, null));
                }
                od6Var3.setLayoutParams(new oh9(-1, -2));
                od6Var = od6Var3;
                break;
        }
        return new ci9(od6Var);
    }
}
