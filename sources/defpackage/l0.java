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
public final class l0 implements i99 {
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
        hn hnVar;
        String str;
        z37 z37Var = (z37) this.b;
        w37 w37Var = (w37) this.c;
        if (i != 0) {
            p37 adapter = z37Var.getAdapter();
            if (adapter.x0 != null && !adapter.i0) {
                return;
            }
            int i2 = i - 1;
            Object J = z37Var.getAdapter().J(i2);
            int i3 = z37Var.getAdapter().Y;
            int i4 = z37Var.getAdapter().Z;
            if (z37Var.getAdapter().G != null && i2 == 1) {
                TLRPC.Chat chat = z37Var.getAdapter().m0;
                if (chat == null && z37Var.getAdapter().H0 != null) {
                    chat = z37Var.getAdapter().H0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(z37Var.getAdapter().G);
                if (chat != null) {
                    str = "@" + de2.K(chat, false);
                } else {
                    str = "";
                }
                w37Var.W0(i3, i4, b10.k(sb, str, " "), false);
                return;
            } else if (z37Var.getAdapter().G != null && i2 == 0) {
                w37Var.W0(i3, i4, b10.k(new StringBuilder(), z37Var.getAdapter().G, " "), false);
                return;
            } else {
                if (J instanceof TLRPC.TL_document) {
                    if (view instanceof q5b) {
                        ((q5b) view).getSendAnimationData();
                    }
                    TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                    w37Var.B0(tL_document, s67.U(tL_document), z37Var.getAdapter().L(i2));
                } else if (J instanceof TLRPC.Chat) {
                    String K = de2.K((TLRPC.Chat) J, false);
                    if (K != null) {
                        w37Var.W0(i3, i4, te4.y("@", K, " "), false);
                    }
                } else if (J instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) J;
                    if (nec.p(user) != null) {
                        w37Var.W0(i3, i4, "@" + nec.p(user) + " ", false);
                    } else {
                        SpannableString spannableString = new SpannableString(te4.o(nec.k(user, false), " "));
                        spannableString.setSpan(new lbc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                        w37Var.W0(i3, i4, spannableString, false);
                    }
                } else if (J instanceof String) {
                    w37Var.W0(i3, i4, J + " ", false);
                } else if (J instanceof eu6) {
                    String str2 = ((eu6) J).a;
                    w37Var.e1(str2);
                    if (str2 != null) {
                        try {
                        } catch (Exception unused) {
                            w37Var.W0(i3, i4, str2, true);
                        }
                        if (str2.startsWith("animated_")) {
                            try {
                                fontMetricsInt = w37Var.p0();
                            } catch (Exception e) {
                                fd4.g(e, false);
                                fontMetricsInt = null;
                            }
                            long parseLong = Long.parseLong(str2.substring(9));
                            TLRPC.Document e2 = wm.e(aec.t0, parseLong);
                            SpannableString spannableString2 = new SpannableString(s67.U(e2));
                            if (e2 != null) {
                                hnVar = new hn(e2, fontMetricsInt);
                            } else {
                                hnVar = new hn(parseLong, fontMetricsInt);
                            }
                            spannableString2.setSpan(hnVar, 0, spannableString2.length(), 33);
                            w37Var.W0(i3, i4, spannableString2, false);
                            z37Var.o(false);
                        }
                    }
                    w37Var.W0(i3, i4, str2, true);
                    z37Var.o(false);
                }
                if (J instanceof TLRPC.BotInlineResult) {
                    TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
                    if ((botInlineResult.type.equals("photo") && (botInlineResult.photo != null || botInlineResult.content != null)) || ((botInlineResult.type.equals("gif") && (botInlineResult.document != null || botInlineResult.content != null)) || (botInlineResult.type.equals("video") && botInlineResult.document != null))) {
                        ArrayList arrayList = new ArrayList(z37Var.getAdapter().S);
                        z37Var.R = arrayList;
                        PhotoViewer.r0().T1(null, z37Var.h, z37Var.a);
                        PhotoViewer.r0().o1(arrayList, z37Var.getAdapter().M(i2), 3, false, z37Var.S, null);
                        return;
                    }
                    w37Var.v(botInlineResult, true, 0);
                    return;
                }
                return;
            }
        }
        z37Var.getClass();
    }

    private final void b(int i, View view) {
        gl8 gl8Var = (gl8) this.b;
        HashSet hashSet = gl8Var.u1;
        cl8 cl8Var = gl8Var.m1;
        if (hm.C1((Context) this.c)) {
            ArrayList arrayList = gl8Var.z1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof tnb) {
                    int S = cl8Var.S(i) - 1;
                    int Q = cl8Var.Q(i) - 1;
                    if (Q > 0 && S >= 0) {
                        fl8 fl8Var = (fl8) gl8Var.w1.get(S);
                        if (Q == fl8Var.b() && !hashSet.contains(fl8Var)) {
                            if (fl8Var.e && fl8Var.f < fl8Var.b.size()) {
                                int min = Math.min(fl8Var.f + 50, fl8Var.b.size());
                                fl8Var.f = min;
                                if (min == fl8Var.b.size()) {
                                    fl8Var.e = false;
                                }
                                gl8Var.E0(null);
                                cl8Var.X(true);
                                return;
                            }
                            hashSet.add(fl8Var);
                            TLRPC.TL_messages_getPollVotes tL_messages_getPollVotes = new TLRPC.TL_messages_getPollVotes();
                            tL_messages_getPollVotes.peer = gl8Var.t1;
                            tL_messages_getPollVotes.id = gl8Var.r1.e1();
                            tL_messages_getPollVotes.limit = 50;
                            int i3 = tL_messages_getPollVotes.flags;
                            tL_messages_getPollVotes.option = fl8Var.d;
                            tL_messages_getPollVotes.flags = i3 | 3;
                            tL_messages_getPollVotes.offset = fl8Var.c;
                            ConnectionsManager.getInstance(gl8Var.a).sendRequest(tL_messages_getPollVotes, new un7(gl8Var, fl8Var, (byte) 8));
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
                        gl8Var.dismiss();
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                            if (S2 instanceof zv1) {
                                if (pollVotesAlert$UserCell.h != null) {
                                    TLRPC.User i4 = ((zv1) S2).i();
                                    gl8Var.l1.getChildAt(0);
                                    if (i4 != null && i4.id == pollVotesAlert$UserCell.h.id) {
                                        i2 = 1;
                                    }
                                    profileActivity.B3(i2);
                                } else {
                                    TLRPC.Chat chat = ((zv1) S2).e;
                                    if (chat != null && chat.id == pollVotesAlert$UserCell.n.id) {
                                        i2 = 1;
                                    }
                                    profileActivity.B3(i2);
                                }
                            }
                            S2.presentFragment(profileActivity);
                        }
                    }
                }
            }
        }
    }

    private final void c(int i, View view) {
        TLRPC.Message message;
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        r6a r6aVar = (r6a) this.b;
        lfb lfbVar = (lfb) this.c;
        e eVar = lfbVar.f;
        n6a n6aVar = r6aVar.x;
        a6a a6aVar = r6aVar.r;
        if (i >= 0 && i < n6aVar.c.size()) {
            k6a k6aVar = (k6a) n6aVar.c.get(i);
            TL_stories.StoryView storyView = k6aVar.b;
            TL_stories.StoryReaction storyReaction = k6aVar.c;
            if (storyView instanceof TL_stories.TL_storyView) {
                lfbVar.L(ProfileActivity.S2(storyView.user_id));
            } else if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                eVar.createOverlayStoryViewer().J(r6aVar.getContext(), ((TL_stories.TL_storyViewPublicRepost) k6aVar.b).story, i9b.a(a6aVar));
            } else if (storyReaction instanceof TL_stories.TL_storyReaction) {
                lfbVar.L(ProfileActivity.S2(fh3.n(storyReaction.peer_id)));
            } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                ArrayList arrayList = new ArrayList();
                q6a q6aVar = r6aVar.F;
                int i2 = 0;
                int i3 = -1;
                if (q6aVar != null) {
                    int size = q6aVar.i.size();
                    while (i2 < r6aVar.F.i.size()) {
                        TL_stories.StoryReaction storyReaction2 = (TL_stories.StoryReaction) r6aVar.F.i.get(i2);
                        if ((storyReaction2 instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction2).story) != null) {
                            storyItem.dialogId = fh3.n(tL_storyReactionPublicRepost.peer_id);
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
                    r6aVar.H = new u8b(r6aVar.w, arrayList);
                    r6aVar.I = i2;
                    q6a q6aVar2 = r6aVar.F;
                    lfb createOverlayStoryViewer = eVar.createOverlayStoryViewer();
                    Context context = r6aVar.getContext();
                    u8b u8bVar = r6aVar.H;
                    i9b a = i9b.a(a6aVar);
                    a.e = new y89(q6aVar2, (byte) 29);
                    createOverlayStoryViewer.G(context, i3, u8bVar, a);
                    return;
                }
                r6aVar.H = null;
                eVar.createOverlayStoryViewer().J(r6aVar.getContext(), ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, i9b.a(a6aVar));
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
                long n = fh3.n(message.peer_id);
                if (n >= 0) {
                    bundle.putLong("user_id", n);
                } else {
                    bundle.putLong("chat_id", -n);
                }
                bundle.putInt("message_id", message.id);
                lfbVar.L(new zv1(bundle));
            }
        }
    }

    private final void e(int i, View view) {
        o3c o3cVar = (o3c) this.b;
        EditText editText = o3cVar.w;
        long a = ((k3c) o3cVar.s.c.get(i)).a();
        zv1 zv1Var = ((ct1) this.c).a;
        if (zv1Var.d8()) {
            zv1Var.za(a);
        } else {
            m4c m4cVar = zv1Var.g2;
            if (m4cVar != null) {
                m4cVar.k(a, false);
            }
        }
        boolean h = o3cVar.h();
        o3cVar.V = 0L;
        o3cVar.W = null;
        if (editText.length() > 0) {
            editText.setText("");
        } else if (h) {
            o3cVar.l(false);
            o3cVar.n();
        }
        editText.clearFocus();
        o3cVar.d();
    }

    private final void f(int i, View view) {
        c7c c7cVar = (c7c) this.b;
        wqb wqbVar = (wqb) this.c;
        ebc G = c7cVar.e2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = c7cVar.X1;
                if (charSequence != null && !c7cVar.W1) {
                    hm.g(charSequence);
                }
            } else if (i2 == 2) {
                if (!aec.h(c7cVar.a).p()) {
                    if (LaunchActivity.S() != null) {
                        new jn8(13, wqbVar, c7cVar.getContext()).show();
                        return;
                    }
                    return;
                }
                b8c b8cVar = ye7.t1(c7cVar.a).j4;
                b8cVar.K(0L, !b8cVar.A(0L));
                c7cVar.dismiss();
            }
        }
    }

    @Override
    public final void d(int r41, android.view.View r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l0.d(int, android.view.View):void");
    }
}
