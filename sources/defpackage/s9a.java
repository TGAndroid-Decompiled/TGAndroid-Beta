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
public final class s9a extends zf9 {
    public int c;
    public int d;
    public int h;
    public final jaa s;
    public int e = -1;
    public int f = -1;
    public int n = 1;
    public final ArrayList r = new ArrayList();

    public s9a(jaa jaaVar) {
        this.s = jaaVar;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
        if (i != 3 && i != 4) {
            return false;
        }
        return true;
    }

    public final void E(boolean z) {
        jaa jaaVar = this.s;
        int i = jaaVar.a0;
        ArrayList arrayList = this.r;
        new ArrayList(arrayList);
        this.h = -1;
        this.c = -1;
        boolean z2 = false;
        this.n = 0;
        arrayList.clear();
        ArrayList arrayList2 = jaaVar.C1;
        if (arrayList2 != null) {
            if (i == 4 && !arrayList2.isEmpty()) {
                int i2 = this.n;
                this.n = i2 + 1;
                this.e = i2;
                arrayList.add(1);
            }
            this.d = this.n;
            for (int i3 = 0; i3 < jaaVar.C1.size(); i3++) {
                this.n++;
                arrayList.add(Integer.valueOf(Objects.hash(-4342, jaaVar.C1.get(i3))));
            }
        }
        if (i == 14) {
            ArrayList arrayList3 = jaaVar.D1;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                int i4 = this.n;
                this.n = i4 + 1;
                this.f = i4;
                arrayList.add(2);
                this.c = this.n;
                for (int i5 = 0; i5 < jaaVar.D1.size(); i5++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, jaaVar.D1.get(i5))));
                }
            }
        } else {
            ArrayList arrayList4 = jaaVar.E1;
            if (arrayList4 != null) {
                if (i == 4 && !arrayList4.isEmpty()) {
                    int i6 = this.n;
                    this.n = i6 + 1;
                    this.f = i6;
                    arrayList.add(2);
                }
                this.c = this.n;
                for (int i7 = 0; i7 < jaaVar.E1.size(); i7++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, jaaVar.E1.get(i7))));
                }
            }
        }
        ArrayList arrayList5 = jaaVar.F1;
        if (arrayList5 != null) {
            int i8 = this.n;
            this.h = i8;
            this.n = arrayList5.size() + i8;
        }
        f();
        if (jaaVar.A1 && this.n == 0) {
            z2 = true;
        }
        if (jaaVar.I1 != z2) {
            jaaVar.I1 = z2;
            ValueAnimator valueAnimator = jaaVar.J1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            jaaVar.J1 = ofFloat;
            ofFloat.addUpdateListener(new o8a(jaaVar, z2, (byte) 1));
            jaaVar.J1.addListener(new b9a(jaaVar, z2, (byte) 1));
            jaaVar.J1.setInterpolator(f73.h);
            jaaVar.J1.setDuration(100L);
            jaaVar.J1.start();
            if (z2) {
                jaa.D(jaaVar.W, jaaVar.m0);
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
        jaa jaaVar = this.s;
        int i3 = jaaVar.a0;
        if (i != this.e && i != this.f) {
            if (i3 == 14) {
                ArrayList arrayList = jaaVar.D1;
                if (arrayList != null && i >= (i2 = this.c) && i - i2 < arrayList.size()) {
                    return 4;
                }
            } else {
                int i4 = this.c;
                if (i > i4 && (i - i4) - 1 < jaaVar.E1.size()) {
                    return 5;
                }
            }
            ArrayList arrayList2 = jaaVar.C1;
            if (arrayList2 != null) {
                int i5 = this.d;
                if (i <= i5 || (i - i5) - 1 >= arrayList2.size() || (i3 != 13 && ((ud9) jaaVar.C1.get((i - this.d) - 1)).g == 0)) {
                    int i6 = i - this.h;
                    if (i6 >= 0 && i6 < jaaVar.F1.size()) {
                        if (!(jaaVar.F1.get(i - this.h) instanceof gaa)) {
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
    public final void t(bh9 bh9Var, int i) {
        TLRPC.Document document;
        Long l;
        int i2;
        boolean contains;
        int cacheType;
        int i3;
        ud9 ud9Var;
        int cacheType2;
        int i4;
        int indexOf;
        jaa jaaVar = this.s;
        HashSet hashSet = jaaVar.L;
        int i5 = jaaVar.a0;
        int i6 = jaaVar.W;
        v8a v8aVar = jaaVar.j0;
        int i7 = bh9Var.f;
        View view = bh9Var.a;
        if (i7 == 6) {
            n9a n9aVar = (n9a) view;
            ArrayList arrayList = jaaVar.F1;
            if (arrayList != null && (i4 = i - this.h) >= 0 && i4 < arrayList.size()) {
                TLRPC.Document document2 = (TLRPC.Document) jaaVar.F1.get(i - this.h);
                if (document2 instanceof gaa) {
                    CharSequence charSequence = ((gaa) document2).a;
                    String str = jaaVar.B1;
                    n9aVar.getClass();
                    if (charSequence != null && str != null && (indexOf = charSequence.toString().toLowerCase().indexOf(str.toLowerCase())) >= 0) {
                        SpannableString spannableString = new SpannableString(charSequence);
                        spannableString.setSpan(new ForegroundColorSpan(vxb.u0(vxb.Gf, n9aVar.f.a1)), indexOf, str.length() + indexOf, 33);
                        charSequence = spannableString;
                    }
                    n9aVar.a.setText(charSequence);
                    n9aVar.b(false);
                }
            } else if (i == this.e) {
                n9aVar.a(fi6.M0(2131751155, null), false);
            } else if (i5 == 14) {
                n9aVar.a(fi6.M0(2131744436, null), false);
            } else {
                n9aVar.a(fi6.M0(2131754751, null), false);
            }
            n9aVar.c.setVisibility(8);
        } else if (i7 == 5) {
            TLRPC.Document document3 = (TLRPC.Document) jaaVar.E1.get((i - this.c) - 1);
            r9a r9aVar = (r9a) view;
            r9aVar.a(v8aVar);
            r9aVar.h.Z(qt5.b(document3), "100_100_firstframe", null, null, is3.f(document3, vxb.g6, 0.2f, null), 0L, "tgs", document3, 0);
            r9aVar.R = true;
            r9aVar.d = document3;
            r9aVar.e = null;
        } else if (i7 == 4) {
            r9a r9aVar2 = (r9a) view;
            r9aVar2.c = i;
            ImageReceiver imageReceiver = r9aVar2.n;
            ArrayList arrayList2 = jaaVar.C1;
            if (arrayList2 != null && i >= 0 && i < arrayList2.size()) {
                ud9Var = (ud9) jaaVar.C1.get(i);
            } else {
                ArrayList arrayList3 = jaaVar.D1;
                if (arrayList3 != null && i >= (i3 = this.c) && i - i3 < arrayList3.size()) {
                    ud9Var = (ud9) jaaVar.D1.get(i - this.c);
                } else {
                    return;
                }
            }
            if (r9aVar2.h == null) {
                ImageReceiver imageReceiver2 = new ImageReceiver(r9aVar2);
                r9aVar2.h = imageReceiver2;
                imageReceiver2.m0(7);
                r9aVar2.h.I();
            }
            r9aVar2.h.p0(v8aVar);
            r9aVar2.y = ud9Var;
            r9aVar2.E = false;
            r9aVar2.d(jaaVar.K.contains(ud9Var), false);
            r9aVar2.b = false;
            r9aVar2.invalidate();
            if (i5 == 13) {
                r9aVar2.setDrawable(oy3.g(ud9Var.f));
            } else if (!ud9Var.b && ud9Var.f != null) {
                r9aVar2.s = true;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) my6.d0(i6).r.get(ud9Var.f);
                if (tL_availableReaction != null) {
                    aqb f = is3.f(tL_availableReaction.activate_animation, vxb.g6, 0.2f, null);
                    boolean e = we6.e(8200);
                    ImageReceiver imageReceiver3 = r9aVar2.h;
                    TLRPC.Document document4 = tL_availableReaction.select_animation;
                    if (!e) {
                        imageReceiver3.Z(qt5.b(document4), "60_60_firstframe", null, null, f, 0L, "tgs", ud9Var, 0);
                    } else {
                        ud9 ud9Var2 = ud9Var;
                        imageReceiver3.Y(qt5.b(document4), "60_60_pcache", qt5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", ud9Var2, 0);
                        ud9Var = ud9Var2;
                    }
                    my6.d0(i6);
                    my6.o1(imageReceiver, qt5.b(tL_availableReaction.around_animation), qd9.a());
                } else {
                    r9aVar2.h.f();
                    imageReceiver.f();
                }
                r9aVar2.e = null;
                r9aVar2.d = null;
                r9aVar2.setDrawable(null);
                q9a q9aVar = r9aVar2.K;
                if (q9aVar != null) {
                    q9aVar.setVisibility(8);
                    r9aVar2.K.setImageReceiver(null);
                }
                if (tL_availableReaction == null && ud9Var.b) {
                    r9aVar2.setDrawable(oy3.g(ud9Var.f));
                }
            } else {
                r9aVar2.s = false;
                r9aVar2.e = new bn(ud9Var.g, (Paint.FontMetricsInt) null);
                r9aVar2.d = null;
                r9aVar2.h.f();
                imageReceiver.f();
                qm qmVar = (qm) v8aVar.m3.get(r9aVar2.e.getDocumentId());
                if (qmVar == null) {
                    cacheType2 = jaaVar.getCacheType();
                    qmVar = qm.m(i6, r9aVar2.e.getDocumentId(), null, cacheType2);
                    v8aVar.m3.put(r9aVar2.e.getDocumentId(), qmVar);
                }
                r9aVar2.setDrawable(qmVar);
            }
            if (!wkc.h(i6).p() && i5 == 14 && ud9Var.b && ud9Var.d) {
                r9aVar2.b();
                r9aVar2.K.setVisibility(0);
                r9aVar2.setEmojicon(null);
                return;
            }
            if (ud9Var.e) {
                r9aVar2.setEmojicon(ud9Var.f);
            } else {
                r9aVar2.setEmojicon(null);
            }
            q9a q9aVar2 = r9aVar2.K;
            if (q9aVar2 != null) {
                q9aVar2.setVisibility(4);
            }
        } else if (i7 == 3) {
            r9a r9aVar3 = (r9a) view;
            r9aVar3.a = false;
            r9aVar3.c = i;
            r9aVar3.setPadding(bm.M(1.0f), bm.M(1.0f), bm.M(1.0f), bm.M(1.0f));
            r9aVar3.setDrawable(null);
            ArrayList arrayList4 = jaaVar.C1;
            if (arrayList4 != null && i >= 0 && i < arrayList4.size()) {
                ud9 ud9Var3 = (ud9) jaaVar.C1.get(i);
                r9aVar3.y = ud9Var3;
                long j = ud9Var3.g;
                if (j == 0) {
                    boolean contains2 = jaaVar.K.contains(ud9Var3);
                    r9aVar3.E = true;
                    r9aVar3.setDrawable(oy3.g(ud9Var3.f));
                    r9aVar3.d(contains2, false);
                    return;
                }
                l = Long.valueOf(j);
                if (i5 == 14 && !wkc.h(i6).p() && ud9Var3.b && ud9Var3.d) {
                    r9aVar3.b();
                    r9aVar3.K.setVisibility(0);
                } else {
                    q9a q9aVar3 = r9aVar3.K;
                    if (q9aVar3 != null) {
                        q9aVar3.setVisibility(4);
                    }
                }
                document = null;
            } else {
                ArrayList arrayList5 = jaaVar.F1;
                if (arrayList5 != null && (i2 = i - this.h) >= 0 && i2 < arrayList5.size()) {
                    document = (TLRPC.Document) jaaVar.F1.get(i - this.h);
                    if (!(document instanceof gaa)) {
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
                    r9aVar3.e = new bn(document, (Paint.FontMetricsInt) null);
                    r9aVar3.d = document;
                    contains = hashSet.contains(Long.valueOf(document.id));
                } else {
                    bn bnVar = new bn(l.longValue(), (Paint.FontMetricsInt) null);
                    r9aVar3.e = bnVar;
                    r9aVar3.d = bnVar.document;
                    contains = hashSet.contains(l);
                }
                qm qmVar2 = (qm) v8aVar.m3.get(r9aVar3.e.getDocumentId());
                if (qmVar2 == null) {
                    cacheType = jaaVar.getCacheType();
                    qmVar2 = qm.m(i6, r9aVar3.e.getDocumentId(), null, cacheType);
                    v8aVar.m3.put(r9aVar3.e.getDocumentId(), qmVar2);
                }
                r9aVar3.setDrawable(qmVar2);
            }
            r9aVar3.d(contains, false);
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        View r9aVar;
        boolean z;
        jaa jaaVar = this.s;
        if (i == 6) {
            Context context = jaaVar.getContext();
            if (jaaVar.a0 == 6) {
                z = true;
            } else {
                z = false;
            }
            r9aVar = new n9a(jaaVar, context, z);
        } else if (i == 7) {
            r9aVar = new n82(jaaVar.getContext(), (byte) 25);
            r9aVar.setTag("searchbox");
        } else {
            r9aVar = new r9a(jaaVar, jaaVar.getContext());
        }
        if (jaaVar.g()) {
            r9aVar.setScaleX(0.0f);
            r9aVar.setScaleY(0.0f);
        }
        return new bh9(r9aVar);
    }
}
