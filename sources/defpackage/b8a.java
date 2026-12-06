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
public final class b8a extends be9 {
    public int c;
    public int d;
    public int h;
    public final r8a s;
    public int e = -1;
    public int f = -1;
    public int n = 1;
    public final ArrayList r = new ArrayList();

    public b8a(r8a r8aVar) {
        this.s = r8aVar;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
        if (i != 3 && i != 4) {
            return false;
        }
        return true;
    }

    public final void E(boolean z) {
        r8a r8aVar = this.s;
        int i = r8aVar.a0;
        ArrayList arrayList = this.r;
        new ArrayList(arrayList);
        this.h = -1;
        this.c = -1;
        boolean z2 = false;
        this.n = 0;
        arrayList.clear();
        ArrayList arrayList2 = r8aVar.C1;
        if (arrayList2 != null) {
            if (i == 4 && !arrayList2.isEmpty()) {
                int i2 = this.n;
                this.n = i2 + 1;
                this.e = i2;
                arrayList.add(1);
            }
            this.d = this.n;
            for (int i3 = 0; i3 < r8aVar.C1.size(); i3++) {
                this.n++;
                arrayList.add(Integer.valueOf(Objects.hash(-4342, r8aVar.C1.get(i3))));
            }
        }
        if (i == 14) {
            ArrayList arrayList3 = r8aVar.D1;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                int i4 = this.n;
                this.n = i4 + 1;
                this.f = i4;
                arrayList.add(2);
                this.c = this.n;
                for (int i5 = 0; i5 < r8aVar.D1.size(); i5++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, r8aVar.D1.get(i5))));
                }
            }
        } else {
            ArrayList arrayList4 = r8aVar.E1;
            if (arrayList4 != null) {
                if (i == 4 && !arrayList4.isEmpty()) {
                    int i6 = this.n;
                    this.n = i6 + 1;
                    this.f = i6;
                    arrayList.add(2);
                }
                this.c = this.n;
                for (int i7 = 0; i7 < r8aVar.E1.size(); i7++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, r8aVar.E1.get(i7))));
                }
            }
        }
        ArrayList arrayList5 = r8aVar.F1;
        if (arrayList5 != null) {
            int i8 = this.n;
            this.h = i8;
            this.n = arrayList5.size() + i8;
        }
        f();
        if (r8aVar.A1 && this.n == 0) {
            z2 = true;
        }
        if (r8aVar.I1 != z2) {
            r8aVar.I1 = z2;
            ValueAnimator valueAnimator = r8aVar.J1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            r8aVar.J1 = ofFloat;
            ofFloat.addUpdateListener(new w6a(r8aVar, z2, (byte) 1));
            r8aVar.J1.addListener(new k7a(r8aVar, z2, (byte) 1));
            r8aVar.J1.setInterpolator(n63.h);
            r8aVar.J1.setDuration(100L);
            r8aVar.J1.start();
            if (z2) {
                r8a.D(r8aVar.W, r8aVar.m0);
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
        r8a r8aVar = this.s;
        int i3 = r8aVar.a0;
        if (i != this.e && i != this.f) {
            if (i3 == 14) {
                ArrayList arrayList = r8aVar.D1;
                if (arrayList != null && i >= (i2 = this.c) && i - i2 < arrayList.size()) {
                    return 4;
                }
            } else {
                int i4 = this.c;
                if (i > i4 && (i - i4) - 1 < r8aVar.E1.size()) {
                    return 5;
                }
            }
            ArrayList arrayList2 = r8aVar.C1;
            if (arrayList2 != null) {
                int i5 = this.d;
                if (i <= i5 || (i - i5) - 1 >= arrayList2.size() || (i3 != 13 && ((wb9) r8aVar.C1.get((i - this.d) - 1)).g == 0)) {
                    int i6 = i - this.h;
                    if (i6 >= 0 && i6 < r8aVar.F1.size()) {
                        if (!(r8aVar.F1.get(i - this.h) instanceof o8a)) {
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
    public final void t(ef9 ef9Var, int i) {
        TLRPC.Document document;
        Long l;
        int i2;
        boolean contains;
        int cacheType;
        int i3;
        wb9 wb9Var;
        int cacheType2;
        int i4;
        int indexOf;
        r8a r8aVar = this.s;
        HashSet hashSet = r8aVar.L;
        int i5 = r8aVar.a0;
        int i6 = r8aVar.W;
        e7a e7aVar = r8aVar.j0;
        int i7 = ef9Var.f;
        View view = ef9Var.a;
        if (i7 == 6) {
            w7a w7aVar = (w7a) view;
            ArrayList arrayList = r8aVar.F1;
            if (arrayList != null && (i4 = i - this.h) >= 0 && i4 < arrayList.size()) {
                TLRPC.Document document2 = (TLRPC.Document) r8aVar.F1.get(i - this.h);
                if (document2 instanceof o8a) {
                    CharSequence charSequence = ((o8a) document2).a;
                    String str = r8aVar.B1;
                    w7aVar.getClass();
                    if (charSequence != null && str != null && (indexOf = charSequence.toString().toLowerCase().indexOf(str.toLowerCase())) >= 0) {
                        SpannableString spannableString = new SpannableString(charSequence);
                        spannableString.setSpan(new ForegroundColorSpan(svb.w0(svb.Mf, w7aVar.f.a1)), indexOf, str.length() + indexOf, 33);
                        charSequence = spannableString;
                    }
                    w7aVar.a.setText(charSequence);
                    w7aVar.b(false);
                }
            } else if (i == this.e) {
                w7aVar.a(fg6.M0(2131751154, null), false);
            } else if (i5 == 14) {
                w7aVar.a(fg6.M0(2131744475, null), false);
            } else {
                w7aVar.a(fg6.M0(2131754751, null), false);
            }
            w7aVar.c.setVisibility(8);
        } else if (i7 == 5) {
            TLRPC.Document document3 = (TLRPC.Document) r8aVar.E1.get((i - this.c) - 1);
            a8a a8aVar = (a8a) view;
            a8aVar.a(e7aVar);
            a8aVar.h.Z(sr5.b(document3), "100_100_firstframe", null, null, sr3.f(document3, svb.m6, 0.2f, null), 0L, "tgs", document3, 0);
            a8aVar.R = true;
            a8aVar.d = document3;
            a8aVar.e = null;
        } else if (i7 == 4) {
            a8a a8aVar2 = (a8a) view;
            a8aVar2.c = i;
            ImageReceiver imageReceiver = a8aVar2.n;
            ArrayList arrayList2 = r8aVar.C1;
            if (arrayList2 != null && i >= 0 && i < arrayList2.size()) {
                wb9Var = (wb9) r8aVar.C1.get(i);
            } else {
                ArrayList arrayList3 = r8aVar.D1;
                if (arrayList3 != null && i >= (i3 = this.c) && i - i3 < arrayList3.size()) {
                    wb9Var = (wb9) r8aVar.D1.get(i - this.c);
                } else {
                    return;
                }
            }
            if (a8aVar2.h == null) {
                ImageReceiver imageReceiver2 = new ImageReceiver(a8aVar2);
                a8aVar2.h = imageReceiver2;
                imageReceiver2.m0(7);
                a8aVar2.h.I();
            }
            a8aVar2.h.p0(e7aVar);
            a8aVar2.y = wb9Var;
            a8aVar2.E = false;
            a8aVar2.d(r8aVar.K.contains(wb9Var), false);
            a8aVar2.b = false;
            a8aVar2.invalidate();
            if (i5 == 13) {
                a8aVar2.setDrawable(yx3.g(wb9Var.f));
            } else if (!wb9Var.b && wb9Var.f != null) {
                a8aVar2.s = true;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) yw6.d0(i6).r.get(wb9Var.f);
                if (tL_availableReaction != null) {
                    xnb f = sr3.f(tL_availableReaction.activate_animation, svb.m6, 0.2f, null);
                    boolean e = wc6.e(8200);
                    ImageReceiver imageReceiver3 = a8aVar2.h;
                    TLRPC.Document document4 = tL_availableReaction.select_animation;
                    if (!e) {
                        imageReceiver3.Z(sr5.b(document4), "60_60_firstframe", null, null, f, 0L, "tgs", wb9Var, 0);
                    } else {
                        wb9 wb9Var2 = wb9Var;
                        imageReceiver3.Y(sr5.b(document4), "60_60_pcache", sr5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", wb9Var2, 0);
                        wb9Var = wb9Var2;
                    }
                    yw6.d0(i6);
                    yw6.o1(imageReceiver, sr5.b(tL_availableReaction.around_animation), sb9.a());
                } else {
                    a8aVar2.h.f();
                    imageReceiver.f();
                }
                a8aVar2.e = null;
                a8aVar2.d = null;
                a8aVar2.setDrawable(null);
                z7a z7aVar = a8aVar2.K;
                if (z7aVar != null) {
                    z7aVar.setVisibility(8);
                    a8aVar2.K.setImageReceiver(null);
                }
                if (tL_availableReaction == null && wb9Var.b) {
                    a8aVar2.setDrawable(yx3.g(wb9Var.f));
                }
            } else {
                a8aVar2.s = false;
                a8aVar2.e = new um(wb9Var.g, (Paint.FontMetricsInt) null);
                a8aVar2.d = null;
                a8aVar2.h.f();
                imageReceiver.f();
                jm jmVar = (jm) e7aVar.m3.get(a8aVar2.e.getDocumentId());
                if (jmVar == null) {
                    cacheType2 = r8aVar.getCacheType();
                    jmVar = jm.m(i6, a8aVar2.e.getDocumentId(), null, cacheType2);
                    e7aVar.m3.put(a8aVar2.e.getDocumentId(), jmVar);
                }
                a8aVar2.setDrawable(jmVar);
            }
            if (!uic.h(i6).p() && i5 == 14 && wb9Var.b && wb9Var.d) {
                a8aVar2.b();
                a8aVar2.K.setVisibility(0);
                a8aVar2.setEmojicon(null);
                return;
            }
            if (wb9Var.e) {
                a8aVar2.setEmojicon(wb9Var.f);
            } else {
                a8aVar2.setEmojicon(null);
            }
            z7a z7aVar2 = a8aVar2.K;
            if (z7aVar2 != null) {
                z7aVar2.setVisibility(4);
            }
        } else if (i7 == 3) {
            a8a a8aVar3 = (a8a) view;
            a8aVar3.a = false;
            a8aVar3.c = i;
            a8aVar3.setPadding(ul.M(1.0f), ul.M(1.0f), ul.M(1.0f), ul.M(1.0f));
            a8aVar3.setDrawable(null);
            ArrayList arrayList4 = r8aVar.C1;
            if (arrayList4 != null && i >= 0 && i < arrayList4.size()) {
                wb9 wb9Var3 = (wb9) r8aVar.C1.get(i);
                a8aVar3.y = wb9Var3;
                long j = wb9Var3.g;
                if (j == 0) {
                    boolean contains2 = r8aVar.K.contains(wb9Var3);
                    a8aVar3.E = true;
                    a8aVar3.setDrawable(yx3.g(wb9Var3.f));
                    a8aVar3.d(contains2, false);
                    return;
                }
                l = Long.valueOf(j);
                if (i5 == 14 && !uic.h(i6).p() && wb9Var3.b && wb9Var3.d) {
                    a8aVar3.b();
                    a8aVar3.K.setVisibility(0);
                } else {
                    z7a z7aVar3 = a8aVar3.K;
                    if (z7aVar3 != null) {
                        z7aVar3.setVisibility(4);
                    }
                }
                document = null;
            } else {
                ArrayList arrayList5 = r8aVar.F1;
                if (arrayList5 != null && (i2 = i - this.h) >= 0 && i2 < arrayList5.size()) {
                    document = (TLRPC.Document) r8aVar.F1.get(i - this.h);
                    if (!(document instanceof o8a)) {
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
                    a8aVar3.e = new um(document, (Paint.FontMetricsInt) null);
                    a8aVar3.d = document;
                    contains = hashSet.contains(Long.valueOf(document.id));
                } else {
                    um umVar = new um(l.longValue(), (Paint.FontMetricsInt) null);
                    a8aVar3.e = umVar;
                    a8aVar3.d = umVar.document;
                    contains = hashSet.contains(l);
                }
                jm jmVar2 = (jm) e7aVar.m3.get(a8aVar3.e.getDocumentId());
                if (jmVar2 == null) {
                    cacheType = r8aVar.getCacheType();
                    jmVar2 = jm.m(i6, a8aVar3.e.getDocumentId(), null, cacheType);
                    e7aVar.m3.put(a8aVar3.e.getDocumentId(), jmVar2);
                }
                a8aVar3.setDrawable(jmVar2);
            }
            a8aVar3.d(contains, false);
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        View a8aVar;
        boolean z;
        r8a r8aVar = this.s;
        if (i == 6) {
            Context context = r8aVar.getContext();
            if (r8aVar.a0 == 6) {
                z = true;
            } else {
                z = false;
            }
            a8aVar = new w7a(r8aVar, context, z);
        } else if (i == 7) {
            a8aVar = new m82(r8aVar.getContext(), (byte) 25);
            a8aVar.setTag("searchbox");
        } else {
            a8aVar = new a8a(r8aVar, r8aVar.getContext());
        }
        if (r8aVar.g()) {
            a8aVar.setScaleX(0.0f);
            a8aVar.setScaleY(0.0f);
        }
        return new ef9(a8aVar);
    }
}
