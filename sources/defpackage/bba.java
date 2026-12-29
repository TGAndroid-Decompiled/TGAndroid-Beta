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
public final class bba extends bh9 {
    public int c;
    public int d;
    public int h;
    public final qba s;
    public int e = -1;
    public int f = -1;
    public int n = 1;
    public final ArrayList r = new ArrayList();

    public bba(qba qbaVar) {
        this.s = qbaVar;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
        if (i != 3 && i != 4) {
            return false;
        }
        return true;
    }

    public final void E(boolean z) {
        qba qbaVar = this.s;
        int i = qbaVar.d0;
        ArrayList arrayList = this.r;
        new ArrayList(arrayList);
        this.h = -1;
        this.c = -1;
        boolean z2 = false;
        this.n = 0;
        arrayList.clear();
        ArrayList arrayList2 = qbaVar.F1;
        if (arrayList2 != null) {
            if (i == 4 && !arrayList2.isEmpty()) {
                int i2 = this.n;
                this.n = i2 + 1;
                this.e = i2;
                arrayList.add(1);
            }
            this.d = this.n;
            for (int i3 = 0; i3 < qbaVar.F1.size(); i3++) {
                this.n++;
                arrayList.add(Integer.valueOf(Objects.hash(-4342, qbaVar.F1.get(i3))));
            }
        }
        if (i == 14) {
            ArrayList arrayList3 = qbaVar.G1;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                int i4 = this.n;
                this.n = i4 + 1;
                this.f = i4;
                arrayList.add(2);
                this.c = this.n;
                for (int i5 = 0; i5 < qbaVar.G1.size(); i5++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, qbaVar.G1.get(i5))));
                }
            }
        } else {
            ArrayList arrayList4 = qbaVar.H1;
            if (arrayList4 != null) {
                if (i == 4 && !arrayList4.isEmpty()) {
                    int i6 = this.n;
                    this.n = i6 + 1;
                    this.f = i6;
                    arrayList.add(2);
                }
                this.c = this.n;
                for (int i7 = 0; i7 < qbaVar.H1.size(); i7++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, qbaVar.H1.get(i7))));
                }
            }
        }
        ArrayList arrayList5 = qbaVar.I1;
        if (arrayList5 != null) {
            int i8 = this.n;
            this.h = i8;
            this.n = arrayList5.size() + i8;
        }
        f();
        if (qbaVar.D1 && this.n == 0) {
            z2 = true;
        }
        if (qbaVar.L1 != z2) {
            qbaVar.L1 = z2;
            ValueAnimator valueAnimator = qbaVar.M1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            qbaVar.M1 = ofFloat;
            ofFloat.addUpdateListener(new w9a(qbaVar, z2, (byte) 1));
            qbaVar.M1.addListener(new kaa(qbaVar, z2, (byte) 1));
            qbaVar.M1.setInterpolator(i63.h);
            qbaVar.M1.setDuration(100L);
            qbaVar.M1.start();
            if (z2) {
                qba.C(qbaVar.c0, qbaVar.p0);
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
        qba qbaVar = this.s;
        int i3 = qbaVar.d0;
        if (i != this.e && i != this.f) {
            if (i3 == 14) {
                ArrayList arrayList = qbaVar.G1;
                if (arrayList != null && i >= (i2 = this.c) && i - i2 < arrayList.size()) {
                    return 4;
                }
            } else {
                int i4 = this.c;
                if (i > i4 && (i - i4) - 1 < qbaVar.H1.size()) {
                    return 5;
                }
            }
            ArrayList arrayList2 = qbaVar.F1;
            if (arrayList2 != null) {
                int i5 = this.d;
                if (i <= i5 || (i - i5) - 1 >= arrayList2.size() || (i3 != 13 && ((af9) qbaVar.F1.get((i - this.d) - 1)).g == 0)) {
                    int i6 = i - this.h;
                    if (i6 >= 0 && i6 < qbaVar.I1.size()) {
                        if (!(qbaVar.I1.get(i - this.h) instanceof nba)) {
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
    public final void t(ci9 ci9Var, int i) {
        TLRPC.Document document;
        Long l;
        int i2;
        boolean contains;
        int cacheType;
        int i3;
        af9 af9Var;
        int cacheType2;
        int i4;
        int indexOf;
        qba qbaVar = this.s;
        HashSet hashSet = qbaVar.O;
        int i5 = qbaVar.d0;
        int i6 = qbaVar.c0;
        eaa eaaVar = qbaVar.m0;
        int i7 = ci9Var.f;
        View view = ci9Var.a;
        if (i7 == 6) {
            waa waaVar = (waa) view;
            ArrayList arrayList = qbaVar.I1;
            if (arrayList != null && (i4 = i - this.h) >= 0 && i4 < arrayList.size()) {
                TLRPC.Document document2 = (TLRPC.Document) qbaVar.I1.get(i - this.h);
                if (document2 instanceof nba) {
                    CharSequence charSequence = ((nba) document2).a;
                    String str = qbaVar.E1;
                    waaVar.getClass();
                    if (charSequence != null && str != null && (indexOf = charSequence.toString().toLowerCase().indexOf(str.toLowerCase())) >= 0) {
                        SpannableString spannableString = new SpannableString(charSequence);
                        spannableString.setSpan(new ForegroundColorSpan(yle.u0(yle.Gf, waaVar.f.d1)), indexOf, str.length() + indexOf, 33);
                        charSequence = spannableString;
                    }
                    waaVar.a.setText(charSequence);
                    waaVar.b(false);
                }
            } else if (i == this.e) {
                waaVar.a(fj6.M0(2131751119, null), false);
            } else if (i5 == 14) {
                waaVar.a(fj6.M0(2131744296, null), false);
            } else {
                waaVar.a(fj6.M0(2131754751, null), false);
            }
            waaVar.c.setVisibility(8);
        } else if (i7 == 5) {
            TLRPC.Document document3 = (TLRPC.Document) qbaVar.H1.get((i - this.c) - 1);
            aba abaVar = (aba) view;
            abaVar.a(eaaVar);
            abaVar.f.X(au5.b(document3), "100_100_firstframe", null, null, bt3.f(document3, yle.g6, 0.2f, null), 0L, "tgs", document3, 0);
            abaVar.S = true;
            abaVar.d = document3;
            abaVar.e = null;
        } else if (i7 == 4) {
            aba abaVar2 = (aba) view;
            abaVar2.c = i;
            ImageReceiver imageReceiver = abaVar2.h;
            ArrayList arrayList2 = qbaVar.F1;
            if (arrayList2 != null && i >= 0 && i < arrayList2.size()) {
                af9Var = (af9) qbaVar.F1.get(i);
            } else {
                ArrayList arrayList3 = qbaVar.G1;
                if (arrayList3 != null && i >= (i3 = this.c) && i - i3 < arrayList3.size()) {
                    af9Var = (af9) qbaVar.G1.get(i - this.c);
                } else {
                    return;
                }
            }
            if (abaVar2.f == null) {
                ImageReceiver imageReceiver2 = new ImageReceiver(abaVar2);
                abaVar2.f = imageReceiver2;
                imageReceiver2.k0(7);
                abaVar2.f.H();
            }
            abaVar2.f.n0(eaaVar);
            abaVar2.x = af9Var;
            abaVar2.y = false;
            abaVar2.d(qbaVar.N.contains(af9Var), false);
            abaVar2.b = false;
            abaVar2.invalidate();
            if (i5 == 13) {
                abaVar2.setDrawable(oz3.g(af9Var.f));
            } else if (!af9Var.b && af9Var.f != null) {
                abaVar2.r = true;
                lsb lsbVar = (lsb) zz6.e0(i6).r.get(af9Var.f);
                if (lsbVar != null) {
                    tqb f = bt3.f(lsbVar.activate_animation, yle.g6, 0.2f, null);
                    boolean e = tuh.e(8200);
                    ImageReceiver imageReceiver3 = abaVar2.f;
                    TLRPC.Document document4 = lsbVar.select_animation;
                    if (!e) {
                        imageReceiver3.X(au5.b(document4), "60_60_firstframe", null, null, f, 0L, "tgs", af9Var, 0);
                    } else {
                        af9 af9Var2 = af9Var;
                        imageReceiver3.W(au5.b(document4), "60_60_pcache", au5.b(lsbVar.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", af9Var2, 0);
                        af9Var = af9Var2;
                    }
                    zz6.e0(i6);
                    zz6.p1(imageReceiver, au5.b(lsbVar.around_animation), we9.a());
                } else {
                    abaVar2.f.f();
                    imageReceiver.f();
                }
                abaVar2.e = null;
                abaVar2.d = null;
                abaVar2.setDrawable(null);
                zaa zaaVar = abaVar2.L;
                if (zaaVar != null) {
                    zaaVar.setVisibility(8);
                    abaVar2.L.setImageReceiver(null);
                }
                if (lsbVar == null && af9Var.b) {
                    abaVar2.setDrawable(oz3.g(af9Var.f));
                }
            } else {
                abaVar2.r = false;
                abaVar2.e = new nn(af9Var.g, (Paint.FontMetricsInt) null);
                abaVar2.d = null;
                abaVar2.f.f();
                imageReceiver.f();
                cn cnVar = (cn) eaaVar.m3.get(abaVar2.e.getDocumentId());
                if (cnVar == null) {
                    cacheType2 = qbaVar.getCacheType();
                    cnVar = cn.m(i6, abaVar2.e.getDocumentId(), null, cacheType2);
                    eaaVar.m3.put(abaVar2.e.getDocumentId(), cnVar);
                }
                abaVar2.setDrawable(cnVar);
            }
            if (!t9f.h(i6).p() && i5 == 14 && af9Var.b && af9Var.d) {
                abaVar2.b();
                abaVar2.L.setVisibility(0);
                abaVar2.setEmojicon(null);
                return;
            }
            if (af9Var.e) {
                abaVar2.setEmojicon(af9Var.f);
            } else {
                abaVar2.setEmojicon(null);
            }
            zaa zaaVar2 = abaVar2.L;
            if (zaaVar2 != null) {
                zaaVar2.setVisibility(4);
            }
        } else if (i7 == 3) {
            aba abaVar3 = (aba) view;
            abaVar3.a = false;
            abaVar3.c = i;
            abaVar3.setPadding(nm.M(1.0f), nm.M(1.0f), nm.M(1.0f), nm.M(1.0f));
            abaVar3.setDrawable(null);
            ArrayList arrayList4 = qbaVar.F1;
            if (arrayList4 != null && i >= 0 && i < arrayList4.size()) {
                af9 af9Var3 = (af9) qbaVar.F1.get(i);
                abaVar3.x = af9Var3;
                long j = af9Var3.g;
                if (j == 0) {
                    boolean contains2 = qbaVar.N.contains(af9Var3);
                    abaVar3.y = true;
                    abaVar3.setDrawable(oz3.g(af9Var3.f));
                    abaVar3.d(contains2, false);
                    return;
                }
                l = Long.valueOf(j);
                if (i5 == 14 && !t9f.h(i6).p() && af9Var3.b && af9Var3.d) {
                    abaVar3.b();
                    abaVar3.L.setVisibility(0);
                } else {
                    zaa zaaVar3 = abaVar3.L;
                    if (zaaVar3 != null) {
                        zaaVar3.setVisibility(4);
                    }
                }
                document = null;
            } else {
                ArrayList arrayList5 = qbaVar.I1;
                if (arrayList5 != null && (i2 = i - this.h) >= 0 && i2 < arrayList5.size()) {
                    document = (TLRPC.Document) qbaVar.I1.get(i - this.h);
                    if (!(document instanceof nba)) {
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
                    abaVar3.e = new nn(document, (Paint.FontMetricsInt) null);
                    abaVar3.d = document;
                    contains = hashSet.contains(Long.valueOf(document.id));
                } else {
                    nn nnVar = new nn(l.longValue(), (Paint.FontMetricsInt) null);
                    abaVar3.e = nnVar;
                    abaVar3.d = nnVar.document;
                    contains = hashSet.contains(l);
                }
                cn cnVar2 = (cn) eaaVar.m3.get(abaVar3.e.getDocumentId());
                if (cnVar2 == null) {
                    cacheType = qbaVar.getCacheType();
                    cnVar2 = cn.m(i6, abaVar3.e.getDocumentId(), null, cacheType);
                    eaaVar.m3.put(abaVar3.e.getDocumentId(), cnVar2);
                }
                abaVar3.setDrawable(cnVar2);
            }
            abaVar3.d(contains, false);
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        View abaVar;
        ValueAnimator valueAnimator;
        boolean z;
        qba qbaVar = this.s;
        if (i == 6) {
            Context context = qbaVar.getContext();
            if (qbaVar.d0 == 6) {
                z = true;
            } else {
                z = false;
            }
            abaVar = new waa(qbaVar, context, z);
        } else if (i == 7) {
            abaVar = new h82(qbaVar.getContext(), (byte) 26);
            abaVar.setTag("searchbox");
        } else {
            abaVar = new aba(qbaVar, qbaVar.getContext());
        }
        if (qbaVar.a0 || ((valueAnimator = qbaVar.Z1) != null && valueAnimator.isRunning())) {
            abaVar.setScaleX(0.0f);
            abaVar.setScaleY(0.0f);
        }
        return new ci9(abaVar);
    }
}
