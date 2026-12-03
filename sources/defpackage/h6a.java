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
public final class h6a extends kc9 {
    public int c;
    public int d;
    public int h;
    public final x6a s;
    public int e = -1;
    public int f = -1;
    public int n = 1;
    public final ArrayList r = new ArrayList();

    public h6a(x6a x6aVar) {
        this.s = x6aVar;
    }

    @Override
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
        if (i != 3 && i != 4) {
            return false;
        }
        return true;
    }

    public final void E(boolean z) {
        x6a x6aVar = this.s;
        int i = x6aVar.a0;
        ArrayList arrayList = this.r;
        new ArrayList(arrayList);
        this.h = -1;
        this.c = -1;
        boolean z2 = false;
        this.n = 0;
        arrayList.clear();
        ArrayList arrayList2 = x6aVar.C1;
        if (arrayList2 != null) {
            if (i == 4 && !arrayList2.isEmpty()) {
                int i2 = this.n;
                this.n = i2 + 1;
                this.e = i2;
                arrayList.add(1);
            }
            this.d = this.n;
            for (int i3 = 0; i3 < x6aVar.C1.size(); i3++) {
                this.n++;
                arrayList.add(Integer.valueOf(Objects.hash(-4342, x6aVar.C1.get(i3))));
            }
        }
        if (i == 14) {
            ArrayList arrayList3 = x6aVar.D1;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                int i4 = this.n;
                this.n = i4 + 1;
                this.f = i4;
                arrayList.add(2);
                this.c = this.n;
                for (int i5 = 0; i5 < x6aVar.D1.size(); i5++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, x6aVar.D1.get(i5))));
                }
            }
        } else {
            ArrayList arrayList4 = x6aVar.E1;
            if (arrayList4 != null) {
                if (i == 4 && !arrayList4.isEmpty()) {
                    int i6 = this.n;
                    this.n = i6 + 1;
                    this.f = i6;
                    arrayList.add(2);
                }
                this.c = this.n;
                for (int i7 = 0; i7 < x6aVar.E1.size(); i7++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, x6aVar.E1.get(i7))));
                }
            }
        }
        ArrayList arrayList5 = x6aVar.F1;
        if (arrayList5 != null) {
            int i8 = this.n;
            this.h = i8;
            this.n = arrayList5.size() + i8;
        }
        f();
        if (x6aVar.A1 && this.n == 0) {
            z2 = true;
        }
        if (x6aVar.I1 != z2) {
            x6aVar.I1 = z2;
            ValueAnimator valueAnimator = x6aVar.J1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            x6aVar.J1 = ofFloat;
            ofFloat.addUpdateListener(new d5a(x6aVar, z2, (byte) 1));
            x6aVar.J1.addListener(new q5a(x6aVar, z2, (byte) 1));
            x6aVar.J1.setInterpolator(j63.h);
            x6aVar.J1.setDuration(100L);
            x6aVar.J1.start();
            if (z2) {
                x6a.D(x6aVar.W, x6aVar.m0);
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
        x6a x6aVar = this.s;
        int i3 = x6aVar.a0;
        if (i != this.e && i != this.f) {
            if (i3 == 14) {
                ArrayList arrayList = x6aVar.D1;
                if (arrayList != null && i >= (i2 = this.c) && i - i2 < arrayList.size()) {
                    return 4;
                }
            } else {
                int i4 = this.c;
                if (i > i4 && (i - i4) - 1 < x6aVar.E1.size()) {
                    return 5;
                }
            }
            ArrayList arrayList2 = x6aVar.C1;
            if (arrayList2 != null) {
                int i5 = this.d;
                if (i <= i5 || (i - i5) - 1 >= arrayList2.size() || (i3 != 13 && ((ea9) x6aVar.C1.get((i - this.d) - 1)).g == 0)) {
                    int i6 = i - this.h;
                    if (i6 >= 0 && i6 < x6aVar.F1.size()) {
                        if (!(x6aVar.F1.get(i - this.h) instanceof u6a)) {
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
    public final void t(od9 od9Var, int i) {
        TLRPC.Document document;
        Long l;
        int i2;
        boolean contains;
        int cacheType;
        int i3;
        ea9 ea9Var;
        int cacheType2;
        int i4;
        int indexOf;
        x6a x6aVar = this.s;
        HashSet hashSet = x6aVar.L;
        int i5 = x6aVar.a0;
        int i6 = x6aVar.W;
        k5a k5aVar = x6aVar.j0;
        int i7 = od9Var.f;
        View view = od9Var.a;
        if (i7 == 6) {
            c6a c6aVar = (c6a) view;
            ArrayList arrayList = x6aVar.F1;
            if (arrayList != null && (i4 = i - this.h) >= 0 && i4 < arrayList.size()) {
                TLRPC.Document document2 = (TLRPC.Document) x6aVar.F1.get(i - this.h);
                if (document2 instanceof u6a) {
                    CharSequence charSequence = ((u6a) document2).a;
                    String str = x6aVar.B1;
                    c6aVar.getClass();
                    if (charSequence != null && str != null && (indexOf = charSequence.toString().toLowerCase().indexOf(str.toLowerCase())) >= 0) {
                        SpannableString spannableString = new SpannableString(charSequence);
                        spannableString.setSpan(new ForegroundColorSpan(wtb.v0(wtb.Mf, c6aVar.f.a1)), indexOf, str.length() + indexOf, 33);
                        charSequence = spannableString;
                    }
                    c6aVar.a.setText(charSequence);
                    c6aVar.b(false);
                }
            } else if (i == this.e) {
                c6aVar.a(of6.M0(2131751153, null), false);
            } else if (i5 == 14) {
                c6aVar.a(of6.M0(2131744519, null), false);
            } else {
                c6aVar.a(of6.M0(2131754751, null), false);
            }
            c6aVar.c.setVisibility(8);
        } else if (i7 == 5) {
            TLRPC.Document document3 = (TLRPC.Document) x6aVar.E1.get((i - this.c) - 1);
            g6a g6aVar = (g6a) view;
            g6aVar.a(k5aVar);
            g6aVar.h.Z(cr5.b(document3), "100_100_firstframe", null, null, mr3.f(document3, wtb.m6, 0.2f, null), 0L, "tgs", document3, 0);
            g6aVar.R = true;
            g6aVar.d = document3;
            g6aVar.e = null;
        } else if (i7 == 4) {
            g6a g6aVar2 = (g6a) view;
            g6aVar2.c = i;
            ImageReceiver imageReceiver = g6aVar2.n;
            ArrayList arrayList2 = x6aVar.C1;
            if (arrayList2 != null && i >= 0 && i < arrayList2.size()) {
                ea9Var = (ea9) x6aVar.C1.get(i);
            } else {
                ArrayList arrayList3 = x6aVar.D1;
                if (arrayList3 != null && i >= (i3 = this.c) && i - i3 < arrayList3.size()) {
                    ea9Var = (ea9) x6aVar.D1.get(i - this.c);
                } else {
                    return;
                }
            }
            if (g6aVar2.h == null) {
                ImageReceiver imageReceiver2 = new ImageReceiver(g6aVar2);
                g6aVar2.h = imageReceiver2;
                imageReceiver2.m0(7);
                g6aVar2.h.I();
            }
            g6aVar2.h.p0(k5aVar);
            g6aVar2.y = ea9Var;
            g6aVar2.E = false;
            g6aVar2.d(x6aVar.K.contains(ea9Var), false);
            g6aVar2.b = false;
            g6aVar2.invalidate();
            if (i5 == 13) {
                g6aVar2.setDrawable(sx3.g(ea9Var.f));
            } else if (!ea9Var.b && ea9Var.f != null) {
                g6aVar2.s = true;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) gw6.d0(i6).r.get(ea9Var.f);
                if (tL_availableReaction != null) {
                    bmb f = mr3.f(tL_availableReaction.activate_animation, wtb.m6, 0.2f, null);
                    boolean e = fc6.e(8200);
                    ImageReceiver imageReceiver3 = g6aVar2.h;
                    TLRPC.Document document4 = tL_availableReaction.select_animation;
                    if (!e) {
                        imageReceiver3.Z(cr5.b(document4), "60_60_firstframe", null, null, f, 0L, "tgs", ea9Var, 0);
                    } else {
                        ea9 ea9Var2 = ea9Var;
                        imageReceiver3.Y(cr5.b(document4), "60_60_pcache", cr5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", ea9Var2, 0);
                        ea9Var = ea9Var2;
                    }
                    gw6.d0(i6);
                    gw6.o1(imageReceiver, cr5.b(tL_availableReaction.around_animation), aa9.a());
                } else {
                    g6aVar2.h.f();
                    imageReceiver.f();
                }
                g6aVar2.e = null;
                g6aVar2.d = null;
                g6aVar2.setDrawable(null);
                f6a f6aVar = g6aVar2.K;
                if (f6aVar != null) {
                    f6aVar.setVisibility(8);
                    g6aVar2.K.setImageReceiver(null);
                }
                if (tL_availableReaction == null && ea9Var.b) {
                    g6aVar2.setDrawable(sx3.g(ea9Var.f));
                }
            } else {
                g6aVar2.s = false;
                g6aVar2.e = new om(ea9Var.g, (Paint.FontMetricsInt) null);
                g6aVar2.d = null;
                g6aVar2.h.f();
                imageReceiver.f();
                dm dmVar = (dm) k5aVar.l3.get(g6aVar2.e.getDocumentId());
                if (dmVar == null) {
                    cacheType2 = x6aVar.getCacheType();
                    dmVar = dm.m(i6, g6aVar2.e.getDocumentId(), null, cacheType2);
                    k5aVar.l3.put(g6aVar2.e.getDocumentId(), dmVar);
                }
                g6aVar2.setDrawable(dmVar);
            }
            if (!xgc.h(i6).p() && i5 == 14 && ea9Var.b && ea9Var.d) {
                g6aVar2.b();
                g6aVar2.K.setVisibility(0);
                g6aVar2.setEmojicon(null);
                return;
            }
            if (ea9Var.e) {
                g6aVar2.setEmojicon(ea9Var.f);
            } else {
                g6aVar2.setEmojicon(null);
            }
            f6a f6aVar2 = g6aVar2.K;
            if (f6aVar2 != null) {
                f6aVar2.setVisibility(4);
            }
        } else if (i7 == 3) {
            g6a g6aVar3 = (g6a) view;
            g6aVar3.a = false;
            g6aVar3.c = i;
            g6aVar3.setPadding(ol.M(1.0f), ol.M(1.0f), ol.M(1.0f), ol.M(1.0f));
            g6aVar3.setDrawable(null);
            ArrayList arrayList4 = x6aVar.C1;
            if (arrayList4 != null && i >= 0 && i < arrayList4.size()) {
                ea9 ea9Var3 = (ea9) x6aVar.C1.get(i);
                g6aVar3.y = ea9Var3;
                long j = ea9Var3.g;
                if (j == 0) {
                    boolean contains2 = x6aVar.K.contains(ea9Var3);
                    g6aVar3.E = true;
                    g6aVar3.setDrawable(sx3.g(ea9Var3.f));
                    g6aVar3.d(contains2, false);
                    return;
                }
                l = Long.valueOf(j);
                if (i5 == 14 && !xgc.h(i6).p() && ea9Var3.b && ea9Var3.d) {
                    g6aVar3.b();
                    g6aVar3.K.setVisibility(0);
                } else {
                    f6a f6aVar3 = g6aVar3.K;
                    if (f6aVar3 != null) {
                        f6aVar3.setVisibility(4);
                    }
                }
                document = null;
            } else {
                ArrayList arrayList5 = x6aVar.F1;
                if (arrayList5 != null && (i2 = i - this.h) >= 0 && i2 < arrayList5.size()) {
                    document = (TLRPC.Document) x6aVar.F1.get(i - this.h);
                    if (!(document instanceof u6a)) {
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
                    g6aVar3.e = new om(document, (Paint.FontMetricsInt) null);
                    g6aVar3.d = document;
                    contains = hashSet.contains(Long.valueOf(document.id));
                } else {
                    om omVar = new om(l.longValue(), (Paint.FontMetricsInt) null);
                    g6aVar3.e = omVar;
                    g6aVar3.d = omVar.document;
                    contains = hashSet.contains(l);
                }
                dm dmVar2 = (dm) k5aVar.l3.get(g6aVar3.e.getDocumentId());
                if (dmVar2 == null) {
                    cacheType = x6aVar.getCacheType();
                    dmVar2 = dm.m(i6, g6aVar3.e.getDocumentId(), null, cacheType);
                    k5aVar.l3.put(g6aVar3.e.getDocumentId(), dmVar2);
                }
                g6aVar3.setDrawable(dmVar2);
            }
            g6aVar3.d(contains, false);
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        View g6aVar;
        boolean z;
        x6a x6aVar = this.s;
        if (i == 6) {
            Context context = x6aVar.getContext();
            if (x6aVar.a0 == 6) {
                z = true;
            } else {
                z = false;
            }
            g6aVar = new c6a(x6aVar, context, z);
        } else if (i == 7) {
            g6aVar = new h82(x6aVar.getContext(), (byte) 25);
            g6aVar.setTag("searchbox");
        } else {
            g6aVar = new g6a(x6aVar, x6aVar.getContext());
        }
        if (x6aVar.g()) {
            g6aVar.setScaleX(0.0f);
            g6aVar.setScaleY(0.0f);
        }
        return new od9(g6aVar);
    }
}
