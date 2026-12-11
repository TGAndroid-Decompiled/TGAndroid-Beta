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
public final class o8a extends xe9 {
    public int c;
    public int d;
    public int h;
    public final e9a s;
    public int e = -1;
    public int f = -1;
    public int n = 1;
    public final ArrayList r = new ArrayList();

    public o8a(e9a e9aVar) {
        this.s = e9aVar;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
        if (i != 3 && i != 4) {
            return false;
        }
        return true;
    }

    public final void E(boolean z) {
        e9a e9aVar = this.s;
        int i = e9aVar.a0;
        ArrayList arrayList = this.r;
        new ArrayList(arrayList);
        this.h = -1;
        this.c = -1;
        boolean z2 = false;
        this.n = 0;
        arrayList.clear();
        ArrayList arrayList2 = e9aVar.C1;
        if (arrayList2 != null) {
            if (i == 4 && !arrayList2.isEmpty()) {
                int i2 = this.n;
                this.n = i2 + 1;
                this.e = i2;
                arrayList.add(1);
            }
            this.d = this.n;
            for (int i3 = 0; i3 < e9aVar.C1.size(); i3++) {
                this.n++;
                arrayList.add(Integer.valueOf(Objects.hash(-4342, e9aVar.C1.get(i3))));
            }
        }
        if (i == 14) {
            ArrayList arrayList3 = e9aVar.D1;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                int i4 = this.n;
                this.n = i4 + 1;
                this.f = i4;
                arrayList.add(2);
                this.c = this.n;
                for (int i5 = 0; i5 < e9aVar.D1.size(); i5++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, e9aVar.D1.get(i5))));
                }
            }
        } else {
            ArrayList arrayList4 = e9aVar.E1;
            if (arrayList4 != null) {
                if (i == 4 && !arrayList4.isEmpty()) {
                    int i6 = this.n;
                    this.n = i6 + 1;
                    this.f = i6;
                    arrayList.add(2);
                }
                this.c = this.n;
                for (int i7 = 0; i7 < e9aVar.E1.size(); i7++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, e9aVar.E1.get(i7))));
                }
            }
        }
        ArrayList arrayList5 = e9aVar.F1;
        if (arrayList5 != null) {
            int i8 = this.n;
            this.h = i8;
            this.n = arrayList5.size() + i8;
        }
        f();
        if (e9aVar.A1 && this.n == 0) {
            z2 = true;
        }
        if (e9aVar.I1 != z2) {
            e9aVar.I1 = z2;
            ValueAnimator valueAnimator = e9aVar.J1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            e9aVar.J1 = ofFloat;
            ofFloat.addUpdateListener(new k7a(e9aVar, z2, (byte) 1));
            e9aVar.J1.addListener(new x7a(e9aVar, z2, (byte) 1));
            e9aVar.J1.setInterpolator(r63.h);
            e9aVar.J1.setDuration(100L);
            e9aVar.J1.start();
            if (z2) {
                e9a.D(e9aVar.W, e9aVar.m0);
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
        e9a e9aVar = this.s;
        int i3 = e9aVar.a0;
        if (i != this.e && i != this.f) {
            if (i3 == 14) {
                ArrayList arrayList = e9aVar.D1;
                if (arrayList != null && i >= (i2 = this.c) && i - i2 < arrayList.size()) {
                    return 4;
                }
            } else {
                int i4 = this.c;
                if (i > i4 && (i - i4) - 1 < e9aVar.E1.size()) {
                    return 5;
                }
            }
            ArrayList arrayList2 = e9aVar.C1;
            if (arrayList2 != null) {
                int i5 = this.d;
                if (i <= i5 || (i - i5) - 1 >= arrayList2.size() || (i3 != 13 && ((sc9) e9aVar.C1.get((i - this.d) - 1)).g == 0)) {
                    int i6 = i - this.h;
                    if (i6 >= 0 && i6 < e9aVar.F1.size()) {
                        if (!(e9aVar.F1.get(i - this.h) instanceof b9a)) {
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
    public final void t(zf9 zf9Var, int i) {
        TLRPC.Document document;
        Long l;
        int i2;
        boolean contains;
        int cacheType;
        int i3;
        sc9 sc9Var;
        int cacheType2;
        int i4;
        int indexOf;
        e9a e9aVar = this.s;
        HashSet hashSet = e9aVar.L;
        int i5 = e9aVar.a0;
        int i6 = e9aVar.W;
        r7a r7aVar = e9aVar.j0;
        int i7 = zf9Var.f;
        View view = zf9Var.a;
        if (i7 == 6) {
            j8a j8aVar = (j8a) view;
            ArrayList arrayList = e9aVar.F1;
            if (arrayList != null && (i4 = i - this.h) >= 0 && i4 < arrayList.size()) {
                TLRPC.Document document2 = (TLRPC.Document) e9aVar.F1.get(i - this.h);
                if (document2 instanceof b9a) {
                    CharSequence charSequence = ((b9a) document2).a;
                    String str = e9aVar.B1;
                    j8aVar.getClass();
                    if (charSequence != null && str != null && (indexOf = charSequence.toString().toLowerCase().indexOf(str.toLowerCase())) >= 0) {
                        SpannableString spannableString = new SpannableString(charSequence);
                        spannableString.setSpan(new ForegroundColorSpan(jwb.w0(jwb.Mf, j8aVar.f.a1)), indexOf, str.length() + indexOf, 33);
                        charSequence = spannableString;
                    }
                    j8aVar.a.setText(charSequence);
                    j8aVar.b(false);
                }
            } else if (i == this.e) {
                j8aVar.a(jh6.M0(2131751155, null), false);
            } else if (i5 == 14) {
                j8aVar.a(jh6.M0(2131744452, null), false);
            } else {
                j8aVar.a(jh6.M0(2131754751, null), false);
            }
            j8aVar.c.setVisibility(8);
        } else if (i7 == 5) {
            TLRPC.Document document3 = (TLRPC.Document) e9aVar.E1.get((i - this.c) - 1);
            n8a n8aVar = (n8a) view;
            n8aVar.a(r7aVar);
            n8aVar.h.Z(vs5.b(document3), "100_100_firstframe", null, null, ur3.f(document3, jwb.m6, 0.2f, null), 0L, "tgs", document3, 0);
            n8aVar.R = true;
            n8aVar.d = document3;
            n8aVar.e = null;
        } else if (i7 == 4) {
            n8a n8aVar2 = (n8a) view;
            n8aVar2.c = i;
            ImageReceiver imageReceiver = n8aVar2.n;
            ArrayList arrayList2 = e9aVar.C1;
            if (arrayList2 != null && i >= 0 && i < arrayList2.size()) {
                sc9Var = (sc9) e9aVar.C1.get(i);
            } else {
                ArrayList arrayList3 = e9aVar.D1;
                if (arrayList3 != null && i >= (i3 = this.c) && i - i3 < arrayList3.size()) {
                    sc9Var = (sc9) e9aVar.D1.get(i - this.c);
                } else {
                    return;
                }
            }
            if (n8aVar2.h == null) {
                ImageReceiver imageReceiver2 = new ImageReceiver(n8aVar2);
                n8aVar2.h = imageReceiver2;
                imageReceiver2.m0(7);
                n8aVar2.h.I();
            }
            n8aVar2.h.p0(r7aVar);
            n8aVar2.y = sc9Var;
            n8aVar2.E = false;
            n8aVar2.d(e9aVar.K.contains(sc9Var), false);
            n8aVar2.b = false;
            n8aVar2.invalidate();
            if (i5 == 13) {
                n8aVar2.setDrawable(ay3.g(sc9Var.f));
            } else if (!sc9Var.b && sc9Var.f != null) {
                n8aVar2.s = true;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) rx6.d0(i6).r.get(sc9Var.f);
                if (tL_availableReaction != null) {
                    pob f = ur3.f(tL_availableReaction.activate_animation, jwb.m6, 0.2f, null);
                    boolean e = ae6.e(8200);
                    ImageReceiver imageReceiver3 = n8aVar2.h;
                    TLRPC.Document document4 = tL_availableReaction.select_animation;
                    if (!e) {
                        imageReceiver3.Z(vs5.b(document4), "60_60_firstframe", null, null, f, 0L, "tgs", sc9Var, 0);
                    } else {
                        sc9 sc9Var2 = sc9Var;
                        imageReceiver3.Y(vs5.b(document4), "60_60_pcache", vs5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", sc9Var2, 0);
                        sc9Var = sc9Var2;
                    }
                    rx6.d0(i6);
                    rx6.o1(imageReceiver, vs5.b(tL_availableReaction.around_animation), oc9.a());
                } else {
                    n8aVar2.h.f();
                    imageReceiver.f();
                }
                n8aVar2.e = null;
                n8aVar2.d = null;
                n8aVar2.setDrawable(null);
                m8a m8aVar = n8aVar2.K;
                if (m8aVar != null) {
                    m8aVar.setVisibility(8);
                    n8aVar2.K.setImageReceiver(null);
                }
                if (tL_availableReaction == null && sc9Var.b) {
                    n8aVar2.setDrawable(ay3.g(sc9Var.f));
                }
            } else {
                n8aVar2.s = false;
                n8aVar2.e = new an(sc9Var.g, (Paint.FontMetricsInt) null);
                n8aVar2.d = null;
                n8aVar2.h.f();
                imageReceiver.f();
                pm pmVar = (pm) r7aVar.m3.get(n8aVar2.e.getDocumentId());
                if (pmVar == null) {
                    cacheType2 = e9aVar.getCacheType();
                    pmVar = pm.m(i6, n8aVar2.e.getDocumentId(), null, cacheType2);
                    r7aVar.m3.put(n8aVar2.e.getDocumentId(), pmVar);
                }
                n8aVar2.setDrawable(pmVar);
            }
            if (!djc.h(i6).p() && i5 == 14 && sc9Var.b && sc9Var.d) {
                n8aVar2.b();
                n8aVar2.K.setVisibility(0);
                n8aVar2.setEmojicon(null);
                return;
            }
            if (sc9Var.e) {
                n8aVar2.setEmojicon(sc9Var.f);
            } else {
                n8aVar2.setEmojicon(null);
            }
            m8a m8aVar2 = n8aVar2.K;
            if (m8aVar2 != null) {
                m8aVar2.setVisibility(4);
            }
        } else if (i7 == 3) {
            n8a n8aVar3 = (n8a) view;
            n8aVar3.a = false;
            n8aVar3.c = i;
            n8aVar3.setPadding(am.M(1.0f), am.M(1.0f), am.M(1.0f), am.M(1.0f));
            n8aVar3.setDrawable(null);
            ArrayList arrayList4 = e9aVar.C1;
            if (arrayList4 != null && i >= 0 && i < arrayList4.size()) {
                sc9 sc9Var3 = (sc9) e9aVar.C1.get(i);
                n8aVar3.y = sc9Var3;
                long j = sc9Var3.g;
                if (j == 0) {
                    boolean contains2 = e9aVar.K.contains(sc9Var3);
                    n8aVar3.E = true;
                    n8aVar3.setDrawable(ay3.g(sc9Var3.f));
                    n8aVar3.d(contains2, false);
                    return;
                }
                l = Long.valueOf(j);
                if (i5 == 14 && !djc.h(i6).p() && sc9Var3.b && sc9Var3.d) {
                    n8aVar3.b();
                    n8aVar3.K.setVisibility(0);
                } else {
                    m8a m8aVar3 = n8aVar3.K;
                    if (m8aVar3 != null) {
                        m8aVar3.setVisibility(4);
                    }
                }
                document = null;
            } else {
                ArrayList arrayList5 = e9aVar.F1;
                if (arrayList5 != null && (i2 = i - this.h) >= 0 && i2 < arrayList5.size()) {
                    document = (TLRPC.Document) e9aVar.F1.get(i - this.h);
                    if (!(document instanceof b9a)) {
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
                    n8aVar3.e = new an(document, (Paint.FontMetricsInt) null);
                    n8aVar3.d = document;
                    contains = hashSet.contains(Long.valueOf(document.id));
                } else {
                    an anVar = new an(l.longValue(), (Paint.FontMetricsInt) null);
                    n8aVar3.e = anVar;
                    n8aVar3.d = anVar.document;
                    contains = hashSet.contains(l);
                }
                pm pmVar2 = (pm) r7aVar.m3.get(n8aVar3.e.getDocumentId());
                if (pmVar2 == null) {
                    cacheType = e9aVar.getCacheType();
                    pmVar2 = pm.m(i6, n8aVar3.e.getDocumentId(), null, cacheType);
                    r7aVar.m3.put(n8aVar3.e.getDocumentId(), pmVar2);
                }
                n8aVar3.setDrawable(pmVar2);
            }
            n8aVar3.d(contains, false);
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        View n8aVar;
        boolean z;
        e9a e9aVar = this.s;
        if (i == 6) {
            Context context = e9aVar.getContext();
            if (e9aVar.a0 == 6) {
                z = true;
            } else {
                z = false;
            }
            n8aVar = new j8a(e9aVar, context, z);
        } else if (i == 7) {
            n8aVar = new n82(e9aVar.getContext(), (byte) 25);
            n8aVar.setTag("searchbox");
        } else {
            n8aVar = new n8a(e9aVar, e9aVar.getContext());
        }
        if (e9aVar.g()) {
            n8aVar.setScaleX(0.0f);
            n8aVar.setScaleY(0.0f);
        }
        return new zf9(n8aVar);
    }
}
