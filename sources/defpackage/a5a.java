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
public final class a5a extends qb9 {
    public int c;
    public int d;
    public int h;
    public final q5a s;
    public int e = -1;
    public int f = -1;
    public int n = 1;
    public final ArrayList r = new ArrayList();

    public a5a(q5a q5aVar) {
        this.s = q5aVar;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        int i = rc9Var.f;
        if (i != 3 && i != 4) {
            return false;
        }
        return true;
    }

    public final void E(boolean z) {
        q5a q5aVar = this.s;
        int i = q5aVar.d0;
        ArrayList arrayList = this.r;
        new ArrayList(arrayList);
        this.h = -1;
        this.c = -1;
        boolean z2 = false;
        this.n = 0;
        arrayList.clear();
        ArrayList arrayList2 = q5aVar.F1;
        if (arrayList2 != null) {
            if (i == 4 && !arrayList2.isEmpty()) {
                int i2 = this.n;
                this.n = i2 + 1;
                this.e = i2;
                arrayList.add(1);
            }
            this.d = this.n;
            for (int i3 = 0; i3 < q5aVar.F1.size(); i3++) {
                this.n++;
                arrayList.add(Integer.valueOf(Objects.hash(-4342, q5aVar.F1.get(i3))));
            }
        }
        if (i == 14) {
            ArrayList arrayList3 = q5aVar.G1;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                int i4 = this.n;
                this.n = i4 + 1;
                this.f = i4;
                arrayList.add(2);
                this.c = this.n;
                for (int i5 = 0; i5 < q5aVar.G1.size(); i5++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, q5aVar.G1.get(i5))));
                }
            }
        } else {
            ArrayList arrayList4 = q5aVar.H1;
            if (arrayList4 != null) {
                if (i == 4 && !arrayList4.isEmpty()) {
                    int i6 = this.n;
                    this.n = i6 + 1;
                    this.f = i6;
                    arrayList.add(2);
                }
                this.c = this.n;
                for (int i7 = 0; i7 < q5aVar.H1.size(); i7++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, q5aVar.H1.get(i7))));
                }
            }
        }
        ArrayList arrayList5 = q5aVar.I1;
        if (arrayList5 != null) {
            int i8 = this.n;
            this.h = i8;
            this.n = arrayList5.size() + i8;
        }
        f();
        if (q5aVar.D1 && this.n == 0) {
            z2 = true;
        }
        if (q5aVar.L1 != z2) {
            q5aVar.L1 = z2;
            ValueAnimator valueAnimator = q5aVar.M1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            q5aVar.M1 = ofFloat;
            ofFloat.addUpdateListener(new v3a(q5aVar, z2, (byte) 1));
            q5aVar.M1.addListener(new j4a(q5aVar, z2, (byte) 1));
            q5aVar.M1.setInterpolator(t43.h);
            q5aVar.M1.setDuration(100L);
            q5aVar.M1.start();
            if (z2) {
                q5a.C(q5aVar.c0, q5aVar.p0);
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
        q5a q5aVar = this.s;
        int i3 = q5aVar.d0;
        if (i != this.e && i != this.f) {
            if (i3 == 14) {
                ArrayList arrayList = q5aVar.G1;
                if (arrayList != null && i >= (i2 = this.c) && i - i2 < arrayList.size()) {
                    return 4;
                }
            } else {
                int i4 = this.c;
                if (i > i4 && (i - i4) - 1 < q5aVar.H1.size()) {
                    return 5;
                }
            }
            ArrayList arrayList2 = q5aVar.F1;
            if (arrayList2 != null) {
                int i5 = this.d;
                if (i <= i5 || (i - i5) - 1 >= arrayList2.size() || (i3 != 13 && ((p99) q5aVar.F1.get((i - this.d) - 1)).g == 0)) {
                    int i6 = i - this.h;
                    if (i6 >= 0 && i6 < q5aVar.I1.size()) {
                        if (!(q5aVar.I1.get(i - this.h) instanceof n5a)) {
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
    public final void t(rc9 rc9Var, int i) {
        TLRPC.Document document;
        Long l;
        int i2;
        boolean contains;
        int cacheType;
        int i3;
        p99 p99Var;
        int cacheType2;
        int i4;
        int indexOf;
        q5a q5aVar = this.s;
        HashSet hashSet = q5aVar.O;
        int i5 = q5aVar.d0;
        int i6 = q5aVar.c0;
        d4a d4aVar = q5aVar.m0;
        int i7 = rc9Var.f;
        View view = rc9Var.a;
        if (i7 == 6) {
            v4a v4aVar = (v4a) view;
            ArrayList arrayList = q5aVar.I1;
            if (arrayList != null && (i4 = i - this.h) >= 0 && i4 < arrayList.size()) {
                TLRPC.Document document2 = (TLRPC.Document) q5aVar.I1.get(i - this.h);
                if (document2 instanceof n5a) {
                    CharSequence charSequence = ((n5a) document2).a;
                    String str = q5aVar.E1;
                    v4aVar.getClass();
                    if (charSequence != null && str != null && (indexOf = charSequence.toString().toLowerCase().indexOf(str.toLowerCase())) >= 0) {
                        SpannableString spannableString = new SpannableString(charSequence);
                        spannableString.setSpan(new ForegroundColorSpan(ave.u0(ave.Gf, v4aVar.f.d1)), indexOf, str.length() + indexOf, 33);
                        charSequence = spannableString;
                    }
                    v4aVar.a.setText(charSequence);
                    v4aVar.b(false);
                }
            } else if (i == this.e) {
                v4aVar.a(rf6.M0(2131751119, null), false);
            } else if (i5 == 14) {
                v4aVar.a(rf6.M0(2131744294, null), false);
            } else {
                v4aVar.a(rf6.M0(2131754751, null), false);
            }
            v4aVar.c.setVisibility(8);
        } else if (i7 == 5) {
            TLRPC.Document document3 = (TLRPC.Document) q5aVar.H1.get((i - this.c) - 1);
            z4a z4aVar = (z4a) view;
            z4aVar.a(d4aVar);
            z4aVar.f.X(tq5.c(document3), "100_100_firstframe", null, null, lr3.f(document3, ave.g6, 0.2f, null), 0L, "tgs", document3, 0);
            z4aVar.S = true;
            z4aVar.d = document3;
            z4aVar.e = null;
        } else if (i7 == 4) {
            z4a z4aVar2 = (z4a) view;
            z4aVar2.c = i;
            ImageReceiver imageReceiver = z4aVar2.h;
            ArrayList arrayList2 = q5aVar.F1;
            if (arrayList2 != null && i >= 0 && i < arrayList2.size()) {
                p99Var = (p99) q5aVar.F1.get(i);
            } else {
                ArrayList arrayList3 = q5aVar.G1;
                if (arrayList3 != null && i >= (i3 = this.c) && i - i3 < arrayList3.size()) {
                    p99Var = (p99) q5aVar.G1.get(i - this.c);
                } else {
                    return;
                }
            }
            if (z4aVar2.f == null) {
                ImageReceiver imageReceiver2 = new ImageReceiver(z4aVar2);
                z4aVar2.f = imageReceiver2;
                imageReceiver2.k0(7);
                z4aVar2.f.H();
            }
            z4aVar2.f.n0(d4aVar);
            z4aVar2.x = p99Var;
            z4aVar2.y = false;
            z4aVar2.d(q5aVar.N.contains(p99Var), false);
            z4aVar2.b = false;
            z4aVar2.invalidate();
            if (i5 == 13) {
                z4aVar2.setDrawable(wx3.g(p99Var.f));
            } else if (!p99Var.b && p99Var.f != null) {
                z4aVar2.r = true;
                blb blbVar = (blb) cw6.e0(i6).r.get(p99Var.f);
                if (blbVar != null) {
                    ijb f = lr3.f(blbVar.activate_animation, ave.g6, 0.2f, null);
                    boolean e = a3i.e(8200);
                    ImageReceiver imageReceiver3 = z4aVar2.f;
                    TLRPC.Document document4 = blbVar.select_animation;
                    if (!e) {
                        imageReceiver3.X(tq5.c(document4), "60_60_firstframe", null, null, f, 0L, "tgs", p99Var, 0);
                    } else {
                        p99 p99Var2 = p99Var;
                        imageReceiver3.W(tq5.c(document4), "60_60_pcache", tq5.c(blbVar.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", p99Var2, 0);
                        p99Var = p99Var2;
                    }
                    cw6.e0(i6);
                    cw6.p1(imageReceiver, tq5.c(blbVar.around_animation), l99.a());
                } else {
                    z4aVar2.f.f();
                    imageReceiver.f();
                }
                z4aVar2.e = null;
                z4aVar2.d = null;
                z4aVar2.setDrawable(null);
                y4a y4aVar = z4aVar2.L;
                if (y4aVar != null) {
                    y4aVar.setVisibility(8);
                    z4aVar2.L.setImageReceiver(null);
                }
                if (blbVar == null && p99Var.b) {
                    z4aVar2.setDrawable(wx3.g(p99Var.f));
                }
            } else {
                z4aVar2.r = false;
                z4aVar2.e = new pn(p99Var.g, (Paint.FontMetricsInt) null);
                z4aVar2.d = null;
                z4aVar2.f.f();
                imageReceiver.f();
                en enVar = (en) d4aVar.m3.get(z4aVar2.e.getDocumentId());
                if (enVar == null) {
                    cacheType2 = q5aVar.getCacheType();
                    enVar = en.m(i6, z4aVar2.e.getDocumentId(), null, cacheType2);
                    d4aVar.m3.put(z4aVar2.e.getDocumentId(), enVar);
                }
                z4aVar2.setDrawable(enVar);
            }
            if (!zhf.h(i6).p() && i5 == 14 && p99Var.b && p99Var.d) {
                z4aVar2.b();
                z4aVar2.L.setVisibility(0);
                z4aVar2.setEmojicon(null);
                return;
            }
            if (p99Var.e) {
                z4aVar2.setEmojicon(p99Var.f);
            } else {
                z4aVar2.setEmojicon(null);
            }
            y4a y4aVar2 = z4aVar2.L;
            if (y4aVar2 != null) {
                y4aVar2.setVisibility(4);
            }
        } else if (i7 == 3) {
            z4a z4aVar3 = (z4a) view;
            z4aVar3.a = false;
            z4aVar3.c = i;
            z4aVar3.setPadding(pm.M(1.0f), pm.M(1.0f), pm.M(1.0f), pm.M(1.0f));
            z4aVar3.setDrawable(null);
            ArrayList arrayList4 = q5aVar.F1;
            if (arrayList4 != null && i >= 0 && i < arrayList4.size()) {
                p99 p99Var3 = (p99) q5aVar.F1.get(i);
                z4aVar3.x = p99Var3;
                long j = p99Var3.g;
                if (j == 0) {
                    boolean contains2 = q5aVar.N.contains(p99Var3);
                    z4aVar3.y = true;
                    z4aVar3.setDrawable(wx3.g(p99Var3.f));
                    z4aVar3.d(contains2, false);
                    return;
                }
                l = Long.valueOf(j);
                if (i5 == 14 && !zhf.h(i6).p() && p99Var3.b && p99Var3.d) {
                    z4aVar3.b();
                    z4aVar3.L.setVisibility(0);
                } else {
                    y4a y4aVar3 = z4aVar3.L;
                    if (y4aVar3 != null) {
                        y4aVar3.setVisibility(4);
                    }
                }
                document = null;
            } else {
                ArrayList arrayList5 = q5aVar.I1;
                if (arrayList5 != null && (i2 = i - this.h) >= 0 && i2 < arrayList5.size()) {
                    document = (TLRPC.Document) q5aVar.I1.get(i - this.h);
                    if (!(document instanceof n5a)) {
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
                    z4aVar3.e = new pn(document, (Paint.FontMetricsInt) null);
                    z4aVar3.d = document;
                    contains = hashSet.contains(Long.valueOf(document.id));
                } else {
                    pn pnVar = new pn(l.longValue(), (Paint.FontMetricsInt) null);
                    z4aVar3.e = pnVar;
                    z4aVar3.d = pnVar.document;
                    contains = hashSet.contains(l);
                }
                en enVar2 = (en) d4aVar.m3.get(z4aVar3.e.getDocumentId());
                if (enVar2 == null) {
                    cacheType = q5aVar.getCacheType();
                    enVar2 = en.m(i6, z4aVar3.e.getDocumentId(), null, cacheType);
                    d4aVar.m3.put(z4aVar3.e.getDocumentId(), enVar2);
                }
                z4aVar3.setDrawable(enVar2);
            }
            z4aVar3.d(contains, false);
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        View z4aVar;
        ValueAnimator valueAnimator;
        boolean z;
        q5a q5aVar = this.s;
        if (i == 6) {
            Context context = q5aVar.getContext();
            if (q5aVar.d0 == 6) {
                z = true;
            } else {
                z = false;
            }
            z4aVar = new v4a(q5aVar, context, z);
        } else if (i == 7) {
            z4aVar = new b72(q5aVar.getContext(), (byte) 26);
            z4aVar.setTag("searchbox");
        } else {
            z4aVar = new z4a(q5aVar, q5aVar.getContext());
        }
        if (q5aVar.a0 || ((valueAnimator = q5aVar.Z1) != null && valueAnimator.isRunning())) {
            z4aVar.setScaleX(0.0f);
            z4aVar.setScaleY(0.0f);
        }
        return new rc9(z4aVar);
    }
}
