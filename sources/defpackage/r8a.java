package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class r8a extends tb9 {
    public final ArrayList c = new ArrayList();
    public final v8a d;

    public r8a(v8a v8aVar) {
        this.d = v8aVar;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        if (zc9Var.f == 1) {
            return true;
        }
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        v8a v8aVar = this.d;
        u8a u8aVar = v8aVar.F;
        int i = 0;
        if (v8aVar.R) {
            arrayList.add(new o8a(0));
            arrayList.add(new o8a(6));
        } else {
            arrayList.add(new o8a(0));
            if (u8aVar != null) {
                j8a j8aVar = u8aVar.s;
                boolean z = u8aVar.j;
                if (u8aVar.b() <= 0 && (z || (!u8aVar.e && !u8aVar.m))) {
                    if (!TextUtils.isEmpty(j8aVar.c)) {
                        arrayList.add(new o8a(7));
                    } else if (z) {
                        arrayList.add(new o8a(5));
                    } else if (u8aVar.a > 0) {
                        if (j8aVar.b) {
                            arrayList.add(new o8a(8));
                        } else {
                            arrayList.add(new o8a(10));
                        }
                    } else {
                        arrayList.add(new o8a(5));
                    }
                }
            }
            if (u8aVar != null) {
                ArrayList arrayList2 = u8aVar.g;
                ArrayList arrayList3 = u8aVar.i;
                if (u8aVar.f) {
                    while (i < arrayList3.size()) {
                        arrayList.add(new o8a((TL_stories.StoryReaction) arrayList3.get(i)));
                        i++;
                    }
                } else {
                    while (i < arrayList2.size()) {
                        arrayList.add(new o8a((TL_stories.StoryView) arrayList2.get(i)));
                        i++;
                    }
                }
            }
            if (u8aVar != null) {
                if (!u8aVar.e && !u8aVar.m) {
                    if (u8aVar.k) {
                        arrayList.add(new o8a(11));
                    } else {
                        j8a j8aVar2 = u8aVar.s;
                        if (u8aVar.b() < u8aVar.a && TextUtils.isEmpty(j8aVar2.c) && !j8aVar2.b) {
                            arrayList.add(new o8a(12));
                        }
                    }
                } else if (u8aVar.b() <= 0) {
                    arrayList.add(new o8a(6));
                } else {
                    arrayList.add(new o8a(4));
                }
            }
        }
        arrayList.add(new o8a(9));
        f();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int d(int i) {
        return ((o8a) this.c.get(i)).a;
    }

    @Override
    public final void t(zc9 zc9Var, int i) {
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
        if (zc9Var.f == 1 && i >= 0) {
            ArrayList arrayList = this.c;
            if (i < arrayList.size()) {
                o8a o8aVar = (o8a) arrayList.get(i);
                v79 v79Var = (v79) zc9Var.a;
                TL_stories.StoryView storyView = o8aVar.b;
                TL_stories.StoryReaction storyReaction = o8aVar.c;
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
                v8a v8aVar = this.d;
                int i3 = v8aVar.w;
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
                boolean remove = v8aVar.G.p.remove(Long.valueOf(j));
                if (storyView != null) {
                    TLRPC.Reaction reaction = storyView.reaction;
                    if (reaction != null && (str2 = o99.d(reaction).f) != null && str2.equals("❤")) {
                        j3 = 0;
                        z3 = true;
                    } else {
                        j3 = 0;
                        z3 = false;
                    }
                    if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                        f = 1.0f;
                        b2 = 11;
                        v79Var.c(user, null, null, z3, 0L, storyView.story, false, true, remove);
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
                            b9a b9aVar = v8aVar.E;
                            if (b9aVar == null) {
                                storyItem2 = null;
                            } else {
                                storyItem2 = b9aVar.a;
                            }
                            v79Var.c(user2, null, null, z3, j4, storyItem2, true, true, remove);
                        } else {
                            if (!z3) {
                                reaction2 = storyView.reaction;
                            }
                            v79Var.c(user2, null, reaction2, z3, storyView.date, null, false, true, remove);
                        }
                    }
                    if (i < arrayList.size() - 1) {
                        b3 = ((o8a) arrayList.get(i + 1)).a;
                    } else {
                        b3 = -1;
                    }
                    if (b3 != 1 && b3 != b2 && b3 != 12) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    v79Var.a = z4;
                    if (v8aVar.b(storyView)) {
                        f2 = f;
                    } else {
                        f2 = 0.5f;
                    }
                    v79Var.a(false, f2);
                    return;
                }
                TLRPC.Reaction reaction3 = null;
                TLRPC.User user3 = user;
                if (storyReaction != null) {
                    if (storyReaction instanceof TL_stories.TL_storyReaction) {
                        TL_stories.TL_storyReaction tL_storyReaction = (TL_stories.TL_storyReaction) storyReaction;
                        TLRPC.Reaction reaction4 = tL_storyReaction.reaction;
                        if (reaction4 != null && (str = o99.d(reaction4).f) != null && str.equals("❤")) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            reaction3 = tL_storyReaction.reaction;
                        }
                        v79Var.c(user3, chat, reaction3, z2, tL_storyReaction.date, null, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                        v79Var.c(user3, chat, null, false, 0L, ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                        TLRPC.Message message4 = storyReaction.message;
                        if (message4 != null) {
                            j2 = message4.date;
                        } else {
                            j2 = 0;
                        }
                        b9a b9aVar2 = v8aVar.E;
                        if (b9aVar2 == null) {
                            storyItem = null;
                        } else {
                            storyItem = b9aVar2.a;
                        }
                        v79Var.c(user3, chat, null, false, j2, storyItem, true, true, remove);
                    }
                    if (i < arrayList.size() - 1) {
                        b = ((o8a) arrayList.get(i + 1)).a;
                    } else {
                        b = -1;
                    }
                    if (b != 1 && b != 11 && b != 12) {
                        z = false;
                    } else {
                        z = true;
                    }
                    v79Var.a = z;
                    v79Var.a(false, 1.0f);
                }
            }
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        int i2;
        t96 t96Var;
        v8a v8aVar = this.d;
        int i3 = v8aVar.w;
        d73 d73Var = v8aVar.s;
        switch (i) {
            case 0:
                t96Var = new p8a(this, v8aVar.getContext(), (byte) 0);
                break;
            case 1:
                f97 f97Var = v79.I;
                t96Var = new q8a(i3, d73Var, this, v8aVar.getContext());
                break;
            case 2:
            case 9:
            default:
                t96Var = new p8a(this, v8aVar.getContext(), (byte) 1);
                break;
            case 3:
                t96Var = new yl4(v8aVar.getContext(), 70, (byte) 0);
                break;
            case 4:
                rm4 rm4Var = new rm4(v8aVar.getContext(), d73Var);
                rm4Var.setIsSingleCell(true);
                rm4Var.setViewType(28);
                rm4Var.x = false;
                t96Var = rm4Var;
                break;
            case 5:
            case 7:
            case 8:
            case 10:
                if (v8aVar.G.j) {
                    i2 = 12;
                } else if (i != 10 && i != 7 && i != 8 && i != 5) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                c42 c42Var = new c42(i2, d73Var, this, v8aVar.getContext());
                sua suaVar = c42Var.d;
                if (i == 7) {
                    suaVar.setVisibility(8);
                    c42Var.setSubtitle(ue6.M0(2131747885, null));
                } else if (i == 8) {
                    suaVar.setVisibility(8);
                    c42Var.setSubtitle(ue6.M0(2131747940, null));
                } else if (i == 10) {
                    suaVar.setVisibility(0);
                    suaVar.setText(ue6.M0(2131745277, null));
                    c42Var.setSubtitle(ue6.M0(2131745279, null));
                } else if (v8aVar.G.j) {
                    suaVar.setVisibility(8);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) gl.T2(ue6.M0(2131750828, null)));
                    boolean M3 = fg7.s1(i3).M3();
                    t96 t96Var2 = c42Var.e;
                    if (!M3) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) gl.O2(ue6.M0(2131750827, null), -1, 0, new n0a(v8aVar, (byte) 16), null));
                        String M0 = ue6.M0(2131748753, null);
                        n0a n0aVar = new n0a(v8aVar, (byte) 16);
                        ((LinearLayout.LayoutParams) t96Var2.getLayoutParams()).topMargin = gl.M(12.0f);
                        TextView textView = new TextView(c42Var.getContext());
                        textView.setText(M0);
                        int i4 = etb.Ji;
                        atb atbVar = c42Var.n;
                        cub.X(textView, i4, atbVar);
                        textView.setPadding(gl.M(45.0f), gl.M(12.0f), gl.M(45.0f), gl.M(12.0f));
                        textView.setGravity(17);
                        textView.setTypeface(gl.o());
                        textView.setTextSize(1, 15.0f);
                        bw8 bw8Var = new bw8(c42Var.getContext(), (byte) 13);
                        bw8Var.setOnClickListener(new nxa(n0aVar, (byte) 8));
                        int M = gl.M(8.0f);
                        int i5 = etb.Fi;
                        int v0 = etb.v0(i5, atbVar);
                        int o = yn2.o(etb.v0(i4, atbVar), 30);
                        rf0 i0 = etb.i0(M, M, M, M, v0, o, o);
                        ytb M2 = cub.M(i5);
                        ytb g = cub.g(i4, 30);
                        bw8Var.setBackground(i0);
                        cub.j(bw8Var, i0, M2, g, atbVar);
                        g4f.b(bw8Var, 0.05f, 1.5f);
                        bw8Var.addView(textView);
                        stb stbVar = c42Var.a;
                        stbVar.setClipChildren(false);
                        stbVar.addView(bw8Var, vxe.t(-2, -2, 1, 0, 28, 0, 4));
                    }
                    t96Var2.setText(spannableStringBuilder);
                } else {
                    suaVar.setVisibility(0);
                    if (v8aVar.G.f) {
                        suaVar.setText(ue6.M0(2131747893, null));
                        c42Var.setSubtitle(ue6.M0(2131747891, null));
                    } else {
                        suaVar.setText(ue6.M0(2131747850, null));
                        c42Var.setSubtitle(ue6.M0(2131747849, null));
                    }
                }
                c42Var.e(false, false);
                t96Var = c42Var;
                break;
            case 6:
                rm4 rm4Var2 = new rm4(v8aVar.getContext(), d73Var);
                rm4Var2.setIsSingleCell(true);
                rm4Var2.setIgnoreHeightCheck(true);
                rm4Var2.setItemsCount(20);
                rm4Var2.setViewType(28);
                rm4Var2.x = false;
                t96Var = rm4Var2;
                break;
            case 11:
            case 12:
                t96 t96Var3 = new t96(v8aVar.getContext(), null);
                t96Var3.setTextSize(1, 13.0f);
                cub.X(t96Var3, etb.y6, d73Var);
                cub.G(t96Var3, etb.J6, d73Var);
                int M4 = gl.M(16.0f);
                int M5 = gl.M(21.0f);
                t96Var3.setPadding(M5, M4, M5, M4);
                t96Var3.setMaxLines(Integer.MAX_VALUE);
                t96Var3.setGravity(17);
                t96Var3.setDisablePaddingsOffsetY(true);
                if (i == 11) {
                    t96Var3.setText(gl.O2(ue6.M0(2131744087, null), -1, 0, new n0a(this, (byte) 15), null));
                } else {
                    t96Var3.setText(ue6.M0(2131745278, null));
                }
                t96Var3.setLayoutParams(new lc9(-1, -2));
                t96Var = t96Var3;
                break;
        }
        return new zc9(t96Var);
    }
}
