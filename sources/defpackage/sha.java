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
public final class sha extends an9 {
    public int c;
    public int d;
    public int h;
    public final iia s;
    public int e = -1;
    public int f = -1;
    public int n = 1;
    public final ArrayList r = new ArrayList();

    public sha(iia iiaVar) {
        this.s = iiaVar;
    }

    @Override
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
        if (i != 3 && i != 4) {
            return false;
        }
        return true;
    }

    public final void E(boolean z) {
        iia iiaVar = this.s;
        int i = iiaVar.d0;
        ArrayList arrayList = this.r;
        new ArrayList(arrayList);
        this.h = -1;
        this.c = -1;
        boolean z2 = false;
        this.n = 0;
        arrayList.clear();
        ArrayList arrayList2 = iiaVar.F1;
        if (arrayList2 != null) {
            if (i == 4 && !arrayList2.isEmpty()) {
                int i2 = this.n;
                this.n = i2 + 1;
                this.e = i2;
                arrayList.add(1);
            }
            this.d = this.n;
            for (int i3 = 0; i3 < iiaVar.F1.size(); i3++) {
                this.n++;
                arrayList.add(Integer.valueOf(Objects.hash(-4342, iiaVar.F1.get(i3))));
            }
        }
        if (i == 14) {
            ArrayList arrayList3 = iiaVar.G1;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                int i4 = this.n;
                this.n = i4 + 1;
                this.f = i4;
                arrayList.add(2);
                this.c = this.n;
                for (int i5 = 0; i5 < iiaVar.G1.size(); i5++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, iiaVar.G1.get(i5))));
                }
            }
        } else {
            ArrayList arrayList4 = iiaVar.H1;
            if (arrayList4 != null) {
                if (i == 4 && !arrayList4.isEmpty()) {
                    int i6 = this.n;
                    this.n = i6 + 1;
                    this.f = i6;
                    arrayList.add(2);
                }
                this.c = this.n;
                for (int i7 = 0; i7 < iiaVar.H1.size(); i7++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, iiaVar.H1.get(i7))));
                }
            }
        }
        ArrayList arrayList5 = iiaVar.I1;
        if (arrayList5 != null) {
            int i8 = this.n;
            this.h = i8;
            this.n = arrayList5.size() + i8;
        }
        f();
        if (iiaVar.D1 && this.n == 0) {
            z2 = true;
        }
        if (iiaVar.L1 != z2) {
            iiaVar.L1 = z2;
            ValueAnimator valueAnimator = iiaVar.M1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            iiaVar.M1 = ofFloat;
            ofFloat.addUpdateListener(new oga(iiaVar, z2, (byte) 1));
            iiaVar.M1.addListener(new bha(iiaVar, z2, (byte) 1));
            iiaVar.M1.setInterpolator(i83.h);
            iiaVar.M1.setDuration(100L);
            iiaVar.M1.start();
            if (z2) {
                iia.C(iiaVar.c0, iiaVar.p0);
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
        iia iiaVar = this.s;
        int i3 = iiaVar.d0;
        if (i != this.e && i != this.f) {
            if (i3 == 14) {
                ArrayList arrayList = iiaVar.G1;
                if (arrayList != null && i >= (i2 = this.c) && i - i2 < arrayList.size()) {
                    return 4;
                }
            } else {
                int i4 = this.c;
                if (i > i4 && (i - i4) - 1 < iiaVar.H1.size()) {
                    return 5;
                }
            }
            ArrayList arrayList2 = iiaVar.F1;
            if (arrayList2 != null) {
                int i5 = this.d;
                if (i <= i5 || (i - i5) - 1 >= arrayList2.size() || (i3 != 13 && ((vk9) iiaVar.F1.get((i - this.d) - 1)).g == 0)) {
                    int i6 = i - this.h;
                    if (i6 >= 0 && i6 < iiaVar.I1.size()) {
                        if (!(iiaVar.I1.get(i - this.h) instanceof fia)) {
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
    public final void t(co9 co9Var, int i) {
        TLRPC.Document document;
        Long l;
        int i2;
        boolean contains;
        int cacheType;
        int i3;
        vk9 vk9Var;
        int cacheType2;
        int i4;
        int indexOf;
        iia iiaVar = this.s;
        HashSet hashSet = iiaVar.O;
        int i5 = iiaVar.d0;
        int i6 = iiaVar.c0;
        vga vgaVar = iiaVar.m0;
        int i7 = co9Var.f;
        View view = co9Var.a;
        if (i7 == 6) {
            nha nhaVar = (nha) view;
            ArrayList arrayList = iiaVar.I1;
            if (arrayList != null && (i4 = i - this.h) >= 0 && i4 < arrayList.size()) {
                TLRPC.Document document2 = (TLRPC.Document) iiaVar.I1.get(i - this.h);
                if (document2 instanceof fia) {
                    CharSequence charSequence = ((fia) document2).a;
                    String str = iiaVar.E1;
                    nhaVar.getClass();
                    if (charSequence != null && str != null && (indexOf = charSequence.toString().toLowerCase().indexOf(str.toLowerCase())) >= 0) {
                        SpannableString spannableString = new SpannableString(charSequence);
                        spannableString.setSpan(new ForegroundColorSpan(j6c.u0(j6c.Gf, nhaVar.f.d1)), indexOf, str.length() + indexOf, 33);
                        charSequence = spannableString;
                    }
                    nhaVar.a.setText(charSequence);
                    nhaVar.b(false);
                }
            } else if (i == this.e) {
                nhaVar.a(on6.M0(2131751155, null), false);
            } else if (i5 == 14) {
                nhaVar.a(on6.M0(2131744400, null), false);
            } else {
                nhaVar.a(on6.M0(2131754751, null), false);
            }
            nhaVar.c.setVisibility(8);
        } else if (i7 == 5) {
            TLRPC.Document document3 = (TLRPC.Document) iiaVar.H1.get((i - this.c) - 1);
            rha rhaVar = (rha) view;
            rhaVar.a(vgaVar);
            rhaVar.f.Y(qy5.b(document3), "100_100_firstframe", null, null, av3.f(document3, j6c.g6, 0.2f, null), 0L, "tgs", document3, 0);
            rhaVar.S = true;
            rhaVar.d = document3;
            rhaVar.e = null;
        } else if (i7 == 4) {
            rha rhaVar2 = (rha) view;
            rhaVar2.c = i;
            ImageReceiver imageReceiver = rhaVar2.h;
            ArrayList arrayList2 = iiaVar.F1;
            if (arrayList2 != null && i >= 0 && i < arrayList2.size()) {
                vk9Var = (vk9) iiaVar.F1.get(i);
            } else {
                ArrayList arrayList3 = iiaVar.G1;
                if (arrayList3 != null && i >= (i3 = this.c) && i - i3 < arrayList3.size()) {
                    vk9Var = (vk9) iiaVar.G1.get(i - this.c);
                } else {
                    return;
                }
            }
            if (rhaVar2.f == null) {
                ImageReceiver imageReceiver2 = new ImageReceiver(rhaVar2);
                rhaVar2.f = imageReceiver2;
                imageReceiver2.l0(7);
                rhaVar2.f.H();
            }
            rhaVar2.f.o0(vgaVar);
            rhaVar2.x = vk9Var;
            rhaVar2.y = false;
            rhaVar2.d(iiaVar.N.contains(vk9Var), false);
            rhaVar2.b = false;
            rhaVar2.invalidate();
            if (i5 == 13) {
                rhaVar2.setDrawable(m14.g(vk9Var.f));
            } else if (!vk9Var.b && vk9Var.f != null) {
                rhaVar2.r = true;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) l47.d0(i6).r.get(vk9Var.f);
                if (tL_availableReaction != null) {
                    oyb f = av3.f(tL_availableReaction.activate_animation, j6c.g6, 0.2f, null);
                    boolean e = fk6.e(8200);
                    ImageReceiver imageReceiver3 = rhaVar2.f;
                    TLRPC.Document document4 = tL_availableReaction.select_animation;
                    if (!e) {
                        imageReceiver3.Y(qy5.b(document4), "60_60_firstframe", null, null, f, 0L, "tgs", vk9Var, 0);
                    } else {
                        vk9 vk9Var2 = vk9Var;
                        imageReceiver3.X(qy5.b(document4), "60_60_pcache", qy5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", vk9Var2, 0);
                        vk9Var = vk9Var2;
                    }
                    l47.d0(i6);
                    l47.o1(imageReceiver, qy5.b(tL_availableReaction.around_animation), rk9.a());
                } else {
                    rhaVar2.f.f();
                    imageReceiver.f();
                }
                rhaVar2.e = null;
                rhaVar2.d = null;
                rhaVar2.setDrawable(null);
                qha qhaVar = rhaVar2.L;
                if (qhaVar != null) {
                    qhaVar.setVisibility(8);
                    rhaVar2.L.setImageReceiver(null);
                }
                if (tL_availableReaction == null && vk9Var.b) {
                    rhaVar2.setDrawable(m14.g(vk9Var.f));
                }
            } else {
                rhaVar2.r = false;
                rhaVar2.e = new cn(vk9Var.g, (Paint.FontMetricsInt) null);
                rhaVar2.d = null;
                rhaVar2.f.f();
                imageReceiver.f();
                rm rmVar = (rm) vgaVar.n3.get(rhaVar2.e.getDocumentId());
                if (rmVar == null) {
                    cacheType2 = iiaVar.getCacheType();
                    rmVar = rm.m(i6, rhaVar2.e.getDocumentId(), null, cacheType2);
                    vgaVar.n3.put(rhaVar2.e.getDocumentId(), rmVar);
                }
                rhaVar2.setDrawable(rmVar);
            }
            if (!ztc.h(i6).p() && i5 == 14 && vk9Var.b && vk9Var.d) {
                rhaVar2.b();
                rhaVar2.L.setVisibility(0);
                rhaVar2.setEmojicon(null);
                return;
            }
            if (vk9Var.e) {
                rhaVar2.setEmojicon(vk9Var.f);
            } else {
                rhaVar2.setEmojicon(null);
            }
            qha qhaVar2 = rhaVar2.L;
            if (qhaVar2 != null) {
                qhaVar2.setVisibility(4);
            }
        } else if (i7 == 3) {
            rha rhaVar3 = (rha) view;
            rhaVar3.a = false;
            rhaVar3.c = i;
            rhaVar3.setPadding(cm.M(1.0f), cm.M(1.0f), cm.M(1.0f), cm.M(1.0f));
            rhaVar3.setDrawable(null);
            ArrayList arrayList4 = iiaVar.F1;
            if (arrayList4 != null && i >= 0 && i < arrayList4.size()) {
                vk9 vk9Var3 = (vk9) iiaVar.F1.get(i);
                rhaVar3.x = vk9Var3;
                long j = vk9Var3.g;
                if (j == 0) {
                    boolean contains2 = iiaVar.N.contains(vk9Var3);
                    rhaVar3.y = true;
                    rhaVar3.setDrawable(m14.g(vk9Var3.f));
                    rhaVar3.d(contains2, false);
                    return;
                }
                l = Long.valueOf(j);
                if (i5 == 14 && !ztc.h(i6).p() && vk9Var3.b && vk9Var3.d) {
                    rhaVar3.b();
                    rhaVar3.L.setVisibility(0);
                } else {
                    qha qhaVar3 = rhaVar3.L;
                    if (qhaVar3 != null) {
                        qhaVar3.setVisibility(4);
                    }
                }
                document = null;
            } else {
                ArrayList arrayList5 = iiaVar.I1;
                if (arrayList5 != null && (i2 = i - this.h) >= 0 && i2 < arrayList5.size()) {
                    document = (TLRPC.Document) iiaVar.I1.get(i - this.h);
                    if (!(document instanceof fia)) {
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
                    rhaVar3.e = new cn(document, (Paint.FontMetricsInt) null);
                    rhaVar3.d = document;
                    contains = hashSet.contains(Long.valueOf(document.id));
                } else {
                    cn cnVar = new cn(l.longValue(), (Paint.FontMetricsInt) null);
                    rhaVar3.e = cnVar;
                    rhaVar3.d = cnVar.document;
                    contains = hashSet.contains(l);
                }
                rm rmVar2 = (rm) vgaVar.n3.get(rhaVar3.e.getDocumentId());
                if (rmVar2 == null) {
                    cacheType = iiaVar.getCacheType();
                    rmVar2 = rm.m(i6, rhaVar3.e.getDocumentId(), null, cacheType);
                    vgaVar.n3.put(rhaVar3.e.getDocumentId(), rmVar2);
                }
                rhaVar3.setDrawable(rmVar2);
            }
            rhaVar3.d(contains, false);
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        View rhaVar;
        ValueAnimator valueAnimator;
        boolean z;
        iia iiaVar = this.s;
        if (i == 6) {
            Context context = iiaVar.getContext();
            if (iiaVar.d0 == 6) {
                z = true;
            } else {
                z = false;
            }
            rhaVar = new nha(iiaVar, context, z);
        } else if (i == 7) {
            rhaVar = new q92(iiaVar.getContext(), (byte) 25);
            rhaVar.setTag("searchbox");
        } else {
            rhaVar = new rha(iiaVar, iiaVar.getContext());
        }
        if (iiaVar.a0 || ((valueAnimator = iiaVar.Z1) != null && valueAnimator.isRunning())) {
            rhaVar.setScaleX(0.0f);
            rhaVar.setScaleY(0.0f);
        }
        return new co9(rhaVar);
    }
}
