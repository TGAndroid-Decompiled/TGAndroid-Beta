package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import android.widget.EditText;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.regex.Pattern;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;
public final class k0 implements ye9 {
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
        nn nnVar;
        String str;
        f87 f87Var = (f87) this.b;
        d87 d87Var = (d87) this.c;
        if (i != 0) {
            x77 adapter = f87Var.getAdapter();
            if (adapter.A0 != null && !adapter.l0) {
                return;
            }
            int i2 = i - 1;
            Object J = f87Var.getAdapter().J(i2);
            int i3 = f87Var.getAdapter().b0;
            int i4 = f87Var.getAdapter().c0;
            if (f87Var.getAdapter().J != null && i2 == 1) {
                tub tubVar = f87Var.getAdapter().p0;
                if (tubVar == null && f87Var.getAdapter().K0 != null) {
                    tubVar = f87Var.getAdapter().K0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(f87Var.getAdapter().J);
                if (tubVar != null) {
                    str = "@" + pe2.K(tubVar, false);
                } else {
                    str = "";
                }
                d87Var.w0(i3, i4, h50.k(sb, str, " "), false);
                return;
            } else if (f87Var.getAdapter().J != null && i2 == 0) {
                d87Var.w0(i3, i4, h50.k(new StringBuilder(), f87Var.getAdapter().J, " "), false);
                return;
            } else {
                if (J instanceof TLRPC.TL_document) {
                    if (view instanceof uab) {
                        ((uab) view).getSendAnimationData();
                    }
                    TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                    d87Var.f0(tL_document, xa7.V(tL_document), f87Var.getAdapter().L(i2));
                } else if (J instanceof tub) {
                    String K = pe2.K((tub) J, false);
                    if (K != null) {
                        d87Var.w0(i3, i4, ss6.o("@", K, " "), false);
                    }
                } else if (J instanceof qzc) {
                    qzc qzcVar = (qzc) J;
                    if (n6f.p(qzcVar) != null) {
                        d87Var.w0(i3, i4, "@" + n6f.p(qzcVar) + " ", false);
                    } else {
                        SpannableString spannableString = new SpannableString(rh4.q(n6f.k(qzcVar, false), " "));
                        spannableString.setSpan(new k3f(String.valueOf(qzcVar.id), 3, null), 0, spannableString.length(), 33);
                        d87Var.w0(i3, i4, spannableString, false);
                    }
                } else if (J instanceof String) {
                    d87Var.w0(i3, i4, J + " ", false);
                } else if (J instanceof oy6) {
                    String str2 = ((oy6) J).a;
                    d87Var.H0(str2);
                    if (str2 != null) {
                        try {
                        } catch (Exception unused) {
                            d87Var.w0(i3, i4, str2, true);
                        }
                        if (str2.startsWith("animated_")) {
                            try {
                                fontMetricsInt = d87Var.S();
                            } catch (Exception e) {
                                tg4.g(e, false);
                                fontMetricsInt = null;
                            }
                            long parseLong = Long.parseLong(str2.substring(9));
                            TLRPC.Document e2 = cn.e(b6f.w0, parseLong);
                            SpannableString spannableString2 = new SpannableString(xa7.V(e2));
                            if (e2 != null) {
                                nnVar = new nn(e2, fontMetricsInt);
                            } else {
                                nnVar = new nn(parseLong, fontMetricsInt);
                            }
                            spannableString2.setSpan(nnVar, 0, spannableString2.length(), 33);
                            d87Var.w0(i3, i4, spannableString2, false);
                            f87Var.o(false);
                        }
                    }
                    d87Var.w0(i3, i4, str2, true);
                    f87Var.o(false);
                }
                if (J instanceof frb) {
                    frb frbVar = (frb) J;
                    if ((frbVar.type.equals("photo") && (frbVar.photo != null || frbVar.content != null)) || ((frbVar.type.equals("gif") && (frbVar.document != null || frbVar.content != null)) || (frbVar.type.equals("video") && frbVar.document != null))) {
                        ArrayList arrayList = new ArrayList(f87Var.getAdapter().V);
                        f87Var.U = arrayList;
                        PhotoViewer.s0().U1(null, f87Var.h, f87Var.a);
                        PhotoViewer.s0().p1(arrayList, f87Var.getAdapter().M(i2), 3, false, f87Var.V, null);
                        return;
                    }
                    d87Var.r0(frbVar, true, 0);
                    return;
                }
                return;
            }
        }
        f87Var.getClass();
    }

    private final void b(int i, View view) {
        ir8 ir8Var = (ir8) this.b;
        HashSet hashSet = ir8Var.t1;
        dr8 dr8Var = ir8Var.l1;
        if (nm.G1((Context) this.c)) {
            ArrayList arrayList = ir8Var.y1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof tfe) {
                    int S = dr8Var.S(i) - 1;
                    int Q = dr8Var.Q(i) - 1;
                    if (Q > 0 && S >= 0) {
                        hr8 hr8Var = (hr8) ir8Var.v1.get(S);
                        if (Q == hr8Var.b() && !hashSet.contains(hr8Var)) {
                            if (hr8Var.e && hr8Var.f < hr8Var.b.size()) {
                                int min = Math.min(hr8Var.f + 50, hr8Var.b.size());
                                hr8Var.f = min;
                                if (min == hr8Var.b.size()) {
                                    hr8Var.e = false;
                                }
                                ir8Var.z0(null);
                                dr8Var.X(true);
                                return;
                            }
                            hashSet.add(hr8Var);
                            ?? tLMethod = new TLMethod();
                            tLMethod.peer = ir8Var.s1;
                            tLMethod.id = ir8Var.q1.j1();
                            tLMethod.limit = 50;
                            tLMethod.option = hr8Var.d;
                            tLMethod.offset = hr8Var.c;
                            ConnectionsManager.getInstance(ir8Var.a).sendRequest(tLMethod, new eh7(ir8Var, hr8Var, (byte) 10));
                        }
                    }
                } else if (view instanceof PollVotesAlert$UserCell) {
                    PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) view;
                    if (pollVotesAlert$UserCell.h != null || pollVotesAlert$UserCell.n != null) {
                        Bundle bundle = new Bundle();
                        qzc qzcVar = pollVotesAlert$UserCell.h;
                        if (qzcVar != null) {
                            bundle.putLong("user_id", qzcVar.id);
                        } else {
                            bundle.putLong("chat_id", pollVotesAlert$UserCell.n.id);
                        }
                        ir8Var.dismiss();
                        e T = LaunchActivity.T();
                        if (T != null) {
                            ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                            if (T instanceof yv1) {
                                if (pollVotesAlert$UserCell.h != null) {
                                    qzc i3 = ((yv1) T).i();
                                    ir8Var.k1.getChildAt(0);
                                    if (i3 != null && i3.id == pollVotesAlert$UserCell.h.id) {
                                        i2 = 1;
                                    }
                                    profileActivity.V3(i2);
                                } else {
                                    tub tubVar = ((yv1) T).e;
                                    if (tubVar != null && tubVar.id == pollVotesAlert$UserCell.n.id) {
                                        i2 = 1;
                                    }
                                    profileActivity.V3(i2);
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
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        cca ccaVar = (cca) this.b;
        qkb qkbVar = (qkb) this.c;
        e eVar = qkbVar.f;
        yba ybaVar = ccaVar.x;
        lba lbaVar = ccaVar.r;
        if (i >= 0 && i < ybaVar.c.size()) {
            vba vbaVar = (vba) ybaVar.c.get(i);
            zrc zrcVar = vbaVar.b;
            TL_stories.StoryReaction storyReaction = vbaVar.c;
            if (zrcVar instanceof asc) {
                qkbVar.L(ProfileActivity.m3(zrcVar.user_id));
            } else if (zrcVar instanceof csc) {
                eVar.createOverlayStoryViewer().J(ccaVar.getContext(), ((csc) vbaVar.b).story, leb.a(lbaVar));
            } else if (storyReaction instanceof TL_stories.TL_storyReaction) {
                qkbVar.L(ProfileActivity.m3(fj3.n(storyReaction.peer_id)));
            } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                ArrayList arrayList = new ArrayList();
                bca bcaVar = ccaVar.I;
                int i2 = 0;
                int i3 = -1;
                if (bcaVar != null) {
                    int size = bcaVar.i.size();
                    while (i2 < ccaVar.I.i.size()) {
                        TL_stories.StoryReaction storyReaction2 = (TL_stories.StoryReaction) ccaVar.I.i.get(i2);
                        if ((storyReaction2 instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction2).story) != null) {
                            storyItem.dialogId = fj3.n(tL_storyReactionPublicRepost.peer_id);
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
                    ccaVar.K = new ydb(ccaVar.w, arrayList);
                    ccaVar.L = i2;
                    bca bcaVar2 = ccaVar.I;
                    qkb createOverlayStoryViewer = eVar.createOverlayStoryViewer();
                    Context context = ccaVar.getContext();
                    ydb ydbVar = ccaVar.K;
                    leb a = leb.a(lbaVar);
                    a.e = new saa(bcaVar2, (byte) 1);
                    createOverlayStoryViewer.G(context, i3, ydbVar, a);
                    return;
                }
                ccaVar.K = null;
                eVar.createOverlayStoryViewer().J(ccaVar.getContext(), ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, leb.a(lbaVar));
            } else {
                if (!(storyReaction instanceof TL_stories.TL_storyReactionPublicForward)) {
                    if (zrcVar instanceof bsc) {
                        message = zrcVar.message;
                    } else {
                        return;
                    }
                } else {
                    message = storyReaction.message;
                }
                Bundle bundle = new Bundle();
                long n = fj3.n(message.peer_id);
                if (n >= 0) {
                    bundle.putLong("user_id", n);
                } else {
                    bundle.putLong("chat_id", -n);
                }
                bundle.putInt("message_id", message.id);
                qkbVar.L(new yv1(bundle));
            }
        }
    }

    private final void d(int i, View view) {
        nve nveVar = (nve) this.b;
        EditText editText = nveVar.w;
        long a = ((jve) nveVar.s.c.get(i)).a();
        yv1 yv1Var = ((ft1) this.c).a;
        if (yv1Var.n8()) {
            yv1Var.Ja(a);
        } else {
            nwe nweVar = yv1Var.k2;
            if (nweVar != null) {
                nweVar.k(a, false);
            }
        }
        if (editText.length() > 0) {
            editText.setText("");
        }
        editText.clearFocus();
        nveVar.d();
    }

    private final void e(int i, View view) {
        ize izeVar = (ize) this.b;
        wie wieVar = (wie) this.c;
        d3f G = izeVar.d2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = izeVar.W1;
                if (charSequence != null && !izeVar.V1) {
                    nm.g(charSequence);
                }
            } else if (i2 == 2) {
                if (!b6f.h(izeVar.a).p()) {
                    if (LaunchActivity.T() != null) {
                        new lt8(13, wieVar, izeVar.getContext()).show();
                        return;
                    }
                    return;
                }
                i0f i0fVar = gj7.w1(izeVar.a).o4;
                i0fVar.M(0L, !i0fVar.C(0L));
                izeVar.dismiss();
            }
        }
    }

    private final void g(int i, View view) {
        TLObject O0;
        String a0;
        String str;
        d7f d7fVar = (d7f) this.c;
        d3f G = ((e7f) this.b).S1.G(i - 1);
        if (G != null && G.J(c7f.class) && !G.e) {
            boolean z = d7fVar.p;
            String str2 = d7fVar.d;
            int i2 = d7fVar.b;
            if (!z) {
                Object obj = G.H;
                if (obj == null) {
                    if (!c.F(i2).R()) {
                        f7f.j(d7fVar.o, "WALLET_UNAVAILABLE");
                        return;
                    } else if (!d7fVar.p) {
                        d7fVar.p = true;
                        ?? tLMethod = new TLMethod();
                        tLMethod.username = str2;
                        Pattern pattern = f7f.a;
                        ze zeVar = new ze(3, d7fVar.f, d7fVar.a);
                        zeVar.setOnCancelListener(new xu0(d7fVar, ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new ata(d7fVar, zeVar, (byte) 26), 1024), (byte) 10));
                        zeVar.r(300L);
                        return;
                    } else {
                        return;
                    }
                }
                TLObject tLObject = (TLObject) obj;
                gj7 w1 = gj7.w1(i2);
                long j = d7fVar.j;
                int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                if (i3 == 0) {
                    O0 = null;
                } else if (i3 > 0) {
                    O0 = w1.b2(Long.valueOf(j));
                } else {
                    O0 = w1.O0(Long.valueOf(-j));
                }
                String i4 = h50.i("@", str2);
                if (O0 == null && !d7fVar.e.is_assigned_to_my_wallet) {
                    str = ki6.M0(2131750430, null);
                    a0 = ki6.a0(null, null, 2131750431, i4, f7f.h(i2, tLObject));
                } else {
                    String M0 = ki6.M0(2131750399, null);
                    a0 = ki6.a0(null, null, 2131750400, i4, f7f.h(i2, O0), f7f.h(i2, tLObject));
                    str = M0;
                }
                f7f.b(d7fVar, tLObject, str, a0, new joe(d7fVar, tLObject, (byte) 27));
            }
        }
    }

    @Override
    public final void f(int r44, android.view.View r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k0.f(int, android.view.View):void");
    }
}
