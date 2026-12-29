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
public final class k0 implements qg9 {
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
        l97 l97Var = (l97) this.b;
        j97 j97Var = (j97) this.c;
        if (i != 0) {
            d97 adapter = l97Var.getAdapter();
            if (adapter.A0 != null && !adapter.l0) {
                return;
            }
            int i2 = i - 1;
            Object J = l97Var.getAdapter().J(i2);
            int i3 = l97Var.getAdapter().b0;
            int i4 = l97Var.getAdapter().c0;
            if (l97Var.getAdapter().J != null && i2 == 1) {
                bxb bxbVar = l97Var.getAdapter().p0;
                if (bxbVar == null && l97Var.getAdapter().K0 != null) {
                    bxbVar = l97Var.getAdapter().K0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(l97Var.getAdapter().J);
                if (bxbVar != null) {
                    str = "@" + qe2.K(bxbVar, false);
                } else {
                    str = "";
                }
                j97Var.x0(i3, i4, h50.k(sb, str, " "), false);
                return;
            } else if (l97Var.getAdapter().J != null && i2 == 0) {
                j97Var.x0(i3, i4, h50.k(new StringBuilder(), l97Var.getAdapter().J, " "), false);
                return;
            } else {
                if (J instanceof TLRPC.TL_document) {
                    if (view instanceof ncb) {
                        ((ncb) view).getSendAnimationData();
                    }
                    TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                    j97Var.g0(tL_document, dc7.V(tL_document), l97Var.getAdapter().L(i2));
                } else if (J instanceof bxb) {
                    String K = qe2.K((bxb) J, false);
                    if (K != null) {
                        j97Var.x0(i3, i4, zt6.o("@", K, " "), false);
                    }
                } else if (J instanceof k2d) {
                    k2d k2dVar = (k2d) J;
                    if (faf.p(k2dVar) != null) {
                        j97Var.x0(i3, i4, "@" + faf.p(k2dVar) + " ", false);
                    } else {
                        SpannableString spannableString = new SpannableString(sh4.q(faf.k(k2dVar, false), " "));
                        spannableString.setSpan(new c7f(String.valueOf(k2dVar.id), 3, null), 0, spannableString.length(), 33);
                        j97Var.x0(i3, i4, spannableString, false);
                    }
                } else if (J instanceof String) {
                    j97Var.x0(i3, i4, J + " ", false);
                } else if (J instanceof vz6) {
                    String str2 = ((vz6) J).a;
                    j97Var.H0(str2);
                    if (str2 != null) {
                        try {
                        } catch (Exception unused) {
                            j97Var.x0(i3, i4, str2, true);
                        }
                        if (str2.startsWith("animated_")) {
                            try {
                                fontMetricsInt = j97Var.S();
                            } catch (Exception e) {
                                ug4.g(e, false);
                                fontMetricsInt = null;
                            }
                            long parseLong = Long.parseLong(str2.substring(9));
                            TLRPC.Document e2 = cn.e(t9f.w0, parseLong);
                            SpannableString spannableString2 = new SpannableString(dc7.V(e2));
                            if (e2 != null) {
                                nnVar = new nn(e2, fontMetricsInt);
                            } else {
                                nnVar = new nn(parseLong, fontMetricsInt);
                            }
                            spannableString2.setSpan(nnVar, 0, spannableString2.length(), 33);
                            j97Var.x0(i3, i4, spannableString2, false);
                            l97Var.o(false);
                        }
                    }
                    j97Var.x0(i3, i4, str2, true);
                    l97Var.o(false);
                }
                if (J instanceof ntb) {
                    ntb ntbVar = (ntb) J;
                    if ((ntbVar.type.equals("photo") && (ntbVar.photo != null || ntbVar.content != null)) || ((ntbVar.type.equals("gif") && (ntbVar.document != null || ntbVar.content != null)) || (ntbVar.type.equals("video") && ntbVar.document != null))) {
                        ArrayList arrayList = new ArrayList(l97Var.getAdapter().V);
                        l97Var.U = arrayList;
                        PhotoViewer.s0().U1(null, l97Var.h, l97Var.a);
                        PhotoViewer.s0().p1(arrayList, l97Var.getAdapter().M(i2), 3, false, l97Var.V, null);
                        return;
                    }
                    j97Var.t0(ntbVar, true, 0);
                    return;
                }
                return;
            }
        }
        l97Var.getClass();
    }

    private final void b(int i, View view) {
        at8 at8Var = (at8) this.b;
        HashSet hashSet = at8Var.t1;
        vs8 vs8Var = at8Var.l1;
        if (nm.G1((Context) this.c)) {
            ArrayList arrayList = at8Var.y1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof pie) {
                    int S = vs8Var.S(i) - 1;
                    int Q = vs8Var.Q(i) - 1;
                    if (Q > 0 && S >= 0) {
                        zs8 zs8Var = (zs8) at8Var.v1.get(S);
                        if (Q == zs8Var.b() && !hashSet.contains(zs8Var)) {
                            if (zs8Var.e && zs8Var.f < zs8Var.b.size()) {
                                int min = Math.min(zs8Var.f + 50, zs8Var.b.size());
                                zs8Var.f = min;
                                if (min == zs8Var.b.size()) {
                                    zs8Var.e = false;
                                }
                                at8Var.z0(null);
                                vs8Var.X(true);
                                return;
                            }
                            hashSet.add(zs8Var);
                            ?? tLMethod = new TLMethod();
                            tLMethod.peer = at8Var.s1;
                            tLMethod.id = at8Var.q1.j1();
                            tLMethod.limit = 50;
                            tLMethod.option = zs8Var.d;
                            tLMethod.offset = zs8Var.c;
                            ConnectionsManager.getInstance(at8Var.a).sendRequest(tLMethod, new se7(at8Var, zs8Var, (byte) 11));
                        }
                    }
                } else if (view instanceof PollVotesAlert$UserCell) {
                    PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) view;
                    if (pollVotesAlert$UserCell.h != null || pollVotesAlert$UserCell.n != null) {
                        Bundle bundle = new Bundle();
                        k2d k2dVar = pollVotesAlert$UserCell.h;
                        if (k2dVar != null) {
                            bundle.putLong("user_id", k2dVar.id);
                        } else {
                            bundle.putLong("chat_id", pollVotesAlert$UserCell.n.id);
                        }
                        at8Var.dismiss();
                        e T = LaunchActivity.T();
                        if (T != null) {
                            ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                            if (T instanceof yv1) {
                                if (pollVotesAlert$UserCell.h != null) {
                                    k2d i3 = ((yv1) T).i();
                                    at8Var.k1.getChildAt(0);
                                    if (i3 != null && i3.id == pollVotesAlert$UserCell.h.id) {
                                        i2 = 1;
                                    }
                                    profileActivity.V3(i2);
                                } else {
                                    bxb bxbVar = ((yv1) T).e;
                                    if (bxbVar != null && bxbVar.id == pollVotesAlert$UserCell.n.id) {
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
        wda wdaVar = (wda) this.b;
        lmb lmbVar = (lmb) this.c;
        e eVar = lmbVar.f;
        sda sdaVar = wdaVar.x;
        fda fdaVar = wdaVar.r;
        if (i >= 0 && i < sdaVar.c.size()) {
            pda pdaVar = (pda) sdaVar.c.get(i);
            ruc rucVar = pdaVar.b;
            TL_stories.StoryReaction storyReaction = pdaVar.c;
            if (rucVar instanceof suc) {
                lmbVar.L(ProfileActivity.m3(rucVar.user_id));
            } else if (rucVar instanceof uuc) {
                eVar.createOverlayStoryViewer().J(wdaVar.getContext(), ((uuc) pdaVar.b).story, fgb.a(fdaVar));
            } else if (storyReaction instanceof TL_stories.TL_storyReaction) {
                lmbVar.L(ProfileActivity.m3(gj3.n(storyReaction.peer_id)));
            } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                ArrayList arrayList = new ArrayList();
                vda vdaVar = wdaVar.I;
                int i2 = 0;
                int i3 = -1;
                if (vdaVar != null) {
                    int size = vdaVar.i.size();
                    while (i2 < wdaVar.I.i.size()) {
                        TL_stories.StoryReaction storyReaction2 = (TL_stories.StoryReaction) wdaVar.I.i.get(i2);
                        if ((storyReaction2 instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction2).story) != null) {
                            storyItem.dialogId = gj3.n(tL_storyReactionPublicRepost.peer_id);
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
                    wdaVar.K = new rfb(wdaVar.w, arrayList);
                    wdaVar.L = i2;
                    vda vdaVar2 = wdaVar.I;
                    lmb createOverlayStoryViewer = eVar.createOverlayStoryViewer();
                    Context context = wdaVar.getContext();
                    rfb rfbVar = wdaVar.K;
                    fgb a = fgb.a(fdaVar);
                    a.e = new w6a(vdaVar2, (byte) 5);
                    createOverlayStoryViewer.G(context, i3, rfbVar, a);
                    return;
                }
                wdaVar.K = null;
                eVar.createOverlayStoryViewer().J(wdaVar.getContext(), ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, fgb.a(fdaVar));
            } else {
                if (!(storyReaction instanceof TL_stories.TL_storyReactionPublicForward)) {
                    if (rucVar instanceof tuc) {
                        message = rucVar.message;
                    } else {
                        return;
                    }
                } else {
                    message = storyReaction.message;
                }
                Bundle bundle = new Bundle();
                long n = gj3.n(message.peer_id);
                if (n >= 0) {
                    bundle.putLong("user_id", n);
                } else {
                    bundle.putLong("chat_id", -n);
                }
                bundle.putInt("message_id", message.id);
                lmbVar.L(new yv1(bundle));
            }
        }
    }

    private final void d(int i, View view) {
        rye ryeVar = (rye) this.b;
        EditText editText = ryeVar.w;
        long a = ((nye) ryeVar.s.c.get(i)).a();
        yv1 yv1Var = ((ht1) this.c).a;
        if (yv1Var.n8()) {
            yv1Var.Ja(a);
        } else {
            rze rzeVar = yv1Var.k2;
            if (rzeVar != null) {
                rzeVar.k(a, false);
            }
        }
        if (editText.length() > 0) {
            editText.setText("");
        }
        editText.clearFocus();
        ryeVar.d();
    }

    private final void e(int i, View view) {
        r2f r2fVar = (r2f) this.b;
        ule uleVar = (ule) this.c;
        v6f G = r2fVar.d2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = r2fVar.W1;
                if (charSequence != null && !r2fVar.V1) {
                    nm.g(charSequence);
                }
            } else if (i2 == 2) {
                if (!t9f.h(r2fVar.a).p()) {
                    if (LaunchActivity.T() != null) {
                        new dv8(13, uleVar, r2fVar.getContext()).show();
                        return;
                    }
                    return;
                }
                x3f x3fVar = mk7.w1(r2fVar.a).o4;
                x3fVar.U(0L, !x3fVar.F(0L));
                r2fVar.dismiss();
            }
        }
    }

    private final void g(int i, View view) {
        TLObject O0;
        String a0;
        String str;
        waf wafVar = (waf) this.c;
        v6f G = ((xaf) this.b).S1.G(i - 1);
        if (G != null && G.J(vaf.class) && !G.e) {
            boolean z = wafVar.p;
            String str2 = wafVar.d;
            int i2 = wafVar.b;
            if (!z) {
                Object obj = G.H;
                if (obj == null) {
                    if (!c.F(i2).R()) {
                        yaf.j(wafVar.o, "WALLET_UNAVAILABLE");
                        return;
                    } else if (!wafVar.p) {
                        wafVar.p = true;
                        ?? tLMethod = new TLMethod();
                        tLMethod.username = str2;
                        Pattern pattern = yaf.a;
                        ze zeVar = new ze(3, wafVar.f, wafVar.a);
                        zeVar.setOnCancelListener(new xu0(wafVar, ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new sua(wafVar, zeVar, (byte) 27), 1024), (byte) 10));
                        zeVar.r(300L);
                        return;
                    } else {
                        return;
                    }
                }
                TLObject tLObject = (TLObject) obj;
                mk7 w1 = mk7.w1(i2);
                long j = wafVar.j;
                int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                if (i3 == 0) {
                    O0 = null;
                } else if (i3 > 0) {
                    O0 = w1.b2(Long.valueOf(j));
                } else {
                    O0 = w1.O0(Long.valueOf(-j));
                }
                String i4 = h50.i("@", str2);
                if (O0 == null && !wafVar.e.is_assigned_to_my_wallet) {
                    str = fj6.M0(2131750430, null);
                    a0 = fj6.a0(null, null, 2131750431, i4, yaf.h(i2, tLObject));
                } else {
                    String M0 = fj6.M0(2131750399, null);
                    a0 = fj6.a0(null, null, 2131750400, i4, yaf.h(i2, O0), yaf.h(i2, tLObject));
                    str = M0;
                }
                yaf.b(wafVar, tLObject, str, a0, new jaf(wafVar, tLObject, (byte) 3));
            }
        }
    }

    @Override
    public final void f(int r43, android.view.View r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k0.f(int, android.view.View):void");
    }
}
