package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import android.widget.EditText;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class l0 implements hb9 {
    public final byte a;
    public final Object b;
    public final Object c;

    public l0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a(int i, View view) {
        Paint.FontMetricsInt fontMetricsInt;
        gm gmVar;
        String str;
        g57 g57Var = (g57) this.b;
        d57 d57Var = (d57) this.c;
        if (i != 0) {
            w47 adapter = g57Var.getAdapter();
            if (adapter.x0 != null && !adapter.i0) {
                return;
            }
            int i2 = i - 1;
            Object J = g57Var.getAdapter().J(i2);
            int i3 = g57Var.getAdapter().Y;
            int i4 = g57Var.getAdapter().Z;
            if (g57Var.getAdapter().G != null && i2 == 1) {
                TLRPC.Chat chat = g57Var.getAdapter().m0;
                if (chat == null && g57Var.getAdapter().H0 != null) {
                    chat = g57Var.getAdapter().H0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(g57Var.getAdapter().G);
                if (chat != null) {
                    str = "@" + ae2.K(chat, false);
                } else {
                    str = "";
                }
                d57Var.z0(i3, i4, m00.k(sb, str, " "), false);
                return;
            } else if (g57Var.getAdapter().G != null && i2 == 0) {
                d57Var.z0(i3, i4, m00.k(new StringBuilder(), g57Var.getAdapter().G, " "), false);
                return;
            } else {
                if (J instanceof TLRPC.TL_document) {
                    if (view instanceof u7b) {
                        ((u7b) view).getSendAnimationData();
                    }
                    TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                    d57Var.l0(tL_document, a87.U(tL_document), g57Var.getAdapter().L(i2));
                } else if (J instanceof TLRPC.Chat) {
                    String K = ae2.K((TLRPC.Chat) J, false);
                    if (K != null) {
                        d57Var.z0(i3, i4, sw6.o("@", K, " "), false);
                    }
                } else if (J instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) J;
                    if (ogc.p(user) != null) {
                        d57Var.z0(i3, i4, "@" + ogc.p(user) + " ", false);
                    } else {
                        SpannableString spannableString = new SpannableString(of4.p(ogc.k(user, false), " "));
                        spannableString.setSpan(new mdc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                        d57Var.z0(i3, i4, spannableString, false);
                    }
                } else if (J instanceof String) {
                    d57Var.z0(i3, i4, J + " ", false);
                } else if (J instanceof kv6) {
                    String str2 = ((kv6) J).a;
                    d57Var.E0(str2);
                    if (str2 != null) {
                        try {
                        } catch (Exception unused) {
                            d57Var.z0(i3, i4, str2, true);
                        }
                        if (str2.startsWith("animated_")) {
                            try {
                                fontMetricsInt = d57Var.X();
                            } catch (Exception e) {
                                ae4.g(e, false);
                                fontMetricsInt = null;
                            }
                            long parseLong = Long.parseLong(str2.substring(9));
                            TLRPC.Document e2 = vl.e(bgc.t0, parseLong);
                            SpannableString spannableString2 = new SpannableString(a87.U(e2));
                            if (e2 != null) {
                                gmVar = new gm(e2, fontMetricsInt);
                            } else {
                                gmVar = new gm(parseLong, fontMetricsInt);
                            }
                            spannableString2.setSpan(gmVar, 0, spannableString2.length(), 33);
                            d57Var.z0(i3, i4, spannableString2, false);
                            g57Var.o(false);
                        }
                    }
                    d57Var.z0(i3, i4, str2, true);
                    g57Var.o(false);
                }
                if (J instanceof TLRPC.BotInlineResult) {
                    TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
                    if ((botInlineResult.type.equals("photo") && (botInlineResult.photo != null || botInlineResult.content != null)) || ((botInlineResult.type.equals("gif") && (botInlineResult.document != null || botInlineResult.content != null)) || (botInlineResult.type.equals("video") && botInlineResult.document != null))) {
                        ArrayList arrayList = new ArrayList(g57Var.getAdapter().S);
                        g57Var.R = arrayList;
                        PhotoViewer.r0().T1(null, g57Var.h, g57Var.a);
                        PhotoViewer.r0().o1(arrayList, g57Var.getAdapter().M(i2), 3, false, g57Var.S, null);
                        return;
                    }
                    d57Var.z(botInlineResult, true, 0);
                    return;
                }
                return;
            }
        }
        g57Var.getClass();
    }

    private final void b(int i, View view) {
        ln8 ln8Var = (ln8) this.b;
        HashSet hashSet = ln8Var.q1;
        hn8 hn8Var = ln8Var.i1;
        if (gl.D1((Context) this.c)) {
            ArrayList arrayList = ln8Var.v1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof vpb) {
                    int S = hn8Var.S(i) - 1;
                    int Q = hn8Var.Q(i) - 1;
                    if (Q > 0 && S >= 0) {
                        kn8 kn8Var = (kn8) ln8Var.s1.get(S);
                        if (Q == kn8Var.b() && !hashSet.contains(kn8Var)) {
                            if (kn8Var.e && kn8Var.f < kn8Var.b.size()) {
                                int min = Math.min(kn8Var.f + 50, kn8Var.b.size());
                                kn8Var.f = min;
                                if (min == kn8Var.b.size()) {
                                    kn8Var.e = false;
                                }
                                ln8Var.y0(null);
                                hn8Var.X(true);
                                return;
                            }
                            hashSet.add(kn8Var);
                            TLRPC.TL_messages_getPollVotes tL_messages_getPollVotes = new TLRPC.TL_messages_getPollVotes();
                            tL_messages_getPollVotes.peer = ln8Var.p1;
                            tL_messages_getPollVotes.id = ln8Var.n1.e1();
                            tL_messages_getPollVotes.limit = 50;
                            int i3 = tL_messages_getPollVotes.flags;
                            tL_messages_getPollVotes.option = kn8Var.d;
                            tL_messages_getPollVotes.flags = i3 | 3;
                            tL_messages_getPollVotes.offset = kn8Var.c;
                            ConnectionsManager.getInstance(ln8Var.a).sendRequest(tL_messages_getPollVotes, new bp7(ln8Var, kn8Var, (byte) 8));
                        }
                    }
                } else if (view instanceof PollVotesAlert$UserCell) {
                    PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) view;
                    if (pollVotesAlert$UserCell.h != null || pollVotesAlert$UserCell.n != null) {
                        Bundle bundle = new Bundle();
                        TLRPC.User user = pollVotesAlert$UserCell.h;
                        if (user != null) {
                            bundle.putLong("user_id", user.id);
                        } else {
                            bundle.putLong("chat_id", pollVotesAlert$UserCell.n.id);
                        }
                        ln8Var.dismiss();
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                            if (S2 instanceof ov1) {
                                if (pollVotesAlert$UserCell.h != null) {
                                    TLRPC.User i4 = ((ov1) S2).i();
                                    ln8Var.h1.getChildAt(0);
                                    if (i4 != null && i4.id == pollVotesAlert$UserCell.h.id) {
                                        i2 = 1;
                                    }
                                    profileActivity.x3(i2);
                                } else {
                                    TLRPC.Chat chat = ((ov1) S2).e;
                                    if (chat != null && chat.id == pollVotesAlert$UserCell.n.id) {
                                        i2 = 1;
                                    }
                                    profileActivity.x3(i2);
                                }
                            }
                            S2.presentFragment(profileActivity);
                        }
                    }
                }
            }
        }
    }

    private final void d(int i, View view) {
        TLRPC.Message message;
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        u8a u8aVar = (u8a) this.b;
        nhb nhbVar = (nhb) this.c;
        e eVar = nhbVar.f;
        q8a q8aVar = u8aVar.x;
        d8a d8aVar = u8aVar.r;
        if (i >= 0 && i < q8aVar.c.size()) {
            n8a n8aVar = (n8a) q8aVar.c.get(i);
            TL_stories.StoryView storyView = n8aVar.b;
            TL_stories.StoryReaction storyReaction = n8aVar.c;
            if (storyView instanceof TL_stories.TL_storyView) {
                nhbVar.L(ProfileActivity.P2(storyView.user_id));
            } else if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                eVar.createOverlayStoryViewer().J(u8aVar.getContext(), ((TL_stories.TL_storyViewPublicRepost) n8aVar.b).story, lbb.a(d8aVar));
            } else if (storyReaction instanceof TL_stories.TL_storyReaction) {
                nhbVar.L(ProfileActivity.P2(bh3.n(storyReaction.peer_id)));
            } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                ArrayList arrayList = new ArrayList();
                t8a t8aVar = u8aVar.F;
                int i2 = 0;
                int i3 = -1;
                if (t8aVar != null) {
                    int size = t8aVar.i.size();
                    while (i2 < u8aVar.F.i.size()) {
                        TL_stories.StoryReaction storyReaction2 = (TL_stories.StoryReaction) u8aVar.F.i.get(i2);
                        if ((storyReaction2 instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction2).story) != null) {
                            storyItem.dialogId = bh3.n(tL_storyReactionPublicRepost.peer_id);
                            if (storyReaction2 == storyReaction) {
                                i3 = arrayList.size();
                            }
                            arrayList.add(storyItem);
                        }
                        i2++;
                    }
                    i2 = size;
                }
                if (i3 >= 0 && arrayList.size() > 1) {
                    u8aVar.H = new yab(u8aVar.w, arrayList);
                    u8aVar.I = i2;
                    t8a t8aVar2 = u8aVar.F;
                    nhb createOverlayStoryViewer = eVar.createOverlayStoryViewer();
                    Context context = u8aVar.getContext();
                    yab yabVar = u8aVar.H;
                    lbb a = lbb.a(d8aVar);
                    a.e = new fg9(t8aVar2, (byte) 27);
                    createOverlayStoryViewer.G(context, i3, yabVar, a);
                    return;
                }
                u8aVar.H = null;
                eVar.createOverlayStoryViewer().J(u8aVar.getContext(), ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, lbb.a(d8aVar));
            } else {
                if (!(storyReaction instanceof TL_stories.TL_storyReactionPublicForward)) {
                    if (storyView instanceof TL_stories.TL_storyViewPublicForward) {
                        message = storyView.message;
                    } else {
                        return;
                    }
                } else {
                    message = storyReaction.message;
                }
                Bundle bundle = new Bundle();
                long n = bh3.n(message.peer_id);
                if (n >= 0) {
                    bundle.putLong("user_id", n);
                } else {
                    bundle.putLong("chat_id", -n);
                }
                bundle.putInt("message_id", message.id);
                nhbVar.L(new ov1(bundle));
            }
        }
    }

    private final void e(int i, View view) {
        q5c q5cVar = (q5c) this.b;
        EditText editText = q5cVar.w;
        long a = ((m5c) q5cVar.s.c.get(i)).a();
        ov1 ov1Var = ((ps1) this.c).a;
        if (ov1Var.b8()) {
            ov1Var.xa(a);
        } else {
            o6c o6cVar = ov1Var.g2;
            if (o6cVar != null) {
                o6cVar.k(a, false);
            }
        }
        boolean h = q5cVar.h();
        q5cVar.V = 0L;
        q5cVar.W = null;
        if (editText.length() > 0) {
            editText.setText("");
        } else if (h) {
            q5cVar.l(false);
            q5cVar.n();
        }
        editText.clearFocus();
        q5cVar.d();
    }

    private final void f(int i, View view) {
        e9c e9cVar = (e9c) this.b;
        ysb ysbVar = (ysb) this.c;
        fdc G = e9cVar.a2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = e9cVar.T1;
                if (charSequence != null && !e9cVar.S1) {
                    gl.g(charSequence);
                }
            } else if (i2 == 2) {
                if (!bgc.h(e9cVar.a).p()) {
                    if (LaunchActivity.S() != null) {
                        new np8(13, ysbVar, e9cVar.getContext()).show();
                        return;
                    }
                    return;
                }
                dac dacVar = fg7.s1(e9cVar.a).j4;
                dacVar.K(0L, !dacVar.A(0L));
                e9cVar.dismiss();
            }
        }
    }

    @Override
    public final void c(int r41, android.view.View r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l0.c(int, android.view.View):void");
    }
}
