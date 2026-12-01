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
public final class r5a extends sb9 {
    public int c;
    public int d;
    public int h;
    public final h6a s;
    public int e = -1;
    public int f = -1;
    public int n = 1;
    public final ArrayList r = new ArrayList();

    public r5a(h6a h6aVar) {
        this.s = h6aVar;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
        if (i != 3 && i != 4) {
            return false;
        }
        return true;
    }

    public final void E(boolean z) {
        h6a h6aVar = this.s;
        int i = h6aVar.a0;
        ArrayList arrayList = this.r;
        new ArrayList(arrayList);
        this.h = -1;
        this.c = -1;
        boolean z2 = false;
        this.n = 0;
        arrayList.clear();
        ArrayList arrayList2 = h6aVar.C1;
        if (arrayList2 != null) {
            if (i == 4 && !arrayList2.isEmpty()) {
                int i2 = this.n;
                this.n = i2 + 1;
                this.e = i2;
                arrayList.add(1);
            }
            this.d = this.n;
            for (int i3 = 0; i3 < h6aVar.C1.size(); i3++) {
                this.n++;
                arrayList.add(Integer.valueOf(Objects.hash(-4342, h6aVar.C1.get(i3))));
            }
        }
        if (i == 14) {
            ArrayList arrayList3 = h6aVar.D1;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                int i4 = this.n;
                this.n = i4 + 1;
                this.f = i4;
                arrayList.add(2);
                this.c = this.n;
                for (int i5 = 0; i5 < h6aVar.D1.size(); i5++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, h6aVar.D1.get(i5))));
                }
            }
        } else {
            ArrayList arrayList4 = h6aVar.E1;
            if (arrayList4 != null) {
                if (i == 4 && !arrayList4.isEmpty()) {
                    int i6 = this.n;
                    this.n = i6 + 1;
                    this.f = i6;
                    arrayList.add(2);
                }
                this.c = this.n;
                for (int i7 = 0; i7 < h6aVar.E1.size(); i7++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, h6aVar.E1.get(i7))));
                }
            }
        }
        ArrayList arrayList5 = h6aVar.F1;
        if (arrayList5 != null) {
            int i8 = this.n;
            this.h = i8;
            this.n = arrayList5.size() + i8;
        }
        f();
        if (h6aVar.A1 && this.n == 0) {
            z2 = true;
        }
        if (h6aVar.I1 != z2) {
            h6aVar.I1 = z2;
            ValueAnimator valueAnimator = h6aVar.J1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            h6aVar.J1 = ofFloat;
            ofFloat.addUpdateListener(new n4a(h6aVar, z2, (byte) 1));
            h6aVar.J1.addListener(new a5a(h6aVar, z2, (byte) 1));
            h6aVar.J1.setInterpolator(q53.h);
            h6aVar.J1.setDuration(100L);
            h6aVar.J1.start();
            if (z2) {
                h6a.D(h6aVar.W, h6aVar.m0);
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
        h6a h6aVar = this.s;
        int i3 = h6aVar.a0;
        if (i != this.e && i != this.f) {
            if (i3 == 14) {
                ArrayList arrayList = h6aVar.D1;
                if (arrayList != null && i >= (i2 = this.c) && i - i2 < arrayList.size()) {
                    return 4;
                }
            } else {
                int i4 = this.c;
                if (i > i4 && (i - i4) - 1 < h6aVar.E1.size()) {
                    return 5;
                }
            }
            ArrayList arrayList2 = h6aVar.C1;
            if (arrayList2 != null) {
                int i5 = this.d;
                if (i <= i5 || (i - i5) - 1 >= arrayList2.size() || (i3 != 13 && ((m99) h6aVar.C1.get((i - this.d) - 1)).g == 0)) {
                    int i6 = i - this.h;
                    if (i6 >= 0 && i6 < h6aVar.F1.size()) {
                        if (!(h6aVar.F1.get(i - this.h) instanceof e6a)) {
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
    public final void t(yc9 yc9Var, int i) {
        TLRPC.Document document;
        Long l;
        int i2;
        boolean contains;
        int cacheType;
        int i3;
        m99 m99Var;
        int cacheType2;
        int i4;
        int indexOf;
        h6a h6aVar = this.s;
        HashSet hashSet = h6aVar.L;
        int i5 = h6aVar.a0;
        int i6 = h6aVar.W;
        u4a u4aVar = h6aVar.j0;
        int i7 = yc9Var.f;
        View view = yc9Var.a;
        if (i7 == 6) {
            m5a m5aVar = (m5a) view;
            ArrayList arrayList = h6aVar.F1;
            if (arrayList != null && (i4 = i - this.h) >= 0 && i4 < arrayList.size()) {
                TLRPC.Document document2 = (TLRPC.Document) h6aVar.F1.get(i - this.h);
                if (document2 instanceof e6a) {
                    CharSequence charSequence = ((e6a) document2).a;
                    String str = h6aVar.B1;
                    m5aVar.getClass();
                    if (charSequence != null && str != null && (indexOf = charSequence.toString().toLowerCase().indexOf(str.toLowerCase())) >= 0) {
                        SpannableString spannableString = new SpannableString(charSequence);
                        spannableString.setSpan(new ForegroundColorSpan(ctb.v0(ctb.Mf, m5aVar.f.a1)), indexOf, str.length() + indexOf, 33);
                        charSequence = spannableString;
                    }
                    m5aVar.a.setText(charSequence);
                    m5aVar.b(false);
                }
            } else if (i == this.e) {
                m5aVar.a(ve6.M0(2131751153, null), false);
            } else if (i5 == 14) {
                m5aVar.a(ve6.M0(2131744525, null), false);
            } else {
                m5aVar.a(ve6.M0(2131754751, null), false);
            }
            m5aVar.c.setVisibility(8);
        } else if (i7 == 5) {
            TLRPC.Document document3 = (TLRPC.Document) h6aVar.E1.get((i - this.c) - 1);
            q5a q5aVar = (q5a) view;
            q5aVar.a(u4aVar);
            q5aVar.h.Z(jq5.b(document3), "100_100_firstframe", null, null, sq3.f(document3, ctb.m6, 0.2f, null), 0L, "tgs", document3, 0);
            q5aVar.R = true;
            q5aVar.d = document3;
            q5aVar.e = null;
        } else if (i7 == 4) {
            q5a q5aVar2 = (q5a) view;
            q5aVar2.c = i;
            ImageReceiver imageReceiver = q5aVar2.n;
            ArrayList arrayList2 = h6aVar.C1;
            if (arrayList2 != null && i >= 0 && i < arrayList2.size()) {
                m99Var = (m99) h6aVar.C1.get(i);
            } else {
                ArrayList arrayList3 = h6aVar.D1;
                if (arrayList3 != null && i >= (i3 = this.c) && i - i3 < arrayList3.size()) {
                    m99Var = (m99) h6aVar.D1.get(i - this.c);
                } else {
                    return;
                }
            }
            if (q5aVar2.h == null) {
                ImageReceiver imageReceiver2 = new ImageReceiver(q5aVar2);
                q5aVar2.h = imageReceiver2;
                imageReceiver2.m0(7);
                q5aVar2.h.I();
            }
            q5aVar2.h.p0(u4aVar);
            q5aVar2.y = m99Var;
            q5aVar2.E = false;
            q5aVar2.d(h6aVar.K.contains(m99Var), false);
            q5aVar2.b = false;
            q5aVar2.invalidate();
            if (i5 == 13) {
                q5aVar2.setDrawable(zw3.g(m99Var.f));
            } else if (!m99Var.b && m99Var.f != null) {
                q5aVar2.s = true;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) ov6.d0(i6).r.get(m99Var.f);
                if (tL_availableReaction != null) {
                    ilb f = sq3.f(tL_availableReaction.activate_animation, ctb.m6, 0.2f, null);
                    boolean e = mb6.e(8200);
                    ImageReceiver imageReceiver3 = q5aVar2.h;
                    TLRPC.Document document4 = tL_availableReaction.select_animation;
                    if (!e) {
                        imageReceiver3.Z(jq5.b(document4), "60_60_firstframe", null, null, f, 0L, "tgs", m99Var, 0);
                    } else {
                        m99 m99Var2 = m99Var;
                        imageReceiver3.Y(jq5.b(document4), "60_60_pcache", jq5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", m99Var2, 0);
                        m99Var = m99Var2;
                    }
                    ov6.d0(i6);
                    ov6.o1(imageReceiver, jq5.b(tL_availableReaction.around_animation), i99.a());
                } else {
                    q5aVar2.h.f();
                    imageReceiver.f();
                }
                q5aVar2.e = null;
                q5aVar2.d = null;
                q5aVar2.setDrawable(null);
                p5a p5aVar = q5aVar2.K;
                if (p5aVar != null) {
                    p5aVar.setVisibility(8);
                    q5aVar2.K.setImageReceiver(null);
                }
                if (tL_availableReaction == null && m99Var.b) {
                    q5aVar2.setDrawable(zw3.g(m99Var.f));
                }
            } else {
                q5aVar2.s = false;
                q5aVar2.e = new gm(m99Var.g, (Paint.FontMetricsInt) null);
                q5aVar2.d = null;
                q5aVar2.h.f();
                imageReceiver.f();
                vl vlVar = (vl) u4aVar.l3.get(q5aVar2.e.getDocumentId());
                if (vlVar == null) {
                    cacheType2 = h6aVar.getCacheType();
                    vlVar = vl.m(i6, q5aVar2.e.getDocumentId(), null, cacheType2);
                    u4aVar.l3.put(q5aVar2.e.getDocumentId(), vlVar);
                }
                q5aVar2.setDrawable(vlVar);
            }
            if (!bgc.h(i6).p() && i5 == 14 && m99Var.b && m99Var.d) {
                q5aVar2.b();
                q5aVar2.K.setVisibility(0);
                q5aVar2.setEmojicon(null);
                return;
            }
            if (m99Var.e) {
                q5aVar2.setEmojicon(m99Var.f);
            } else {
                q5aVar2.setEmojicon(null);
            }
            p5a p5aVar2 = q5aVar2.K;
            if (p5aVar2 != null) {
                p5aVar2.setVisibility(4);
            }
        } else if (i7 == 3) {
            q5a q5aVar3 = (q5a) view;
            q5aVar3.a = false;
            q5aVar3.c = i;
            q5aVar3.setPadding(gl.M(1.0f), gl.M(1.0f), gl.M(1.0f), gl.M(1.0f));
            q5aVar3.setDrawable(null);
            ArrayList arrayList4 = h6aVar.C1;
            if (arrayList4 != null && i >= 0 && i < arrayList4.size()) {
                m99 m99Var3 = (m99) h6aVar.C1.get(i);
                q5aVar3.y = m99Var3;
                long j = m99Var3.g;
                if (j == 0) {
                    boolean contains2 = h6aVar.K.contains(m99Var3);
                    q5aVar3.E = true;
                    q5aVar3.setDrawable(zw3.g(m99Var3.f));
                    q5aVar3.d(contains2, false);
                    return;
                }
                l = Long.valueOf(j);
                if (i5 == 14 && !bgc.h(i6).p() && m99Var3.b && m99Var3.d) {
                    q5aVar3.b();
                    q5aVar3.K.setVisibility(0);
                } else {
                    p5a p5aVar3 = q5aVar3.K;
                    if (p5aVar3 != null) {
                        p5aVar3.setVisibility(4);
                    }
                }
                document = null;
            } else {
                ArrayList arrayList5 = h6aVar.F1;
                if (arrayList5 != null && (i2 = i - this.h) >= 0 && i2 < arrayList5.size()) {
                    document = (TLRPC.Document) h6aVar.F1.get(i - this.h);
                    if (!(document instanceof e6a)) {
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
                    q5aVar3.e = new gm(document, (Paint.FontMetricsInt) null);
                    q5aVar3.d = document;
                    contains = hashSet.contains(Long.valueOf(document.id));
                } else {
                    gm gmVar = new gm(l.longValue(), (Paint.FontMetricsInt) null);
                    q5aVar3.e = gmVar;
                    q5aVar3.d = gmVar.document;
                    contains = hashSet.contains(l);
                }
                vl vlVar2 = (vl) u4aVar.l3.get(q5aVar3.e.getDocumentId());
                if (vlVar2 == null) {
                    cacheType = h6aVar.getCacheType();
                    vlVar2 = vl.m(i6, q5aVar3.e.getDocumentId(), null, cacheType);
                    u4aVar.l3.put(q5aVar3.e.getDocumentId(), vlVar2);
                }
                q5aVar3.setDrawable(vlVar2);
            }
            q5aVar3.d(contains, false);
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        View q5aVar;
        boolean z;
        h6a h6aVar = this.s;
        if (i == 6) {
            Context context = h6aVar.getContext();
            if (h6aVar.a0 == 6) {
                z = true;
            } else {
                z = false;
            }
            q5aVar = new m5a(h6aVar, context, z);
        } else if (i == 7) {
            q5aVar = new u72(h6aVar.getContext(), (byte) 25);
            q5aVar.setTag("searchbox");
        } else {
            q5aVar = new q5a(h6aVar, h6aVar.getContext());
        }
        if (h6aVar.g()) {
            q5aVar.setScaleX(0.0f);
            q5aVar.setScaleY(0.0f);
        }
        return new yc9(q5aVar);
    }
}
