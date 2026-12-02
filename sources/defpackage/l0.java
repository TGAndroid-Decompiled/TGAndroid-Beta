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
public final class l0 implements ac9 {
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
        om omVar;
        String str;
        z57 z57Var = (z57) this.b;
        w57 w57Var = (w57) this.c;
        if (i != 0) {
            p57 adapter = z57Var.getAdapter();
            if (adapter.x0 != null && !adapter.i0) {
                return;
            }
            int i2 = i - 1;
            Object J = z57Var.getAdapter().J(i2);
            int i3 = z57Var.getAdapter().Y;
            int i4 = z57Var.getAdapter().Z;
            if (z57Var.getAdapter().G != null && i2 == 1) {
                TLRPC.Chat chat = z57Var.getAdapter().m0;
                if (chat == null && z57Var.getAdapter().H0 != null) {
                    chat = z57Var.getAdapter().H0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(z57Var.getAdapter().G);
                if (chat != null) {
                    str = "@" + ne2.K(chat, false);
                } else {
                    str = "";
                }
                w57Var.z0(i3, i4, z00.k(sb, str, " "), false);
                return;
            } else if (z57Var.getAdapter().G != null && i2 == 0) {
                w57Var.z0(i3, i4, z00.k(new StringBuilder(), z57Var.getAdapter().G, " "), false);
                return;
            } else {
                if (J instanceof TLRPC.TL_document) {
                    if (view instanceof o8b) {
                        ((o8b) view).getSendAnimationData();
                    }
                    TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                    w57Var.m0(tL_document, t87.U(tL_document), z57Var.getAdapter().L(i2));
                } else if (J instanceof TLRPC.Chat) {
                    String K = ne2.K((TLRPC.Chat) J, false);
                    if (K != null) {
                        w57Var.z0(i3, i4, jg4.y("@", K, " "), false);
                    }
                } else if (J instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) J;
                    if (mhc.p(user) != null) {
                        w57Var.z0(i3, i4, "@" + mhc.p(user) + " ", false);
                    } else {
                        SpannableString spannableString = new SpannableString(jg4.o(mhc.k(user, false), " "));
                        spannableString.setSpan(new jec(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                        w57Var.z0(i3, i4, spannableString, false);
                    }
                } else if (J instanceof String) {
                    w57Var.z0(i3, i4, J + " ", false);
                } else if (J instanceof dw6) {
                    String str2 = ((dw6) J).a;
                    w57Var.F0(str2);
                    if (str2 != null) {
                        try {
                        } catch (Exception unused) {
                            w57Var.z0(i3, i4, str2, true);
                        }
                        if (str2.startsWith("animated_")) {
                            try {
                                fontMetricsInt = w57Var.Z();
                            } catch (Exception e) {
                                ve4.g(e, false);
                                fontMetricsInt = null;
                            }
                            long parseLong = Long.parseLong(str2.substring(9));
                            TLRPC.Document e2 = dm.e(ygc.t0, parseLong);
                            SpannableString spannableString2 = new SpannableString(t87.U(e2));
                            if (e2 != null) {
                                omVar = new om(e2, fontMetricsInt);
                            } else {
                                omVar = new om(parseLong, fontMetricsInt);
                            }
                            spannableString2.setSpan(omVar, 0, spannableString2.length(), 33);
                            w57Var.z0(i3, i4, spannableString2, false);
                            z57Var.o(false);
                        }
                    }
                    w57Var.z0(i3, i4, str2, true);
                    z57Var.o(false);
                }
                if (J instanceof TLRPC.BotInlineResult) {
                    TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
                    if ((botInlineResult.type.equals("photo") && (botInlineResult.photo != null || botInlineResult.content != null)) || ((botInlineResult.type.equals("gif") && (botInlineResult.document != null || botInlineResult.content != null)) || (botInlineResult.type.equals("video") && botInlineResult.document != null))) {
                        ArrayList arrayList = new ArrayList(z57Var.getAdapter().S);
                        z57Var.R = arrayList;
                        PhotoViewer.r0().T1(null, z57Var.h, z57Var.a);
                        PhotoViewer.r0().o1(arrayList, z57Var.getAdapter().M(i2), 3, false, z57Var.S, null);
                        return;
                    }
                    w57Var.y(botInlineResult, true, 0);
                    return;
                }
                return;
            }
        }
        z57Var.getClass();
    }

    private final void b(int i, View view) {
        bo8 bo8Var = (bo8) this.b;
        HashSet hashSet = bo8Var.q1;
        xn8 xn8Var = bo8Var.i1;
        if (ol.D1((Context) this.c)) {
            ArrayList arrayList = bo8Var.v1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof qqb) {
                    int S = xn8Var.S(i) - 1;
                    int Q = xn8Var.Q(i) - 1;
                    if (Q > 0 && S >= 0) {
                        ao8 ao8Var = (ao8) bo8Var.s1.get(S);
                        if (Q == ao8Var.b() && !hashSet.contains(ao8Var)) {
                            if (ao8Var.e && ao8Var.f < ao8Var.b.size()) {
                                int min = Math.min(ao8Var.f + 50, ao8Var.b.size());
                                ao8Var.f = min;
                                if (min == ao8Var.b.size()) {
                                    ao8Var.e = false;
                                }
                                bo8Var.y0(null);
                                xn8Var.X(true);
                                return;
                            }
                            hashSet.add(ao8Var);
                            TLRPC.TL_messages_getPollVotes tL_messages_getPollVotes = new TLRPC.TL_messages_getPollVotes();
                            tL_messages_getPollVotes.peer = bo8Var.p1;
                            tL_messages_getPollVotes.id = bo8Var.n1.e1();
                            tL_messages_getPollVotes.limit = 50;
                            int i3 = tL_messages_getPollVotes.flags;
                            tL_messages_getPollVotes.option = ao8Var.d;
                            tL_messages_getPollVotes.flags = i3 | 3;
                            tL_messages_getPollVotes.offset = ao8Var.c;
                            ConnectionsManager.getInstance(bo8Var.a).sendRequest(tL_messages_getPollVotes, new rp7(bo8Var, ao8Var, (byte) 8));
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
                        bo8Var.dismiss();
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                            if (S2 instanceof bw1) {
                                if (pollVotesAlert$UserCell.h != null) {
                                    TLRPC.User i4 = ((bw1) S2).i();
                                    bo8Var.h1.getChildAt(0);
                                    if (i4 != null && i4.id == pollVotesAlert$UserCell.h.id) {
                                        i2 = 1;
                                    }
                                    profileActivity.y3(i2);
                                } else {
                                    TLRPC.Chat chat = ((bw1) S2).e;
                                    if (chat != null && chat.id == pollVotesAlert$UserCell.n.id) {
                                        i2 = 1;
                                    }
                                    profileActivity.y3(i2);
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
        k9a k9aVar = (k9a) this.b;
        hib hibVar = (hib) this.c;
        e eVar = hibVar.f;
        g9a g9aVar = k9aVar.x;
        t8a t8aVar = k9aVar.r;
        if (i >= 0 && i < g9aVar.c.size()) {
            d9a d9aVar = (d9a) g9aVar.c.get(i);
            TL_stories.StoryView storyView = d9aVar.b;
            TL_stories.StoryReaction storyReaction = d9aVar.c;
            if (storyView instanceof TL_stories.TL_storyView) {
                hibVar.L(ProfileActivity.Q2(storyView.user_id));
            } else if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                eVar.createOverlayStoryViewer().J(k9aVar.getContext(), ((TL_stories.TL_storyViewPublicRepost) d9aVar.b).story, fcb.a(t8aVar));
            } else if (storyReaction instanceof TL_stories.TL_storyReaction) {
                hibVar.L(ProfileActivity.Q2(uh3.n(storyReaction.peer_id)));
            } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                ArrayList arrayList = new ArrayList();
                j9a j9aVar = k9aVar.F;
                int i2 = 0;
                int i3 = -1;
                if (j9aVar != null) {
                    int size = j9aVar.i.size();
                    while (i2 < k9aVar.F.i.size()) {
                        TL_stories.StoryReaction storyReaction2 = (TL_stories.StoryReaction) k9aVar.F.i.get(i2);
                        if ((storyReaction2 instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction2).story) != null) {
                            storyItem.dialogId = uh3.n(tL_storyReactionPublicRepost.peer_id);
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
                    k9aVar.H = new sbb(k9aVar.w, arrayList);
                    k9aVar.I = i2;
                    j9a j9aVar2 = k9aVar.F;
                    hib createOverlayStoryViewer = eVar.createOverlayStoryViewer();
                    Context context = k9aVar.getContext();
                    sbb sbbVar = k9aVar.H;
                    fcb a = fcb.a(t8aVar);
                    a.e = new jk9(j9aVar2, (byte) 26);
                    createOverlayStoryViewer.G(context, i3, sbbVar, a);
                    return;
                }
                k9aVar.H = null;
                eVar.createOverlayStoryViewer().J(k9aVar.getContext(), ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, fcb.a(t8aVar));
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
                long n = uh3.n(message.peer_id);
                if (n >= 0) {
                    bundle.putLong("user_id", n);
                } else {
                    bundle.putLong("chat_id", -n);
                }
                bundle.putInt("message_id", message.id);
                hibVar.L(new bw1(bundle));
            }
        }
    }

    private final void e(int i, View view) {
        l6c l6cVar = (l6c) this.b;
        EditText editText = l6cVar.w;
        long a = ((h6c) l6cVar.s.c.get(i)).a();
        bw1 bw1Var = ((ct1) this.c).a;
        if (bw1Var.c8()) {
            bw1Var.ya(a);
        } else {
            j7c j7cVar = bw1Var.g2;
            if (j7cVar != null) {
                j7cVar.k(a, false);
            }
        }
        boolean h = l6cVar.h();
        l6cVar.V = 0L;
        l6cVar.W = null;
        if (editText.length() > 0) {
            editText.setText("");
        } else if (h) {
            l6cVar.l(false);
            l6cVar.n();
        }
        editText.clearFocus();
        l6cVar.d();
    }

    private final void f(int i, View view) {
        z9c z9cVar = (z9c) this.b;
        stb stbVar = (stb) this.c;
        cec G = z9cVar.a2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = z9cVar.T1;
                if (charSequence != null && !z9cVar.S1) {
                    ol.g(charSequence);
                }
            } else if (i2 == 2) {
                if (!ygc.h(z9cVar.a).p()) {
                    if (LaunchActivity.S() != null) {
                        new dq8(13, stbVar, z9cVar.getContext()).show();
                        return;
                    }
                    return;
                }
                zac zacVar = zg7.s1(z9cVar.a).j4;
                zacVar.K(0L, !zacVar.A(0L));
                z9cVar.dismiss();
            }
        }
    }

    @Override
    public final void c(int r41, android.view.View r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l0.c(int, android.view.View):void");
    }
}
