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
public final class q7a extends sd9 {
    public int c;
    public int d;
    public int h;
    public final g8a s;
    public int e = -1;
    public int f = -1;
    public int n = 1;
    public final ArrayList r = new ArrayList();

    public q7a(g8a g8aVar) {
        this.s = g8aVar;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
        if (i != 3 && i != 4) {
            return false;
        }
        return true;
    }

    public final void E(boolean z) {
        g8a g8aVar = this.s;
        int i = g8aVar.a0;
        ArrayList arrayList = this.r;
        new ArrayList(arrayList);
        this.h = -1;
        this.c = -1;
        boolean z2 = false;
        this.n = 0;
        arrayList.clear();
        ArrayList arrayList2 = g8aVar.C1;
        if (arrayList2 != null) {
            if (i == 4 && !arrayList2.isEmpty()) {
                int i2 = this.n;
                this.n = i2 + 1;
                this.e = i2;
                arrayList.add(1);
            }
            this.d = this.n;
            for (int i3 = 0; i3 < g8aVar.C1.size(); i3++) {
                this.n++;
                arrayList.add(Integer.valueOf(Objects.hash(-4342, g8aVar.C1.get(i3))));
            }
        }
        if (i == 14) {
            ArrayList arrayList3 = g8aVar.D1;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                int i4 = this.n;
                this.n = i4 + 1;
                this.f = i4;
                arrayList.add(2);
                this.c = this.n;
                for (int i5 = 0; i5 < g8aVar.D1.size(); i5++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, g8aVar.D1.get(i5))));
                }
            }
        } else {
            ArrayList arrayList4 = g8aVar.E1;
            if (arrayList4 != null) {
                if (i == 4 && !arrayList4.isEmpty()) {
                    int i6 = this.n;
                    this.n = i6 + 1;
                    this.f = i6;
                    arrayList.add(2);
                }
                this.c = this.n;
                for (int i7 = 0; i7 < g8aVar.E1.size(); i7++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, g8aVar.E1.get(i7))));
                }
            }
        }
        ArrayList arrayList5 = g8aVar.F1;
        if (arrayList5 != null) {
            int i8 = this.n;
            this.h = i8;
            this.n = arrayList5.size() + i8;
        }
        f();
        if (g8aVar.A1 && this.n == 0) {
            z2 = true;
        }
        if (g8aVar.I1 != z2) {
            g8aVar.I1 = z2;
            ValueAnimator valueAnimator = g8aVar.J1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            g8aVar.J1 = ofFloat;
            ofFloat.addUpdateListener(new m6a(g8aVar, z2, (byte) 1));
            g8aVar.J1.addListener(new z6a(g8aVar, z2, (byte) 1));
            g8aVar.J1.setInterpolator(j63.h);
            g8aVar.J1.setDuration(100L);
            g8aVar.J1.start();
            if (z2) {
                g8a.D(g8aVar.W, g8aVar.m0);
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
        g8a g8aVar = this.s;
        int i3 = g8aVar.a0;
        if (i != this.e && i != this.f) {
            if (i3 == 14) {
                ArrayList arrayList = g8aVar.D1;
                if (arrayList != null && i >= (i2 = this.c) && i - i2 < arrayList.size()) {
                    return 4;
                }
            } else {
                int i4 = this.c;
                if (i > i4 && (i - i4) - 1 < g8aVar.E1.size()) {
                    return 5;
                }
            }
            ArrayList arrayList2 = g8aVar.C1;
            if (arrayList2 != null) {
                int i5 = this.d;
                if (i <= i5 || (i - i5) - 1 >= arrayList2.size() || (i3 != 13 && ((nb9) g8aVar.C1.get((i - this.d) - 1)).g == 0)) {
                    int i6 = i - this.h;
                    if (i6 >= 0 && i6 < g8aVar.F1.size()) {
                        if (!(g8aVar.F1.get(i - this.h) instanceof d8a)) {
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
    public final void t(ue9 ue9Var, int i) {
        TLRPC.Document document;
        Long l;
        int i2;
        boolean contains;
        int cacheType;
        int i3;
        nb9 nb9Var;
        int cacheType2;
        int i4;
        int indexOf;
        g8a g8aVar = this.s;
        HashSet hashSet = g8aVar.L;
        int i5 = g8aVar.a0;
        int i6 = g8aVar.W;
        t6a t6aVar = g8aVar.j0;
        int i7 = ue9Var.f;
        View view = ue9Var.a;
        if (i7 == 6) {
            l7a l7aVar = (l7a) view;
            ArrayList arrayList = g8aVar.F1;
            if (arrayList != null && (i4 = i - this.h) >= 0 && i4 < arrayList.size()) {
                TLRPC.Document document2 = (TLRPC.Document) g8aVar.F1.get(i - this.h);
                if (document2 instanceof d8a) {
                    CharSequence charSequence = ((d8a) document2).a;
                    String str = g8aVar.B1;
                    l7aVar.getClass();
                    if (charSequence != null && str != null && (indexOf = charSequence.toString().toLowerCase().indexOf(str.toLowerCase())) >= 0) {
                        SpannableString spannableString = new SpannableString(charSequence);
                        spannableString.setSpan(new ForegroundColorSpan(lvb.v0(lvb.Mf, l7aVar.f.a1)), indexOf, str.length() + indexOf, 33);
                        charSequence = spannableString;
                    }
                    l7aVar.a.setText(charSequence);
                    l7aVar.b(false);
                }
            } else if (i == this.e) {
                l7aVar.a(ag6.M0(2131751153, null), false);
            } else if (i5 == 14) {
                l7aVar.a(ag6.M0(2131744474, null), false);
            } else {
                l7aVar.a(ag6.M0(2131754751, null), false);
            }
            l7aVar.c.setVisibility(8);
        } else if (i7 == 5) {
            TLRPC.Document document3 = (TLRPC.Document) g8aVar.E1.get((i - this.c) - 1);
            p7a p7aVar = (p7a) view;
            p7aVar.a(t6aVar);
            p7aVar.h.Z(lr5.b(document3), "100_100_firstframe", null, null, nr3.f(document3, lvb.m6, 0.2f, null), 0L, "tgs", document3, 0);
            p7aVar.R = true;
            p7aVar.d = document3;
            p7aVar.e = null;
        } else if (i7 == 4) {
            p7a p7aVar2 = (p7a) view;
            p7aVar2.c = i;
            ImageReceiver imageReceiver = p7aVar2.n;
            ArrayList arrayList2 = g8aVar.C1;
            if (arrayList2 != null && i >= 0 && i < arrayList2.size()) {
                nb9Var = (nb9) g8aVar.C1.get(i);
            } else {
                ArrayList arrayList3 = g8aVar.D1;
                if (arrayList3 != null && i >= (i3 = this.c) && i - i3 < arrayList3.size()) {
                    nb9Var = (nb9) g8aVar.D1.get(i - this.c);
                } else {
                    return;
                }
            }
            if (p7aVar2.h == null) {
                ImageReceiver imageReceiver2 = new ImageReceiver(p7aVar2);
                p7aVar2.h = imageReceiver2;
                imageReceiver2.m0(7);
                p7aVar2.h.I();
            }
            p7aVar2.h.p0(t6aVar);
            p7aVar2.y = nb9Var;
            p7aVar2.E = false;
            p7aVar2.d(g8aVar.K.contains(nb9Var), false);
            p7aVar2.b = false;
            p7aVar2.invalidate();
            if (i5 == 13) {
                p7aVar2.setDrawable(ux3.g(nb9Var.f));
            } else if (!nb9Var.b && nb9Var.f != null) {
                p7aVar2.s = true;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) sw6.d0(i6).r.get(nb9Var.f);
                if (tL_availableReaction != null) {
                    pnb f = nr3.f(tL_availableReaction.activate_animation, lvb.m6, 0.2f, null);
                    boolean e = rc6.e(8200);
                    ImageReceiver imageReceiver3 = p7aVar2.h;
                    TLRPC.Document document4 = tL_availableReaction.select_animation;
                    if (!e) {
                        imageReceiver3.Z(lr5.b(document4), "60_60_firstframe", null, null, f, 0L, "tgs", nb9Var, 0);
                    } else {
                        nb9 nb9Var2 = nb9Var;
                        imageReceiver3.Y(lr5.b(document4), "60_60_pcache", lr5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", nb9Var2, 0);
                        nb9Var = nb9Var2;
                    }
                    sw6.d0(i6);
                    sw6.o1(imageReceiver, lr5.b(tL_availableReaction.around_animation), jb9.a());
                } else {
                    p7aVar2.h.f();
                    imageReceiver.f();
                }
                p7aVar2.e = null;
                p7aVar2.d = null;
                p7aVar2.setDrawable(null);
                o7a o7aVar = p7aVar2.K;
                if (o7aVar != null) {
                    o7aVar.setVisibility(8);
                    p7aVar2.K.setImageReceiver(null);
                }
                if (tL_availableReaction == null && nb9Var.b) {
                    p7aVar2.setDrawable(ux3.g(nb9Var.f));
                }
            } else {
                p7aVar2.s = false;
                p7aVar2.e = new pm(nb9Var.g, (Paint.FontMetricsInt) null);
                p7aVar2.d = null;
                p7aVar2.h.f();
                imageReceiver.f();
                em emVar = (em) t6aVar.l3.get(p7aVar2.e.getDocumentId());
                if (emVar == null) {
                    cacheType2 = g8aVar.getCacheType();
                    emVar = em.m(i6, p7aVar2.e.getDocumentId(), null, cacheType2);
                    t6aVar.l3.put(p7aVar2.e.getDocumentId(), emVar);
                }
                p7aVar2.setDrawable(emVar);
            }
            if (!nic.h(i6).p() && i5 == 14 && nb9Var.b && nb9Var.d) {
                p7aVar2.b();
                p7aVar2.K.setVisibility(0);
                p7aVar2.setEmojicon(null);
                return;
            }
            if (nb9Var.e) {
                p7aVar2.setEmojicon(nb9Var.f);
            } else {
                p7aVar2.setEmojicon(null);
            }
            o7a o7aVar2 = p7aVar2.K;
            if (o7aVar2 != null) {
                o7aVar2.setVisibility(4);
            }
        } else if (i7 == 3) {
            p7a p7aVar3 = (p7a) view;
            p7aVar3.a = false;
            p7aVar3.c = i;
            p7aVar3.setPadding(pl.M(1.0f), pl.M(1.0f), pl.M(1.0f), pl.M(1.0f));
            p7aVar3.setDrawable(null);
            ArrayList arrayList4 = g8aVar.C1;
            if (arrayList4 != null && i >= 0 && i < arrayList4.size()) {
                nb9 nb9Var3 = (nb9) g8aVar.C1.get(i);
                p7aVar3.y = nb9Var3;
                long j = nb9Var3.g;
                if (j == 0) {
                    boolean contains2 = g8aVar.K.contains(nb9Var3);
                    p7aVar3.E = true;
                    p7aVar3.setDrawable(ux3.g(nb9Var3.f));
                    p7aVar3.d(contains2, false);
                    return;
                }
                l = Long.valueOf(j);
                if (i5 == 14 && !nic.h(i6).p() && nb9Var3.b && nb9Var3.d) {
                    p7aVar3.b();
                    p7aVar3.K.setVisibility(0);
                } else {
                    o7a o7aVar3 = p7aVar3.K;
                    if (o7aVar3 != null) {
                        o7aVar3.setVisibility(4);
                    }
                }
                document = null;
            } else {
                ArrayList arrayList5 = g8aVar.F1;
                if (arrayList5 != null && (i2 = i - this.h) >= 0 && i2 < arrayList5.size()) {
                    document = (TLRPC.Document) g8aVar.F1.get(i - this.h);
                    if (!(document instanceof d8a)) {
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
                    p7aVar3.e = new pm(document, (Paint.FontMetricsInt) null);
                    p7aVar3.d = document;
                    contains = hashSet.contains(Long.valueOf(document.id));
                } else {
                    pm pmVar = new pm(l.longValue(), (Paint.FontMetricsInt) null);
                    p7aVar3.e = pmVar;
                    p7aVar3.d = pmVar.document;
                    contains = hashSet.contains(l);
                }
                em emVar2 = (em) t6aVar.l3.get(p7aVar3.e.getDocumentId());
                if (emVar2 == null) {
                    cacheType = g8aVar.getCacheType();
                    emVar2 = em.m(i6, p7aVar3.e.getDocumentId(), null, cacheType);
                    t6aVar.l3.put(p7aVar3.e.getDocumentId(), emVar2);
                }
                p7aVar3.setDrawable(emVar2);
            }
            p7aVar3.d(contains, false);
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        View p7aVar;
        boolean z;
        g8a g8aVar = this.s;
        if (i == 6) {
            Context context = g8aVar.getContext();
            if (g8aVar.a0 == 6) {
                z = true;
            } else {
                z = false;
            }
            p7aVar = new l7a(g8aVar, context, z);
        } else if (i == 7) {
            p7aVar = new h82(g8aVar.getContext(), (byte) 25);
            p7aVar.setTag("searchbox");
        } else {
            p7aVar = new p7a(g8aVar, g8aVar.getContext());
        }
        if (g8aVar.g()) {
            p7aVar.setScaleX(0.0f);
            p7aVar.setScaleY(0.0f);
        }
        return new ue9(p7aVar);
    }
}
