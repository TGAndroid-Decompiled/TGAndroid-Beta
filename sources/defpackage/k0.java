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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;
public final class k0 implements fb9 {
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
        pn pnVar;
        String str;
        l57 l57Var = (l57) this.b;
        j57 j57Var = (j57) this.c;
        if (i != 0) {
            d57 adapter = l57Var.getAdapter();
            if (adapter.A0 != null && !adapter.l0) {
                return;
            }
            int i2 = i - 1;
            Object J = l57Var.getAdapter().J(i2);
            int i3 = l57Var.getAdapter().b0;
            int i4 = l57Var.getAdapter().c0;
            if (l57Var.getAdapter().J != null && i2 == 1) {
                iqb iqbVar = l57Var.getAdapter().p0;
                if (iqbVar == null && l57Var.getAdapter().K0 != null) {
                    iqbVar = l57Var.getAdapter().K0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(l57Var.getAdapter().J);
                if (iqbVar != null) {
                    str = "@" + gd2.K(false, iqbVar);
                } else {
                    str = "";
                }
                j57Var.X(i3, i4, c50.k(sb, str, " "), false);
                return;
            } else if (l57Var.getAdapter().J != null && i2 == 0) {
                j57Var.X(i3, i4, c50.k(new StringBuilder(), l57Var.getAdapter().J, " "), false);
                return;
            } else {
                if (J instanceof TLRPC.TL_document) {
                    if (view instanceof m5b) {
                        ((m5b) view).getSendAnimationData();
                    }
                    TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                    j57Var.L(tL_document, z77.V(tL_document), l57Var.getAdapter().L(i2));
                } else if (J instanceof iqb) {
                    String K = gd2.K(false, (iqb) J);
                    if (K != null) {
                        j57Var.X(i3, i4, zo6.o("@", K, " "), false);
                    }
                } else if (J instanceof s8d) {
                    s8d s8dVar = (s8d) J;
                    if (iif.p(s8dVar) != null) {
                        j57Var.X(i3, i4, "@" + iif.p(s8dVar) + " ", false);
                    } else {
                        SpannableString spannableString = new SpannableString(of4.r(iif.k(s8dVar, false), " "));
                        spannableString.setSpan(new hff(String.valueOf(s8dVar.id), 3, null), 0, spannableString.length(), 33);
                        j57Var.X(i3, i4, spannableString, false);
                    }
                } else if (J instanceof String) {
                    j57Var.X(i3, i4, J + " ", false);
                } else if (J instanceof yv6) {
                    String str2 = ((yv6) J).a;
                    j57Var.c0(str2);
                    if (str2 != null) {
                        try {
                        } catch (Exception unused) {
                            j57Var.X(i3, i4, str2, true);
                        }
                        if (str2.startsWith("animated_")) {
                            try {
                                fontMetricsInt = j57Var.G();
                            } catch (Exception e) {
                                qe4.g(e, false);
                                fontMetricsInt = null;
                            }
                            long parseLong = Long.parseLong(str2.substring(9));
                            TLRPC.Document e2 = en.e(zhf.w0, parseLong);
                            SpannableString spannableString2 = new SpannableString(z77.V(e2));
                            if (e2 != null) {
                                pnVar = new pn(e2, fontMetricsInt);
                            } else {
                                pnVar = new pn(parseLong, fontMetricsInt);
                            }
                            spannableString2.setSpan(pnVar, 0, spannableString2.length(), 33);
                            j57Var.X(i3, i4, spannableString2, false);
                            l57Var.o(false);
                        }
                    }
                    j57Var.X(i3, i4, str2, true);
                    l57Var.o(false);
                }
                if (J instanceof pmb) {
                    pmb pmbVar = (pmb) J;
                    if ((pmbVar.type.equals("photo") && (pmbVar.photo != null || pmbVar.content != null)) || ((pmbVar.type.equals("gif") && (pmbVar.document != null || pmbVar.content != null)) || (pmbVar.type.equals("video") && pmbVar.document != null))) {
                        ArrayList arrayList = new ArrayList(l57Var.getAdapter().V);
                        l57Var.U = arrayList;
                        PhotoViewer.q0().U1(null, l57Var.h, l57Var.a);
                        PhotoViewer.q0().p1(arrayList, l57Var.getAdapter().M(i2), 3, false, l57Var.V, null);
                        return;
                    }
                    j57Var.S(pmbVar, true, 0);
                    return;
                }
                return;
            }
        }
        l57Var.getClass();
    }

    private final void b(int i, View view) {
        do8 do8Var = (do8) this.b;
        HashSet hashSet = do8Var.t1;
        zn8 zn8Var = do8Var.l1;
        if (pm.G1((Context) this.c)) {
            ArrayList arrayList = do8Var.y1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof rre) {
                    int S = zn8Var.S(i) - 1;
                    int Q = zn8Var.Q(i) - 1;
                    if (Q > 0 && S >= 0) {
                        co8 co8Var = (co8) do8Var.v1.get(S);
                        if (Q == co8Var.b() && !hashSet.contains(co8Var)) {
                            if (co8Var.e && co8Var.f < co8Var.b.size()) {
                                int min = Math.min(co8Var.f + 50, co8Var.b.size());
                                co8Var.f = min;
                                if (min == co8Var.b.size()) {
                                    co8Var.e = false;
                                }
                                do8Var.y0(null);
                                zn8Var.X(true);
                                return;
                            }
                            hashSet.add(co8Var);
                            ?? tLMethod = new TLMethod();
                            tLMethod.peer = do8Var.s1;
                            tLMethod.id = do8Var.q1.j1();
                            tLMethod.limit = 50;
                            tLMethod.option = co8Var.d;
                            tLMethod.offset = co8Var.c;
                            ConnectionsManager.getInstance(do8Var.a).sendRequest(tLMethod, new pa7(do8Var, co8Var, (byte) 11));
                        }
                    }
                } else if (view instanceof PollVotesAlert$UserCell) {
                    PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) view;
                    if (pollVotesAlert$UserCell.h != null || pollVotesAlert$UserCell.n != null) {
                        Bundle bundle = new Bundle();
                        s8d s8dVar = pollVotesAlert$UserCell.h;
                        if (s8dVar != null) {
                            bundle.putLong("user_id", s8dVar.id);
                        } else {
                            bundle.putLong("chat_id", pollVotesAlert$UserCell.n.id);
                        }
                        do8Var.dismiss();
                        e T = LaunchActivity.T();
                        if (T != null) {
                            ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                            if (T instanceof wu1) {
                                if (pollVotesAlert$UserCell.h != null) {
                                    s8d h = ((wu1) T).h();
                                    do8Var.k1.getChildAt(0);
                                    if (h != null && h.id == pollVotesAlert$UserCell.h.id) {
                                        i2 = 1;
                                    }
                                    profileActivity.V3(i2);
                                } else {
                                    iqb iqbVar = ((wu1) T).e;
                                    if (iqbVar != null && iqbVar.id == pollVotesAlert$UserCell.n.id) {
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
        fac facVar;
        r0d r0dVar;
        e0d e0dVar;
        u7a u7aVar = (u7a) this.b;
        efb efbVar = (efb) this.c;
        e eVar = efbVar.f;
        st stVar = u7aVar.x;
        f7a f7aVar = u7aVar.r;
        if (i >= 0 && i < ((ArrayList) stVar.d).size()) {
            o7a o7aVar = (o7a) ((ArrayList) stVar.d).get(i);
            s0d s0dVar = o7aVar.b;
            o0d o0dVar = o7aVar.c;
            if (s0dVar instanceof t0d) {
                efbVar.L(ProfileActivity.m3(s0dVar.user_id));
            } else if (s0dVar instanceof v0d) {
                eVar.createOverlayStoryViewer().J(u7aVar.getContext(), ((v0d) o7aVar.b).story, b9b.a(f7aVar));
            } else if (o0dVar instanceof p0d) {
                efbVar.L(ProfileActivity.m3(nth.n(o0dVar.peer_id)));
            } else if (o0dVar instanceof r0d) {
                ArrayList arrayList = new ArrayList();
                t7a t7aVar = u7aVar.I;
                int i2 = 0;
                int i3 = -1;
                if (t7aVar != null) {
                    int size = t7aVar.i.size();
                    while (i2 < u7aVar.I.i.size()) {
                        o0d o0dVar2 = (o0d) u7aVar.I.i.get(i2);
                        if ((o0dVar2 instanceof r0d) && (e0dVar = (r0dVar = (r0d) o0dVar2).story) != null) {
                            e0dVar.dialogId = nth.n(r0dVar.peer_id);
                            if (o0dVar2 == o0dVar) {
                                i3 = arrayList.size();
                            }
                            arrayList.add(e0dVar);
                        }
                        i2++;
                    }
                    i2 = size;
                }
                if (i3 >= 0 && arrayList.size() > 1) {
                    u7aVar.K = new n8b(u7aVar.w, arrayList);
                    u7aVar.L = i2;
                    t7a t7aVar2 = u7aVar.I;
                    efb createOverlayStoryViewer = eVar.createOverlayStoryViewer();
                    Context context = u7aVar.getContext();
                    n8b n8bVar = u7aVar.K;
                    b9b a = b9b.a(f7aVar);
                    a.e = new uv9(t7aVar2, (byte) 7);
                    createOverlayStoryViewer.G(context, i3, n8bVar, a);
                    return;
                }
                u7aVar.K = null;
                eVar.createOverlayStoryViewer().J(u7aVar.getContext(), ((r0d) o0dVar).story, b9b.a(f7aVar));
            } else {
                if (!(o0dVar instanceof q0d)) {
                    if (s0dVar instanceof u0d) {
                        facVar = s0dVar.message;
                    } else {
                        return;
                    }
                } else {
                    facVar = o0dVar.message;
                }
                Bundle bundle = new Bundle();
                long n = nth.n(facVar.peer_id);
                if (n >= 0) {
                    bundle.putLong("user_id", n);
                } else {
                    bundle.putLong("chat_id", -n);
                }
                bundle.putInt("message_id", facVar.id);
                efbVar.L(new wu1(bundle));
            }
        }
    }

    private final void d(int i, View view) {
        b7f b7fVar = (b7f) this.b;
        EditText editText = b7fVar.w;
        long a = ((x6f) ((ArrayList) b7fVar.s.d).get(i)).a();
        wu1 wu1Var = ((gr1) this.c).a;
        if (wu1Var.n8()) {
            wu1Var.Ja(a);
        } else {
            z7f z7fVar = wu1Var.k2;
            if (z7fVar != null) {
                z7fVar.k(a, false);
            }
        }
        if (editText.length() > 0) {
            editText.setText("");
        }
        editText.clearFocus();
        b7fVar.d();
    }

    private final void e(int i, View view) {
        zaf zafVar = (zaf) this.b;
        wue wueVar = (wue) this.c;
        aff G = zafVar.d2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = zafVar.W1;
                if (charSequence != null && !zafVar.V1) {
                    pm.g(charSequence);
                }
            } else if (i2 == 2) {
                if (!zhf.h(zafVar.a).p()) {
                    if (LaunchActivity.T() != null) {
                        new gq8(13, wueVar, zafVar.getContext()).show();
                        return;
                    }
                    return;
                }
                ecf ecfVar = gg7.w1(zafVar.a).o4;
                ecfVar.U(0L, !ecfVar.F(0L));
                zafVar.dismiss();
            }
        }
    }

    private final void g(int i, View view) {
        TLObject O0;
        String a0;
        String str;
        zif zifVar = (zif) this.c;
        aff G = ((ajf) this.b).S1.G(i - 1);
        if (G != null && G.J(yif.class) && !G.e) {
            boolean z = zifVar.p;
            String str2 = zifVar.d;
            int i2 = zifVar.b;
            if (!z) {
                Object obj = G.H;
                if (obj == null) {
                    if (!c.F(i2).R()) {
                        bjf.j(zifVar.o, "WALLET_UNAVAILABLE");
                        return;
                    } else if (!zifVar.p) {
                        zifVar.p = true;
                        ?? tLMethod = new TLMethod();
                        tLMethod.username = str2;
                        Pattern pattern = bjf.a;
                        bf bfVar = new bf(3, zifVar.f, zifVar.a);
                        bfVar.setOnCancelListener(new mu0(zifVar, ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new boa(zifVar, bfVar, (byte) 27), 1024), (byte) 10));
                        bfVar.r(300L);
                        return;
                    } else {
                        return;
                    }
                }
                TLObject tLObject = (TLObject) obj;
                gg7 w1 = gg7.w1(i2);
                long j = zifVar.j;
                int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                if (i3 == 0) {
                    O0 = null;
                } else if (i3 > 0) {
                    O0 = w1.b2(Long.valueOf(j));
                } else {
                    O0 = w1.O0(Long.valueOf(-j));
                }
                String i4 = c50.i("@", str2);
                if (O0 == null && !zifVar.e.is_assigned_to_my_wallet) {
                    str = rf6.M0(2131750430, null);
                    a0 = rf6.a0(null, null, 2131750431, i4, bjf.h(i2, tLObject));
                } else {
                    String M0 = rf6.M0(2131750399, null);
                    a0 = rf6.a0(null, null, 2131750400, i4, bjf.h(i2, O0), bjf.h(i2, tLObject));
                    str = M0;
                }
                bjf.b(zifVar, tLObject, str, a0, new nif(zifVar, tLObject, (byte) 3));
            }
        }
    }

    @Override
    public final void f(int r43, android.view.View r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k0.f(int, android.view.View):void");
    }
}
