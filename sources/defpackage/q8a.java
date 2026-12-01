package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class q8a extends sb9 {
    public final ArrayList c = new ArrayList();
    public final u8a d;

    public q8a(u8a u8aVar) {
        this.d = u8aVar;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        if (yc9Var.f == 1) {
            return true;
        }
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        u8a u8aVar = this.d;
        t8a t8aVar = u8aVar.F;
        int i = 0;
        if (u8aVar.R) {
            arrayList.add(new n8a(0));
            arrayList.add(new n8a(6));
        } else {
            arrayList.add(new n8a(0));
            if (t8aVar != null) {
                i8a i8aVar = t8aVar.s;
                boolean z = t8aVar.j;
                if (t8aVar.b() <= 0 && (z || (!t8aVar.e && !t8aVar.m))) {
                    if (!TextUtils.isEmpty(i8aVar.c)) {
                        arrayList.add(new n8a(7));
                    } else if (z) {
                        arrayList.add(new n8a(5));
                    } else if (t8aVar.a > 0) {
                        if (i8aVar.b) {
                            arrayList.add(new n8a(8));
                        } else {
                            arrayList.add(new n8a(10));
                        }
                    } else {
                        arrayList.add(new n8a(5));
                    }
                }
            }
            if (t8aVar != null) {
                ArrayList arrayList2 = t8aVar.g;
                ArrayList arrayList3 = t8aVar.i;
                if (t8aVar.f) {
                    while (i < arrayList3.size()) {
                        arrayList.add(new n8a((TL_stories.StoryReaction) arrayList3.get(i)));
                        i++;
                    }
                } else {
                    while (i < arrayList2.size()) {
                        arrayList.add(new n8a((TL_stories.StoryView) arrayList2.get(i)));
                        i++;
                    }
                }
            }
            if (t8aVar != null) {
                if (!t8aVar.e && !t8aVar.m) {
                    if (t8aVar.k) {
                        arrayList.add(new n8a(11));
                    } else {
                        i8a i8aVar2 = t8aVar.s;
                        if (t8aVar.b() < t8aVar.a && TextUtils.isEmpty(i8aVar2.c) && !i8aVar2.b) {
                            arrayList.add(new n8a(12));
                        }
                    }
                } else if (t8aVar.b() <= 0) {
                    arrayList.add(new n8a(6));
                } else {
                    arrayList.add(new n8a(4));
                }
            }
        }
        arrayList.add(new n8a(9));
        f();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int d(int i) {
        return ((n8a) this.c.get(i)).a;
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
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
        if (yc9Var.f == 1 && i >= 0) {
            ArrayList arrayList = this.c;
            if (i < arrayList.size()) {
                n8a n8aVar = (n8a) arrayList.get(i);
                u79 u79Var = (u79) yc9Var.a;
                TL_stories.StoryView storyView = n8aVar.b;
                TL_stories.StoryReaction storyReaction = n8aVar.c;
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
                long n = bh3.n(peer);
                int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                u8a u8aVar = this.d;
                int i3 = u8aVar.w;
                if (i2 >= 0) {
                    user = fg7.s1(i3).X1(Long.valueOf(n));
                    j = n;
                    chat = null;
                } else {
                    TLRPC.Chat M0 = fg7.s1(i3).M0(Long.valueOf(-n));
                    j = n;
                    chat = M0;
                    user = null;
                }
                boolean remove = u8aVar.G.p.remove(Long.valueOf(j));
                if (storyView != null) {
                    TLRPC.Reaction reaction = storyView.reaction;
                    if (reaction != null && (str2 = m99.d(reaction).f) != null && str2.equals("❤")) {
                        j3 = 0;
                        z3 = true;
                    } else {
                        j3 = 0;
                        z3 = false;
                    }
                    if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                        f = 1.0f;
                        b2 = 11;
                        u79Var.c(user, null, null, z3, 0L, storyView.story, false, true, remove);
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
                            a9a a9aVar = u8aVar.E;
                            if (a9aVar == null) {
                                storyItem2 = null;
                            } else {
                                storyItem2 = a9aVar.a;
                            }
                            u79Var.c(user2, null, null, z3, j4, storyItem2, true, true, remove);
                        } else {
                            if (!z3) {
                                reaction2 = storyView.reaction;
                            }
                            u79Var.c(user2, null, reaction2, z3, storyView.date, null, false, true, remove);
                        }
                    }
                    if (i < arrayList.size() - 1) {
                        b3 = ((n8a) arrayList.get(i + 1)).a;
                    } else {
                        b3 = -1;
                    }
                    if (b3 != 1 && b3 != b2 && b3 != 12) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    u79Var.a = z4;
                    if (u8aVar.b(storyView)) {
                        f2 = f;
                    } else {
                        f2 = 0.5f;
                    }
                    u79Var.a(false, f2);
                    return;
                }
                TLRPC.Reaction reaction3 = null;
                TLRPC.User user3 = user;
                if (storyReaction != null) {
                    if (storyReaction instanceof TL_stories.TL_storyReaction) {
                        TL_stories.TL_storyReaction tL_storyReaction = (TL_stories.TL_storyReaction) storyReaction;
                        TLRPC.Reaction reaction4 = tL_storyReaction.reaction;
                        if (reaction4 != null && (str = m99.d(reaction4).f) != null && str.equals("❤")) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            reaction3 = tL_storyReaction.reaction;
                        }
                        u79Var.c(user3, chat, reaction3, z2, tL_storyReaction.date, null, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                        u79Var.c(user3, chat, null, false, 0L, ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                        TLRPC.Message message4 = storyReaction.message;
                        if (message4 != null) {
                            j2 = message4.date;
                        } else {
                            j2 = 0;
                        }
                        a9a a9aVar2 = u8aVar.E;
                        if (a9aVar2 == null) {
                            storyItem = null;
                        } else {
                            storyItem = a9aVar2.a;
                        }
                        u79Var.c(user3, chat, null, false, j2, storyItem, true, true, remove);
                    }
                    if (i < arrayList.size() - 1) {
                        b = ((n8a) arrayList.get(i + 1)).a;
                    } else {
                        b = -1;
                    }
                    if (b != 1 && b != 11 && b != 12) {
                        z = false;
                    } else {
                        z = true;
                    }
                    u79Var.a = z;
                    u79Var.a(false, 1.0f);
                }
            }
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        int i2;
        t96 t96Var;
        u8a u8aVar = this.d;
        int i3 = u8aVar.w;
        d73 d73Var = u8aVar.s;
        switch (i) {
            case 0:
                t96Var = new o8a(this, u8aVar.getContext(), (byte) 0);
                break;
            case 1:
                g97 g97Var = u79.I;
                t96Var = new p8a(i3, d73Var, this, u8aVar.getContext());
                break;
            case 2:
            case 9:
            default:
                t96Var = new o8a(this, u8aVar.getContext(), (byte) 1);
                break;
            case 3:
                t96Var = new zl4(u8aVar.getContext(), 70, (byte) 0);
                break;
            case 4:
                sm4 sm4Var = new sm4(u8aVar.getContext(), d73Var);
                sm4Var.setIsSingleCell(true);
                sm4Var.setViewType(28);
                sm4Var.x = false;
                t96Var = sm4Var;
                break;
            case 5:
            case 7:
            case 8:
            case 10:
                if (u8aVar.G.j) {
                    i2 = 12;
                } else if (i != 10 && i != 7 && i != 8 && i != 5) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                c42 c42Var = new c42(i2, d73Var, this, u8aVar.getContext());
                rua ruaVar = c42Var.d;
                if (i == 7) {
                    ruaVar.setVisibility(8);
                    c42Var.setSubtitle(ve6.M0(2131747890, null));
                } else if (i == 8) {
                    ruaVar.setVisibility(8);
                    c42Var.setSubtitle(ve6.M0(2131747945, null));
                } else if (i == 10) {
                    ruaVar.setVisibility(0);
                    ruaVar.setText(ve6.M0(2131745282, null));
                    c42Var.setSubtitle(ve6.M0(2131745284, null));
                } else if (u8aVar.G.j) {
                    ruaVar.setVisibility(8);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) gl.T2(ve6.M0(2131750828, null)));
                    boolean M3 = fg7.s1(i3).M3();
                    t96 t96Var2 = c42Var.e;
                    if (!M3) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) gl.O2(ve6.M0(2131750827, null), -1, 0, new w0a(u8aVar, (byte) 14), null));
                        String M0 = ve6.M0(2131748756, null);
                        w0a w0aVar = new w0a(u8aVar, (byte) 14);
                        ((LinearLayout.LayoutParams) t96Var2.getLayoutParams()).topMargin = gl.M(12.0f);
                        TextView textView = new TextView(c42Var.getContext());
                        textView.setText(M0);
                        int i4 = ctb.Ji;
                        ysb ysbVar = c42Var.n;
                        aub.X(textView, i4, ysbVar);
                        textView.setPadding(gl.M(45.0f), gl.M(12.0f), gl.M(45.0f), gl.M(12.0f));
                        textView.setGravity(17);
                        textView.setTypeface(gl.o());
                        textView.setTextSize(1, 15.0f);
                        aw8 aw8Var = new aw8(c42Var.getContext(), (byte) 13);
                        aw8Var.setOnClickListener(new mxa(w0aVar, (byte) 8));
                        int M = gl.M(8.0f);
                        int i5 = ctb.Fi;
                        int v0 = ctb.v0(i5, ysbVar);
                        int o = yn2.o(ctb.v0(i4, ysbVar), 30);
                        rf0 i0 = ctb.i0(M, M, M, M, v0, o, o);
                        wtb M2 = aub.M(i5);
                        wtb g = aub.g(i4, 30);
                        aw8Var.setBackground(i0);
                        aub.j(aw8Var, i0, M2, g, ysbVar);
                        f4f.b(aw8Var, 0.05f, 1.5f);
                        aw8Var.addView(textView);
                        qtb qtbVar = c42Var.a;
                        qtbVar.setClipChildren(false);
                        qtbVar.addView(aw8Var, uxe.t(-2, -2, 1, 0, 28, 0, 4));
                    }
                    t96Var2.setText(spannableStringBuilder);
                } else {
                    ruaVar.setVisibility(0);
                    if (u8aVar.G.f) {
                        ruaVar.setText(ve6.M0(2131747898, null));
                        c42Var.setSubtitle(ve6.M0(2131747896, null));
                    } else {
                        ruaVar.setText(ve6.M0(2131747855, null));
                        c42Var.setSubtitle(ve6.M0(2131747854, null));
                    }
                }
                c42Var.e(false, false);
                t96Var = c42Var;
                break;
            case 6:
                sm4 sm4Var2 = new sm4(u8aVar.getContext(), d73Var);
                sm4Var2.setIsSingleCell(true);
                sm4Var2.setIgnoreHeightCheck(true);
                sm4Var2.setItemsCount(20);
                sm4Var2.setViewType(28);
                sm4Var2.x = false;
                t96Var = sm4Var2;
                break;
            case 11:
            case 12:
                t96 t96Var3 = new t96(u8aVar.getContext(), null);
                t96Var3.setTextSize(1, 13.0f);
                aub.X(t96Var3, ctb.y6, d73Var);
                aub.G(t96Var3, ctb.J6, d73Var);
                int M4 = gl.M(16.0f);
                int M5 = gl.M(21.0f);
                t96Var3.setPadding(M5, M4, M5, M4);
                t96Var3.setMaxLines(Integer.MAX_VALUE);
                t96Var3.setGravity(17);
                t96Var3.setDisablePaddingsOffsetY(true);
                if (i == 11) {
                    t96Var3.setText(gl.O2(ve6.M0(2131744092, null), -1, 0, new w0a(this, (byte) 13), null));
                } else {
                    t96Var3.setText(ve6.M0(2131745283, null));
                }
                t96Var3.setLayoutParams(new kc9(-1, -2));
                t96Var = t96Var3;
                break;
        }
        return new yc9(t96Var);
    }
}
