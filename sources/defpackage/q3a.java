package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class q3a extends t99 {
    public int c;
    public int d;
    public int h;
    public final g4a s;
    public int e = -1;
    public int f = -1;
    public int n = 1;
    public final ArrayList r = new ArrayList();

    public q3a(g4a g4aVar) {
        this.s = g4aVar;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        if (i != 3 && i != 4) {
            return false;
        }
        return true;
    }

    public final void E(boolean z) {
        g4a g4aVar = this.s;
        int i = g4aVar.a0;
        ArrayList arrayList = this.r;
        new ArrayList(arrayList);
        this.h = -1;
        this.c = -1;
        boolean z2 = false;
        this.n = 0;
        arrayList.clear();
        ArrayList arrayList2 = g4aVar.C1;
        if (arrayList2 != null) {
            if (i == 4 && !arrayList2.isEmpty()) {
                int i2 = this.n;
                this.n = i2 + 1;
                this.e = i2;
                arrayList.add(1);
            }
            this.d = this.n;
            for (int i3 = 0; i3 < g4aVar.C1.size(); i3++) {
                this.n++;
                arrayList.add(Integer.valueOf(Objects.hash(-4342, g4aVar.C1.get(i3))));
            }
        }
        if (i == 14) {
            ArrayList arrayList3 = g4aVar.D1;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                int i4 = this.n;
                this.n = i4 + 1;
                this.f = i4;
                arrayList.add(2);
                this.c = this.n;
                for (int i5 = 0; i5 < g4aVar.D1.size(); i5++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, g4aVar.D1.get(i5))));
                }
            }
        } else {
            ArrayList arrayList4 = g4aVar.E1;
            if (arrayList4 != null) {
                if (i == 4 && !arrayList4.isEmpty()) {
                    int i6 = this.n;
                    this.n = i6 + 1;
                    this.f = i6;
                    arrayList.add(2);
                }
                this.c = this.n;
                for (int i7 = 0; i7 < g4aVar.E1.size(); i7++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, g4aVar.E1.get(i7))));
                }
            }
        }
        ArrayList arrayList5 = g4aVar.F1;
        if (arrayList5 != null) {
            int i8 = this.n;
            this.h = i8;
            this.n = arrayList5.size() + i8;
        }
        f();
        if (g4aVar.A1 && this.n == 0) {
            z2 = true;
        }
        if (g4aVar.I1 != z2) {
            g4aVar.I1 = z2;
            ValueAnimator valueAnimator = g4aVar.J1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            g4aVar.J1 = ofFloat;
            ofFloat.addUpdateListener(new m2a(g4aVar, z2, (byte) 1));
            g4aVar.J1.addListener(new z2a(g4aVar, z2, (byte) 1));
            g4aVar.J1.setInterpolator(r53.h);
            g4aVar.J1.setDuration(100L);
            g4aVar.J1.start();
            if (z2) {
                g4a.D(g4aVar.W, g4aVar.m0);
            }
        }
    }

    @Override
    public final int b() {
        return this.n;
    }

    @Override
    public final int d(int i) {
        int i2;
        g4a g4aVar = this.s;
        int i3 = g4aVar.a0;
        if (i != this.e && i != this.f) {
            if (i3 == 14) {
                ArrayList arrayList = g4aVar.D1;
                if (arrayList != null && i >= (i2 = this.c) && i - i2 < arrayList.size()) {
                    return 4;
                }
            } else {
                int i4 = this.c;
                if (i > i4 && (i - i4) - 1 < g4aVar.E1.size()) {
                    return 5;
                }
            }
            ArrayList arrayList2 = g4aVar.C1;
            if (arrayList2 != null) {
                int i5 = this.d;
                if (i <= i5 || (i - i5) - 1 >= arrayList2.size() || (i3 != 13 && ((l79) g4aVar.C1.get((i - this.d) - 1)).g == 0)) {
                    int i6 = i - this.h;
                    if (i6 >= 0 && i6 < g4aVar.F1.size()) {
                        if (!(g4aVar.F1.get(i - this.h) instanceof d4a)) {
                            return 3;
                        }
                        return 6;
                    }
                    return 4;
                }
                return 3;
            }
            return 3;
        }
        return 6;
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        TLRPC.Document document;
        Long l;
        int i2;
        boolean contains;
        int cacheType;
        int i3;
        l79 l79Var;
        int cacheType2;
        int i4;
        int indexOf;
        g4a g4aVar = this.s;
        HashSet hashSet = g4aVar.L;
        int i5 = g4aVar.a0;
        int i6 = g4aVar.W;
        t2a t2aVar = g4aVar.j0;
        int i7 = xa9Var.f;
        View view = xa9Var.a;
        if (i7 == 6) {
            l3a l3aVar = (l3a) view;
            ArrayList arrayList = g4aVar.F1;
            if (arrayList != null && (i4 = i - this.h) >= 0 && i4 < arrayList.size()) {
                TLRPC.Document document2 = (TLRPC.Document) g4aVar.F1.get(i - this.h);
                if (document2 instanceof d4a) {
                    CharSequence charSequence = ((d4a) document2).a;
                    String str = g4aVar.B1;
                    l3aVar.getClass();
                    if (charSequence != null && str != null && (indexOf = charSequence.toString().toLowerCase().indexOf(str.toLowerCase())) >= 0) {
                        SpannableString spannableString = new SpannableString(charSequence);
                        spannableString.setSpan(new ForegroundColorSpan(brb.v0(brb.Mf, l3aVar.f.a1)), indexOf, str.length() + indexOf, 33);
                        charSequence = spannableString;
                    }
                    l3aVar.a.setText(charSequence);
                    l3aVar.b(false);
                }
            } else if (i == this.e) {
                l3aVar.a(nd6.M0(2131751129, null), false);
            } else if (i5 == 14) {
                l3aVar.a(nd6.M0(2131744501, null), false);
            } else {
                l3aVar.a(nd6.M0(2131754751, null), false);
            }
            l3aVar.c.setVisibility(8);
        } else if (i7 == 5) {
            TLRPC.Document document3 = (TLRPC.Document) g4aVar.E1.get((i - this.c) - 1);
            p3a p3aVar = (p3a) view;
            p3aVar.a(t2aVar);
            p3aVar.h.Z(ep5.b(document3), "100_100_firstframe", null, null, sq3.f(document3, brb.m6, 0.2f, null), 0L, "tgs", document3, 0);
            p3aVar.R = true;
            p3aVar.d = document3;
            p3aVar.e = null;
        } else if (i7 == 4) {
            p3a p3aVar2 = (p3a) view;
            p3aVar2.c = i;
            ImageReceiver imageReceiver = p3aVar2.n;
            ArrayList arrayList2 = g4aVar.C1;
            if (arrayList2 != null && i >= 0 && i < arrayList2.size()) {
                l79Var = (l79) g4aVar.C1.get(i);
            } else {
                ArrayList arrayList3 = g4aVar.D1;
                if (arrayList3 != null && i >= (i3 = this.c) && i - i3 < arrayList3.size()) {
                    l79Var = (l79) g4aVar.D1.get(i - this.c);
                } else {
                    return;
                }
            }
            if (p3aVar2.h == null) {
                ImageReceiver imageReceiver2 = new ImageReceiver(p3aVar2);
                p3aVar2.h = imageReceiver2;
                imageReceiver2.m0(7);
                p3aVar2.h.I();
            }
            p3aVar2.h.p0(t2aVar);
            p3aVar2.y = l79Var;
            p3aVar2.E = false;
            p3aVar2.d(g4aVar.K.contains(l79Var), false);
            p3aVar2.b = false;
            p3aVar2.invalidate();
            if (i5 == 13) {
                p3aVar2.setDrawable(uw3.g(l79Var.f));
            } else if (!l79Var.b && l79Var.f != null) {
                p3aVar2.s = true;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) iu6.d0(i6).r.get(l79Var.f);
                if (tL_availableReaction != null) {
                    gjb f = sq3.f(tL_availableReaction.activate_animation, brb.m6, 0.2f, null);
                    boolean e = ga6.e(8200);
                    ImageReceiver imageReceiver3 = p3aVar2.h;
                    TLRPC.Document document4 = tL_availableReaction.select_animation;
                    if (!e) {
                        imageReceiver3.Z(ep5.b(document4), "60_60_firstframe", null, null, f, 0L, "tgs", l79Var, 0);
                    } else {
                        l79 l79Var2 = l79Var;
                        imageReceiver3.Y(ep5.b(document4), "60_60_pcache", ep5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", l79Var2, 0);
                        l79Var = l79Var2;
                    }
                    iu6.d0(i6);
                    iu6.o1(imageReceiver, ep5.b(tL_availableReaction.around_animation), h79.a());
                } else {
                    p3aVar2.h.f();
                    imageReceiver.f();
                }
                p3aVar2.e = null;
                p3aVar2.d = null;
                p3aVar2.setDrawable(null);
                o3a o3aVar = p3aVar2.K;
                if (o3aVar != null) {
                    o3aVar.setVisibility(8);
                    p3aVar2.K.setImageReceiver(null);
                }
                if (tL_availableReaction == null && l79Var.b) {
                    p3aVar2.setDrawable(uw3.g(l79Var.f));
                }
            } else {
                p3aVar2.s = false;
                p3aVar2.e = new hn(l79Var.g, (Paint.FontMetricsInt) null);
                p3aVar2.d = null;
                p3aVar2.h.f();
                imageReceiver.f();
                wm wmVar = (wm) t2aVar.l3.get(p3aVar2.e.getDocumentId());
                if (wmVar == null) {
                    cacheType2 = g4aVar.getCacheType();
                    wmVar = wm.m(i6, p3aVar2.e.getDocumentId(), null, cacheType2);
                    t2aVar.l3.put(p3aVar2.e.getDocumentId(), wmVar);
                }
                p3aVar2.setDrawable(wmVar);
            }
            if (!aec.h(i6).p() && i5 == 14 && l79Var.b && l79Var.d) {
                p3aVar2.b();
                p3aVar2.K.setVisibility(0);
                p3aVar2.setEmojicon(null);
                return;
            }
            if (l79Var.e) {
                p3aVar2.setEmojicon(l79Var.f);
            } else {
                p3aVar2.setEmojicon(null);
            }
            o3a o3aVar2 = p3aVar2.K;
            if (o3aVar2 != null) {
                o3aVar2.setVisibility(4);
            }
        } else if (i7 == 3) {
            p3a p3aVar3 = (p3a) view;
            p3aVar3.a = false;
            p3aVar3.c = i;
            p3aVar3.setPadding(hm.L(1.0f), hm.L(1.0f), hm.L(1.0f), hm.L(1.0f));
            p3aVar3.setDrawable(null);
            ArrayList arrayList4 = g4aVar.C1;
            if (arrayList4 != null && i >= 0 && i < arrayList4.size()) {
                l79 l79Var3 = (l79) g4aVar.C1.get(i);
                p3aVar3.y = l79Var3;
                long j = l79Var3.g;
                if (j == 0) {
                    boolean contains2 = g4aVar.K.contains(l79Var3);
                    p3aVar3.E = true;
                    p3aVar3.setDrawable(uw3.g(l79Var3.f));
                    p3aVar3.d(contains2, false);
                    return;
                }
                l = Long.valueOf(j);
                if (i5 == 14 && !aec.h(i6).p() && l79Var3.b && l79Var3.d) {
                    p3aVar3.b();
                    p3aVar3.K.setVisibility(0);
                } else {
                    o3a o3aVar3 = p3aVar3.K;
                    if (o3aVar3 != null) {
                        o3aVar3.setVisibility(4);
                    }
                }
                document = null;
            } else {
                ArrayList arrayList5 = g4aVar.F1;
                if (arrayList5 != null && (i2 = i - this.h) >= 0 && i2 < arrayList5.size()) {
                    document = (TLRPC.Document) g4aVar.F1.get(i - this.h);
                    if (!(document instanceof d4a)) {
                        l = null;
                    }
                }
                document = null;
                l = null;
            }
            if (l == null && document == null) {
                contains = false;
            } else {
                if (document != null) {
                    p3aVar3.e = new hn(document, (Paint.FontMetricsInt) null);
                    p3aVar3.d = document;
                    contains = hashSet.contains(Long.valueOf(document.id));
                } else {
                    hn hnVar = new hn(l.longValue(), (Paint.FontMetricsInt) null);
                    p3aVar3.e = hnVar;
                    p3aVar3.d = hnVar.document;
                    contains = hashSet.contains(l);
                }
                wm wmVar2 = (wm) t2aVar.l3.get(p3aVar3.e.getDocumentId());
                if (wmVar2 == null) {
                    cacheType = g4aVar.getCacheType();
                    wmVar2 = wm.m(i6, p3aVar3.e.getDocumentId(), null, cacheType);
                    t2aVar.l3.put(p3aVar3.e.getDocumentId(), wmVar2);
                }
                p3aVar3.setDrawable(wmVar2);
            }
            p3aVar3.d(contains, false);
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        View p3aVar;
        boolean z;
        g4a g4aVar = this.s;
        if (i == 6) {
            Context context = g4aVar.getContext();
            if (g4aVar.a0 == 6) {
                z = true;
            } else {
                z = false;
            }
            p3aVar = new l3a(g4aVar, context, z);
        } else if (i == 7) {
            p3aVar = new w72(g4aVar.getContext(), (byte) 25);
            p3aVar.setTag("searchbox");
        } else {
            p3aVar = new p3a(g4aVar, g4aVar.getContext());
        }
        if (g4aVar.g()) {
            p3aVar.setScaleX(0.0f);
            p3aVar.setScaleY(0.0f);
        }
        return new xa9(p3aVar);
    }
}
