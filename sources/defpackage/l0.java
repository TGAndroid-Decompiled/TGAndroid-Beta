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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_fragment_assignUsername;
import org.telegram.tlgen.TLMethod_messages_getPollVotes;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;
public final class l0 implements ph9 {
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
        bn bnVar;
        String str;
        l97 l97Var = (l97) this.b;
        i97 i97Var = (i97) this.c;
        if (i != 0) {
            b97 adapter = l97Var.getAdapter();
            if (adapter.x0 != null && !adapter.i0) {
                return;
            }
            int i2 = i - 1;
            Object J = l97Var.getAdapter().J(i2);
            int i3 = l97Var.getAdapter().Y;
            int i4 = l97Var.getAdapter().Z;
            if (l97Var.getAdapter().G != null && i2 == 1) {
                TLRPC.Chat chat = l97Var.getAdapter().m0;
                if (chat == null && l97Var.getAdapter().H0 != null) {
                    chat = l97Var.getAdapter().H0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(l97Var.getAdapter().G);
                if (chat != null) {
                    str = "@" + bf2.K(chat, false);
                } else {
                    str = "";
                }
                i97Var.E(i3, i4, o40.l(sb, str, " "), false);
                return;
            } else if (l97Var.getAdapter().G != null && i2 == 0) {
                i97Var.E(i3, i4, o40.l(new StringBuilder(), l97Var.getAdapter().G, " "), false);
                return;
            } else {
                if (J instanceof TLRPC.TL_document) {
                    if (view instanceof oeb) {
                        ((oeb) view).getSendAnimationData();
                    }
                    TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                    i97Var.z(tL_document, fc7.V(tL_document), l97Var.getAdapter().L(i2));
                } else if (J instanceof TLRPC.Chat) {
                    String K = bf2.K((TLRPC.Chat) J, false);
                    if (K != null) {
                        i97Var.E(i3, i4, ho4.x("@", K, " "), false);
                    }
                } else if (J instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) J;
                    if (moc.p(user) != null) {
                        i97Var.E(i3, i4, "@" + moc.p(user) + " ", false);
                    } else {
                        SpannableString spannableString = new SpannableString(ho4.o(moc.k(user, false), " "));
                        spannableString.setSpan(new flc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                        i97Var.E(i3, i4, spannableString, false);
                    }
                } else if (J instanceof String) {
                    i97Var.E(i3, i4, J + " ", false);
                } else if (J instanceof qz6) {
                    String str2 = ((qz6) J).a;
                    i97Var.I(str2);
                    if (str2 != null) {
                        try {
                        } catch (Exception unused) {
                            i97Var.E(i3, i4, str2, true);
                        }
                        if (str2.startsWith("animated_")) {
                            try {
                                fontMetricsInt = i97Var.r();
                            } catch (Exception e) {
                                zf4.g(e, false);
                                fontMetricsInt = null;
                            }
                            long parseLong = Long.parseLong(str2.substring(9));
                            TLRPC.Document e2 = qm.e(znc.t0, parseLong);
                            SpannableString spannableString2 = new SpannableString(fc7.V(e2));
                            if (e2 != null) {
                                bnVar = new bn(e2, fontMetricsInt);
                            } else {
                                bnVar = new bn(parseLong, fontMetricsInt);
                            }
                            spannableString2.setSpan(bnVar, 0, spannableString2.length(), 33);
                            i97Var.E(i3, i4, spannableString2, false);
                            l97Var.o(false);
                        }
                    }
                    i97Var.E(i3, i4, str2, true);
                    l97Var.o(false);
                }
                if (J instanceof TLRPC.BotInlineResult) {
                    TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
                    if ((botInlineResult.type.equals("photo") && (botInlineResult.photo != null || botInlineResult.content != null)) || ((botInlineResult.type.equals("gif") && (botInlineResult.document != null || botInlineResult.content != null)) || (botInlineResult.type.equals("video") && botInlineResult.document != null))) {
                        ArrayList arrayList = new ArrayList(l97Var.getAdapter().S);
                        l97Var.R = arrayList;
                        PhotoViewer.s0().U1(null, l97Var.h, l97Var.a);
                        PhotoViewer.s0().p1(arrayList, l97Var.getAdapter().M(i2), 3, false, l97Var.S, null);
                        return;
                    }
                    i97Var.k(botInlineResult, true, 0);
                    return;
                }
                return;
            }
        }
        l97Var.getClass();
    }

    private final void b(int i, View view) {
        it8 it8Var = (it8) this.b;
        HashSet hashSet = it8Var.q1;
        et8 et8Var = it8Var.i1;
        if (bm.G1((Context) this.c)) {
            ArrayList arrayList = it8Var.v1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof gxb) {
                    int S = et8Var.S(i) - 1;
                    int Q = et8Var.Q(i) - 1;
                    if (Q > 0 && S >= 0) {
                        ht8 ht8Var = (ht8) it8Var.s1.get(S);
                        if (Q == ht8Var.b() && !hashSet.contains(ht8Var)) {
                            if (ht8Var.e && ht8Var.f < ht8Var.b.size()) {
                                int min = Math.min(ht8Var.f + 50, ht8Var.b.size());
                                ht8Var.f = min;
                                if (min == ht8Var.b.size()) {
                                    ht8Var.e = false;
                                }
                                it8Var.z0(null);
                                et8Var.X(true);
                                return;
                            }
                            hashSet.add(ht8Var);
                            TLMethod_messages_getPollVotes tLMethod_messages_getPollVotes = new TLMethod_messages_getPollVotes();
                            tLMethod_messages_getPollVotes.peer = it8Var.p1;
                            tLMethod_messages_getPollVotes.id = it8Var.n1.i1();
                            tLMethod_messages_getPollVotes.limit = 50;
                            tLMethod_messages_getPollVotes.option = ht8Var.d;
                            tLMethod_messages_getPollVotes.offset = ht8Var.c;
                            ConnectionsManager.getInstance(it8Var.a).sendRequest(tLMethod_messages_getPollVotes, new ze7(it8Var, ht8Var, (byte) 11));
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
                        it8Var.dismiss();
                        e T = LaunchActivity.T();
                        if (T != null) {
                            ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                            if (T instanceof zv1) {
                                if (pollVotesAlert$UserCell.h != null) {
                                    TLRPC.User i3 = ((zv1) T).i();
                                    it8Var.h1.getChildAt(0);
                                    if (i3 != null && i3.id == pollVotesAlert$UserCell.h.id) {
                                        i2 = 1;
                                    }
                                    profileActivity.L3(i2);
                                } else {
                                    TLRPC.Chat chat = ((zv1) T).e;
                                    if (chat != null && chat.id == pollVotesAlert$UserCell.n.id) {
                                        i2 = 1;
                                    }
                                    profileActivity.L3(i2);
                                }
                            }
                            T.presentFragment(profileActivity);
                        }
                    }
                }
            }
        }
    }

    private final void c(int i, View view) {
        TLRPC.Message message;
        int i2;
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        wea weaVar = (wea) this.b;
        qob qobVar = (qob) this.c;
        e eVar = qobVar.f;
        sea seaVar = weaVar.x;
        fea feaVar = weaVar.r;
        if (i >= 0 && i < seaVar.c.size()) {
            pea peaVar = (pea) seaVar.c.get(i);
            TL_stories.StoryView storyView = peaVar.b;
            TL_stories.StoryReaction storyReaction = peaVar.c;
            if (storyView instanceof TL_stories.TL_storyView) {
                qobVar.L(ProfileActivity.d3(storyView.user_id));
            } else if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                eVar.createOverlayStoryViewer().J(weaVar.getContext(), ((TL_stories.TL_storyViewPublicRepost) peaVar.b).story, gib.a(feaVar));
            } else if (storyReaction instanceof TL_stories.TL_storyReaction) {
                qobVar.L(ProfileActivity.d3(qi3.n(storyReaction.peer_id)));
            } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                ArrayList arrayList = new ArrayList();
                vea veaVar = weaVar.F;
                int i3 = -1;
                if (veaVar != null) {
                    i2 = veaVar.i.size();
                    for (int i4 = 0; i4 < weaVar.F.i.size(); i4++) {
                        TL_stories.StoryReaction storyReaction2 = (TL_stories.StoryReaction) weaVar.F.i.get(i4);
                        if ((storyReaction2 instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction2).story) != null) {
                            storyItem.dialogId = qi3.n(tL_storyReactionPublicRepost.peer_id);
                            if (storyReaction2 == storyReaction) {
                                i3 = arrayList.size();
                            }
                            arrayList.add(storyItem);
                        }
                    }
                } else {
                    i2 = 0;
                }
                if (i3 >= 0 && arrayList.size() > 1) {
                    weaVar.H = new thb(weaVar.w, arrayList);
                    weaVar.I = i2;
                    vea veaVar2 = weaVar.F;
                    qob createOverlayStoryViewer = eVar.createOverlayStoryViewer();
                    Context context = weaVar.getContext();
                    thb thbVar = weaVar.H;
                    gib a = gib.a(feaVar);
                    a.e = new eea(veaVar2, (byte) 0);
                    createOverlayStoryViewer.G(context, i3, thbVar, a);
                    return;
                }
                weaVar.H = null;
                eVar.createOverlayStoryViewer().J(weaVar.getContext(), ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, gib.a(feaVar));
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
                long n = qi3.n(message.peer_id);
                if (n >= 0) {
                    bundle.putLong("user_id", n);
                } else {
                    bundle.putLong("chat_id", -n);
                }
                bundle.putInt("message_id", message.id);
                qobVar.L(new zv1(bundle));
            }
        }
    }

    private final void d(int i, View view) {
        ldc ldcVar = (ldc) this.b;
        EditText editText = ldcVar.w;
        long a = ((hdc) ldcVar.s.c.get(i)).a();
        zv1 zv1Var = ((et1) this.c).a;
        if (zv1Var.b8()) {
            zv1Var.xa(a);
        } else {
            kec kecVar = zv1Var.h2;
            if (kecVar != null) {
                kecVar.k(a, false);
            }
        }
        if (editText.length() > 0) {
            editText.setText("");
        }
        editText.clearFocus();
        ldcVar.d();
    }

    private final void f(int i, View view) {
        ahc ahcVar = (ahc) this.b;
        k0c k0cVar = (k0c) this.c;
        ykc G = ahcVar.a2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = ahcVar.T1;
                if (charSequence != null && !ahcVar.S1) {
                    bm.g(charSequence);
                }
            } else if (i2 == 2) {
                if (!znc.h(ahcVar.a).p()) {
                    if (LaunchActivity.T() != null) {
                        new lv8(13, k0cVar, ahcVar.getContext()).show();
                        return;
                    }
                    return;
                }
                bic bicVar = pk7.u1(ahcVar.a).l4;
                bicVar.L(0L, !bicVar.B(0L));
                ahcVar.dismiss();
            }
        }
    }

    private final void g(int i, View view) {
        TLObject M0;
        String a0;
        String str;
        cpc cpcVar = (cpc) this.c;
        ykc G = ((dpc) this.b).P1.G(i - 1);
        if (G != null && G.J(bpc.class) && !G.e) {
            boolean z = cpcVar.p;
            String str2 = cpcVar.d;
            int i2 = cpcVar.b;
            if (!z) {
                Object obj = G.H;
                if (obj == null) {
                    if (!c.F(i2).R()) {
                        epc.j(cpcVar.o, "WALLET_UNAVAILABLE");
                        return;
                    } else if (!cpcVar.p) {
                        cpcVar.p = true;
                        TLMethod_fragment_assignUsername tLMethod_fragment_assignUsername = new TLMethod_fragment_assignUsername();
                        tLMethod_fragment_assignUsername.username = str2;
                        ConnectionsManager.getInstance(i2).sendRequest(tLMethod_fragment_assignUsername, new mca(cpcVar, (byte) 23), 1024);
                        return;
                    } else {
                        return;
                    }
                }
                TLObject tLObject = (TLObject) obj;
                pk7 u1 = pk7.u1(i2);
                long j = cpcVar.j;
                int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                if (i3 == 0) {
                    M0 = null;
                } else if (i3 > 0) {
                    M0 = u1.Z1(Long.valueOf(j));
                } else {
                    M0 = u1.M0(Long.valueOf(-j));
                }
                String j2 = o40.j("@", str2);
                if (M0 == null) {
                    str = wi6.M0(2131750463, null);
                    a0 = wi6.a0(null, null, 2131750464, j2, epc.h(i2, tLObject));
                } else {
                    String M02 = wi6.M0(2131750433, null);
                    a0 = wi6.a0(null, null, 2131750434, j2, epc.h(i2, M0), epc.h(i2, tLObject));
                    str = M02;
                }
                epc.b(cpcVar, tLObject, str, a0, new pfc(cpcVar, tLObject, (byte) 16));
            }
        }
    }

    @Override
    public final void e(int r43, android.view.View r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l0.e(int, android.view.View):void");
    }
}
