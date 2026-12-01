package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class n8a extends pb9 {
    public final ArrayList c = new ArrayList();
    public final r8a d;

    public n8a(r8a r8aVar) {
        this.d = r8aVar;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        if (vc9Var.f == 1) {
            return true;
        }
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        r8a r8aVar = this.d;
        q8a q8aVar = r8aVar.F;
        int i = 0;
        if (r8aVar.R) {
            arrayList.add(new k8a(0));
            arrayList.add(new k8a(6));
        } else {
            arrayList.add(new k8a(0));
            if (q8aVar != null) {
                f8a f8aVar = q8aVar.s;
                boolean z = q8aVar.j;
                if (q8aVar.b() <= 0 && (z || (!q8aVar.e && !q8aVar.m))) {
                    if (!TextUtils.isEmpty(f8aVar.c)) {
                        arrayList.add(new k8a(7));
                    } else if (z) {
                        arrayList.add(new k8a(5));
                    } else if (q8aVar.a > 0) {
                        if (f8aVar.b) {
                            arrayList.add(new k8a(8));
                        } else {
                            arrayList.add(new k8a(10));
                        }
                    } else {
                        arrayList.add(new k8a(5));
                    }
                }
            }
            if (q8aVar != null) {
                ArrayList arrayList2 = q8aVar.g;
                ArrayList arrayList3 = q8aVar.i;
                if (q8aVar.f) {
                    while (i < arrayList3.size()) {
                        arrayList.add(new k8a((TL_stories.StoryReaction) arrayList3.get(i)));
                        i++;
                    }
                } else {
                    while (i < arrayList2.size()) {
                        arrayList.add(new k8a((TL_stories.StoryView) arrayList2.get(i)));
                        i++;
                    }
                }
            }
            if (q8aVar != null) {
                if (!q8aVar.e && !q8aVar.m) {
                    if (q8aVar.k) {
                        arrayList.add(new k8a(11));
                    } else {
                        f8a f8aVar2 = q8aVar.s;
                        if (q8aVar.b() < q8aVar.a && TextUtils.isEmpty(f8aVar2.c) && !f8aVar2.b) {
                            arrayList.add(new k8a(12));
                        }
                    }
                } else if (q8aVar.b() <= 0) {
                    arrayList.add(new k8a(6));
                } else {
                    arrayList.add(new k8a(4));
                }
            }
        }
        arrayList.add(new k8a(9));
        f();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int d(int i) {
        return ((k8a) this.c.get(i)).a;
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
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
        if (vc9Var.f == 1 && i >= 0) {
            ArrayList arrayList = this.c;
            if (i < arrayList.size()) {
                k8a k8aVar = (k8a) arrayList.get(i);
                r79 r79Var = (r79) vc9Var.a;
                TL_stories.StoryView storyView = k8aVar.b;
                TL_stories.StoryReaction storyReaction = k8aVar.c;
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
                r8a r8aVar = this.d;
                int i3 = r8aVar.w;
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
                boolean remove = r8aVar.G.p.remove(Long.valueOf(j));
                if (storyView != null) {
                    TLRPC.Reaction reaction = storyView.reaction;
                    if (reaction != null && (str2 = k99.d(reaction).f) != null && str2.equals("❤")) {
                        j3 = 0;
                        z3 = true;
                    } else {
                        j3 = 0;
                        z3 = false;
                    }
                    if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                        f = 1.0f;
                        b2 = 11;
                        r79Var.c(user, null, null, z3, 0L, storyView.story, false, true, remove);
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
                            x8a x8aVar = r8aVar.E;
                            if (x8aVar == null) {
                                storyItem2 = null;
                            } else {
                                storyItem2 = x8aVar.a;
                            }
                            r79Var.c(user2, null, null, z3, j4, storyItem2, true, true, remove);
                        } else {
                            if (!z3) {
                                reaction2 = storyView.reaction;
                            }
                            r79Var.c(user2, null, reaction2, z3, storyView.date, null, false, true, remove);
                        }
                    }
                    if (i < arrayList.size() - 1) {
                        b3 = ((k8a) arrayList.get(i + 1)).a;
                    } else {
                        b3 = -1;
                    }
                    if (b3 != 1 && b3 != b2 && b3 != 12) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    r79Var.a = z4;
                    if (r8aVar.b(storyView)) {
                        f2 = f;
                    } else {
                        f2 = 0.5f;
                    }
                    r79Var.a(false, f2);
                    return;
                }
                TLRPC.Reaction reaction3 = null;
                TLRPC.User user3 = user;
                if (storyReaction != null) {
                    if (storyReaction instanceof TL_stories.TL_storyReaction) {
                        TL_stories.TL_storyReaction tL_storyReaction = (TL_stories.TL_storyReaction) storyReaction;
                        TLRPC.Reaction reaction4 = tL_storyReaction.reaction;
                        if (reaction4 != null && (str = k99.d(reaction4).f) != null && str.equals("❤")) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            reaction3 = tL_storyReaction.reaction;
                        }
                        r79Var.c(user3, chat, reaction3, z2, tL_storyReaction.date, null, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                        r79Var.c(user3, chat, null, false, 0L, ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                        TLRPC.Message message4 = storyReaction.message;
                        if (message4 != null) {
                            j2 = message4.date;
                        } else {
                            j2 = 0;
                        }
                        x8a x8aVar2 = r8aVar.E;
                        if (x8aVar2 == null) {
                            storyItem = null;
                        } else {
                            storyItem = x8aVar2.a;
                        }
                        r79Var.c(user3, chat, null, false, j2, storyItem, true, true, remove);
                    }
                    if (i < arrayList.size() - 1) {
                        b = ((k8a) arrayList.get(i + 1)).a;
                    } else {
                        b = -1;
                    }
                    if (b != 1 && b != 11 && b != 12) {
                        z = false;
                    } else {
                        z = true;
                    }
                    r79Var.a = z;
                    r79Var.a(false, 1.0f);
                }
            }
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        int i2;
        t96 t96Var;
        r8a r8aVar = this.d;
        int i3 = r8aVar.w;
        d73 d73Var = r8aVar.s;
        switch (i) {
            case 0:
                t96Var = new l8a(this, r8aVar.getContext(), (byte) 0);
                break;
            case 1:
                f97 f97Var = r79.I;
                t96Var = new m8a(i3, d73Var, this, r8aVar.getContext());
                break;
            case 2:
            case 9:
            default:
                t96Var = new l8a(this, r8aVar.getContext(), (byte) 1);
                break;
            case 3:
                t96Var = new yl4(r8aVar.getContext(), 70, (byte) 0);
                break;
            case 4:
                rm4 rm4Var = new rm4(r8aVar.getContext(), d73Var);
                rm4Var.setIsSingleCell(true);
                rm4Var.setViewType(28);
                rm4Var.x = false;
                t96Var = rm4Var;
                break;
            case 5:
            case 7:
            case 8:
            case 10:
                if (r8aVar.G.j) {
                    i2 = 12;
                } else if (i != 10 && i != 7 && i != 8 && i != 5) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                c42 c42Var = new c42(i2, d73Var, this, r8aVar.getContext());
                oua ouaVar = c42Var.d;
                if (i == 7) {
                    ouaVar.setVisibility(8);
                    c42Var.setSubtitle(ue6.M0(2131747890, null));
                } else if (i == 8) {
                    ouaVar.setVisibility(8);
                    c42Var.setSubtitle(ue6.M0(2131747945, null));
                } else if (i == 10) {
                    ouaVar.setVisibility(0);
                    ouaVar.setText(ue6.M0(2131745282, null));
                    c42Var.setSubtitle(ue6.M0(2131745284, null));
                } else if (r8aVar.G.j) {
                    ouaVar.setVisibility(8);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) gl.T2(ue6.M0(2131750828, null)));
                    boolean M3 = fg7.s1(i3).M3();
                    t96 t96Var2 = c42Var.e;
                    if (!M3) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) gl.O2(ue6.M0(2131750827, null), -1, 0, new j0a(r8aVar, (byte) 16), null));
                        String M0 = ue6.M0(2131748756, null);
                        j0a j0aVar = new j0a(r8aVar, (byte) 16);
                        ((LinearLayout.LayoutParams) t96Var2.getLayoutParams()).topMargin = gl.M(12.0f);
                        TextView textView = new TextView(c42Var.getContext());
                        textView.setText(M0);
                        int i4 = zsb.Ji;
                        vsb vsbVar = c42Var.n;
                        xtb.X(textView, i4, vsbVar);
                        textView.setPadding(gl.M(45.0f), gl.M(12.0f), gl.M(45.0f), gl.M(12.0f));
                        textView.setGravity(17);
                        textView.setTypeface(gl.o());
                        textView.setTextSize(1, 15.0f);
                        xv8 xv8Var = new xv8(c42Var.getContext(), (byte) 13);
                        xv8Var.setOnClickListener(new jxa(j0aVar, (byte) 8));
                        int M = gl.M(8.0f);
                        int i5 = zsb.Fi;
                        int v0 = zsb.v0(i5, vsbVar);
                        int o = yn2.o(zsb.v0(i4, vsbVar), 30);
                        rf0 i0 = zsb.i0(M, M, M, M, v0, o, o);
                        ttb M2 = xtb.M(i5);
                        ttb g = xtb.g(i4, 30);
                        xv8Var.setBackground(i0);
                        xtb.j(xv8Var, i0, M2, g, vsbVar);
                        c4f.b(xv8Var, 0.05f, 1.5f);
                        xv8Var.addView(textView);
                        ntb ntbVar = c42Var.a;
                        ntbVar.setClipChildren(false);
                        ntbVar.addView(xv8Var, rxe.t(-2, -2, 1, 0, 28, 0, 4));
                    }
                    t96Var2.setText(spannableStringBuilder);
                } else {
                    ouaVar.setVisibility(0);
                    if (r8aVar.G.f) {
                        ouaVar.setText(ue6.M0(2131747898, null));
                        c42Var.setSubtitle(ue6.M0(2131747896, null));
                    } else {
                        ouaVar.setText(ue6.M0(2131747855, null));
                        c42Var.setSubtitle(ue6.M0(2131747854, null));
                    }
                }
                c42Var.e(false, false);
                t96Var = c42Var;
                break;
            case 6:
                rm4 rm4Var2 = new rm4(r8aVar.getContext(), d73Var);
                rm4Var2.setIsSingleCell(true);
                rm4Var2.setIgnoreHeightCheck(true);
                rm4Var2.setItemsCount(20);
                rm4Var2.setViewType(28);
                rm4Var2.x = false;
                t96Var = rm4Var2;
                break;
            case 11:
            case 12:
                t96 t96Var3 = new t96(r8aVar.getContext(), null);
                t96Var3.setTextSize(1, 13.0f);
                xtb.X(t96Var3, zsb.y6, d73Var);
                xtb.G(t96Var3, zsb.J6, d73Var);
                int M4 = gl.M(16.0f);
                int M5 = gl.M(21.0f);
                t96Var3.setPadding(M5, M4, M5, M4);
                t96Var3.setMaxLines(Integer.MAX_VALUE);
                t96Var3.setGravity(17);
                t96Var3.setDisablePaddingsOffsetY(true);
                if (i == 11) {
                    t96Var3.setText(gl.O2(ue6.M0(2131744092, null), -1, 0, new j0a(this, (byte) 15), null));
                } else {
                    t96Var3.setText(ue6.M0(2131745283, null));
                }
                t96Var3.setLayoutParams(new hc9(-1, -2));
                t96Var = t96Var3;
                break;
        }
        return new vc9(t96Var);
    }
}
