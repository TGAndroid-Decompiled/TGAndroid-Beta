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
public final class l0 implements me9 {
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
        an anVar;
        String str;
        i77 i77Var = (i77) this.b;
        f77 f77Var = (f77) this.c;
        if (i != 0) {
            y67 adapter = i77Var.getAdapter();
            if (adapter.x0 != null && !adapter.i0) {
                return;
            }
            int i2 = i - 1;
            Object J = i77Var.getAdapter().J(i2);
            int i3 = i77Var.getAdapter().Y;
            int i4 = i77Var.getAdapter().Z;
            if (i77Var.getAdapter().G != null && i2 == 1) {
                TLRPC.Chat chat = i77Var.getAdapter().m0;
                if (chat == null && i77Var.getAdapter().H0 != null) {
                    chat = i77Var.getAdapter().H0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(i77Var.getAdapter().G);
                if (chat != null) {
                    str = "@" + ve2.K(chat, false);
                } else {
                    str = "";
                }
                f77Var.I0(i3, i4, j10.k(sb, str, " "), false);
                return;
            } else if (i77Var.getAdapter().G != null && i2 == 0) {
                f77Var.I0(i3, i4, j10.k(new StringBuilder(), i77Var.getAdapter().G, " "), false);
                return;
            } else {
                if (J instanceof TLRPC.TL_document) {
                    if (view instanceof bbb) {
                        ((bbb) view).getSendAnimationData();
                    }
                    TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                    f77Var.u0(tL_document, ca7.U(tL_document), i77Var.getAdapter().L(i2));
                } else if (J instanceof TLRPC.Chat) {
                    String K = ve2.K((TLRPC.Chat) J, false);
                    if (K != null) {
                        f77Var.I0(i3, i4, ah4.y("@", K, " "), false);
                    }
                } else if (J instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) J;
                    if (rjc.p(user) != null) {
                        f77Var.I0(i3, i4, "@" + rjc.p(user) + " ", false);
                    } else {
                        SpannableString spannableString = new SpannableString(ah4.o(rjc.k(user, false), " "));
                        spannableString.setSpan(new ngc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                        f77Var.I0(i3, i4, spannableString, false);
                    }
                } else if (J instanceof String) {
                    f77Var.I0(i3, i4, J + " ", false);
                } else if (J instanceof nx6) {
                    String str2 = ((nx6) J).a;
                    f77Var.M0(str2);
                    if (str2 != null) {
                        try {
                        } catch (Exception unused) {
                            f77Var.I0(i3, i4, str2, true);
                        }
                        if (str2.startsWith("animated_")) {
                            try {
                                fontMetricsInt = f77Var.f0();
                            } catch (Exception e) {
                                lf4.g(e, false);
                                fontMetricsInt = null;
                            }
                            long parseLong = Long.parseLong(str2.substring(9));
                            TLRPC.Document e2 = pm.e(djc.t0, parseLong);
                            SpannableString spannableString2 = new SpannableString(ca7.U(e2));
                            if (e2 != null) {
                                anVar = new an(e2, fontMetricsInt);
                            } else {
                                anVar = new an(parseLong, fontMetricsInt);
                            }
                            spannableString2.setSpan(anVar, 0, spannableString2.length(), 33);
                            f77Var.I0(i3, i4, spannableString2, false);
                            i77Var.o(false);
                        }
                    }
                    f77Var.I0(i3, i4, str2, true);
                    i77Var.o(false);
                }
                if (J instanceof TLRPC.BotInlineResult) {
                    TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
                    if ((botInlineResult.type.equals("photo") && (botInlineResult.photo != null || botInlineResult.content != null)) || ((botInlineResult.type.equals("gif") && (botInlineResult.document != null || botInlineResult.content != null)) || (botInlineResult.type.equals("video") && botInlineResult.document != null))) {
                        ArrayList arrayList = new ArrayList(i77Var.getAdapter().S);
                        i77Var.R = arrayList;
                        PhotoViewer.r0().T1(null, i77Var.h, i77Var.a);
                        PhotoViewer.r0().o1(arrayList, i77Var.getAdapter().M(i2), 3, false, i77Var.S, null);
                        return;
                    }
                    f77Var.E(botInlineResult, true, 0);
                    return;
                }
                return;
            }
        }
        i77Var.getClass();
    }

    private final void b(int i, View view) {
        mq8 mq8Var = (mq8) this.b;
        HashSet hashSet = mq8Var.q1;
        iq8 iq8Var = mq8Var.i1;
        if (am.F1((Context) this.c)) {
            ArrayList arrayList = mq8Var.v1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof btb) {
                    int S = iq8Var.S(i) - 1;
                    int Q = iq8Var.Q(i) - 1;
                    if (Q > 0 && S >= 0) {
                        lq8 lq8Var = (lq8) mq8Var.s1.get(S);
                        if (Q == lq8Var.b() && !hashSet.contains(lq8Var)) {
                            if (lq8Var.e && lq8Var.f < lq8Var.b.size()) {
                                int min = Math.min(lq8Var.f + 50, lq8Var.b.size());
                                lq8Var.f = min;
                                if (min == lq8Var.b.size()) {
                                    lq8Var.e = false;
                                }
                                mq8Var.y0(null);
                                iq8Var.X(true);
                                return;
                            }
                            hashSet.add(lq8Var);
                            TLRPC.TL_messages_getPollVotes tL_messages_getPollVotes = new TLRPC.TL_messages_getPollVotes();
                            tL_messages_getPollVotes.peer = mq8Var.p1;
                            tL_messages_getPollVotes.id = mq8Var.n1.f1();
                            tL_messages_getPollVotes.limit = 50;
                            int i3 = tL_messages_getPollVotes.flags;
                            tL_messages_getPollVotes.option = lq8Var.d;
                            tL_messages_getPollVotes.flags = i3 | 3;
                            tL_messages_getPollVotes.offset = lq8Var.c;
                            ConnectionsManager.getInstance(mq8Var.a).sendRequest(tL_messages_getPollVotes, new dr7(mq8Var, lq8Var, (byte) 8));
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
                        mq8Var.dismiss();
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                            if (S2 instanceof hw1) {
                                if (pollVotesAlert$UserCell.h != null) {
                                    TLRPC.User i4 = ((hw1) S2).i();
                                    mq8Var.h1.getChildAt(0);
                                    if (i4 != null && i4.id == pollVotesAlert$UserCell.h.id) {
                                        i2 = 1;
                                    }
                                    profileActivity.J3(i2);
                                } else {
                                    TLRPC.Chat chat = ((hw1) S2).e;
                                    if (chat != null && chat.id == pollVotesAlert$UserCell.n.id) {
                                        i2 = 1;
                                    }
                                    profileActivity.J3(i2);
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
        qba qbaVar = (qba) this.b;
        ukb ukbVar = (ukb) this.c;
        e eVar = ukbVar.f;
        mba mbaVar = qbaVar.x;
        zaa zaaVar = qbaVar.r;
        if (i >= 0 && i < mbaVar.c.size()) {
            jba jbaVar = (jba) mbaVar.c.get(i);
            TL_stories.StoryView storyView = jbaVar.b;
            TL_stories.StoryReaction storyReaction = jbaVar.c;
            if (storyView instanceof TL_stories.TL_storyView) {
                ukbVar.L(ProfileActivity.b3(storyView.user_id));
            } else if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                eVar.createOverlayStoryViewer().J(qbaVar.getContext(), ((TL_stories.TL_storyViewPublicRepost) jbaVar.b).story, ueb.a(zaaVar));
            } else if (storyReaction instanceof TL_stories.TL_storyReaction) {
                ukbVar.L(ProfileActivity.b3(fi3.n(storyReaction.peer_id)));
            } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                ArrayList arrayList = new ArrayList();
                pba pbaVar = qbaVar.F;
                int i2 = 0;
                int i3 = -1;
                if (pbaVar != null) {
                    int size = pbaVar.i.size();
                    while (i2 < qbaVar.F.i.size()) {
                        TL_stories.StoryReaction storyReaction2 = (TL_stories.StoryReaction) qbaVar.F.i.get(i2);
                        if ((storyReaction2 instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction2).story) != null) {
                            storyItem.dialogId = fi3.n(tL_storyReactionPublicRepost.peer_id);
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
                    qbaVar.H = new heb(qbaVar.w, arrayList);
                    qbaVar.I = i2;
                    pba pbaVar2 = qbaVar.F;
                    ukb createOverlayStoryViewer = eVar.createOverlayStoryViewer();
                    Context context = qbaVar.getContext();
                    heb hebVar = qbaVar.H;
                    ueb a = ueb.a(zaaVar);
                    a.e = new hj9(pbaVar2, (byte) 28);
                    createOverlayStoryViewer.G(context, i3, hebVar, a);
                    return;
                }
                qbaVar.H = null;
                eVar.createOverlayStoryViewer().J(qbaVar.getContext(), ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, ueb.a(zaaVar));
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
                long n = fi3.n(message.peer_id);
                if (n >= 0) {
                    bundle.putLong("user_id", n);
                } else {
                    bundle.putLong("chat_id", -n);
                }
                bundle.putInt("message_id", message.id);
                ukbVar.L(new hw1(bundle));
            }
        }
    }

    private final void e(int i, View view) {
        s8c s8cVar = (s8c) this.b;
        EditText editText = s8cVar.w;
        long a = ((o8c) s8cVar.s.c.get(i)).a();
        hw1 hw1Var = ((kt1) this.c).a;
        if (hw1Var.d8()) {
            hw1Var.za(a);
        } else {
            r9c r9cVar = hw1Var.g2;
            if (r9cVar != null) {
                r9cVar.k(a, false);
            }
        }
        boolean h = s8cVar.h();
        s8cVar.V = 0L;
        s8cVar.W = null;
        if (editText.length() > 0) {
            editText.setText("");
        } else if (h) {
            s8cVar.l(false);
            s8cVar.n();
        }
        editText.clearFocus();
        s8cVar.d();
    }

    private final void f(int i, View view) {
        hcc hccVar = (hcc) this.b;
        ewb ewbVar = (ewb) this.c;
        ggc G = hccVar.a2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = hccVar.T1;
                if (charSequence != null && !hccVar.S1) {
                    am.g(charSequence);
                }
            } else if (i2 == 2) {
                if (!djc.h(hccVar.a).p()) {
                    if (LaunchActivity.S() != null) {
                        new os8(13, ewbVar, hccVar.getContext()).show();
                        return;
                    }
                    return;
                }
                hdc hdcVar = li7.s1(hccVar.a).l4;
                hdcVar.L(0L, !hdcVar.B(0L));
                hccVar.dismiss();
            }
        }
    }

    @Override
    public final void d(int r43, android.view.View r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l0.d(int, android.view.View):void");
    }
}
