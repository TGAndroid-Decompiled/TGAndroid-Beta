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
public final class s5a extends tb9 {
    public int c;
    public int d;
    public int h;
    public final i6a s;
    public int e = -1;
    public int f = -1;
    public int n = 1;
    public final ArrayList r = new ArrayList();

    public s5a(i6a i6aVar) {
        this.s = i6aVar;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
        if (i != 3 && i != 4) {
            return false;
        }
        return true;
    }

    public final void E(boolean z) {
        i6a i6aVar = this.s;
        int i = i6aVar.a0;
        ArrayList arrayList = this.r;
        new ArrayList(arrayList);
        this.h = -1;
        this.c = -1;
        boolean z2 = false;
        this.n = 0;
        arrayList.clear();
        ArrayList arrayList2 = i6aVar.C1;
        if (arrayList2 != null) {
            if (i == 4 && !arrayList2.isEmpty()) {
                int i2 = this.n;
                this.n = i2 + 1;
                this.e = i2;
                arrayList.add(1);
            }
            this.d = this.n;
            for (int i3 = 0; i3 < i6aVar.C1.size(); i3++) {
                this.n++;
                arrayList.add(Integer.valueOf(Objects.hash(-4342, i6aVar.C1.get(i3))));
            }
        }
        if (i == 14) {
            ArrayList arrayList3 = i6aVar.D1;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                int i4 = this.n;
                this.n = i4 + 1;
                this.f = i4;
                arrayList.add(2);
                this.c = this.n;
                for (int i5 = 0; i5 < i6aVar.D1.size(); i5++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, i6aVar.D1.get(i5))));
                }
            }
        } else {
            ArrayList arrayList4 = i6aVar.E1;
            if (arrayList4 != null) {
                if (i == 4 && !arrayList4.isEmpty()) {
                    int i6 = this.n;
                    this.n = i6 + 1;
                    this.f = i6;
                    arrayList.add(2);
                }
                this.c = this.n;
                for (int i7 = 0; i7 < i6aVar.E1.size(); i7++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, i6aVar.E1.get(i7))));
                }
            }
        }
        ArrayList arrayList5 = i6aVar.F1;
        if (arrayList5 != null) {
            int i8 = this.n;
            this.h = i8;
            this.n = arrayList5.size() + i8;
        }
        f();
        if (i6aVar.A1 && this.n == 0) {
            z2 = true;
        }
        if (i6aVar.I1 != z2) {
            i6aVar.I1 = z2;
            ValueAnimator valueAnimator = i6aVar.J1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            i6aVar.J1 = ofFloat;
            ofFloat.addUpdateListener(new o4a(i6aVar, z2, (byte) 1));
            i6aVar.J1.addListener(new b5a(i6aVar, z2, (byte) 1));
            i6aVar.J1.setInterpolator(q53.h);
            i6aVar.J1.setDuration(100L);
            i6aVar.J1.start();
            if (z2) {
                i6a.D(i6aVar.W, i6aVar.m0);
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
        i6a i6aVar = this.s;
        int i3 = i6aVar.a0;
        if (i != this.e && i != this.f) {
            if (i3 == 14) {
                ArrayList arrayList = i6aVar.D1;
                if (arrayList != null && i >= (i2 = this.c) && i - i2 < arrayList.size()) {
                    return 4;
                }
            } else {
                int i4 = this.c;
                if (i > i4 && (i - i4) - 1 < i6aVar.E1.size()) {
                    return 5;
                }
            }
            ArrayList arrayList2 = i6aVar.C1;
            if (arrayList2 != null) {
                int i5 = this.d;
                if (i <= i5 || (i - i5) - 1 >= arrayList2.size() || (i3 != 13 && ((o99) i6aVar.C1.get((i - this.d) - 1)).g == 0)) {
                    int i6 = i - this.h;
                    if (i6 >= 0 && i6 < i6aVar.F1.size()) {
                        if (!(i6aVar.F1.get(i - this.h) instanceof f6a)) {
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
    public final void t(zc9 zc9Var, int i) {
        TLRPC.Document document;
        Long l;
        int i2;
        boolean contains;
        int cacheType;
        int i3;
        o99 o99Var;
        int cacheType2;
        int i4;
        int indexOf;
        i6a i6aVar = this.s;
        HashSet hashSet = i6aVar.L;
        int i5 = i6aVar.a0;
        int i6 = i6aVar.W;
        v4a v4aVar = i6aVar.j0;
        int i7 = zc9Var.f;
        View view = zc9Var.a;
        if (i7 == 6) {
            n5a n5aVar = (n5a) view;
            ArrayList arrayList = i6aVar.F1;
            if (arrayList != null && (i4 = i - this.h) >= 0 && i4 < arrayList.size()) {
                TLRPC.Document document2 = (TLRPC.Document) i6aVar.F1.get(i - this.h);
                if (document2 instanceof f6a) {
                    CharSequence charSequence = ((f6a) document2).a;
                    String str = i6aVar.B1;
                    n5aVar.getClass();
                    if (charSequence != null && str != null && (indexOf = charSequence.toString().toLowerCase().indexOf(str.toLowerCase())) >= 0) {
                        SpannableString spannableString = new SpannableString(charSequence);
                        spannableString.setSpan(new ForegroundColorSpan(etb.v0(etb.Mf, n5aVar.f.a1)), indexOf, str.length() + indexOf, 33);
                        charSequence = spannableString;
                    }
                    n5aVar.a.setText(charSequence);
                    n5aVar.b(false);
                }
            } else if (i == this.e) {
                n5aVar.a(ue6.M0(2131751153, null), false);
            } else if (i5 == 14) {
                n5aVar.a(ue6.M0(2131744520, null), false);
            } else {
                n5aVar.a(ue6.M0(2131754751, null), false);
            }
            n5aVar.c.setVisibility(8);
        } else if (i7 == 5) {
            TLRPC.Document document3 = (TLRPC.Document) i6aVar.E1.get((i - this.c) - 1);
            r5a r5aVar = (r5a) view;
            r5aVar.a(v4aVar);
            r5aVar.h.Z(iq5.b(document3), "100_100_firstframe", null, null, rq3.f(document3, etb.m6, 0.2f, null), 0L, "tgs", document3, 0);
            r5aVar.R = true;
            r5aVar.d = document3;
            r5aVar.e = null;
        } else if (i7 == 4) {
            r5a r5aVar2 = (r5a) view;
            r5aVar2.c = i;
            ImageReceiver imageReceiver = r5aVar2.n;
            ArrayList arrayList2 = i6aVar.C1;
            if (arrayList2 != null && i >= 0 && i < arrayList2.size()) {
                o99Var = (o99) i6aVar.C1.get(i);
            } else {
                ArrayList arrayList3 = i6aVar.D1;
                if (arrayList3 != null && i >= (i3 = this.c) && i - i3 < arrayList3.size()) {
                    o99Var = (o99) i6aVar.D1.get(i - this.c);
                } else {
                    return;
                }
            }
            if (r5aVar2.h == null) {
                ImageReceiver imageReceiver2 = new ImageReceiver(r5aVar2);
                r5aVar2.h = imageReceiver2;
                imageReceiver2.m0(7);
                r5aVar2.h.I();
            }
            r5aVar2.h.p0(v4aVar);
            r5aVar2.y = o99Var;
            r5aVar2.E = false;
            r5aVar2.d(i6aVar.K.contains(o99Var), false);
            r5aVar2.b = false;
            r5aVar2.invalidate();
            if (i5 == 13) {
                r5aVar2.setDrawable(yw3.g(o99Var.f));
            } else if (!o99Var.b && o99Var.f != null) {
                r5aVar2.s = true;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) nv6.d0(i6).r.get(o99Var.f);
                if (tL_availableReaction != null) {
                    jlb f = rq3.f(tL_availableReaction.activate_animation, etb.m6, 0.2f, null);
                    boolean e = mb6.e(8200);
                    ImageReceiver imageReceiver3 = r5aVar2.h;
                    TLRPC.Document document4 = tL_availableReaction.select_animation;
                    if (!e) {
                        imageReceiver3.Z(iq5.b(document4), "60_60_firstframe", null, null, f, 0L, "tgs", o99Var, 0);
                    } else {
                        o99 o99Var2 = o99Var;
                        imageReceiver3.Y(iq5.b(document4), "60_60_pcache", iq5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", o99Var2, 0);
                        o99Var = o99Var2;
                    }
                    nv6.d0(i6);
                    nv6.o1(imageReceiver, iq5.b(tL_availableReaction.around_animation), k99.a());
                } else {
                    r5aVar2.h.f();
                    imageReceiver.f();
                }
                r5aVar2.e = null;
                r5aVar2.d = null;
                r5aVar2.setDrawable(null);
                q5a q5aVar = r5aVar2.K;
                if (q5aVar != null) {
                    q5aVar.setVisibility(8);
                    r5aVar2.K.setImageReceiver(null);
                }
                if (tL_availableReaction == null && o99Var.b) {
                    r5aVar2.setDrawable(yw3.g(o99Var.f));
                }
            } else {
                r5aVar2.s = false;
                r5aVar2.e = new gm(o99Var.g, (Paint.FontMetricsInt) null);
                r5aVar2.d = null;
                r5aVar2.h.f();
                imageReceiver.f();
                vl vlVar = (vl) v4aVar.l3.get(r5aVar2.e.getDocumentId());
                if (vlVar == null) {
                    cacheType2 = i6aVar.getCacheType();
                    vlVar = vl.m(i6, r5aVar2.e.getDocumentId(), null, cacheType2);
                    v4aVar.l3.put(r5aVar2.e.getDocumentId(), vlVar);
                }
                r5aVar2.setDrawable(vlVar);
            }
            if (!dgc.h(i6).p() && i5 == 14 && o99Var.b && o99Var.d) {
                r5aVar2.b();
                r5aVar2.K.setVisibility(0);
                r5aVar2.setEmojicon(null);
                return;
            }
            if (o99Var.e) {
                r5aVar2.setEmojicon(o99Var.f);
            } else {
                r5aVar2.setEmojicon(null);
            }
            q5a q5aVar2 = r5aVar2.K;
            if (q5aVar2 != null) {
                q5aVar2.setVisibility(4);
            }
        } else if (i7 == 3) {
            r5a r5aVar3 = (r5a) view;
            r5aVar3.a = false;
            r5aVar3.c = i;
            r5aVar3.setPadding(gl.M(1.0f), gl.M(1.0f), gl.M(1.0f), gl.M(1.0f));
            r5aVar3.setDrawable(null);
            ArrayList arrayList4 = i6aVar.C1;
            if (arrayList4 != null && i >= 0 && i < arrayList4.size()) {
                o99 o99Var3 = (o99) i6aVar.C1.get(i);
                r5aVar3.y = o99Var3;
                long j = o99Var3.g;
                if (j == 0) {
                    boolean contains2 = i6aVar.K.contains(o99Var3);
                    r5aVar3.E = true;
                    r5aVar3.setDrawable(yw3.g(o99Var3.f));
                    r5aVar3.d(contains2, false);
                    return;
                }
                l = Long.valueOf(j);
                if (i5 == 14 && !dgc.h(i6).p() && o99Var3.b && o99Var3.d) {
                    r5aVar3.b();
                    r5aVar3.K.setVisibility(0);
                } else {
                    q5a q5aVar3 = r5aVar3.K;
                    if (q5aVar3 != null) {
                        q5aVar3.setVisibility(4);
                    }
                }
                document = null;
            } else {
                ArrayList arrayList5 = i6aVar.F1;
                if (arrayList5 != null && (i2 = i - this.h) >= 0 && i2 < arrayList5.size()) {
                    document = (TLRPC.Document) i6aVar.F1.get(i - this.h);
                    if (!(document instanceof f6a)) {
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
                    r5aVar3.e = new gm(document, (Paint.FontMetricsInt) null);
                    r5aVar3.d = document;
                    contains = hashSet.contains(Long.valueOf(document.id));
                } else {
                    gm gmVar = new gm(l.longValue(), (Paint.FontMetricsInt) null);
                    r5aVar3.e = gmVar;
                    r5aVar3.d = gmVar.document;
                    contains = hashSet.contains(l);
                }
                vl vlVar2 = (vl) v4aVar.l3.get(r5aVar3.e.getDocumentId());
                if (vlVar2 == null) {
                    cacheType = i6aVar.getCacheType();
                    vlVar2 = vl.m(i6, r5aVar3.e.getDocumentId(), null, cacheType);
                    v4aVar.l3.put(r5aVar3.e.getDocumentId(), vlVar2);
                }
                r5aVar3.setDrawable(vlVar2);
            }
            r5aVar3.d(contains, false);
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        View r5aVar;
        boolean z;
        i6a i6aVar = this.s;
        if (i == 6) {
            Context context = i6aVar.getContext();
            if (i6aVar.a0 == 6) {
                z = true;
            } else {
                z = false;
            }
            r5aVar = new n5a(i6aVar, context, z);
        } else if (i == 7) {
            r5aVar = new u72(i6aVar.getContext(), (byte) 25);
            r5aVar.setTag("searchbox");
        } else {
            r5aVar = new r5a(i6aVar, i6aVar.getContext());
        }
        if (i6aVar.g()) {
            r5aVar.setScaleX(0.0f);
            r5aVar.setScaleY(0.0f);
        }
        return new zc9(r5aVar);
    }
}
