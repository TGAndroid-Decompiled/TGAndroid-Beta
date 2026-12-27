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
public final class aja extends no9 {
    public int c;
    public int d;
    public int h;
    public final pja s;
    public int e = -1;
    public int f = -1;
    public int n = 1;
    public final ArrayList r = new ArrayList();

    public aja(pja pjaVar) {
        this.s = pjaVar;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
        if (i != 3 && i != 4) {
            return false;
        }
        return true;
    }

    public final void E(boolean z) {
        pja pjaVar = this.s;
        int i = pjaVar.d0;
        ArrayList arrayList = this.r;
        new ArrayList(arrayList);
        this.h = -1;
        this.c = -1;
        boolean z2 = false;
        this.n = 0;
        arrayList.clear();
        ArrayList arrayList2 = pjaVar.F1;
        if (arrayList2 != null) {
            if (i == 4 && !arrayList2.isEmpty()) {
                int i2 = this.n;
                this.n = i2 + 1;
                this.e = i2;
                arrayList.add(1);
            }
            this.d = this.n;
            for (int i3 = 0; i3 < pjaVar.F1.size(); i3++) {
                this.n++;
                arrayList.add(Integer.valueOf(Objects.hash(-4342, pjaVar.F1.get(i3))));
            }
        }
        if (i == 14) {
            ArrayList arrayList3 = pjaVar.G1;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                int i4 = this.n;
                this.n = i4 + 1;
                this.f = i4;
                arrayList.add(2);
                this.c = this.n;
                for (int i5 = 0; i5 < pjaVar.G1.size(); i5++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, pjaVar.G1.get(i5))));
                }
            }
        } else {
            ArrayList arrayList4 = pjaVar.H1;
            if (arrayList4 != null) {
                if (i == 4 && !arrayList4.isEmpty()) {
                    int i6 = this.n;
                    this.n = i6 + 1;
                    this.f = i6;
                    arrayList.add(2);
                }
                this.c = this.n;
                for (int i7 = 0; i7 < pjaVar.H1.size(); i7++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, pjaVar.H1.get(i7))));
                }
            }
        }
        ArrayList arrayList5 = pjaVar.I1;
        if (arrayList5 != null) {
            int i8 = this.n;
            this.h = i8;
            this.n = arrayList5.size() + i8;
        }
        f();
        if (pjaVar.D1 && this.n == 0) {
            z2 = true;
        }
        if (pjaVar.L1 != z2) {
            pjaVar.L1 = z2;
            ValueAnimator valueAnimator = pjaVar.M1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            pjaVar.M1 = ofFloat;
            ofFloat.addUpdateListener(new wha(pjaVar, z2, (byte) 1));
            pjaVar.M1.addListener(new jia(pjaVar, z2, (byte) 1));
            pjaVar.M1.setInterpolator(d93.h);
            pjaVar.M1.setDuration(100L);
            pjaVar.M1.start();
            if (z2) {
                pja.C(pjaVar.c0, pjaVar.p0);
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
        pja pjaVar = this.s;
        int i3 = pjaVar.d0;
        if (i != this.e && i != this.f) {
            if (i3 == 14) {
                ArrayList arrayList = pjaVar.G1;
                if (arrayList != null && i >= (i2 = this.c) && i - i2 < arrayList.size()) {
                    return 4;
                }
            } else {
                int i4 = this.c;
                if (i > i4 && (i - i4) - 1 < pjaVar.H1.size()) {
                    return 5;
                }
            }
            ArrayList arrayList2 = pjaVar.F1;
            if (arrayList2 != null) {
                int i5 = this.d;
                if (i <= i5 || (i - i5) - 1 >= arrayList2.size() || (i3 != 13 && ((jm9) pjaVar.F1.get((i - this.d) - 1)).g == 0)) {
                    int i6 = i - this.h;
                    if (i6 >= 0 && i6 < pjaVar.I1.size()) {
                        if (!(pjaVar.I1.get(i - this.h) instanceof mja)) {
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
    public final void t(pp9 pp9Var, int i) {
        TLRPC.Document document;
        Long l;
        int i2;
        boolean contains;
        int cacheType;
        int i3;
        jm9 jm9Var;
        int cacheType2;
        int i4;
        int indexOf;
        pja pjaVar = this.s;
        HashSet hashSet = pjaVar.O;
        int i5 = pjaVar.d0;
        int i6 = pjaVar.c0;
        dia diaVar = pjaVar.m0;
        int i7 = pp9Var.f;
        View view = pp9Var.a;
        if (i7 == 6) {
            via viaVar = (via) view;
            ArrayList arrayList = pjaVar.I1;
            if (arrayList != null && (i4 = i - this.h) >= 0 && i4 < arrayList.size()) {
                TLRPC.Document document2 = (TLRPC.Document) pjaVar.I1.get(i - this.h);
                if (document2 instanceof mja) {
                    CharSequence charSequence = ((mja) document2).a;
                    String str = pjaVar.E1;
                    viaVar.getClass();
                    if (charSequence != null && str != null && (indexOf = charSequence.toString().toLowerCase().indexOf(str.toLowerCase())) >= 0) {
                        SpannableString spannableString = new SpannableString(charSequence);
                        spannableString.setSpan(new ForegroundColorSpan(ord.u0(ord.Gf, viaVar.f.d1)), indexOf, str.length() + indexOf, 33);
                        charSequence = spannableString;
                    }
                    viaVar.a.setText(charSequence);
                    viaVar.b(false);
                }
            } else if (i == this.e) {
                viaVar.a(qo6.M0(2131751119, null), false);
            } else if (i5 == 14) {
                viaVar.a(qo6.M0(2131744329, null), false);
            } else {
                viaVar.a(qo6.M0(2131754751, null), false);
            }
            viaVar.c.setVisibility(8);
        } else if (i7 == 5) {
            TLRPC.Document document3 = (TLRPC.Document) pjaVar.H1.get((i - this.c) - 1);
            zia ziaVar = (zia) view;
            ziaVar.a(diaVar);
            ziaVar.f.Y(oz5.b(document3), "100_100_firstframe", null, null, bw3.f(document3, ord.g6, 0.2f, null), 0L, "tgs", document3, 0);
            ziaVar.S = true;
            ziaVar.d = document3;
            ziaVar.e = null;
        } else if (i7 == 4) {
            zia ziaVar2 = (zia) view;
            ziaVar2.c = i;
            ImageReceiver imageReceiver = ziaVar2.h;
            ArrayList arrayList2 = pjaVar.F1;
            if (arrayList2 != null && i >= 0 && i < arrayList2.size()) {
                jm9Var = (jm9) pjaVar.F1.get(i);
            } else {
                ArrayList arrayList3 = pjaVar.G1;
                if (arrayList3 != null && i >= (i3 = this.c) && i - i3 < arrayList3.size()) {
                    jm9Var = (jm9) pjaVar.G1.get(i - this.c);
                } else {
                    return;
                }
            }
            if (ziaVar2.f == null) {
                ImageReceiver imageReceiver2 = new ImageReceiver(ziaVar2);
                ziaVar2.f = imageReceiver2;
                imageReceiver2.l0(7);
                ziaVar2.f.H();
            }
            ziaVar2.f.o0(diaVar);
            ziaVar2.x = jm9Var;
            ziaVar2.y = false;
            ziaVar2.d(pjaVar.N.contains(jm9Var), false);
            ziaVar2.b = false;
            ziaVar2.invalidate();
            if (i5 == 13) {
                ziaVar2.setDrawable(p24.g(jm9Var.f));
            } else if (!jm9Var.b && jm9Var.f != null) {
                ziaVar2.r = true;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) q57.e0(i6).r.get(jm9Var.f);
                if (tL_availableReaction != null) {
                    j0c f = bw3.f(tL_availableReaction.activate_animation, ord.g6, 0.2f, null);
                    boolean e = il6.e(8200);
                    ImageReceiver imageReceiver3 = ziaVar2.f;
                    TLRPC.Document document4 = tL_availableReaction.select_animation;
                    if (!e) {
                        imageReceiver3.Y(oz5.b(document4), "60_60_firstframe", null, null, f, 0L, "tgs", jm9Var, 0);
                    } else {
                        jm9 jm9Var2 = jm9Var;
                        imageReceiver3.X(oz5.b(document4), "60_60_pcache", oz5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", jm9Var2, 0);
                        jm9Var = jm9Var2;
                    }
                    q57.e0(i6);
                    q57.p1(imageReceiver, oz5.b(tL_availableReaction.around_animation), fm9.a());
                } else {
                    ziaVar2.f.f();
                    imageReceiver.f();
                }
                ziaVar2.e = null;
                ziaVar2.d = null;
                ziaVar2.setDrawable(null);
                yia yiaVar = ziaVar2.L;
                if (yiaVar != null) {
                    yiaVar.setVisibility(8);
                    ziaVar2.L.setImageReceiver(null);
                }
                if (tL_availableReaction == null && jm9Var.b) {
                    ziaVar2.setDrawable(p24.g(jm9Var.f));
                }
            } else {
                ziaVar2.r = false;
                ziaVar2.e = new ao(jm9Var.g, (Paint.FontMetricsInt) null);
                ziaVar2.d = null;
                ziaVar2.f.f();
                imageReceiver.f();
                pn pnVar = (pn) diaVar.m3.get(ziaVar2.e.getDocumentId());
                if (pnVar == null) {
                    cacheType2 = pjaVar.getCacheType();
                    pnVar = pn.m(i6, ziaVar2.e.getDocumentId(), null, cacheType2);
                    diaVar.m3.put(ziaVar2.e.getDocumentId(), pnVar);
                }
                ziaVar2.setDrawable(pnVar);
            }
            if (!mfe.h(i6).p() && i5 == 14 && jm9Var.b && jm9Var.d) {
                ziaVar2.b();
                ziaVar2.L.setVisibility(0);
                ziaVar2.setEmojicon(null);
                return;
            }
            if (jm9Var.e) {
                ziaVar2.setEmojicon(jm9Var.f);
            } else {
                ziaVar2.setEmojicon(null);
            }
            yia yiaVar2 = ziaVar2.L;
            if (yiaVar2 != null) {
                yiaVar2.setVisibility(4);
            }
        } else if (i7 == 3) {
            zia ziaVar3 = (zia) view;
            ziaVar3.a = false;
            ziaVar3.c = i;
            ziaVar3.setPadding(an.M(1.0f), an.M(1.0f), an.M(1.0f), an.M(1.0f));
            ziaVar3.setDrawable(null);
            ArrayList arrayList4 = pjaVar.F1;
            if (arrayList4 != null && i >= 0 && i < arrayList4.size()) {
                jm9 jm9Var3 = (jm9) pjaVar.F1.get(i);
                ziaVar3.x = jm9Var3;
                long j = jm9Var3.g;
                if (j == 0) {
                    boolean contains2 = pjaVar.N.contains(jm9Var3);
                    ziaVar3.y = true;
                    ziaVar3.setDrawable(p24.g(jm9Var3.f));
                    ziaVar3.d(contains2, false);
                    return;
                }
                l = Long.valueOf(j);
                if (i5 == 14 && !mfe.h(i6).p() && jm9Var3.b && jm9Var3.d) {
                    ziaVar3.b();
                    ziaVar3.L.setVisibility(0);
                } else {
                    yia yiaVar3 = ziaVar3.L;
                    if (yiaVar3 != null) {
                        yiaVar3.setVisibility(4);
                    }
                }
                document = null;
            } else {
                ArrayList arrayList5 = pjaVar.I1;
                if (arrayList5 != null && (i2 = i - this.h) >= 0 && i2 < arrayList5.size()) {
                    document = (TLRPC.Document) pjaVar.I1.get(i - this.h);
                    if (!(document instanceof mja)) {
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
                    ziaVar3.e = new ao(document, (Paint.FontMetricsInt) null);
                    ziaVar3.d = document;
                    contains = hashSet.contains(Long.valueOf(document.id));
                } else {
                    ao aoVar = new ao(l.longValue(), (Paint.FontMetricsInt) null);
                    ziaVar3.e = aoVar;
                    ziaVar3.d = aoVar.document;
                    contains = hashSet.contains(l);
                }
                pn pnVar2 = (pn) diaVar.m3.get(ziaVar3.e.getDocumentId());
                if (pnVar2 == null) {
                    cacheType = pjaVar.getCacheType();
                    pnVar2 = pn.m(i6, ziaVar3.e.getDocumentId(), null, cacheType);
                    diaVar.m3.put(ziaVar3.e.getDocumentId(), pnVar2);
                }
                ziaVar3.setDrawable(pnVar2);
            }
            ziaVar3.d(contains, false);
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        View ziaVar;
        ValueAnimator valueAnimator;
        boolean z;
        pja pjaVar = this.s;
        if (i == 6) {
            Context context = pjaVar.getContext();
            if (pjaVar.d0 == 6) {
                z = true;
            } else {
                z = false;
            }
            ziaVar = new via(pjaVar, context, z);
        } else if (i == 7) {
            ziaVar = new ga2(pjaVar.getContext(), (byte) 25);
            ziaVar.setTag("searchbox");
        } else {
            ziaVar = new zia(pjaVar, pjaVar.getContext());
        }
        if (pjaVar.a0 || ((valueAnimator = pjaVar.Z1) != null && valueAnimator.isRunning())) {
            ziaVar.setScaleX(0.0f);
            ziaVar.setScaleY(0.0f);
        }
        return new pp9(ziaVar);
    }
}
