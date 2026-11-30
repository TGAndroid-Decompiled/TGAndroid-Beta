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
public final class p4a extends qa9 {
    public int c;
    public int d;
    public int h;
    public final f5a s;
    public int e = -1;
    public int f = -1;
    public int n = 1;
    public final ArrayList r = new ArrayList();

    public p4a(f5a f5aVar) {
        this.s = f5aVar;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
        if (i != 3 && i != 4) {
            return false;
        }
        return true;
    }

    public final void E(boolean z) {
        f5a f5aVar = this.s;
        int i = f5aVar.a0;
        ArrayList arrayList = this.r;
        new ArrayList(arrayList);
        this.h = -1;
        this.c = -1;
        boolean z2 = false;
        this.n = 0;
        arrayList.clear();
        ArrayList arrayList2 = f5aVar.C1;
        if (arrayList2 != null) {
            if (i == 4 && !arrayList2.isEmpty()) {
                int i2 = this.n;
                this.n = i2 + 1;
                this.e = i2;
                arrayList.add(1);
            }
            this.d = this.n;
            for (int i3 = 0; i3 < f5aVar.C1.size(); i3++) {
                this.n++;
                arrayList.add(Integer.valueOf(Objects.hash(-4342, f5aVar.C1.get(i3))));
            }
        }
        if (i == 14) {
            ArrayList arrayList3 = f5aVar.D1;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                int i4 = this.n;
                this.n = i4 + 1;
                this.f = i4;
                arrayList.add(2);
                this.c = this.n;
                for (int i5 = 0; i5 < f5aVar.D1.size(); i5++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, f5aVar.D1.get(i5))));
                }
            }
        } else {
            ArrayList arrayList4 = f5aVar.E1;
            if (arrayList4 != null) {
                if (i == 4 && !arrayList4.isEmpty()) {
                    int i6 = this.n;
                    this.n = i6 + 1;
                    this.f = i6;
                    arrayList.add(2);
                }
                this.c = this.n;
                for (int i7 = 0; i7 < f5aVar.E1.size(); i7++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, f5aVar.E1.get(i7))));
                }
            }
        }
        ArrayList arrayList5 = f5aVar.F1;
        if (arrayList5 != null) {
            int i8 = this.n;
            this.h = i8;
            this.n = arrayList5.size() + i8;
        }
        f();
        if (f5aVar.A1 && this.n == 0) {
            z2 = true;
        }
        if (f5aVar.I1 != z2) {
            f5aVar.I1 = z2;
            ValueAnimator valueAnimator = f5aVar.J1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            f5aVar.J1 = ofFloat;
            ofFloat.addUpdateListener(new l3a(f5aVar, z2, (byte) 1));
            f5aVar.J1.addListener(new y3a(f5aVar, z2, (byte) 1));
            f5aVar.J1.setInterpolator(v43.h);
            f5aVar.J1.setDuration(100L);
            f5aVar.J1.start();
            if (z2) {
                f5a.D(f5aVar.W, f5aVar.m0);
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
        f5a f5aVar = this.s;
        int i3 = f5aVar.a0;
        if (i != this.e && i != this.f) {
            if (i3 == 14) {
                ArrayList arrayList = f5aVar.D1;
                if (arrayList != null && i >= (i2 = this.c) && i - i2 < arrayList.size()) {
                    return 4;
                }
            } else {
                int i4 = this.c;
                if (i > i4 && (i - i4) - 1 < f5aVar.E1.size()) {
                    return 5;
                }
            }
            ArrayList arrayList2 = f5aVar.C1;
            if (arrayList2 != null) {
                int i5 = this.d;
                if (i <= i5 || (i - i5) - 1 >= arrayList2.size() || (i3 != 13 && ((k89) f5aVar.C1.get((i - this.d) - 1)).g == 0)) {
                    int i6 = i - this.h;
                    if (i6 >= 0 && i6 < f5aVar.F1.size()) {
                        if (!(f5aVar.F1.get(i - this.h) instanceof c5a)) {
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
    public final void t(ub9 ub9Var, int i) {
        TLRPC.Document document;
        Long l;
        int i2;
        boolean contains;
        int cacheType;
        int i3;
        k89 k89Var;
        int cacheType2;
        int i4;
        int indexOf;
        f5a f5aVar = this.s;
        HashSet hashSet = f5aVar.L;
        int i5 = f5aVar.a0;
        int i6 = f5aVar.W;
        s3a s3aVar = f5aVar.j0;
        int i7 = ub9Var.f;
        View view = ub9Var.a;
        if (i7 == 6) {
            k4a k4aVar = (k4a) view;
            ArrayList arrayList = f5aVar.F1;
            if (arrayList != null && (i4 = i - this.h) >= 0 && i4 < arrayList.size()) {
                TLRPC.Document document2 = (TLRPC.Document) f5aVar.F1.get(i - this.h);
                if (document2 instanceof c5a) {
                    CharSequence charSequence = ((c5a) document2).a;
                    String str = f5aVar.B1;
                    k4aVar.getClass();
                    if (charSequence != null && str != null && (indexOf = charSequence.toString().toLowerCase().indexOf(str.toLowerCase())) >= 0) {
                        SpannableString spannableString = new SpannableString(charSequence);
                        spannableString.setSpan(new ForegroundColorSpan(xrb.v0(xrb.Mf, k4aVar.f.a1)), indexOf, str.length() + indexOf, 33);
                        charSequence = spannableString;
                    }
                    k4aVar.a.setText(charSequence);
                    k4aVar.b(false);
                }
            } else if (i == this.e) {
                k4aVar.a(xd6.M0(2131751153, null), false);
            } else if (i5 == 14) {
                k4aVar.a(xd6.M0(2131744525, null), false);
            } else {
                k4aVar.a(xd6.M0(2131754751, null), false);
            }
            k4aVar.c.setVisibility(8);
        } else if (i7 == 5) {
            TLRPC.Document document3 = (TLRPC.Document) f5aVar.E1.get((i - this.c) - 1);
            o4a o4aVar = (o4a) view;
            o4aVar.a(s3aVar);
            o4aVar.h.Z(mp5.b(document3), "100_100_firstframe", null, null, yp3.f(document3, xrb.m6, 0.2f, null), 0L, "tgs", document3, 0);
            o4aVar.R = true;
            o4aVar.d = document3;
            o4aVar.e = null;
        } else if (i7 == 4) {
            o4a o4aVar2 = (o4a) view;
            o4aVar2.c = i;
            ImageReceiver imageReceiver = o4aVar2.n;
            ArrayList arrayList2 = f5aVar.C1;
            if (arrayList2 != null && i >= 0 && i < arrayList2.size()) {
                k89Var = (k89) f5aVar.C1.get(i);
            } else {
                ArrayList arrayList3 = f5aVar.D1;
                if (arrayList3 != null && i >= (i3 = this.c) && i - i3 < arrayList3.size()) {
                    k89Var = (k89) f5aVar.D1.get(i - this.c);
                } else {
                    return;
                }
            }
            if (o4aVar2.h == null) {
                ImageReceiver imageReceiver2 = new ImageReceiver(o4aVar2);
                o4aVar2.h = imageReceiver2;
                imageReceiver2.m0(7);
                o4aVar2.h.I();
            }
            o4aVar2.h.p0(s3aVar);
            o4aVar2.y = k89Var;
            o4aVar2.E = false;
            o4aVar2.d(f5aVar.K.contains(k89Var), false);
            o4aVar2.b = false;
            o4aVar2.invalidate();
            if (i5 == 13) {
                o4aVar2.setDrawable(bw3.g(k89Var.f));
            } else if (!k89Var.b && k89Var.f != null) {
                o4aVar2.s = true;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) qu6.d0(i6).r.get(k89Var.f);
                if (tL_availableReaction != null) {
                    dkb f = yp3.f(tL_availableReaction.activate_animation, xrb.m6, 0.2f, null);
                    boolean e = oa6.e(8200);
                    ImageReceiver imageReceiver3 = o4aVar2.h;
                    TLRPC.Document document4 = tL_availableReaction.select_animation;
                    if (!e) {
                        imageReceiver3.Z(mp5.b(document4), "60_60_firstframe", null, null, f, 0L, "tgs", k89Var, 0);
                    } else {
                        k89 k89Var2 = k89Var;
                        imageReceiver3.Y(mp5.b(document4), "60_60_pcache", mp5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", k89Var2, 0);
                        k89Var = k89Var2;
                    }
                    qu6.d0(i6);
                    qu6.o1(imageReceiver, mp5.b(tL_availableReaction.around_animation), g89.a());
                } else {
                    o4aVar2.h.f();
                    imageReceiver.f();
                }
                o4aVar2.e = null;
                o4aVar2.d = null;
                o4aVar2.setDrawable(null);
                n4a n4aVar = o4aVar2.K;
                if (n4aVar != null) {
                    n4aVar.setVisibility(8);
                    o4aVar2.K.setImageReceiver(null);
                }
                if (tL_availableReaction == null && k89Var.b) {
                    o4aVar2.setDrawable(bw3.g(k89Var.f));
                }
            } else {
                o4aVar2.s = false;
                o4aVar2.e = new hm(k89Var.g, (Paint.FontMetricsInt) null);
                o4aVar2.d = null;
                o4aVar2.h.f();
                imageReceiver.f();
                wl wlVar = (wl) s3aVar.l3.get(o4aVar2.e.getDocumentId());
                if (wlVar == null) {
                    cacheType2 = f5aVar.getCacheType();
                    wlVar = wl.m(i6, o4aVar2.e.getDocumentId(), null, cacheType2);
                    s3aVar.l3.put(o4aVar2.e.getDocumentId(), wlVar);
                }
                o4aVar2.setDrawable(wlVar);
            }
            if (!wec.h(i6).p() && i5 == 14 && k89Var.b && k89Var.d) {
                o4aVar2.b();
                o4aVar2.K.setVisibility(0);
                o4aVar2.setEmojicon(null);
                return;
            }
            if (k89Var.e) {
                o4aVar2.setEmojicon(k89Var.f);
            } else {
                o4aVar2.setEmojicon(null);
            }
            n4a n4aVar2 = o4aVar2.K;
            if (n4aVar2 != null) {
                n4aVar2.setVisibility(4);
            }
        } else if (i7 == 3) {
            o4a o4aVar3 = (o4a) view;
            o4aVar3.a = false;
            o4aVar3.c = i;
            o4aVar3.setPadding(hl.M(1.0f), hl.M(1.0f), hl.M(1.0f), hl.M(1.0f));
            o4aVar3.setDrawable(null);
            ArrayList arrayList4 = f5aVar.C1;
            if (arrayList4 != null && i >= 0 && i < arrayList4.size()) {
                k89 k89Var3 = (k89) f5aVar.C1.get(i);
                o4aVar3.y = k89Var3;
                long j = k89Var3.g;
                if (j == 0) {
                    boolean contains2 = f5aVar.K.contains(k89Var3);
                    o4aVar3.E = true;
                    o4aVar3.setDrawable(bw3.g(k89Var3.f));
                    o4aVar3.d(contains2, false);
                    return;
                }
                l = Long.valueOf(j);
                if (i5 == 14 && !wec.h(i6).p() && k89Var3.b && k89Var3.d) {
                    o4aVar3.b();
                    o4aVar3.K.setVisibility(0);
                } else {
                    n4a n4aVar3 = o4aVar3.K;
                    if (n4aVar3 != null) {
                        n4aVar3.setVisibility(4);
                    }
                }
                document = null;
            } else {
                ArrayList arrayList5 = f5aVar.F1;
                if (arrayList5 != null && (i2 = i - this.h) >= 0 && i2 < arrayList5.size()) {
                    document = (TLRPC.Document) f5aVar.F1.get(i - this.h);
                    if (!(document instanceof c5a)) {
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
                    o4aVar3.e = new hm(document, (Paint.FontMetricsInt) null);
                    o4aVar3.d = document;
                    contains = hashSet.contains(Long.valueOf(document.id));
                } else {
                    hm hmVar = new hm(l.longValue(), (Paint.FontMetricsInt) null);
                    o4aVar3.e = hmVar;
                    o4aVar3.d = hmVar.document;
                    contains = hashSet.contains(l);
                }
                wl wlVar2 = (wl) s3aVar.l3.get(o4aVar3.e.getDocumentId());
                if (wlVar2 == null) {
                    cacheType = f5aVar.getCacheType();
                    wlVar2 = wl.m(i6, o4aVar3.e.getDocumentId(), null, cacheType);
                    s3aVar.l3.put(o4aVar3.e.getDocumentId(), wlVar2);
                }
                o4aVar3.setDrawable(wlVar2);
            }
            o4aVar3.d(contains, false);
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        View o4aVar;
        boolean z;
        f5a f5aVar = this.s;
        if (i == 6) {
            Context context = f5aVar.getContext();
            if (f5aVar.a0 == 6) {
                z = true;
            } else {
                z = false;
            }
            o4aVar = new k4a(f5aVar, context, z);
        } else if (i == 7) {
            o4aVar = new a72(f5aVar.getContext(), (byte) 25);
            o4aVar.setTag("searchbox");
        } else {
            o4aVar = new o4a(f5aVar, f5aVar.getContext());
        }
        if (f5aVar.g()) {
            o4aVar.setScaleX(0.0f);
            o4aVar.setScaleY(0.0f);
        }
        return new ub9(o4aVar);
    }
}
