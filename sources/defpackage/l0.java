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
public final class l0 implements eb9 {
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
        f57 f57Var = (f57) this.b;
        c57 c57Var = (c57) this.c;
        if (i != 0) {
            v47 adapter = f57Var.getAdapter();
            if (adapter.x0 != null && !adapter.i0) {
                return;
            }
            int i2 = i - 1;
            Object J = f57Var.getAdapter().J(i2);
            int i3 = f57Var.getAdapter().Y;
            int i4 = f57Var.getAdapter().Z;
            if (f57Var.getAdapter().G != null && i2 == 1) {
                TLRPC.Chat chat = f57Var.getAdapter().m0;
                if (chat == null && f57Var.getAdapter().H0 != null) {
                    chat = f57Var.getAdapter().H0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(f57Var.getAdapter().G);
                if (chat != null) {
                    str = "@" + ae2.K(chat, false);
                } else {
                    str = "";
                }
                c57Var.z0(i3, i4, m00.k(sb, str, " "), false);
                return;
            } else if (f57Var.getAdapter().G != null && i2 == 0) {
                c57Var.z0(i3, i4, m00.k(new StringBuilder(), f57Var.getAdapter().G, " "), false);
                return;
            } else {
                if (J instanceof TLRPC.TL_document) {
                    if (view instanceof r7b) {
                        ((r7b) view).getSendAnimationData();
                    }
                    TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                    c57Var.l0(tL_document, z77.U(tL_document), f57Var.getAdapter().L(i2));
                } else if (J instanceof TLRPC.Chat) {
                    String K = ae2.K((TLRPC.Chat) J, false);
                    if (K != null) {
                        c57Var.z0(i3, i4, rw6.o("@", K, " "), false);
                    }
                } else if (J instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) J;
                    if (lgc.p(user) != null) {
                        c57Var.z0(i3, i4, "@" + lgc.p(user) + " ", false);
                    } else {
                        SpannableString spannableString = new SpannableString(nf4.p(lgc.k(user, false), " "));
                        spannableString.setSpan(new jdc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                        c57Var.z0(i3, i4, spannableString, false);
                    }
                } else if (J instanceof String) {
                    c57Var.z0(i3, i4, J + " ", false);
                } else if (J instanceof jv6) {
                    String str2 = ((jv6) J).a;
                    c57Var.E0(str2);
                    if (str2 != null) {
                        try {
                        } catch (Exception unused) {
                            c57Var.z0(i3, i4, str2, true);
                        }
                        if (str2.startsWith("animated_")) {
                            try {
                                fontMetricsInt = c57Var.X();
                            } catch (Exception e) {
                                zd4.g(e, false);
                                fontMetricsInt = null;
                            }
                            long parseLong = Long.parseLong(str2.substring(9));
                            TLRPC.Document e2 = vl.e(yfc.t0, parseLong);
                            SpannableString spannableString2 = new SpannableString(z77.U(e2));
                            if (e2 != null) {
                                gmVar = new gm(e2, fontMetricsInt);
                            } else {
                                gmVar = new gm(parseLong, fontMetricsInt);
                            }
                            spannableString2.setSpan(gmVar, 0, spannableString2.length(), 33);
                            c57Var.z0(i3, i4, spannableString2, false);
                            f57Var.o(false);
                        }
                    }
                    c57Var.z0(i3, i4, str2, true);
                    f57Var.o(false);
                }
                if (J instanceof TLRPC.BotInlineResult) {
                    TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
                    if ((botInlineResult.type.equals("photo") && (botInlineResult.photo != null || botInlineResult.content != null)) || ((botInlineResult.type.equals("gif") && (botInlineResult.document != null || botInlineResult.content != null)) || (botInlineResult.type.equals("video") && botInlineResult.document != null))) {
                        ArrayList arrayList = new ArrayList(f57Var.getAdapter().S);
                        f57Var.R = arrayList;
                        PhotoViewer.r0().T1(null, f57Var.h, f57Var.a);
                        PhotoViewer.r0().o1(arrayList, f57Var.getAdapter().M(i2), 3, false, f57Var.S, null);
                        return;
                    }
                    c57Var.z(botInlineResult, true, 0);
                    return;
                }
                return;
            }
        }
        f57Var.getClass();
    }

    private final void b(int i, View view) {
        in8 in8Var = (in8) this.b;
        HashSet hashSet = in8Var.q1;
        en8 en8Var = in8Var.i1;
        if (gl.D1((Context) this.c)) {
            ArrayList arrayList = in8Var.v1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof spb) {
                    int S = en8Var.S(i) - 1;
                    int Q = en8Var.Q(i) - 1;
                    if (Q > 0 && S >= 0) {
                        hn8 hn8Var = (hn8) in8Var.s1.get(S);
                        if (Q == hn8Var.b() && !hashSet.contains(hn8Var)) {
                            if (hn8Var.e && hn8Var.f < hn8Var.b.size()) {
                                int min = Math.min(hn8Var.f + 50, hn8Var.b.size());
                                hn8Var.f = min;
                                if (min == hn8Var.b.size()) {
                                    hn8Var.e = false;
                                }
                                in8Var.y0(null);
                                en8Var.X(true);
                                return;
                            }
                            hashSet.add(hn8Var);
                            TLRPC.TL_messages_getPollVotes tL_messages_getPollVotes = new TLRPC.TL_messages_getPollVotes();
                            tL_messages_getPollVotes.peer = in8Var.p1;
                            tL_messages_getPollVotes.id = in8Var.n1.e1();
                            tL_messages_getPollVotes.limit = 50;
                            int i3 = tL_messages_getPollVotes.flags;
                            tL_messages_getPollVotes.option = hn8Var.d;
                            tL_messages_getPollVotes.flags = i3 | 3;
                            tL_messages_getPollVotes.offset = hn8Var.c;
                            ConnectionsManager.getInstance(in8Var.a).sendRequest(tL_messages_getPollVotes, new ap7(in8Var, hn8Var, (byte) 8));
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
                        in8Var.dismiss();
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                            if (S2 instanceof ov1) {
                                if (pollVotesAlert$UserCell.h != null) {
                                    TLRPC.User i4 = ((ov1) S2).i();
                                    in8Var.h1.getChildAt(0);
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
        r8a r8aVar = (r8a) this.b;
        khb khbVar = (khb) this.c;
        e eVar = khbVar.f;
        n8a n8aVar = r8aVar.x;
        a8a a8aVar = r8aVar.r;
        if (i >= 0 && i < n8aVar.c.size()) {
            k8a k8aVar = (k8a) n8aVar.c.get(i);
            TL_stories.StoryView storyView = k8aVar.b;
            TL_stories.StoryReaction storyReaction = k8aVar.c;
            if (storyView instanceof TL_stories.TL_storyView) {
                khbVar.L(ProfileActivity.P2(storyView.user_id));
            } else if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                eVar.createOverlayStoryViewer().J(r8aVar.getContext(), ((TL_stories.TL_storyViewPublicRepost) k8aVar.b).story, ibb.a(a8aVar));
            } else if (storyReaction instanceof TL_stories.TL_storyReaction) {
                khbVar.L(ProfileActivity.P2(bh3.n(storyReaction.peer_id)));
            } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                ArrayList arrayList = new ArrayList();
                q8a q8aVar = r8aVar.F;
                int i2 = 0;
                int i3 = -1;
                if (q8aVar != null) {
                    int size = q8aVar.i.size();
                    while (i2 < r8aVar.F.i.size()) {
                        TL_stories.StoryReaction storyReaction2 = (TL_stories.StoryReaction) r8aVar.F.i.get(i2);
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
                    r8aVar.H = new vab(r8aVar.w, arrayList);
                    r8aVar.I = i2;
                    q8a q8aVar2 = r8aVar.F;
                    khb createOverlayStoryViewer = eVar.createOverlayStoryViewer();
                    Context context = r8aVar.getContext();
                    vab vabVar = r8aVar.H;
                    ibb a = ibb.a(a8aVar);
                    a.e = new cg9(q8aVar2, (byte) 27);
                    createOverlayStoryViewer.G(context, i3, vabVar, a);
                    return;
                }
                r8aVar.H = null;
                eVar.createOverlayStoryViewer().J(r8aVar.getContext(), ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, ibb.a(a8aVar));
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
                khbVar.L(new ov1(bundle));
            }
        }
    }

    private final void e(int i, View view) {
        n5c n5cVar = (n5c) this.b;
        EditText editText = n5cVar.w;
        long a = ((j5c) n5cVar.s.c.get(i)).a();
        ov1 ov1Var = ((ps1) this.c).a;
        if (ov1Var.b8()) {
            ov1Var.xa(a);
        } else {
            l6c l6cVar = ov1Var.g2;
            if (l6cVar != null) {
                l6cVar.k(a, false);
            }
        }
        boolean h = n5cVar.h();
        n5cVar.V = 0L;
        n5cVar.W = null;
        if (editText.length() > 0) {
            editText.setText("");
        } else if (h) {
            n5cVar.l(false);
            n5cVar.n();
        }
        editText.clearFocus();
        n5cVar.d();
    }

    private final void f(int i, View view) {
        b9c b9cVar = (b9c) this.b;
        vsb vsbVar = (vsb) this.c;
        cdc G = b9cVar.a2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = b9cVar.T1;
                if (charSequence != null && !b9cVar.S1) {
                    gl.g(charSequence);
                }
            } else if (i2 == 2) {
                if (!yfc.h(b9cVar.a).p()) {
                    if (LaunchActivity.S() != null) {
                        new kp8(13, vsbVar, b9cVar.getContext()).show();
                        return;
                    }
                    return;
                }
                aac aacVar = fg7.s1(b9cVar.a).j4;
                aacVar.K(0L, !aacVar.A(0L));
                b9cVar.dismiss();
            }
        }
    }

    @Override
    public final void c(int r41, android.view.View r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l0.c(int, android.view.View):void");
    }
}
