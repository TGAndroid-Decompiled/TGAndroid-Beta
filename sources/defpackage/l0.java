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
public final class l0 implements zb9 {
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
        y57 y57Var = (y57) this.b;
        v57 v57Var = (v57) this.c;
        if (i != 0) {
            o57 adapter = y57Var.getAdapter();
            if (adapter.x0 != null && !adapter.i0) {
                return;
            }
            int i2 = i - 1;
            Object J = y57Var.getAdapter().J(i2);
            int i3 = y57Var.getAdapter().Y;
            int i4 = y57Var.getAdapter().Z;
            if (y57Var.getAdapter().G != null && i2 == 1) {
                TLRPC.Chat chat = y57Var.getAdapter().m0;
                if (chat == null && y57Var.getAdapter().H0 != null) {
                    chat = y57Var.getAdapter().H0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(y57Var.getAdapter().G);
                if (chat != null) {
                    str = "@" + ne2.K(chat, false);
                } else {
                    str = "";
                }
                v57Var.z0(i3, i4, z00.k(sb, str, " "), false);
                return;
            } else if (y57Var.getAdapter().G != null && i2 == 0) {
                v57Var.z0(i3, i4, z00.k(new StringBuilder(), y57Var.getAdapter().G, " "), false);
                return;
            } else {
                if (J instanceof TLRPC.TL_document) {
                    if (view instanceof n8b) {
                        ((n8b) view).getSendAnimationData();
                    }
                    TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                    v57Var.m0(tL_document, s87.U(tL_document), y57Var.getAdapter().L(i2));
                } else if (J instanceof TLRPC.Chat) {
                    String K = ne2.K((TLRPC.Chat) J, false);
                    if (K != null) {
                        v57Var.z0(i3, i4, ig4.y("@", K, " "), false);
                    }
                } else if (J instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) J;
                    if (lhc.p(user) != null) {
                        v57Var.z0(i3, i4, "@" + lhc.p(user) + " ", false);
                    } else {
                        SpannableString spannableString = new SpannableString(ig4.o(lhc.k(user, false), " "));
                        spannableString.setSpan(new iec(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                        v57Var.z0(i3, i4, spannableString, false);
                    }
                } else if (J instanceof String) {
                    v57Var.z0(i3, i4, J + " ", false);
                } else if (J instanceof cw6) {
                    String str2 = ((cw6) J).a;
                    v57Var.F0(str2);
                    if (str2 != null) {
                        try {
                        } catch (Exception unused) {
                            v57Var.z0(i3, i4, str2, true);
                        }
                        if (str2.startsWith("animated_")) {
                            try {
                                fontMetricsInt = v57Var.Z();
                            } catch (Exception e) {
                                ue4.g(e, false);
                                fontMetricsInt = null;
                            }
                            long parseLong = Long.parseLong(str2.substring(9));
                            TLRPC.Document e2 = dm.e(xgc.t0, parseLong);
                            SpannableString spannableString2 = new SpannableString(s87.U(e2));
                            if (e2 != null) {
                                omVar = new om(e2, fontMetricsInt);
                            } else {
                                omVar = new om(parseLong, fontMetricsInt);
                            }
                            spannableString2.setSpan(omVar, 0, spannableString2.length(), 33);
                            v57Var.z0(i3, i4, spannableString2, false);
                            y57Var.o(false);
                        }
                    }
                    v57Var.z0(i3, i4, str2, true);
                    y57Var.o(false);
                }
                if (J instanceof TLRPC.BotInlineResult) {
                    TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
                    if ((botInlineResult.type.equals("photo") && (botInlineResult.photo != null || botInlineResult.content != null)) || ((botInlineResult.type.equals("gif") && (botInlineResult.document != null || botInlineResult.content != null)) || (botInlineResult.type.equals("video") && botInlineResult.document != null))) {
                        ArrayList arrayList = new ArrayList(y57Var.getAdapter().S);
                        y57Var.R = arrayList;
                        PhotoViewer.r0().T1(null, y57Var.h, y57Var.a);
                        PhotoViewer.r0().o1(arrayList, y57Var.getAdapter().M(i2), 3, false, y57Var.S, null);
                        return;
                    }
                    v57Var.y(botInlineResult, true, 0);
                    return;
                }
                return;
            }
        }
        y57Var.getClass();
    }

    private final void b(int i, View view) {
        ao8 ao8Var = (ao8) this.b;
        HashSet hashSet = ao8Var.q1;
        wn8 wn8Var = ao8Var.i1;
        if (ol.D1((Context) this.c)) {
            ArrayList arrayList = ao8Var.v1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof pqb) {
                    int S = wn8Var.S(i) - 1;
                    int Q = wn8Var.Q(i) - 1;
                    if (Q > 0 && S >= 0) {
                        zn8 zn8Var = (zn8) ao8Var.s1.get(S);
                        if (Q == zn8Var.b() && !hashSet.contains(zn8Var)) {
                            if (zn8Var.e && zn8Var.f < zn8Var.b.size()) {
                                int min = Math.min(zn8Var.f + 50, zn8Var.b.size());
                                zn8Var.f = min;
                                if (min == zn8Var.b.size()) {
                                    zn8Var.e = false;
                                }
                                ao8Var.y0(null);
                                wn8Var.X(true);
                                return;
                            }
                            hashSet.add(zn8Var);
                            TLRPC.TL_messages_getPollVotes tL_messages_getPollVotes = new TLRPC.TL_messages_getPollVotes();
                            tL_messages_getPollVotes.peer = ao8Var.p1;
                            tL_messages_getPollVotes.id = ao8Var.n1.e1();
                            tL_messages_getPollVotes.limit = 50;
                            int i3 = tL_messages_getPollVotes.flags;
                            tL_messages_getPollVotes.option = zn8Var.d;
                            tL_messages_getPollVotes.flags = i3 | 3;
                            tL_messages_getPollVotes.offset = zn8Var.c;
                            ConnectionsManager.getInstance(ao8Var.a).sendRequest(tL_messages_getPollVotes, new qp7(ao8Var, zn8Var, (byte) 8));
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
                        ao8Var.dismiss();
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                            if (S2 instanceof bw1) {
                                if (pollVotesAlert$UserCell.h != null) {
                                    TLRPC.User i4 = ((bw1) S2).i();
                                    ao8Var.h1.getChildAt(0);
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
        j9a j9aVar = (j9a) this.b;
        gib gibVar = (gib) this.c;
        e eVar = gibVar.f;
        f9a f9aVar = j9aVar.x;
        s8a s8aVar = j9aVar.r;
        if (i >= 0 && i < f9aVar.c.size()) {
            c9a c9aVar = (c9a) f9aVar.c.get(i);
            TL_stories.StoryView storyView = c9aVar.b;
            TL_stories.StoryReaction storyReaction = c9aVar.c;
            if (storyView instanceof TL_stories.TL_storyView) {
                gibVar.L(ProfileActivity.Q2(storyView.user_id));
            } else if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                eVar.createOverlayStoryViewer().J(j9aVar.getContext(), ((TL_stories.TL_storyViewPublicRepost) c9aVar.b).story, ecb.a(s8aVar));
            } else if (storyReaction instanceof TL_stories.TL_storyReaction) {
                gibVar.L(ProfileActivity.Q2(uh3.n(storyReaction.peer_id)));
            } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                ArrayList arrayList = new ArrayList();
                i9a i9aVar = j9aVar.F;
                int i2 = 0;
                int i3 = -1;
                if (i9aVar != null) {
                    int size = i9aVar.i.size();
                    while (i2 < j9aVar.F.i.size()) {
                        TL_stories.StoryReaction storyReaction2 = (TL_stories.StoryReaction) j9aVar.F.i.get(i2);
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
                    j9aVar.H = new rbb(j9aVar.w, arrayList);
                    j9aVar.I = i2;
                    i9a i9aVar2 = j9aVar.F;
                    gib createOverlayStoryViewer = eVar.createOverlayStoryViewer();
                    Context context = j9aVar.getContext();
                    rbb rbbVar = j9aVar.H;
                    ecb a = ecb.a(s8aVar);
                    a.e = new ik9(i9aVar2, (byte) 26);
                    createOverlayStoryViewer.G(context, i3, rbbVar, a);
                    return;
                }
                j9aVar.H = null;
                eVar.createOverlayStoryViewer().J(j9aVar.getContext(), ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, ecb.a(s8aVar));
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
                gibVar.L(new bw1(bundle));
            }
        }
    }

    private final void e(int i, View view) {
        k6c k6cVar = (k6c) this.b;
        EditText editText = k6cVar.w;
        long a = ((g6c) k6cVar.s.c.get(i)).a();
        bw1 bw1Var = ((ct1) this.c).a;
        if (bw1Var.c8()) {
            bw1Var.ya(a);
        } else {
            i7c i7cVar = bw1Var.g2;
            if (i7cVar != null) {
                i7cVar.k(a, false);
            }
        }
        boolean h = k6cVar.h();
        k6cVar.V = 0L;
        k6cVar.W = null;
        if (editText.length() > 0) {
            editText.setText("");
        } else if (h) {
            k6cVar.l(false);
            k6cVar.n();
        }
        editText.clearFocus();
        k6cVar.d();
    }

    private final void f(int i, View view) {
        y9c y9cVar = (y9c) this.b;
        rtb rtbVar = (rtb) this.c;
        bec G = y9cVar.a2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = y9cVar.T1;
                if (charSequence != null && !y9cVar.S1) {
                    ol.g(charSequence);
                }
            } else if (i2 == 2) {
                if (!xgc.h(y9cVar.a).p()) {
                    if (LaunchActivity.S() != null) {
                        new cq8(13, rtbVar, y9cVar.getContext()).show();
                        return;
                    }
                    return;
                }
                yac yacVar = yg7.s1(y9cVar.a).j4;
                yacVar.K(0L, !yacVar.A(0L));
                y9cVar.dismiss();
            }
        }
    }

    @Override
    public final void c(int r41, android.view.View r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l0.c(int, android.view.View):void");
    }
}
