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
public final class v9a extends cg9 {
    public int c;
    public int d;
    public int h;
    public final maa s;
    public int e = -1;
    public int f = -1;
    public int n = 1;
    public final ArrayList r = new ArrayList();

    public v9a(maa maaVar) {
        this.s = maaVar;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
        if (i != 3 && i != 4) {
            return false;
        }
        return true;
    }

    public final void E(boolean z) {
        maa maaVar = this.s;
        int i = maaVar.a0;
        ArrayList arrayList = this.r;
        new ArrayList(arrayList);
        this.h = -1;
        this.c = -1;
        boolean z2 = false;
        this.n = 0;
        arrayList.clear();
        ArrayList arrayList2 = maaVar.C1;
        if (arrayList2 != null) {
            if (i == 4 && !arrayList2.isEmpty()) {
                int i2 = this.n;
                this.n = i2 + 1;
                this.e = i2;
                arrayList.add(1);
            }
            this.d = this.n;
            for (int i3 = 0; i3 < maaVar.C1.size(); i3++) {
                this.n++;
                arrayList.add(Integer.valueOf(Objects.hash(-4342, maaVar.C1.get(i3))));
            }
        }
        if (i == 14) {
            ArrayList arrayList3 = maaVar.D1;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                int i4 = this.n;
                this.n = i4 + 1;
                this.f = i4;
                arrayList.add(2);
                this.c = this.n;
                for (int i5 = 0; i5 < maaVar.D1.size(); i5++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, maaVar.D1.get(i5))));
                }
            }
        } else {
            ArrayList arrayList4 = maaVar.E1;
            if (arrayList4 != null) {
                if (i == 4 && !arrayList4.isEmpty()) {
                    int i6 = this.n;
                    this.n = i6 + 1;
                    this.f = i6;
                    arrayList.add(2);
                }
                this.c = this.n;
                for (int i7 = 0; i7 < maaVar.E1.size(); i7++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, maaVar.E1.get(i7))));
                }
            }
        }
        ArrayList arrayList5 = maaVar.F1;
        if (arrayList5 != null) {
            int i8 = this.n;
            this.h = i8;
            this.n = arrayList5.size() + i8;
        }
        f();
        if (maaVar.A1 && this.n == 0) {
            z2 = true;
        }
        if (maaVar.I1 != z2) {
            maaVar.I1 = z2;
            ValueAnimator valueAnimator = maaVar.J1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            maaVar.J1 = ofFloat;
            ofFloat.addUpdateListener(new r8a(maaVar, z2, (byte) 1));
            maaVar.J1.addListener(new e9a(maaVar, z2, (byte) 1));
            maaVar.J1.setInterpolator(f73.h);
            maaVar.J1.setDuration(100L);
            maaVar.J1.start();
            if (z2) {
                maa.D(maaVar.W, maaVar.m0);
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
        maa maaVar = this.s;
        int i3 = maaVar.a0;
        if (i != this.e && i != this.f) {
            if (i3 == 14) {
                ArrayList arrayList = maaVar.D1;
                if (arrayList != null && i >= (i2 = this.c) && i - i2 < arrayList.size()) {
                    return 4;
                }
            } else {
                int i4 = this.c;
                if (i > i4 && (i - i4) - 1 < maaVar.E1.size()) {
                    return 5;
                }
            }
            ArrayList arrayList2 = maaVar.C1;
            if (arrayList2 != null) {
                int i5 = this.d;
                if (i <= i5 || (i - i5) - 1 >= arrayList2.size() || (i3 != 13 && ((xd9) maaVar.C1.get((i - this.d) - 1)).g == 0)) {
                    int i6 = i - this.h;
                    if (i6 >= 0 && i6 < maaVar.F1.size()) {
                        if (!(maaVar.F1.get(i - this.h) instanceof jaa)) {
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
    public final void t(eh9 eh9Var, int i) {
        TLRPC.Document document;
        Long l;
        int i2;
        boolean contains;
        int cacheType;
        int i3;
        xd9 xd9Var;
        int cacheType2;
        int i4;
        int indexOf;
        maa maaVar = this.s;
        HashSet hashSet = maaVar.L;
        int i5 = maaVar.a0;
        int i6 = maaVar.W;
        y8a y8aVar = maaVar.j0;
        int i7 = eh9Var.f;
        View view = eh9Var.a;
        if (i7 == 6) {
            q9a q9aVar = (q9a) view;
            ArrayList arrayList = maaVar.F1;
            if (arrayList != null && (i4 = i - this.h) >= 0 && i4 < arrayList.size()) {
                TLRPC.Document document2 = (TLRPC.Document) maaVar.F1.get(i - this.h);
                if (document2 instanceof jaa) {
                    CharSequence charSequence = ((jaa) document2).a;
                    String str = maaVar.B1;
                    q9aVar.getClass();
                    if (charSequence != null && str != null && (indexOf = charSequence.toString().toLowerCase().indexOf(str.toLowerCase())) >= 0) {
                        SpannableString spannableString = new SpannableString(charSequence);
                        spannableString.setSpan(new ForegroundColorSpan(cyb.u0(cyb.Gf, q9aVar.f.a1)), indexOf, str.length() + indexOf, 33);
                        charSequence = spannableString;
                    }
                    q9aVar.a.setText(charSequence);
                    q9aVar.b(false);
                }
            } else if (i == this.e) {
                q9aVar.a(hi6.M0(2131751155, null), false);
            } else if (i5 == 14) {
                q9aVar.a(hi6.M0(2131744436, null), false);
            } else {
                q9aVar.a(hi6.M0(2131754751, null), false);
            }
            q9aVar.c.setVisibility(8);
        } else if (i7 == 5) {
            TLRPC.Document document3 = (TLRPC.Document) maaVar.E1.get((i - this.c) - 1);
            u9a u9aVar = (u9a) view;
            u9aVar.a(y8aVar);
            u9aVar.h.Z(st5.b(document3), "100_100_firstframe", null, null, ks3.f(document3, cyb.g6, 0.2f, null), 0L, "tgs", document3, 0);
            u9aVar.R = true;
            u9aVar.d = document3;
            u9aVar.e = null;
        } else if (i7 == 4) {
            u9a u9aVar2 = (u9a) view;
            u9aVar2.c = i;
            ImageReceiver imageReceiver = u9aVar2.n;
            ArrayList arrayList2 = maaVar.C1;
            if (arrayList2 != null && i >= 0 && i < arrayList2.size()) {
                xd9Var = (xd9) maaVar.C1.get(i);
            } else {
                ArrayList arrayList3 = maaVar.D1;
                if (arrayList3 != null && i >= (i3 = this.c) && i - i3 < arrayList3.size()) {
                    xd9Var = (xd9) maaVar.D1.get(i - this.c);
                } else {
                    return;
                }
            }
            if (u9aVar2.h == null) {
                ImageReceiver imageReceiver2 = new ImageReceiver(u9aVar2);
                u9aVar2.h = imageReceiver2;
                imageReceiver2.m0(7);
                u9aVar2.h.I();
            }
            u9aVar2.h.p0(y8aVar);
            u9aVar2.y = xd9Var;
            u9aVar2.E = false;
            u9aVar2.d(maaVar.K.contains(xd9Var), false);
            u9aVar2.b = false;
            u9aVar2.invalidate();
            if (i5 == 13) {
                u9aVar2.setDrawable(qy3.g(xd9Var.f));
            } else if (!xd9Var.b && xd9Var.f != null) {
                u9aVar2.s = true;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) py6.d0(i6).r.get(xd9Var.f);
                if (tL_availableReaction != null) {
                    hqb f = ks3.f(tL_availableReaction.activate_animation, cyb.g6, 0.2f, null);
                    boolean e = ye6.e(8200);
                    ImageReceiver imageReceiver3 = u9aVar2.h;
                    TLRPC.Document document4 = tL_availableReaction.select_animation;
                    if (!e) {
                        imageReceiver3.Z(st5.b(document4), "60_60_firstframe", null, null, f, 0L, "tgs", xd9Var, 0);
                    } else {
                        xd9 xd9Var2 = xd9Var;
                        imageReceiver3.Y(st5.b(document4), "60_60_pcache", st5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", xd9Var2, 0);
                        xd9Var = xd9Var2;
                    }
                    py6.d0(i6);
                    py6.o1(imageReceiver, st5.b(tL_availableReaction.around_animation), td9.a());
                } else {
                    u9aVar2.h.f();
                    imageReceiver.f();
                }
                u9aVar2.e = null;
                u9aVar2.d = null;
                u9aVar2.setDrawable(null);
                t9a t9aVar = u9aVar2.K;
                if (t9aVar != null) {
                    t9aVar.setVisibility(8);
                    u9aVar2.K.setImageReceiver(null);
                }
                if (tL_availableReaction == null && xd9Var.b) {
                    u9aVar2.setDrawable(qy3.g(xd9Var.f));
                }
            } else {
                u9aVar2.s = false;
                u9aVar2.e = new bn(xd9Var.g, (Paint.FontMetricsInt) null);
                u9aVar2.d = null;
                u9aVar2.h.f();
                imageReceiver.f();
                qm qmVar = (qm) y8aVar.m3.get(u9aVar2.e.getDocumentId());
                if (qmVar == null) {
                    cacheType2 = maaVar.getCacheType();
                    qmVar = qm.m(i6, u9aVar2.e.getDocumentId(), null, cacheType2);
                    y8aVar.m3.put(u9aVar2.e.getDocumentId(), qmVar);
                }
                u9aVar2.setDrawable(qmVar);
            }
            if (!dlc.h(i6).p() && i5 == 14 && xd9Var.b && xd9Var.d) {
                u9aVar2.b();
                u9aVar2.K.setVisibility(0);
                u9aVar2.setEmojicon(null);
                return;
            }
            if (xd9Var.e) {
                u9aVar2.setEmojicon(xd9Var.f);
            } else {
                u9aVar2.setEmojicon(null);
            }
            t9a t9aVar2 = u9aVar2.K;
            if (t9aVar2 != null) {
                t9aVar2.setVisibility(4);
            }
        } else if (i7 == 3) {
            u9a u9aVar3 = (u9a) view;
            u9aVar3.a = false;
            u9aVar3.c = i;
            u9aVar3.setPadding(bm.M(1.0f), bm.M(1.0f), bm.M(1.0f), bm.M(1.0f));
            u9aVar3.setDrawable(null);
            ArrayList arrayList4 = maaVar.C1;
            if (arrayList4 != null && i >= 0 && i < arrayList4.size()) {
                xd9 xd9Var3 = (xd9) maaVar.C1.get(i);
                u9aVar3.y = xd9Var3;
                long j = xd9Var3.g;
                if (j == 0) {
                    boolean contains2 = maaVar.K.contains(xd9Var3);
                    u9aVar3.E = true;
                    u9aVar3.setDrawable(qy3.g(xd9Var3.f));
                    u9aVar3.d(contains2, false);
                    return;
                }
                l = Long.valueOf(j);
                if (i5 == 14 && !dlc.h(i6).p() && xd9Var3.b && xd9Var3.d) {
                    u9aVar3.b();
                    u9aVar3.K.setVisibility(0);
                } else {
                    t9a t9aVar3 = u9aVar3.K;
                    if (t9aVar3 != null) {
                        t9aVar3.setVisibility(4);
                    }
                }
                document = null;
            } else {
                ArrayList arrayList5 = maaVar.F1;
                if (arrayList5 != null && (i2 = i - this.h) >= 0 && i2 < arrayList5.size()) {
                    document = (TLRPC.Document) maaVar.F1.get(i - this.h);
                    if (!(document instanceof jaa)) {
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
                    u9aVar3.e = new bn(document, (Paint.FontMetricsInt) null);
                    u9aVar3.d = document;
                    contains = hashSet.contains(Long.valueOf(document.id));
                } else {
                    bn bnVar = new bn(l.longValue(), (Paint.FontMetricsInt) null);
                    u9aVar3.e = bnVar;
                    u9aVar3.d = bnVar.document;
                    contains = hashSet.contains(l);
                }
                qm qmVar2 = (qm) y8aVar.m3.get(u9aVar3.e.getDocumentId());
                if (qmVar2 == null) {
                    cacheType = maaVar.getCacheType();
                    qmVar2 = qm.m(i6, u9aVar3.e.getDocumentId(), null, cacheType);
                    y8aVar.m3.put(u9aVar3.e.getDocumentId(), qmVar2);
                }
                u9aVar3.setDrawable(qmVar2);
            }
            u9aVar3.d(contains, false);
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        View u9aVar;
        boolean z;
        maa maaVar = this.s;
        if (i == 6) {
            Context context = maaVar.getContext();
            if (maaVar.a0 == 6) {
                z = true;
            } else {
                z = false;
            }
            u9aVar = new q9a(maaVar, context, z);
        } else if (i == 7) {
            u9aVar = new n82(maaVar.getContext(), (byte) 25);
            u9aVar.setTag("searchbox");
        } else {
            u9aVar = new u9a(maaVar, maaVar.getContext());
        }
        if (maaVar.g()) {
            u9aVar.setScaleX(0.0f);
            u9aVar.setScaleY(0.0f);
        }
        return new eh9(u9aVar);
    }
}
