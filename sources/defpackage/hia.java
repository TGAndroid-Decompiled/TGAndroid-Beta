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
public final class hia extends tn9 {
    public int c;
    public int d;
    public int h;
    public final xia s;
    public int e = -1;
    public int f = -1;
    public int n = 1;
    public final ArrayList r = new ArrayList();

    public hia(xia xiaVar) {
        this.s = xiaVar;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
        if (i != 3 && i != 4) {
            return false;
        }
        return true;
    }

    public final void E(boolean z) {
        xia xiaVar = this.s;
        int i = xiaVar.d0;
        ArrayList arrayList = this.r;
        new ArrayList(arrayList);
        this.h = -1;
        this.c = -1;
        boolean z2 = false;
        this.n = 0;
        arrayList.clear();
        ArrayList arrayList2 = xiaVar.F1;
        if (arrayList2 != null) {
            if (i == 4 && !arrayList2.isEmpty()) {
                int i2 = this.n;
                this.n = i2 + 1;
                this.e = i2;
                arrayList.add(1);
            }
            this.d = this.n;
            for (int i3 = 0; i3 < xiaVar.F1.size(); i3++) {
                this.n++;
                arrayList.add(Integer.valueOf(Objects.hash(-4342, xiaVar.F1.get(i3))));
            }
        }
        if (i == 14) {
            ArrayList arrayList3 = xiaVar.G1;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                int i4 = this.n;
                this.n = i4 + 1;
                this.f = i4;
                arrayList.add(2);
                this.c = this.n;
                for (int i5 = 0; i5 < xiaVar.G1.size(); i5++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, xiaVar.G1.get(i5))));
                }
            }
        } else {
            ArrayList arrayList4 = xiaVar.H1;
            if (arrayList4 != null) {
                if (i == 4 && !arrayList4.isEmpty()) {
                    int i6 = this.n;
                    this.n = i6 + 1;
                    this.f = i6;
                    arrayList.add(2);
                }
                this.c = this.n;
                for (int i7 = 0; i7 < xiaVar.H1.size(); i7++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, xiaVar.H1.get(i7))));
                }
            }
        }
        ArrayList arrayList5 = xiaVar.I1;
        if (arrayList5 != null) {
            int i8 = this.n;
            this.h = i8;
            this.n = arrayList5.size() + i8;
        }
        f();
        if (xiaVar.D1 && this.n == 0) {
            z2 = true;
        }
        if (xiaVar.L1 != z2) {
            xiaVar.L1 = z2;
            ValueAnimator valueAnimator = xiaVar.M1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            xiaVar.M1 = ofFloat;
            ofFloat.addUpdateListener(new dha(xiaVar, z2, (byte) 1));
            xiaVar.M1.addListener(new qha(xiaVar, z2, (byte) 1));
            xiaVar.M1.setInterpolator(k93.h);
            xiaVar.M1.setDuration(100L);
            xiaVar.M1.start();
            if (z2) {
                xia.C(xiaVar.c0, xiaVar.p0);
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
        xia xiaVar = this.s;
        int i3 = xiaVar.d0;
        if (i != this.e && i != this.f) {
            if (i3 == 14) {
                ArrayList arrayList = xiaVar.G1;
                if (arrayList != null && i >= (i2 = this.c) && i - i2 < arrayList.size()) {
                    return 4;
                }
            } else {
                int i4 = this.c;
                if (i > i4 && (i - i4) - 1 < xiaVar.H1.size()) {
                    return 5;
                }
            }
            ArrayList arrayList2 = xiaVar.F1;
            if (arrayList2 != null) {
                int i5 = this.d;
                if (i <= i5 || (i - i5) - 1 >= arrayList2.size() || (i3 != 13 && ((pl9) xiaVar.F1.get((i - this.d) - 1)).g == 0)) {
                    int i6 = i - this.h;
                    if (i6 >= 0 && i6 < xiaVar.I1.size()) {
                        if (!(xiaVar.I1.get(i - this.h) instanceof uia)) {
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
    public final void t(vo9 vo9Var, int i) {
        TLRPC.Document document;
        Long l;
        int i2;
        boolean contains;
        int cacheType;
        int i3;
        pl9 pl9Var;
        int cacheType2;
        int i4;
        int indexOf;
        xia xiaVar = this.s;
        HashSet hashSet = xiaVar.O;
        int i5 = xiaVar.d0;
        int i6 = xiaVar.c0;
        kha khaVar = xiaVar.m0;
        int i7 = vo9Var.f;
        View view = vo9Var.a;
        if (i7 == 6) {
            cia ciaVar = (cia) view;
            ArrayList arrayList = xiaVar.I1;
            if (arrayList != null && (i4 = i - this.h) >= 0 && i4 < arrayList.size()) {
                TLRPC.Document document2 = (TLRPC.Document) xiaVar.I1.get(i - this.h);
                if (document2 instanceof uia) {
                    CharSequence charSequence = ((uia) document2).a;
                    String str = xiaVar.E1;
                    ciaVar.getClass();
                    if (charSequence != null && str != null && (indexOf = charSequence.toString().toLowerCase().indexOf(str.toLowerCase())) >= 0) {
                        SpannableString spannableString = new SpannableString(charSequence);
                        spannableString.setSpan(new ForegroundColorSpan(d7c.u0(d7c.Gf, ciaVar.f.d1)), indexOf, str.length() + indexOf, 33);
                        charSequence = spannableString;
                    }
                    ciaVar.a.setText(charSequence);
                    ciaVar.b(false);
                }
            } else if (i == this.e) {
                ciaVar.a(uo6.M0(2131751119, null), false);
            } else if (i5 == 14) {
                ciaVar.a(uo6.M0(2131744329, null), false);
            } else {
                ciaVar.a(uo6.M0(2131754751, null), false);
            }
            ciaVar.c.setVisibility(8);
        } else if (i7 == 5) {
            TLRPC.Document document3 = (TLRPC.Document) xiaVar.H1.get((i - this.c) - 1);
            gia giaVar = (gia) view;
            giaVar.a(khaVar);
            giaVar.f.Y(tz5.b(document3), "100_100_firstframe", null, null, fw3.f(document3, d7c.g6, 0.2f, null), 0L, "tgs", document3, 0);
            giaVar.S = true;
            giaVar.d = document3;
            giaVar.e = null;
        } else if (i7 == 4) {
            gia giaVar2 = (gia) view;
            giaVar2.c = i;
            ImageReceiver imageReceiver = giaVar2.h;
            ArrayList arrayList2 = xiaVar.F1;
            if (arrayList2 != null && i >= 0 && i < arrayList2.size()) {
                pl9Var = (pl9) xiaVar.F1.get(i);
            } else {
                ArrayList arrayList3 = xiaVar.G1;
                if (arrayList3 != null && i >= (i3 = this.c) && i - i3 < arrayList3.size()) {
                    pl9Var = (pl9) xiaVar.G1.get(i - this.c);
                } else {
                    return;
                }
            }
            if (giaVar2.f == null) {
                ImageReceiver imageReceiver2 = new ImageReceiver(giaVar2);
                giaVar2.f = imageReceiver2;
                imageReceiver2.l0(7);
                giaVar2.f.H();
            }
            giaVar2.f.o0(khaVar);
            giaVar2.x = pl9Var;
            giaVar2.y = false;
            giaVar2.d(xiaVar.N.contains(pl9Var), false);
            giaVar2.b = false;
            giaVar2.invalidate();
            if (i5 == 13) {
                giaVar2.setDrawable(s24.g(pl9Var.f));
            } else if (!pl9Var.b && pl9Var.f != null) {
                giaVar2.r = true;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) i57.e0(i6).r.get(pl9Var.f);
                if (tL_availableReaction != null) {
                    jzb f = fw3.f(tL_availableReaction.activate_animation, d7c.g6, 0.2f, null);
                    boolean e = ml6.e(8200);
                    ImageReceiver imageReceiver3 = giaVar2.f;
                    TLRPC.Document document4 = tL_availableReaction.select_animation;
                    if (!e) {
                        imageReceiver3.Y(tz5.b(document4), "60_60_firstframe", null, null, f, 0L, "tgs", pl9Var, 0);
                    } else {
                        pl9 pl9Var2 = pl9Var;
                        imageReceiver3.X(tz5.b(document4), "60_60_pcache", tz5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", pl9Var2, 0);
                        pl9Var = pl9Var2;
                    }
                    i57.e0(i6);
                    i57.p1(imageReceiver, tz5.b(tL_availableReaction.around_animation), ll9.a());
                } else {
                    giaVar2.f.f();
                    imageReceiver.f();
                }
                giaVar2.e = null;
                giaVar2.d = null;
                giaVar2.setDrawable(null);
                fia fiaVar = giaVar2.L;
                if (fiaVar != null) {
                    fiaVar.setVisibility(8);
                    giaVar2.L.setImageReceiver(null);
                }
                if (tL_availableReaction == null && pl9Var.b) {
                    giaVar2.setDrawable(s24.g(pl9Var.f));
                }
            } else {
                giaVar2.r = false;
                giaVar2.e = new co(pl9Var.g, (Paint.FontMetricsInt) null);
                giaVar2.d = null;
                giaVar2.f.f();
                imageReceiver.f();
                rn rnVar = (rn) khaVar.m3.get(giaVar2.e.getDocumentId());
                if (rnVar == null) {
                    cacheType2 = xiaVar.getCacheType();
                    rnVar = rn.m(i6, giaVar2.e.getDocumentId(), null, cacheType2);
                    khaVar.m3.put(giaVar2.e.getDocumentId(), rnVar);
                }
                giaVar2.setDrawable(rnVar);
            }
            if (!yuc.h(i6).p() && i5 == 14 && pl9Var.b && pl9Var.d) {
                giaVar2.b();
                giaVar2.L.setVisibility(0);
                giaVar2.setEmojicon(null);
                return;
            }
            if (pl9Var.e) {
                giaVar2.setEmojicon(pl9Var.f);
            } else {
                giaVar2.setEmojicon(null);
            }
            fia fiaVar2 = giaVar2.L;
            if (fiaVar2 != null) {
                fiaVar2.setVisibility(4);
            }
        } else if (i7 == 3) {
            gia giaVar3 = (gia) view;
            giaVar3.a = false;
            giaVar3.c = i;
            giaVar3.setPadding(cn.M(1.0f), cn.M(1.0f), cn.M(1.0f), cn.M(1.0f));
            giaVar3.setDrawable(null);
            ArrayList arrayList4 = xiaVar.F1;
            if (arrayList4 != null && i >= 0 && i < arrayList4.size()) {
                pl9 pl9Var3 = (pl9) xiaVar.F1.get(i);
                giaVar3.x = pl9Var3;
                long j = pl9Var3.g;
                if (j == 0) {
                    boolean contains2 = xiaVar.N.contains(pl9Var3);
                    giaVar3.y = true;
                    giaVar3.setDrawable(s24.g(pl9Var3.f));
                    giaVar3.d(contains2, false);
                    return;
                }
                l = Long.valueOf(j);
                if (i5 == 14 && !yuc.h(i6).p() && pl9Var3.b && pl9Var3.d) {
                    giaVar3.b();
                    giaVar3.L.setVisibility(0);
                } else {
                    fia fiaVar3 = giaVar3.L;
                    if (fiaVar3 != null) {
                        fiaVar3.setVisibility(4);
                    }
                }
                document = null;
            } else {
                ArrayList arrayList5 = xiaVar.I1;
                if (arrayList5 != null && (i2 = i - this.h) >= 0 && i2 < arrayList5.size()) {
                    document = (TLRPC.Document) xiaVar.I1.get(i - this.h);
                    if (!(document instanceof uia)) {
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
                    giaVar3.e = new co(document, (Paint.FontMetricsInt) null);
                    giaVar3.d = document;
                    contains = hashSet.contains(Long.valueOf(document.id));
                } else {
                    co coVar = new co(l.longValue(), (Paint.FontMetricsInt) null);
                    giaVar3.e = coVar;
                    giaVar3.d = coVar.document;
                    contains = hashSet.contains(l);
                }
                rn rnVar2 = (rn) khaVar.m3.get(giaVar3.e.getDocumentId());
                if (rnVar2 == null) {
                    cacheType = xiaVar.getCacheType();
                    rnVar2 = rn.m(i6, giaVar3.e.getDocumentId(), null, cacheType);
                    khaVar.m3.put(giaVar3.e.getDocumentId(), rnVar2);
                }
                giaVar3.setDrawable(rnVar2);
            }
            giaVar3.d(contains, false);
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        View giaVar;
        ValueAnimator valueAnimator;
        boolean z;
        xia xiaVar = this.s;
        if (i == 6) {
            Context context = xiaVar.getContext();
            if (xiaVar.d0 == 6) {
                z = true;
            } else {
                z = false;
            }
            giaVar = new cia(xiaVar, context, z);
        } else if (i == 7) {
            giaVar = new la2(xiaVar.getContext(), (byte) 25);
            giaVar.setTag("searchbox");
        } else {
            giaVar = new gia(xiaVar, xiaVar.getContext());
        }
        if (xiaVar.a0 || ((valueAnimator = xiaVar.Z1) != null && valueAnimator.isRunning())) {
            giaVar.setScaleX(0.0f);
            giaVar.setScaleY(0.0f);
        }
        return new vo9(giaVar);
    }
}
