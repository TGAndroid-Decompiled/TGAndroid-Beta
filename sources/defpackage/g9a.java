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
public final class g9a extends jf9 {
    public int c;
    public int d;
    public int h;
    public final v9a s;
    public int e = -1;
    public int f = -1;
    public int n = 1;
    public final ArrayList r = new ArrayList();

    public g9a(v9a v9aVar) {
        this.s = v9aVar;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
        if (i != 3 && i != 4) {
            return false;
        }
        return true;
    }

    public final void E(boolean z) {
        v9a v9aVar = this.s;
        int i = v9aVar.d0;
        ArrayList arrayList = this.r;
        new ArrayList(arrayList);
        this.h = -1;
        this.c = -1;
        boolean z2 = false;
        this.n = 0;
        arrayList.clear();
        ArrayList arrayList2 = v9aVar.F1;
        if (arrayList2 != null) {
            if (i == 4 && !arrayList2.isEmpty()) {
                int i2 = this.n;
                this.n = i2 + 1;
                this.e = i2;
                arrayList.add(1);
            }
            this.d = this.n;
            for (int i3 = 0; i3 < v9aVar.F1.size(); i3++) {
                this.n++;
                arrayList.add(Integer.valueOf(Objects.hash(-4342, v9aVar.F1.get(i3))));
            }
        }
        if (i == 14) {
            ArrayList arrayList3 = v9aVar.G1;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                int i4 = this.n;
                this.n = i4 + 1;
                this.f = i4;
                arrayList.add(2);
                this.c = this.n;
                for (int i5 = 0; i5 < v9aVar.G1.size(); i5++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, v9aVar.G1.get(i5))));
                }
            }
        } else {
            ArrayList arrayList4 = v9aVar.H1;
            if (arrayList4 != null) {
                if (i == 4 && !arrayList4.isEmpty()) {
                    int i6 = this.n;
                    this.n = i6 + 1;
                    this.f = i6;
                    arrayList.add(2);
                }
                this.c = this.n;
                for (int i7 = 0; i7 < v9aVar.H1.size(); i7++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, v9aVar.H1.get(i7))));
                }
            }
        }
        ArrayList arrayList5 = v9aVar.I1;
        if (arrayList5 != null) {
            int i8 = this.n;
            this.h = i8;
            this.n = arrayList5.size() + i8;
        }
        f();
        if (v9aVar.D1 && this.n == 0) {
            z2 = true;
        }
        if (v9aVar.L1 != z2) {
            v9aVar.L1 = z2;
            ValueAnimator valueAnimator = v9aVar.M1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            v9aVar.M1 = ofFloat;
            ofFloat.addUpdateListener(new b8a(v9aVar, z2, (byte) 1));
            v9aVar.M1.addListener(new p8a(v9aVar, z2, (byte) 1));
            v9aVar.M1.setInterpolator(h63.h);
            v9aVar.M1.setDuration(100L);
            v9aVar.M1.start();
            if (z2) {
                v9a.C(v9aVar.c0, v9aVar.p0);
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
        v9a v9aVar = this.s;
        int i3 = v9aVar.d0;
        if (i != this.e && i != this.f) {
            if (i3 == 14) {
                ArrayList arrayList = v9aVar.G1;
                if (arrayList != null && i >= (i2 = this.c) && i - i2 < arrayList.size()) {
                    return 4;
                }
            } else {
                int i4 = this.c;
                if (i > i4 && (i - i4) - 1 < v9aVar.H1.size()) {
                    return 5;
                }
            }
            ArrayList arrayList2 = v9aVar.F1;
            if (arrayList2 != null) {
                int i5 = this.d;
                if (i <= i5 || (i - i5) - 1 >= arrayList2.size() || (i3 != 13 && ((id9) v9aVar.F1.get((i - this.d) - 1)).g == 0)) {
                    int i6 = i - this.h;
                    if (i6 >= 0 && i6 < v9aVar.I1.size()) {
                        if (!(v9aVar.I1.get(i - this.h) instanceof s9a)) {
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
    public final void t(kg9 kg9Var, int i) {
        TLRPC.Document document;
        Long l;
        int i2;
        boolean contains;
        int cacheType;
        int i3;
        id9 id9Var;
        int cacheType2;
        int i4;
        int indexOf;
        v9a v9aVar = this.s;
        HashSet hashSet = v9aVar.O;
        int i5 = v9aVar.d0;
        int i6 = v9aVar.c0;
        j8a j8aVar = v9aVar.m0;
        int i7 = kg9Var.f;
        View view = kg9Var.a;
        if (i7 == 6) {
            b9a b9aVar = (b9a) view;
            ArrayList arrayList = v9aVar.I1;
            if (arrayList != null && (i4 = i - this.h) >= 0 && i4 < arrayList.size()) {
                TLRPC.Document document2 = (TLRPC.Document) v9aVar.I1.get(i - this.h);
                if (document2 instanceof s9a) {
                    CharSequence charSequence = ((s9a) document2).a;
                    String str = v9aVar.E1;
                    b9aVar.getClass();
                    if (charSequence != null && str != null && (indexOf = charSequence.toString().toLowerCase().indexOf(str.toLowerCase())) >= 0) {
                        SpannableString spannableString = new SpannableString(charSequence);
                        spannableString.setSpan(new ForegroundColorSpan(aje.u0(aje.Gf, b9aVar.f.d1)), indexOf, str.length() + indexOf, 33);
                        charSequence = spannableString;
                    }
                    b9aVar.a.setText(charSequence);
                    b9aVar.b(false);
                }
            } else if (i == this.e) {
                b9aVar.a(ki6.M0(2131751119, null), false);
            } else if (i5 == 14) {
                b9aVar.a(ki6.M0(2131744329, null), false);
            } else {
                b9aVar.a(ki6.M0(2131754751, null), false);
            }
            b9aVar.c.setVisibility(8);
        } else if (i7 == 5) {
            TLRPC.Document document3 = (TLRPC.Document) v9aVar.H1.get((i - this.c) - 1);
            f9a f9aVar = (f9a) view;
            f9aVar.a(j8aVar);
            f9aVar.f.X(yt5.b(document3), "100_100_firstframe", null, null, at3.f(document3, aje.g6, 0.2f, null), 0L, "tgs", document3, 0);
            f9aVar.S = true;
            f9aVar.d = document3;
            f9aVar.e = null;
        } else if (i7 == 4) {
            f9a f9aVar2 = (f9a) view;
            f9aVar2.c = i;
            ImageReceiver imageReceiver = f9aVar2.h;
            ArrayList arrayList2 = v9aVar.F1;
            if (arrayList2 != null && i >= 0 && i < arrayList2.size()) {
                id9Var = (id9) v9aVar.F1.get(i);
            } else {
                ArrayList arrayList3 = v9aVar.G1;
                if (arrayList3 != null && i >= (i3 = this.c) && i - i3 < arrayList3.size()) {
                    id9Var = (id9) v9aVar.G1.get(i - this.c);
                } else {
                    return;
                }
            }
            if (f9aVar2.f == null) {
                ImageReceiver imageReceiver2 = new ImageReceiver(f9aVar2);
                f9aVar2.f = imageReceiver2;
                imageReceiver2.k0(7);
                f9aVar2.f.H();
            }
            f9aVar2.f.n0(j8aVar);
            f9aVar2.x = id9Var;
            f9aVar2.y = false;
            f9aVar2.d(v9aVar.N.contains(id9Var), false);
            f9aVar2.b = false;
            f9aVar2.invalidate();
            if (i5 == 13) {
                f9aVar2.setDrawable(nz3.g(id9Var.f));
            } else if (!id9Var.b && id9Var.f != null) {
                f9aVar2.r = true;
                dqb dqbVar = (dqb) sy6.e0(i6).r.get(id9Var.f);
                if (dqbVar != null) {
                    lob f = at3.f(dqbVar.activate_animation, aje.g6, 0.2f, null);
                    boolean e = crh.e(8200);
                    ImageReceiver imageReceiver3 = f9aVar2.f;
                    TLRPC.Document document4 = dqbVar.select_animation;
                    if (!e) {
                        imageReceiver3.X(yt5.b(document4), "60_60_firstframe", null, null, f, 0L, "tgs", id9Var, 0);
                    } else {
                        id9 id9Var2 = id9Var;
                        imageReceiver3.W(yt5.b(document4), "60_60_pcache", yt5.b(dqbVar.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", id9Var2, 0);
                        id9Var = id9Var2;
                    }
                    sy6.e0(i6);
                    sy6.p1(imageReceiver, yt5.b(dqbVar.around_animation), ed9.a());
                } else {
                    f9aVar2.f.f();
                    imageReceiver.f();
                }
                f9aVar2.e = null;
                f9aVar2.d = null;
                f9aVar2.setDrawable(null);
                e9a e9aVar = f9aVar2.L;
                if (e9aVar != null) {
                    e9aVar.setVisibility(8);
                    f9aVar2.L.setImageReceiver(null);
                }
                if (dqbVar == null && id9Var.b) {
                    f9aVar2.setDrawable(nz3.g(id9Var.f));
                }
            } else {
                f9aVar2.r = false;
                f9aVar2.e = new nn(id9Var.g, (Paint.FontMetricsInt) null);
                f9aVar2.d = null;
                f9aVar2.f.f();
                imageReceiver.f();
                cn cnVar = (cn) j8aVar.m3.get(f9aVar2.e.getDocumentId());
                if (cnVar == null) {
                    cacheType2 = v9aVar.getCacheType();
                    cnVar = cn.m(i6, f9aVar2.e.getDocumentId(), null, cacheType2);
                    j8aVar.m3.put(f9aVar2.e.getDocumentId(), cnVar);
                }
                f9aVar2.setDrawable(cnVar);
            }
            if (!b6f.h(i6).p() && i5 == 14 && id9Var.b && id9Var.d) {
                f9aVar2.b();
                f9aVar2.L.setVisibility(0);
                f9aVar2.setEmojicon(null);
                return;
            }
            if (id9Var.e) {
                f9aVar2.setEmojicon(id9Var.f);
            } else {
                f9aVar2.setEmojicon(null);
            }
            e9a e9aVar2 = f9aVar2.L;
            if (e9aVar2 != null) {
                e9aVar2.setVisibility(4);
            }
        } else if (i7 == 3) {
            f9a f9aVar3 = (f9a) view;
            f9aVar3.a = false;
            f9aVar3.c = i;
            f9aVar3.setPadding(nm.M(1.0f), nm.M(1.0f), nm.M(1.0f), nm.M(1.0f));
            f9aVar3.setDrawable(null);
            ArrayList arrayList4 = v9aVar.F1;
            if (arrayList4 != null && i >= 0 && i < arrayList4.size()) {
                id9 id9Var3 = (id9) v9aVar.F1.get(i);
                f9aVar3.x = id9Var3;
                long j = id9Var3.g;
                if (j == 0) {
                    boolean contains2 = v9aVar.N.contains(id9Var3);
                    f9aVar3.y = true;
                    f9aVar3.setDrawable(nz3.g(id9Var3.f));
                    f9aVar3.d(contains2, false);
                    return;
                }
                l = Long.valueOf(j);
                if (i5 == 14 && !b6f.h(i6).p() && id9Var3.b && id9Var3.d) {
                    f9aVar3.b();
                    f9aVar3.L.setVisibility(0);
                } else {
                    e9a e9aVar3 = f9aVar3.L;
                    if (e9aVar3 != null) {
                        e9aVar3.setVisibility(4);
                    }
                }
                document = null;
            } else {
                ArrayList arrayList5 = v9aVar.I1;
                if (arrayList5 != null && (i2 = i - this.h) >= 0 && i2 < arrayList5.size()) {
                    document = (TLRPC.Document) v9aVar.I1.get(i - this.h);
                    if (!(document instanceof s9a)) {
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
                    f9aVar3.e = new nn(document, (Paint.FontMetricsInt) null);
                    f9aVar3.d = document;
                    contains = hashSet.contains(Long.valueOf(document.id));
                } else {
                    nn nnVar = new nn(l.longValue(), (Paint.FontMetricsInt) null);
                    f9aVar3.e = nnVar;
                    f9aVar3.d = nnVar.document;
                    contains = hashSet.contains(l);
                }
                cn cnVar2 = (cn) j8aVar.m3.get(f9aVar3.e.getDocumentId());
                if (cnVar2 == null) {
                    cacheType = v9aVar.getCacheType();
                    cnVar2 = cn.m(i6, f9aVar3.e.getDocumentId(), null, cacheType);
                    j8aVar.m3.put(f9aVar3.e.getDocumentId(), cnVar2);
                }
                f9aVar3.setDrawable(cnVar2);
            }
            f9aVar3.d(contains, false);
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        View f9aVar;
        ValueAnimator valueAnimator;
        boolean z;
        v9a v9aVar = this.s;
        if (i == 6) {
            Context context = v9aVar.getContext();
            if (v9aVar.d0 == 6) {
                z = true;
            } else {
                z = false;
            }
            f9aVar = new b9a(v9aVar, context, z);
        } else if (i == 7) {
            f9aVar = new g82(v9aVar.getContext(), (byte) 26);
            f9aVar.setTag("searchbox");
        } else {
            f9aVar = new f9a(v9aVar, v9aVar.getContext());
        }
        if (v9aVar.a0 || ((valueAnimator = v9aVar.Z1) != null && valueAnimator.isRunning())) {
            f9aVar.setScaleX(0.0f);
            f9aVar.setScaleY(0.0f);
        }
        return new kg9(f9aVar);
    }
}
