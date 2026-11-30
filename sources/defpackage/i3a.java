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
public final class i3a extends k99 {
    public int c;
    public int d;
    public int h;
    public final y3a s;
    public int e = -1;
    public int f = -1;
    public int n = 1;
    public final ArrayList r = new ArrayList();

    public i3a(y3a y3aVar) {
        this.s = y3aVar;
    }

    @Override
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
        if (i != 3 && i != 4) {
            return false;
        }
        return true;
    }

    public final void E(boolean z) {
        y3a y3aVar = this.s;
        int i = y3aVar.a0;
        ArrayList arrayList = this.r;
        new ArrayList(arrayList);
        this.h = -1;
        this.c = -1;
        boolean z2 = false;
        this.n = 0;
        arrayList.clear();
        ArrayList arrayList2 = y3aVar.C1;
        if (arrayList2 != null) {
            if (i == 4 && !arrayList2.isEmpty()) {
                int i2 = this.n;
                this.n = i2 + 1;
                this.e = i2;
                arrayList.add(1);
            }
            this.d = this.n;
            for (int i3 = 0; i3 < y3aVar.C1.size(); i3++) {
                this.n++;
                arrayList.add(Integer.valueOf(Objects.hash(-4342, y3aVar.C1.get(i3))));
            }
        }
        if (i == 14) {
            ArrayList arrayList3 = y3aVar.D1;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                int i4 = this.n;
                this.n = i4 + 1;
                this.f = i4;
                arrayList.add(2);
                this.c = this.n;
                for (int i5 = 0; i5 < y3aVar.D1.size(); i5++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, y3aVar.D1.get(i5))));
                }
            }
        } else {
            ArrayList arrayList4 = y3aVar.E1;
            if (arrayList4 != null) {
                if (i == 4 && !arrayList4.isEmpty()) {
                    int i6 = this.n;
                    this.n = i6 + 1;
                    this.f = i6;
                    arrayList.add(2);
                }
                this.c = this.n;
                for (int i7 = 0; i7 < y3aVar.E1.size(); i7++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, y3aVar.E1.get(i7))));
                }
            }
        }
        ArrayList arrayList5 = y3aVar.F1;
        if (arrayList5 != null) {
            int i8 = this.n;
            this.h = i8;
            this.n = arrayList5.size() + i8;
        }
        f();
        if (y3aVar.A1 && this.n == 0) {
            z2 = true;
        }
        if (y3aVar.I1 != z2) {
            y3aVar.I1 = z2;
            ValueAnimator valueAnimator = y3aVar.J1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            y3aVar.J1 = ofFloat;
            ofFloat.addUpdateListener(new e2a(y3aVar, z2, (byte) 1));
            y3aVar.J1.addListener(new r2a(y3aVar, z2, (byte) 1));
            y3aVar.J1.setInterpolator(t43.h);
            y3aVar.J1.setDuration(100L);
            y3aVar.J1.start();
            if (z2) {
                y3a.D(y3aVar.W, y3aVar.m0);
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
        y3a y3aVar = this.s;
        int i3 = y3aVar.a0;
        if (i != this.e && i != this.f) {
            if (i3 == 14) {
                ArrayList arrayList = y3aVar.D1;
                if (arrayList != null && i >= (i2 = this.c) && i - i2 < arrayList.size()) {
                    return 4;
                }
            } else {
                int i4 = this.c;
                if (i > i4 && (i - i4) - 1 < y3aVar.E1.size()) {
                    return 5;
                }
            }
            ArrayList arrayList2 = y3aVar.C1;
            if (arrayList2 != null) {
                int i5 = this.d;
                if (i <= i5 || (i - i5) - 1 >= arrayList2.size() || (i3 != 13 && ((e79) y3aVar.C1.get((i - this.d) - 1)).g == 0)) {
                    int i6 = i - this.h;
                    if (i6 >= 0 && i6 < y3aVar.F1.size()) {
                        if (!(y3aVar.F1.get(i - this.h) instanceof v3a)) {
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
    public final void t(na9 na9Var, int i) {
        TLRPC.Document document;
        Long l;
        int i2;
        boolean contains;
        int cacheType;
        int i3;
        e79 e79Var;
        int cacheType2;
        int i4;
        int indexOf;
        y3a y3aVar = this.s;
        HashSet hashSet = y3aVar.L;
        int i5 = y3aVar.a0;
        int i6 = y3aVar.W;
        l2a l2aVar = y3aVar.j0;
        int i7 = na9Var.f;
        View view = na9Var.a;
        if (i7 == 6) {
            d3a d3aVar = (d3a) view;
            ArrayList arrayList = y3aVar.F1;
            if (arrayList != null && (i4 = i - this.h) >= 0 && i4 < arrayList.size()) {
                TLRPC.Document document2 = (TLRPC.Document) y3aVar.F1.get(i - this.h);
                if (document2 instanceof v3a) {
                    CharSequence charSequence = ((v3a) document2).a;
                    String str = y3aVar.B1;
                    d3aVar.getClass();
                    if (charSequence != null && str != null && (indexOf = charSequence.toString().toLowerCase().indexOf(str.toLowerCase())) >= 0) {
                        SpannableString spannableString = new SpannableString(charSequence);
                        spannableString.setSpan(new ForegroundColorSpan(pqb.v0(pqb.Mf, d3aVar.f.a1)), indexOf, str.length() + indexOf, 33);
                        charSequence = spannableString;
                    }
                    d3aVar.a.setText(charSequence);
                    d3aVar.b(false);
                }
            } else if (i == this.e) {
                d3aVar.a(sc6.M0(2131751153, null), false);
            } else if (i5 == 14) {
                d3aVar.a(sc6.M0(2131744525, null), false);
            } else {
                d3aVar.a(sc6.M0(2131754751, null), false);
            }
            d3aVar.c.setVisibility(8);
        } else if (i7 == 5) {
            TLRPC.Document document3 = (TLRPC.Document) y3aVar.E1.get((i - this.c) - 1);
            h3a h3aVar = (h3a) view;
            h3aVar.a(l2aVar);
            h3aVar.h.Z(io5.b(document3), "100_100_firstframe", null, null, vp3.f(document3, pqb.m6, 0.2f, null), 0L, "tgs", document3, 0);
            h3aVar.R = true;
            h3aVar.d = document3;
            h3aVar.e = null;
        } else if (i7 == 4) {
            h3a h3aVar2 = (h3a) view;
            h3aVar2.c = i;
            ImageReceiver imageReceiver = h3aVar2.n;
            ArrayList arrayList2 = y3aVar.C1;
            if (arrayList2 != null && i >= 0 && i < arrayList2.size()) {
                e79Var = (e79) y3aVar.C1.get(i);
            } else {
                ArrayList arrayList3 = y3aVar.D1;
                if (arrayList3 != null && i >= (i3 = this.c) && i - i3 < arrayList3.size()) {
                    e79Var = (e79) y3aVar.D1.get(i - this.c);
                } else {
                    return;
                }
            }
            if (h3aVar2.h == null) {
                ImageReceiver imageReceiver2 = new ImageReceiver(h3aVar2);
                h3aVar2.h = imageReceiver2;
                imageReceiver2.m0(7);
                h3aVar2.h.I();
            }
            h3aVar2.h.p0(l2aVar);
            h3aVar2.y = e79Var;
            h3aVar2.E = false;
            h3aVar2.d(y3aVar.K.contains(e79Var), false);
            h3aVar2.b = false;
            h3aVar2.invalidate();
            if (i5 == 13) {
                h3aVar2.setDrawable(yv3.g(e79Var.f));
            } else if (!e79Var.b && e79Var.f != null) {
                h3aVar2.s = true;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) ot6.d0(i6).r.get(e79Var.f);
                if (tL_availableReaction != null) {
                    wib f = vp3.f(tL_availableReaction.activate_animation, pqb.m6, 0.2f, null);
                    boolean e = l96.e(8200);
                    ImageReceiver imageReceiver3 = h3aVar2.h;
                    TLRPC.Document document4 = tL_availableReaction.select_animation;
                    if (!e) {
                        imageReceiver3.Z(io5.b(document4), "60_60_firstframe", null, null, f, 0L, "tgs", e79Var, 0);
                    } else {
                        e79 e79Var2 = e79Var;
                        imageReceiver3.Y(io5.b(document4), "60_60_pcache", io5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", e79Var2, 0);
                        e79Var = e79Var2;
                    }
                    ot6.d0(i6);
                    ot6.o1(imageReceiver, io5.b(tL_availableReaction.around_animation), a79.a());
                } else {
                    h3aVar2.h.f();
                    imageReceiver.f();
                }
                h3aVar2.e = null;
                h3aVar2.d = null;
                h3aVar2.setDrawable(null);
                g3a g3aVar = h3aVar2.K;
                if (g3aVar != null) {
                    g3aVar.setVisibility(8);
                    h3aVar2.K.setImageReceiver(null);
                }
                if (tL_availableReaction == null && e79Var.b) {
                    h3aVar2.setDrawable(yv3.g(e79Var.f));
                }
            } else {
                h3aVar2.s = false;
                h3aVar2.e = new gm(e79Var.g, (Paint.FontMetricsInt) null);
                h3aVar2.d = null;
                h3aVar2.h.f();
                imageReceiver.f();
                vl vlVar = (vl) l2aVar.l3.get(h3aVar2.e.getDocumentId());
                if (vlVar == null) {
                    cacheType2 = y3aVar.getCacheType();
                    vlVar = vl.m(i6, h3aVar2.e.getDocumentId(), null, cacheType2);
                    l2aVar.l3.put(h3aVar2.e.getDocumentId(), vlVar);
                }
                h3aVar2.setDrawable(vlVar);
            }
            if (!pdc.h(i6).p() && i5 == 14 && e79Var.b && e79Var.d) {
                h3aVar2.b();
                h3aVar2.K.setVisibility(0);
                h3aVar2.setEmojicon(null);
                return;
            }
            if (e79Var.e) {
                h3aVar2.setEmojicon(e79Var.f);
            } else {
                h3aVar2.setEmojicon(null);
            }
            g3a g3aVar2 = h3aVar2.K;
            if (g3aVar2 != null) {
                g3aVar2.setVisibility(4);
            }
        } else if (i7 == 3) {
            h3a h3aVar3 = (h3a) view;
            h3aVar3.a = false;
            h3aVar3.c = i;
            h3aVar3.setPadding(gl.M(1.0f), gl.M(1.0f), gl.M(1.0f), gl.M(1.0f));
            h3aVar3.setDrawable(null);
            ArrayList arrayList4 = y3aVar.C1;
            if (arrayList4 != null && i >= 0 && i < arrayList4.size()) {
                e79 e79Var3 = (e79) y3aVar.C1.get(i);
                h3aVar3.y = e79Var3;
                long j = e79Var3.g;
                if (j == 0) {
                    boolean contains2 = y3aVar.K.contains(e79Var3);
                    h3aVar3.E = true;
                    h3aVar3.setDrawable(yv3.g(e79Var3.f));
                    h3aVar3.d(contains2, false);
                    return;
                }
                l = Long.valueOf(j);
                if (i5 == 14 && !pdc.h(i6).p() && e79Var3.b && e79Var3.d) {
                    h3aVar3.b();
                    h3aVar3.K.setVisibility(0);
                } else {
                    g3a g3aVar3 = h3aVar3.K;
                    if (g3aVar3 != null) {
                        g3aVar3.setVisibility(4);
                    }
                }
                document = null;
            } else {
                ArrayList arrayList5 = y3aVar.F1;
                if (arrayList5 != null && (i2 = i - this.h) >= 0 && i2 < arrayList5.size()) {
                    document = (TLRPC.Document) y3aVar.F1.get(i - this.h);
                    if (!(document instanceof v3a)) {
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
                    h3aVar3.e = new gm(document, (Paint.FontMetricsInt) null);
                    h3aVar3.d = document;
                    contains = hashSet.contains(Long.valueOf(document.id));
                } else {
                    gm gmVar = new gm(l.longValue(), (Paint.FontMetricsInt) null);
                    h3aVar3.e = gmVar;
                    h3aVar3.d = gmVar.document;
                    contains = hashSet.contains(l);
                }
                vl vlVar2 = (vl) l2aVar.l3.get(h3aVar3.e.getDocumentId());
                if (vlVar2 == null) {
                    cacheType = y3aVar.getCacheType();
                    vlVar2 = vl.m(i6, h3aVar3.e.getDocumentId(), null, cacheType);
                    l2aVar.l3.put(h3aVar3.e.getDocumentId(), vlVar2);
                }
                h3aVar3.setDrawable(vlVar2);
            }
            h3aVar3.d(contains, false);
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        View h3aVar;
        boolean z;
        y3a y3aVar = this.s;
        if (i == 6) {
            Context context = y3aVar.getContext();
            if (y3aVar.a0 == 6) {
                z = true;
            } else {
                z = false;
            }
            h3aVar = new d3a(y3aVar, context, z);
        } else if (i == 7) {
            h3aVar = new z62(y3aVar.getContext(), (byte) 25);
            h3aVar.setTag("searchbox");
        } else {
            h3aVar = new h3a(y3aVar, y3aVar.getContext());
        }
        if (y3aVar.g()) {
            h3aVar.setScaleX(0.0f);
            h3aVar.setScaleY(0.0f);
        }
        return new na9(h3aVar);
    }
}
