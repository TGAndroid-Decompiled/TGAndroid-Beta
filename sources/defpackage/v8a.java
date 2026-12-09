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
public final class v8a extends gf9 {
    public int c;
    public int d;
    public int h;
    public final m9a s;
    public int e = -1;
    public int f = -1;
    public int n = 1;
    public final ArrayList r = new ArrayList();

    public v8a(m9a m9aVar) {
        this.s = m9aVar;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
        if (i != 3 && i != 4) {
            return false;
        }
        return true;
    }

    public final void E(boolean z) {
        m9a m9aVar = this.s;
        int i = m9aVar.a0;
        ArrayList arrayList = this.r;
        new ArrayList(arrayList);
        this.h = -1;
        this.c = -1;
        boolean z2 = false;
        this.n = 0;
        arrayList.clear();
        ArrayList arrayList2 = m9aVar.C1;
        if (arrayList2 != null) {
            if (i == 4 && !arrayList2.isEmpty()) {
                int i2 = this.n;
                this.n = i2 + 1;
                this.e = i2;
                arrayList.add(1);
            }
            this.d = this.n;
            for (int i3 = 0; i3 < m9aVar.C1.size(); i3++) {
                this.n++;
                arrayList.add(Integer.valueOf(Objects.hash(-4342, m9aVar.C1.get(i3))));
            }
        }
        if (i == 14) {
            ArrayList arrayList3 = m9aVar.D1;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                int i4 = this.n;
                this.n = i4 + 1;
                this.f = i4;
                arrayList.add(2);
                this.c = this.n;
                for (int i5 = 0; i5 < m9aVar.D1.size(); i5++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, m9aVar.D1.get(i5))));
                }
            }
        } else {
            ArrayList arrayList4 = m9aVar.E1;
            if (arrayList4 != null) {
                if (i == 4 && !arrayList4.isEmpty()) {
                    int i6 = this.n;
                    this.n = i6 + 1;
                    this.f = i6;
                    arrayList.add(2);
                }
                this.c = this.n;
                for (int i7 = 0; i7 < m9aVar.E1.size(); i7++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, m9aVar.E1.get(i7))));
                }
            }
        }
        ArrayList arrayList5 = m9aVar.F1;
        if (arrayList5 != null) {
            int i8 = this.n;
            this.h = i8;
            this.n = arrayList5.size() + i8;
        }
        f();
        if (m9aVar.A1 && this.n == 0) {
            z2 = true;
        }
        if (m9aVar.I1 != z2) {
            m9aVar.I1 = z2;
            ValueAnimator valueAnimator = m9aVar.J1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            m9aVar.J1 = ofFloat;
            ofFloat.addUpdateListener(new q7a(m9aVar, z2, (byte) 1));
            m9aVar.J1.addListener(new e8a(m9aVar, z2, (byte) 1));
            m9aVar.J1.setInterpolator(t63.h);
            m9aVar.J1.setDuration(100L);
            m9aVar.J1.start();
            if (z2) {
                m9a.D(m9aVar.W, m9aVar.m0);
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
        m9a m9aVar = this.s;
        int i3 = m9aVar.a0;
        if (i != this.e && i != this.f) {
            if (i3 == 14) {
                ArrayList arrayList = m9aVar.D1;
                if (arrayList != null && i >= (i2 = this.c) && i - i2 < arrayList.size()) {
                    return 4;
                }
            } else {
                int i4 = this.c;
                if (i > i4 && (i - i4) - 1 < m9aVar.E1.size()) {
                    return 5;
                }
            }
            ArrayList arrayList2 = m9aVar.C1;
            if (arrayList2 != null) {
                int i5 = this.d;
                if (i <= i5 || (i - i5) - 1 >= arrayList2.size() || (i3 != 13 && ((bd9) m9aVar.C1.get((i - this.d) - 1)).g == 0)) {
                    int i6 = i - this.h;
                    if (i6 >= 0 && i6 < m9aVar.F1.size()) {
                        if (!(m9aVar.F1.get(i - this.h) instanceof j9a)) {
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
    public final void t(ig9 ig9Var, int i) {
        TLRPC.Document document;
        Long l;
        int i2;
        boolean contains;
        int cacheType;
        int i3;
        bd9 bd9Var;
        int cacheType2;
        int i4;
        int indexOf;
        m9a m9aVar = this.s;
        HashSet hashSet = m9aVar.L;
        int i5 = m9aVar.a0;
        int i6 = m9aVar.W;
        y7a y7aVar = m9aVar.j0;
        int i7 = ig9Var.f;
        View view = ig9Var.a;
        if (i7 == 6) {
            q8a q8aVar = (q8a) view;
            ArrayList arrayList = m9aVar.F1;
            if (arrayList != null && (i4 = i - this.h) >= 0 && i4 < arrayList.size()) {
                TLRPC.Document document2 = (TLRPC.Document) m9aVar.F1.get(i - this.h);
                if (document2 instanceof j9a) {
                    CharSequence charSequence = ((j9a) document2).a;
                    String str = m9aVar.B1;
                    q8aVar.getClass();
                    if (charSequence != null && str != null && (indexOf = charSequence.toString().toLowerCase().indexOf(str.toLowerCase())) >= 0) {
                        SpannableString spannableString = new SpannableString(charSequence);
                        spannableString.setSpan(new ForegroundColorSpan(nwb.w0(nwb.Mf, q8aVar.f.a1)), indexOf, str.length() + indexOf, 33);
                        charSequence = spannableString;
                    }
                    q8aVar.a.setText(charSequence);
                    q8aVar.b(false);
                }
            } else if (i == this.e) {
                q8aVar.a(kh6.M0(2131751154, null), false);
            } else if (i5 == 14) {
                q8aVar.a(kh6.M0(2131744466, null), false);
            } else {
                q8aVar.a(kh6.M0(2131754751, null), false);
            }
            q8aVar.c.setVisibility(8);
        } else if (i7 == 5) {
            TLRPC.Document document3 = (TLRPC.Document) m9aVar.E1.get((i - this.c) - 1);
            u8a u8aVar = (u8a) view;
            u8aVar.a(y7aVar);
            u8aVar.h.Z(ws5.b(document3), "100_100_firstframe", null, null, vr3.f(document3, nwb.m6, 0.2f, null), 0L, "tgs", document3, 0);
            u8aVar.R = true;
            u8aVar.d = document3;
            u8aVar.e = null;
        } else if (i7 == 4) {
            u8a u8aVar2 = (u8a) view;
            u8aVar2.c = i;
            ImageReceiver imageReceiver = u8aVar2.n;
            ArrayList arrayList2 = m9aVar.C1;
            if (arrayList2 != null && i >= 0 && i < arrayList2.size()) {
                bd9Var = (bd9) m9aVar.C1.get(i);
            } else {
                ArrayList arrayList3 = m9aVar.D1;
                if (arrayList3 != null && i >= (i3 = this.c) && i - i3 < arrayList3.size()) {
                    bd9Var = (bd9) m9aVar.D1.get(i - this.c);
                } else {
                    return;
                }
            }
            if (u8aVar2.h == null) {
                ImageReceiver imageReceiver2 = new ImageReceiver(u8aVar2);
                u8aVar2.h = imageReceiver2;
                imageReceiver2.m0(7);
                u8aVar2.h.I();
            }
            u8aVar2.h.p0(y7aVar);
            u8aVar2.y = bd9Var;
            u8aVar2.E = false;
            u8aVar2.d(m9aVar.K.contains(bd9Var), false);
            u8aVar2.b = false;
            u8aVar2.invalidate();
            if (i5 == 13) {
                u8aVar2.setDrawable(dy3.g(bd9Var.f));
            } else if (!bd9Var.b && bd9Var.f != null) {
                u8aVar2.s = true;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) dy6.d0(i6).r.get(bd9Var.f);
                if (tL_availableReaction != null) {
                    tob f = vr3.f(tL_availableReaction.activate_animation, nwb.m6, 0.2f, null);
                    boolean e = be6.e(8200);
                    ImageReceiver imageReceiver3 = u8aVar2.h;
                    TLRPC.Document document4 = tL_availableReaction.select_animation;
                    if (!e) {
                        imageReceiver3.Z(ws5.b(document4), "60_60_firstframe", null, null, f, 0L, "tgs", bd9Var, 0);
                    } else {
                        bd9 bd9Var2 = bd9Var;
                        imageReceiver3.Y(ws5.b(document4), "60_60_pcache", ws5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", bd9Var2, 0);
                        bd9Var = bd9Var2;
                    }
                    dy6.d0(i6);
                    dy6.o1(imageReceiver, ws5.b(tL_availableReaction.around_animation), xc9.a());
                } else {
                    u8aVar2.h.f();
                    imageReceiver.f();
                }
                u8aVar2.e = null;
                u8aVar2.d = null;
                u8aVar2.setDrawable(null);
                t8a t8aVar = u8aVar2.K;
                if (t8aVar != null) {
                    t8aVar.setVisibility(8);
                    u8aVar2.K.setImageReceiver(null);
                }
                if (tL_availableReaction == null && bd9Var.b) {
                    u8aVar2.setDrawable(dy3.g(bd9Var.f));
                }
            } else {
                u8aVar2.s = false;
                u8aVar2.e = new bn(bd9Var.g, (Paint.FontMetricsInt) null);
                u8aVar2.d = null;
                u8aVar2.h.f();
                imageReceiver.f();
                qm qmVar = (qm) y7aVar.m3.get(u8aVar2.e.getDocumentId());
                if (qmVar == null) {
                    cacheType2 = m9aVar.getCacheType();
                    qmVar = qm.m(i6, u8aVar2.e.getDocumentId(), null, cacheType2);
                    y7aVar.m3.put(u8aVar2.e.getDocumentId(), qmVar);
                }
                u8aVar2.setDrawable(qmVar);
            }
            if (!njc.h(i6).p() && i5 == 14 && bd9Var.b && bd9Var.d) {
                u8aVar2.b();
                u8aVar2.K.setVisibility(0);
                u8aVar2.setEmojicon(null);
                return;
            }
            if (bd9Var.e) {
                u8aVar2.setEmojicon(bd9Var.f);
            } else {
                u8aVar2.setEmojicon(null);
            }
            t8a t8aVar2 = u8aVar2.K;
            if (t8aVar2 != null) {
                t8aVar2.setVisibility(4);
            }
        } else if (i7 == 3) {
            u8a u8aVar3 = (u8a) view;
            u8aVar3.a = false;
            u8aVar3.c = i;
            u8aVar3.setPadding(bm.M(1.0f), bm.M(1.0f), bm.M(1.0f), bm.M(1.0f));
            u8aVar3.setDrawable(null);
            ArrayList arrayList4 = m9aVar.C1;
            if (arrayList4 != null && i >= 0 && i < arrayList4.size()) {
                bd9 bd9Var3 = (bd9) m9aVar.C1.get(i);
                u8aVar3.y = bd9Var3;
                long j = bd9Var3.g;
                if (j == 0) {
                    boolean contains2 = m9aVar.K.contains(bd9Var3);
                    u8aVar3.E = true;
                    u8aVar3.setDrawable(dy3.g(bd9Var3.f));
                    u8aVar3.d(contains2, false);
                    return;
                }
                l = Long.valueOf(j);
                if (i5 == 14 && !njc.h(i6).p() && bd9Var3.b && bd9Var3.d) {
                    u8aVar3.b();
                    u8aVar3.K.setVisibility(0);
                } else {
                    t8a t8aVar3 = u8aVar3.K;
                    if (t8aVar3 != null) {
                        t8aVar3.setVisibility(4);
                    }
                }
                document = null;
            } else {
                ArrayList arrayList5 = m9aVar.F1;
                if (arrayList5 != null && (i2 = i - this.h) >= 0 && i2 < arrayList5.size()) {
                    document = (TLRPC.Document) m9aVar.F1.get(i - this.h);
                    if (!(document instanceof j9a)) {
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
                    u8aVar3.e = new bn(document, (Paint.FontMetricsInt) null);
                    u8aVar3.d = document;
                    contains = hashSet.contains(Long.valueOf(document.id));
                } else {
                    bn bnVar = new bn(l.longValue(), (Paint.FontMetricsInt) null);
                    u8aVar3.e = bnVar;
                    u8aVar3.d = bnVar.document;
                    contains = hashSet.contains(l);
                }
                qm qmVar2 = (qm) y7aVar.m3.get(u8aVar3.e.getDocumentId());
                if (qmVar2 == null) {
                    cacheType = m9aVar.getCacheType();
                    qmVar2 = qm.m(i6, u8aVar3.e.getDocumentId(), null, cacheType);
                    y7aVar.m3.put(u8aVar3.e.getDocumentId(), qmVar2);
                }
                u8aVar3.setDrawable(qmVar2);
            }
            u8aVar3.d(contains, false);
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        View u8aVar;
        boolean z;
        m9a m9aVar = this.s;
        if (i == 6) {
            Context context = m9aVar.getContext();
            if (m9aVar.a0 == 6) {
                z = true;
            } else {
                z = false;
            }
            u8aVar = new q8a(m9aVar, context, z);
        } else if (i == 7) {
            u8aVar = new q82(m9aVar.getContext(), (byte) 25);
            u8aVar.setTag("searchbox");
        } else {
            u8aVar = new u8a(m9aVar, m9aVar.getContext());
        }
        if (m9aVar.g()) {
            u8aVar.setScaleX(0.0f);
            u8aVar.setScaleY(0.0f);
        }
        return new ig9(u8aVar);
    }
}
