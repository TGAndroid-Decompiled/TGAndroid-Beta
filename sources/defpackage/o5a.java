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
public final class o5a extends pb9 {
    public int c;
    public int d;
    public int h;
    public final e6a s;
    public int e = -1;
    public int f = -1;
    public int n = 1;
    public final ArrayList r = new ArrayList();

    public o5a(e6a e6aVar) {
        this.s = e6aVar;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        int i = vc9Var.f;
        if (i != 3 && i != 4) {
            return false;
        }
        return true;
    }

    public final void E(boolean z) {
        e6a e6aVar = this.s;
        int i = e6aVar.a0;
        ArrayList arrayList = this.r;
        new ArrayList(arrayList);
        this.h = -1;
        this.c = -1;
        boolean z2 = false;
        this.n = 0;
        arrayList.clear();
        ArrayList arrayList2 = e6aVar.C1;
        if (arrayList2 != null) {
            if (i == 4 && !arrayList2.isEmpty()) {
                int i2 = this.n;
                this.n = i2 + 1;
                this.e = i2;
                arrayList.add(1);
            }
            this.d = this.n;
            for (int i3 = 0; i3 < e6aVar.C1.size(); i3++) {
                this.n++;
                arrayList.add(Integer.valueOf(Objects.hash(-4342, e6aVar.C1.get(i3))));
            }
        }
        if (i == 14) {
            ArrayList arrayList3 = e6aVar.D1;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                int i4 = this.n;
                this.n = i4 + 1;
                this.f = i4;
                arrayList.add(2);
                this.c = this.n;
                for (int i5 = 0; i5 < e6aVar.D1.size(); i5++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, e6aVar.D1.get(i5))));
                }
            }
        } else {
            ArrayList arrayList4 = e6aVar.E1;
            if (arrayList4 != null) {
                if (i == 4 && !arrayList4.isEmpty()) {
                    int i6 = this.n;
                    this.n = i6 + 1;
                    this.f = i6;
                    arrayList.add(2);
                }
                this.c = this.n;
                for (int i7 = 0; i7 < e6aVar.E1.size(); i7++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, e6aVar.E1.get(i7))));
                }
            }
        }
        ArrayList arrayList5 = e6aVar.F1;
        if (arrayList5 != null) {
            int i8 = this.n;
            this.h = i8;
            this.n = arrayList5.size() + i8;
        }
        f();
        if (e6aVar.A1 && this.n == 0) {
            z2 = true;
        }
        if (e6aVar.I1 != z2) {
            e6aVar.I1 = z2;
            ValueAnimator valueAnimator = e6aVar.J1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            e6aVar.J1 = ofFloat;
            ofFloat.addUpdateListener(new k4a(e6aVar, z2, (byte) 1));
            e6aVar.J1.addListener(new x4a(e6aVar, z2, (byte) 1));
            e6aVar.J1.setInterpolator(q53.h);
            e6aVar.J1.setDuration(100L);
            e6aVar.J1.start();
            if (z2) {
                e6a.D(e6aVar.W, e6aVar.m0);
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
        e6a e6aVar = this.s;
        int i3 = e6aVar.a0;
        if (i != this.e && i != this.f) {
            if (i3 == 14) {
                ArrayList arrayList = e6aVar.D1;
                if (arrayList != null && i >= (i2 = this.c) && i - i2 < arrayList.size()) {
                    return 4;
                }
            } else {
                int i4 = this.c;
                if (i > i4 && (i - i4) - 1 < e6aVar.E1.size()) {
                    return 5;
                }
            }
            ArrayList arrayList2 = e6aVar.C1;
            if (arrayList2 != null) {
                int i5 = this.d;
                if (i <= i5 || (i - i5) - 1 >= arrayList2.size() || (i3 != 13 && ((k99) e6aVar.C1.get((i - this.d) - 1)).g == 0)) {
                    int i6 = i - this.h;
                    if (i6 >= 0 && i6 < e6aVar.F1.size()) {
                        if (!(e6aVar.F1.get(i - this.h) instanceof b6a)) {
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
    public final void t(vc9 vc9Var, int i) {
        TLRPC.Document document;
        Long l;
        int i2;
        boolean contains;
        int cacheType;
        int i3;
        k99 k99Var;
        int cacheType2;
        int i4;
        int indexOf;
        e6a e6aVar = this.s;
        HashSet hashSet = e6aVar.L;
        int i5 = e6aVar.a0;
        int i6 = e6aVar.W;
        r4a r4aVar = e6aVar.j0;
        int i7 = vc9Var.f;
        View view = vc9Var.a;
        if (i7 == 6) {
            j5a j5aVar = (j5a) view;
            ArrayList arrayList = e6aVar.F1;
            if (arrayList != null && (i4 = i - this.h) >= 0 && i4 < arrayList.size()) {
                TLRPC.Document document2 = (TLRPC.Document) e6aVar.F1.get(i - this.h);
                if (document2 instanceof b6a) {
                    CharSequence charSequence = ((b6a) document2).a;
                    String str = e6aVar.B1;
                    j5aVar.getClass();
                    if (charSequence != null && str != null && (indexOf = charSequence.toString().toLowerCase().indexOf(str.toLowerCase())) >= 0) {
                        SpannableString spannableString = new SpannableString(charSequence);
                        spannableString.setSpan(new ForegroundColorSpan(zsb.v0(zsb.Mf, j5aVar.f.a1)), indexOf, str.length() + indexOf, 33);
                        charSequence = spannableString;
                    }
                    j5aVar.a.setText(charSequence);
                    j5aVar.b(false);
                }
            } else if (i == this.e) {
                j5aVar.a(ue6.M0(2131751153, null), false);
            } else if (i5 == 14) {
                j5aVar.a(ue6.M0(2131744525, null), false);
            } else {
                j5aVar.a(ue6.M0(2131754751, null), false);
            }
            j5aVar.c.setVisibility(8);
        } else if (i7 == 5) {
            TLRPC.Document document3 = (TLRPC.Document) e6aVar.E1.get((i - this.c) - 1);
            n5a n5aVar = (n5a) view;
            n5aVar.a(r4aVar);
            n5aVar.h.Z(iq5.b(document3), "100_100_firstframe", null, null, rq3.f(document3, zsb.m6, 0.2f, null), 0L, "tgs", document3, 0);
            n5aVar.R = true;
            n5aVar.d = document3;
            n5aVar.e = null;
        } else if (i7 == 4) {
            n5a n5aVar2 = (n5a) view;
            n5aVar2.c = i;
            ImageReceiver imageReceiver = n5aVar2.n;
            ArrayList arrayList2 = e6aVar.C1;
            if (arrayList2 != null && i >= 0 && i < arrayList2.size()) {
                k99Var = (k99) e6aVar.C1.get(i);
            } else {
                ArrayList arrayList3 = e6aVar.D1;
                if (arrayList3 != null && i >= (i3 = this.c) && i - i3 < arrayList3.size()) {
                    k99Var = (k99) e6aVar.D1.get(i - this.c);
                } else {
                    return;
                }
            }
            if (n5aVar2.h == null) {
                ImageReceiver imageReceiver2 = new ImageReceiver(n5aVar2);
                n5aVar2.h = imageReceiver2;
                imageReceiver2.m0(7);
                n5aVar2.h.I();
            }
            n5aVar2.h.p0(r4aVar);
            n5aVar2.y = k99Var;
            n5aVar2.E = false;
            n5aVar2.d(e6aVar.K.contains(k99Var), false);
            n5aVar2.b = false;
            n5aVar2.invalidate();
            if (i5 == 13) {
                n5aVar2.setDrawable(yw3.g(k99Var.f));
            } else if (!k99Var.b && k99Var.f != null) {
                n5aVar2.s = true;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) nv6.d0(i6).r.get(k99Var.f);
                if (tL_availableReaction != null) {
                    flb f = rq3.f(tL_availableReaction.activate_animation, zsb.m6, 0.2f, null);
                    boolean e = mb6.e(8200);
                    ImageReceiver imageReceiver3 = n5aVar2.h;
                    TLRPC.Document document4 = tL_availableReaction.select_animation;
                    if (!e) {
                        imageReceiver3.Z(iq5.b(document4), "60_60_firstframe", null, null, f, 0L, "tgs", k99Var, 0);
                    } else {
                        k99 k99Var2 = k99Var;
                        imageReceiver3.Y(iq5.b(document4), "60_60_pcache", iq5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", k99Var2, 0);
                        k99Var = k99Var2;
                    }
                    nv6.d0(i6);
                    nv6.o1(imageReceiver, iq5.b(tL_availableReaction.around_animation), g99.a());
                } else {
                    n5aVar2.h.f();
                    imageReceiver.f();
                }
                n5aVar2.e = null;
                n5aVar2.d = null;
                n5aVar2.setDrawable(null);
                m5a m5aVar = n5aVar2.K;
                if (m5aVar != null) {
                    m5aVar.setVisibility(8);
                    n5aVar2.K.setImageReceiver(null);
                }
                if (tL_availableReaction == null && k99Var.b) {
                    n5aVar2.setDrawable(yw3.g(k99Var.f));
                }
            } else {
                n5aVar2.s = false;
                n5aVar2.e = new gm(k99Var.g, (Paint.FontMetricsInt) null);
                n5aVar2.d = null;
                n5aVar2.h.f();
                imageReceiver.f();
                vl vlVar = (vl) r4aVar.l3.get(n5aVar2.e.getDocumentId());
                if (vlVar == null) {
                    cacheType2 = e6aVar.getCacheType();
                    vlVar = vl.m(i6, n5aVar2.e.getDocumentId(), null, cacheType2);
                    r4aVar.l3.put(n5aVar2.e.getDocumentId(), vlVar);
                }
                n5aVar2.setDrawable(vlVar);
            }
            if (!yfc.h(i6).p() && i5 == 14 && k99Var.b && k99Var.d) {
                n5aVar2.b();
                n5aVar2.K.setVisibility(0);
                n5aVar2.setEmojicon(null);
                return;
            }
            if (k99Var.e) {
                n5aVar2.setEmojicon(k99Var.f);
            } else {
                n5aVar2.setEmojicon(null);
            }
            m5a m5aVar2 = n5aVar2.K;
            if (m5aVar2 != null) {
                m5aVar2.setVisibility(4);
            }
        } else if (i7 == 3) {
            n5a n5aVar3 = (n5a) view;
            n5aVar3.a = false;
            n5aVar3.c = i;
            n5aVar3.setPadding(gl.M(1.0f), gl.M(1.0f), gl.M(1.0f), gl.M(1.0f));
            n5aVar3.setDrawable(null);
            ArrayList arrayList4 = e6aVar.C1;
            if (arrayList4 != null && i >= 0 && i < arrayList4.size()) {
                k99 k99Var3 = (k99) e6aVar.C1.get(i);
                n5aVar3.y = k99Var3;
                long j = k99Var3.g;
                if (j == 0) {
                    boolean contains2 = e6aVar.K.contains(k99Var3);
                    n5aVar3.E = true;
                    n5aVar3.setDrawable(yw3.g(k99Var3.f));
                    n5aVar3.d(contains2, false);
                    return;
                }
                l = Long.valueOf(j);
                if (i5 == 14 && !yfc.h(i6).p() && k99Var3.b && k99Var3.d) {
                    n5aVar3.b();
                    n5aVar3.K.setVisibility(0);
                } else {
                    m5a m5aVar3 = n5aVar3.K;
                    if (m5aVar3 != null) {
                        m5aVar3.setVisibility(4);
                    }
                }
                document = null;
            } else {
                ArrayList arrayList5 = e6aVar.F1;
                if (arrayList5 != null && (i2 = i - this.h) >= 0 && i2 < arrayList5.size()) {
                    document = (TLRPC.Document) e6aVar.F1.get(i - this.h);
                    if (!(document instanceof b6a)) {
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
                    n5aVar3.e = new gm(document, (Paint.FontMetricsInt) null);
                    n5aVar3.d = document;
                    contains = hashSet.contains(Long.valueOf(document.id));
                } else {
                    gm gmVar = new gm(l.longValue(), (Paint.FontMetricsInt) null);
                    n5aVar3.e = gmVar;
                    n5aVar3.d = gmVar.document;
                    contains = hashSet.contains(l);
                }
                vl vlVar2 = (vl) r4aVar.l3.get(n5aVar3.e.getDocumentId());
                if (vlVar2 == null) {
                    cacheType = e6aVar.getCacheType();
                    vlVar2 = vl.m(i6, n5aVar3.e.getDocumentId(), null, cacheType);
                    r4aVar.l3.put(n5aVar3.e.getDocumentId(), vlVar2);
                }
                n5aVar3.setDrawable(vlVar2);
            }
            n5aVar3.d(contains, false);
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        View n5aVar;
        boolean z;
        e6a e6aVar = this.s;
        if (i == 6) {
            Context context = e6aVar.getContext();
            if (e6aVar.a0 == 6) {
                z = true;
            } else {
                z = false;
            }
            n5aVar = new j5a(e6aVar, context, z);
        } else if (i == 7) {
            n5aVar = new u72(e6aVar.getContext(), (byte) 25);
            n5aVar.setTag("searchbox");
        } else {
            n5aVar = new n5a(e6aVar, e6aVar.getContext());
        }
        if (e6aVar.g()) {
            n5aVar.setScaleX(0.0f);
            n5aVar.setScaleY(0.0f);
        }
        return new vc9(n5aVar);
    }
}
