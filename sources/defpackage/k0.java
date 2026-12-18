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
public final class k0 implements pm9 {
    public final byte a;
    public final Object b;
    public final Object c;

    public k0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a(int i, View view) {
        Paint.FontMetricsInt fontMetricsInt;
        cn cnVar;
        String str;
        zd7 zd7Var = (zd7) this.b;
        wd7 wd7Var = (wd7) this.c;
        if (i != 0) {
            pd7 adapter = zd7Var.getAdapter();
            if (adapter.A0 != null && !adapter.l0) {
                return;
            }
            int i2 = i - 1;
            Object J = zd7Var.getAdapter().J(i2);
            int i3 = zd7Var.getAdapter().b0;
            int i4 = zd7Var.getAdapter().c0;
            if (zd7Var.getAdapter().J != null && i2 == 1) {
                TLRPC.Chat chat = zd7Var.getAdapter().p0;
                if (chat == null && zd7Var.getAdapter().K0 != null) {
                    chat = zd7Var.getAdapter().K0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(zd7Var.getAdapter().J);
                if (chat != null) {
                    str = "@" + dg2.K(chat, false);
                } else {
                    str = "";
                }
                wd7Var.W(i3, i4, y40.k(sb, str, " "), false);
                return;
            } else if (zd7Var.getAdapter().J != null && i2 == 0) {
                wd7Var.W(i3, i4, y40.k(new StringBuilder(), zd7Var.getAdapter().J, " "), false);
                return;
            } else {
                if (J instanceof TLRPC.TL_document) {
                    if (view instanceof mkb) {
                        ((mkb) view).getSendAnimationData();
                    }
                    TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                    wd7Var.Q(tL_document, ug7.U(tL_document), zd7Var.getAdapter().L(i2));
                } else if (J instanceof TLRPC.Chat) {
                    String K = dg2.K((TLRPC.Chat) J, false);
                    if (K != null) {
                        wd7Var.W(i3, i4, ny6.m("@", K, " "), false);
                    }
                } else if (J instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) J;
                    if (muc.p(user) != null) {
                        wd7Var.W(i3, i4, "@" + muc.p(user) + " ", false);
                    } else {
                        SpannableString spannableString = new SpannableString(nk4.q(muc.k(user, false), " "));
                        spannableString.setSpan(new grc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                        wd7Var.W(i3, i4, spannableString, false);
                    }
                } else if (J instanceof String) {
                    wd7Var.W(i3, i4, J + " ", false);
                } else if (J instanceof h47) {
                    String str2 = ((h47) J).a;
                    wd7Var.X(str2);
                    if (str2 != null) {
                        try {
                        } catch (Exception unused) {
                            wd7Var.W(i3, i4, str2, true);
                        }
                        if (str2.startsWith("animated_")) {
                            try {
                                fontMetricsInt = wd7Var.F();
                            } catch (Exception e) {
                                pj4.g(e, false);
                                fontMetricsInt = null;
                            }
                            long parseLong = Long.parseLong(str2.substring(9));
                            TLRPC.Document e2 = rm.e(ztc.w0, parseLong);
                            SpannableString spannableString2 = new SpannableString(ug7.U(e2));
                            if (e2 != null) {
                                cnVar = new cn(e2, fontMetricsInt);
                            } else {
                                cnVar = new cn(parseLong, fontMetricsInt);
                            }
                            spannableString2.setSpan(cnVar, 0, spannableString2.length(), 33);
                            wd7Var.W(i3, i4, spannableString2, false);
                            zd7Var.o(false);
                        }
                    }
                    wd7Var.W(i3, i4, str2, true);
                    zd7Var.o(false);
                }
                if (J instanceof TLRPC.BotInlineResult) {
                    TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
                    if ((botInlineResult.type.equals("photo") && (botInlineResult.photo != null || botInlineResult.content != null)) || ((botInlineResult.type.equals("gif") && (botInlineResult.document != null || botInlineResult.content != null)) || (botInlineResult.type.equals("video") && botInlineResult.document != null))) {
                        ArrayList arrayList = new ArrayList(zd7Var.getAdapter().V);
                        zd7Var.U = arrayList;
                        PhotoViewer.q0().T1(null, zd7Var.h, zd7Var.a);
                        PhotoViewer.q0().o1(arrayList, zd7Var.getAdapter().M(i2), 3, false, zd7Var.V, null);
                        return;
                    }
                    wd7Var.s(botInlineResult, true, 0);
                    return;
                }
                return;
            }
        }
        zd7Var.getClass();
    }

    private final void b(int i, View view) {
        jy8 jy8Var = (jy8) this.b;
        HashSet hashSet = jy8Var.t1;
        fy8 fy8Var = jy8Var.l1;
        if (cm.F1((Context) this.c)) {
            ArrayList arrayList = jy8Var.y1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof b3c) {
                    int S = fy8Var.S(i) - 1;
                    int Q = fy8Var.Q(i) - 1;
                    if (Q > 0 && S >= 0) {
                        iy8 iy8Var = (iy8) jy8Var.v1.get(S);
                        if (Q == iy8Var.b() && !hashSet.contains(iy8Var)) {
                            if (iy8Var.e && iy8Var.f < iy8Var.b.size()) {
                                int min = Math.min(iy8Var.f + 50, iy8Var.b.size());
                                iy8Var.f = min;
                                if (min == iy8Var.b.size()) {
                                    iy8Var.e = false;
                                }
                                jy8Var.x0(null);
                                fy8Var.X(true);
                                return;
                            }
                            hashSet.add(iy8Var);
                            TLRPC.TL_messages_getPollVotes tL_messages_getPollVotes = new TLRPC.TL_messages_getPollVotes();
                            tL_messages_getPollVotes.peer = jy8Var.s1;
                            tL_messages_getPollVotes.id = jy8Var.q1.f1();
                            tL_messages_getPollVotes.limit = 50;
                            int i3 = tL_messages_getPollVotes.flags;
                            tL_messages_getPollVotes.option = iy8Var.d;
                            tL_messages_getPollVotes.flags = i3 | 3;
                            tL_messages_getPollVotes.offset = iy8Var.c;
                            ConnectionsManager.getInstance(jy8Var.a).sendRequest(tL_messages_getPollVotes, new ym7(jy8Var, iy8Var, (byte) 9));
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
                        jy8Var.dismiss();
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                            if (S2 instanceof zw1) {
                                if (pollVotesAlert$UserCell.h != null) {
                                    TLRPC.User j = ((zw1) S2).j();
                                    jy8Var.k1.getChildAt(0);
                                    if (j != null && j.id == pollVotesAlert$UserCell.h.id) {
                                        i2 = 1;
                                    }
                                    profileActivity.Q3(i2);
                                } else {
                                    TLRPC.Chat chat = ((zw1) S2).e;
                                    if (chat != null && chat.id == pollVotesAlert$UserCell.n.id) {
                                        i2 = 1;
                                    }
                                    profileActivity.Q3(i2);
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
        uka ukaVar = (uka) this.b;
        kub kubVar = (kub) this.c;
        e eVar = kubVar.f;
        qka qkaVar = ukaVar.x;
        cka ckaVar = ukaVar.r;
        if (i >= 0 && i < qkaVar.c.size()) {
            nka nkaVar = (nka) qkaVar.c.get(i);
            TL_stories.StoryView storyView = nkaVar.b;
            TL_stories.StoryReaction storyReaction = nkaVar.c;
            if (storyView instanceof TL_stories.TL_storyView) {
                kubVar.L(ProfileActivity.i3(storyView.user_id));
            } else if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                eVar.createOverlayStoryViewer().J(ukaVar.getContext(), ((TL_stories.TL_storyViewPublicRepost) nkaVar.b).story, dob.a(ckaVar));
            } else if (storyReaction instanceof TL_stories.TL_storyReaction) {
                kubVar.L(ProfileActivity.i3(gl3.n(storyReaction.peer_id)));
            } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                ArrayList arrayList = new ArrayList();
                tka tkaVar = ukaVar.I;
                int i2 = 0;
                int i3 = -1;
                if (tkaVar != null) {
                    int size = tkaVar.i.size();
                    while (i2 < ukaVar.I.i.size()) {
                        TL_stories.StoryReaction storyReaction2 = (TL_stories.StoryReaction) ukaVar.I.i.get(i2);
                        if ((storyReaction2 instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction2).story) != null) {
                            storyItem.dialogId = gl3.n(tL_storyReactionPublicRepost.peer_id);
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
                    ukaVar.K = new qnb(ukaVar.w, arrayList);
                    ukaVar.L = i2;
                    tka tkaVar2 = ukaVar.I;
                    kub createOverlayStoryViewer = eVar.createOverlayStoryViewer();
                    Context context = ukaVar.getContext();
                    qnb qnbVar = ukaVar.K;
                    dob a = dob.a(ckaVar);
                    a.e = new dp9(tkaVar2, (byte) 29);
                    createOverlayStoryViewer.G(context, i3, qnbVar, a);
                    return;
                }
                ukaVar.K = null;
                eVar.createOverlayStoryViewer().J(ukaVar.getContext(), ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, dob.a(ckaVar));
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
                long n = gl3.n(message.peer_id);
                if (n >= 0) {
                    bundle.putLong("user_id", n);
                } else {
                    bundle.putLong("chat_id", -n);
                }
                bundle.putInt("message_id", message.id);
                kubVar.L(new zw1(bundle));
            }
        }
    }

    private final void e(int i, View view) {
        fjc fjcVar = (fjc) this.b;
        EditText editText = fjcVar.w;
        long a = ((bjc) fjcVar.s.c.get(i)).a();
        zw1 zw1Var = ((cu1) this.c).a;
        if (zw1Var.g8()) {
            zw1Var.Ca(a);
        } else {
            ekc ekcVar = zw1Var.j2;
            if (ekcVar != null) {
                ekcVar.k(a, false);
            }
        }
        if (editText.length() > 0) {
            editText.setText("");
        }
        editText.clearFocus();
        fjcVar.d();
    }

    private final void f(int i, View view) {
        bnc bncVar = (bnc) this.b;
        f6c f6cVar = (f6c) this.c;
        zqc G = bncVar.d2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = bncVar.W1;
                if (charSequence != null && !bncVar.V1) {
                    cm.g(charSequence);
                }
            } else if (i2 == 2) {
                if (!ztc.h(bncVar.a).p()) {
                    if (LaunchActivity.S() != null) {
                        new m09(13, f6cVar, bncVar.getContext()).show();
                        return;
                    }
                    return;
                }
                boc bocVar = ep7.s1(bncVar.a).o4;
                bocVar.L(0L, !bocVar.B(0L));
                bncVar.dismiss();
            }
        }
    }

    @Override
    public final void d(int r43, android.view.View r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k0.d(int, android.view.View):void");
    }
}
