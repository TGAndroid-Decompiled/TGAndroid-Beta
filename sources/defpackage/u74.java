package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.ShapeDrawable;
import android.os.SystemClock;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class u74 extends no9 {
    public int H;
    public int I;
    public final j94 J;
    public ArrayList h;
    public int c = -1;
    public int d = -1;
    public int e = -1;
    public int f = -1;
    public final ArrayList n = new ArrayList();
    public final SparseIntArray r = new SparseIntArray();
    public final SparseIntArray s = new SparseIntArray();
    public final SparseIntArray w = new SparseIntArray();
    public final SparseIntArray x = new SparseIntArray();
    public final ArrayList y = new ArrayList();

    public u74(j94 j94Var) {
        this.J = j94Var;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
        if (i != 0 && i != 4 && i != 3 && i != 6) {
            return false;
        }
        return true;
    }

    public final void E(int i, View view) {
        boolean z;
        boolean z2;
        int min;
        Integer num;
        float f;
        j94 j94Var = this.J;
        ArrayList arrayList = j94Var.u1;
        int i2 = this.x.get(i);
        if (i2 >= 0 && i2 < arrayList.size()) {
            x74 x74Var = (x74) arrayList.get(i2);
            if (!x74Var.h) {
                if (i2 + 1 == arrayList.size()) {
                    z = true;
                } else {
                    z = false;
                }
                int intValue = ((Integer) this.y.get(i2)).intValue();
                j94Var.s1.add(Long.valueOf(x74Var.b.id));
                if (!mfe.h(j94Var.g1).p() && !j94Var.Y0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                int i3 = j94Var.U.J * 3;
                if ((x74Var.f && !x74Var.g && (x74Var.e || z2)) || x74Var.h) {
                    min = x74Var.c.size();
                } else {
                    min = Math.min(i3, x74Var.c.size());
                }
                Integer num2 = null;
                if (x74Var.c.size() > i3) {
                    num = Integer.valueOf(intValue + 1 + min);
                } else {
                    num = null;
                }
                x74Var.h = true;
                int size = x74Var.c.size() - min;
                if (size > 0) {
                    num = Integer.valueOf(intValue + 1 + min);
                    num2 = Integer.valueOf(size);
                }
                G(false);
                H();
                if (num != null && num2 != null) {
                    j94Var.u2 = view;
                    j94Var.v2 = num.intValue();
                    j94Var.w2 = num2.intValue() + num.intValue();
                    j94Var.x2 = SystemClock.elapsedRealtime();
                    p(num.intValue(), num2.intValue());
                    g(num.intValue());
                    if (z) {
                        int intValue2 = num.intValue();
                        if (num2.intValue() > i3 / 2) {
                            f = 1.5f;
                        } else {
                            f = 4.0f;
                        }
                        j94Var.post(new t74(this, f, intValue2, (byte) 0));
                    }
                }
            }
        }
    }

    public final void F(boolean z) {
        j94 j94Var = this.J;
        ArrayList arrayList = j94Var.r1;
        if (j94Var.V2) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.n);
        q57 e0 = q57.e0(j94Var.g1);
        ArrayList arrayList3 = e0.w0[1];
        arrayList.clear();
        int size = arrayList3.size();
        for (int i = 0; i < size; i++) {
            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList3.get(i);
            if (!e0.E0(stickerSetCovered.set.id, true) || j94Var.t1.contains(Long.valueOf(stickerSetCovered.set.id))) {
                arrayList.add(stickerSetCovered);
            }
        }
        G(z);
        H();
        h94 h94Var = j94Var.a0;
        if (h94Var != null) {
            h94Var.f();
        }
        re8.a(new s82(this, arrayList2, (byte) 2), false).c(this);
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet b0;
        j94 j94Var = this.J;
        ArrayList arrayList2 = j94Var.r1;
        ArrayList arrayList3 = j94Var.s1;
        int i = j94Var.g1;
        ArrayList arrayList4 = j94Var.u1;
        arrayList4.clear();
        if (j94Var.g2) {
            q57 e0 = q57.e0(i);
            if (z || (arrayList = this.h) == null) {
                arrayList = new ArrayList(e0.u0(5));
                this.h = arrayList;
            }
            if (!mfe.h(i).p() && !j94Var.Y0) {
                z2 = false;
            } else {
                z2 = true;
            }
            TLRPC.ChatFull chatFull = j94Var.N1;
            if (chatFull != null && (stickerSet = chatFull.emojiset) != null && (b0 = e0.b0(stickerSet)) != null) {
                x74 x74Var = new x74();
                x74Var.b = j94Var.N1.emojiset;
                x74Var.c = new ArrayList(b0.documents);
                x74Var.e = true;
                x74Var.f = true;
                x74Var.g = false;
                x74Var.h = true;
                x74Var.i = true;
                arrayList4.add(x74Var);
                TLRPC.StickerSet stickerSet2 = x74Var.b;
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i2);
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set.id == stickerSet2.id) {
                        arrayList.remove(i2);
                        break;
                    }
                    i2++;
                }
            }
            if (!z2) {
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) arrayList.get(i3);
                    if (tL_messages_stickerSet2 != null && !vh7.g4(tL_messages_stickerSet2)) {
                        x74 x74Var2 = new x74();
                        x74Var2.b = tL_messages_stickerSet2.set;
                        x74Var2.c = new ArrayList(tL_messages_stickerSet2.documents);
                        x74Var2.e = true;
                        x74Var2.f = e0.E0(tL_messages_stickerSet2.set.id, true);
                        x74Var2.g = false;
                        x74Var2.h = true;
                        arrayList4.add(x74Var2);
                        arrayList.remove(i3);
                        i3--;
                    }
                    i3++;
                }
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) arrayList.get(i4);
                if (z2) {
                    x74 x74Var3 = new x74();
                    TLRPC.StickerSet stickerSet3 = tL_messages_stickerSet3.set;
                    x74Var3.b = stickerSet3;
                    x74Var3.c = tL_messages_stickerSet3.documents;
                    x74Var3.e = false;
                    x74Var3.f = e0.E0(stickerSet3.id, true);
                    x74Var3.g = false;
                    x74Var3.h = true;
                    arrayList4.add(x74Var3);
                } else {
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    if (tL_messages_stickerSet3 != null && tL_messages_stickerSet3.documents != null) {
                        for (int i5 = 0; i5 < tL_messages_stickerSet3.documents.size(); i5++) {
                            boolean y3 = vh7.y3(tL_messages_stickerSet3.documents.get(i5));
                            ArrayList<TLRPC.Document> arrayList7 = tL_messages_stickerSet3.documents;
                            if (y3) {
                                arrayList5.add(arrayList7.get(i5));
                            } else {
                                arrayList6.add(arrayList7.get(i5));
                            }
                        }
                    }
                    if (arrayList5.size() > 0) {
                        x74 x74Var4 = new x74();
                        x74Var4.b = tL_messages_stickerSet3.set;
                        x74Var4.c = new ArrayList(arrayList5);
                        x74Var4.e = true;
                        x74Var4.f = e0.E0(tL_messages_stickerSet3.set.id, true);
                        x74Var4.g = false;
                        x74Var4.h = true;
                        arrayList4.add(x74Var4);
                    }
                    if (arrayList6.size() > 0) {
                        x74 x74Var5 = new x74();
                        x74Var5.b = tL_messages_stickerSet3.set;
                        x74Var5.c = new ArrayList(arrayList6);
                        x74Var5.e = false;
                        x74Var5.f = e0.E0(tL_messages_stickerSet3.set.id, true);
                        x74Var5.g = false;
                        x74Var5.h = arrayList3.contains(Long.valueOf(x74Var5.b.id));
                        arrayList4.add(x74Var5);
                    }
                }
            }
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList2.get(i6);
                x74 x74Var6 = new x74();
                x74Var6.f = e0.E0(stickerSetCovered.set.id, true);
                TLRPC.StickerSet stickerSet4 = stickerSetCovered.set;
                x74Var6.b = stickerSet4;
                if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                    x74Var6.c = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                    TLRPC.TL_messages_stickerSet n0 = e0.n0(q57.c0(stickerSet4), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                    if (n0 != null) {
                        x74Var6.c = n0.documents;
                    } else {
                        x74Var6.d = q57.c0(stickerSetCovered.set);
                    }
                } else {
                    x74Var6.c = stickerSetCovered.covers;
                }
                ArrayList arrayList8 = x74Var6.c;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int i7 = 0;
                    while (true) {
                        if (i7 < x74Var6.c.size()) {
                            if (!vh7.y3((TLRPC.Document) x74Var6.c.get(i7))) {
                                z3 = true;
                                break;
                            }
                            i7++;
                        } else {
                            z3 = false;
                            break;
                        }
                    }
                    x74Var6.e = !z3;
                    x74Var6.h = arrayList3.contains(Long.valueOf(x74Var6.b.id));
                    x74Var6.g = true;
                    arrayList4.add(x74Var6);
                }
            }
            p74 p74Var = j94Var.M;
            if (p74Var != null) {
                p74Var.p(j94Var.getEmojipacks());
            }
        }
    }

    public final void H() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u74.H():void");
    }

    @Override
    public final int b() {
        return this.H;
    }

    @Override
    public final long c(int i) {
        return i;
    }

    @Override
    public final int d(int i) {
        if (i == this.d) {
            return 4;
        }
        if (i != this.c && i != this.f) {
            SparseIntArray sparseIntArray = this.r;
            if (sparseIntArray.indexOfKey(i) >= 0) {
                int i2 = sparseIntArray.get(i);
                char[] cArr = i44.a;
                if (i2 >= 8) {
                    return 5;
                }
                return 1;
            } else if (this.J.h0 && i == 0) {
                return 2;
            } else {
                if (this.w.indexOfKey(i) >= 0) {
                    return 3;
                }
                if (this.x.indexOfKey(i) >= 0) {
                    return 6;
                }
                return 0;
            }
        }
        return 1;
    }

    @Override
    public final void f() {
        F(false);
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        String str;
        String str2;
        Long l;
        TLRPC.Document document;
        int min;
        int i2;
        Long valueOf;
        x74 x74Var;
        int i3 = i;
        j94 j94Var = this.J;
        String[] strArr = j94Var.e1;
        l74 l74Var = j94Var.U;
        int i4 = j94Var.g1;
        ArrayList arrayList = j94Var.u1;
        int i5 = pp9Var.f;
        View view = pp9Var.a;
        int i6 = 8;
        boolean z = true;
        x74 x74Var2 = null;
        if (i5 != 0) {
            SparseIntArray sparseIntArray = this.r;
            if (i5 != 1) {
                if (i5 != 5) {
                    if (i5 == 6) {
                        z74 z74Var = (z74) view;
                        int i7 = this.x.get(i3);
                        int i8 = l74Var.J * 3;
                        if (i7 >= 0 && i7 < arrayList.size()) {
                            x74Var2 = (x74) arrayList.get(i7);
                        }
                        if (x74Var2 != null) {
                            z74Var.a.setText("+" + ((x74Var2.c.size() - i8) + 1));
                            return;
                        }
                        return;
                    }
                    return;
                }
                b84 b84Var = (b84) view;
                int length = sparseIntArray.get(i3) - strArr.length;
                x74 x74Var3 = (x74) arrayList.get(length);
                int i9 = length - 1;
                if (i9 >= 0) {
                    x74Var = (x74) arrayList.get(i9);
                } else {
                    x74Var = null;
                }
                if (x74Var3 == null || !x74Var3.g || (x74Var != null && !x74Var.e && x74Var.f && !mfe.h(i4).p())) {
                    z = false;
                }
                if (x74Var3 != null && x74Var3.d != null) {
                    q57.e0(i4).o0(x74Var3.d, false);
                    x74Var3.d = null;
                }
                n19 n19Var = b84Var.r;
                if (x74Var3 != null) {
                    b84Var.x = x74Var3;
                    b84Var.y = z;
                    b84Var.d.l(x74Var3.b.title, false);
                    TextView textView = b84Var.e;
                    if (x74Var3.i) {
                        i6 = 0;
                    }
                    textView.setVisibility(i6);
                    if (x74Var3.f && !x74Var3.b.official) {
                        n19Var.b(qo6.M0(2131745643, null), new a84(b84Var, (byte) 5), false);
                    } else {
                        n19Var.b(qo6.M0(2131743325, null), new a84(b84Var, (byte) 6), false);
                    }
                    b84Var.a(false);
                    return;
                }
                return;
            }
            dnb dnbVar = (dnb) view;
            dnbVar.getClass();
            int i10 = sparseIntArray.get(i3);
            if (i3 == this.c) {
                dnbVar.b(qo6.M0(2131750758, null), 2131232111, qo6.M0(2131754895, null), 0, 0);
                return;
            } else if (i3 == this.f) {
                dnbVar.a(0, qo6.M0(2131745925, null));
                return;
            } else if (i10 >= strArr.length) {
                try {
                    dnbVar.a(0, ((x74) arrayList.get(i10 - strArr.length)).b.title);
                    return;
                } catch (Exception unused) {
                    dnbVar.a(0, "");
                    return;
                }
            } else {
                dnbVar.a(0, strArr[i10]);
                return;
            }
        }
        s84 s84Var = (s84) view;
        s84Var.a = i3;
        s84Var.e = null;
        if (j94Var.h0) {
            i3--;
        }
        if (this.f >= 0) {
            i3--;
        }
        if (this.d >= 0) {
            i3 -= 2;
        }
        int size = j94Var.getRecentEmoji().size();
        if (i3 < size) {
            String str3 = j94Var.getRecentEmoji().get(i3);
            if (str3 != null && str3.startsWith("animated_")) {
                try {
                    l = Long.valueOf(Long.parseLong(str3.substring(9)));
                    str = null;
                } catch (Exception unused2) {
                }
                str2 = str;
                document = null;
            }
            str = str3;
            l = null;
            str2 = str;
            document = null;
        } else {
            int i11 = 0;
            while (true) {
                String[][] strArr2 = i44.e;
                if (i11 < i6) {
                    String[] strArr3 = strArr2[i11];
                    int length2 = strArr3.length + 1;
                    int i12 = (i3 - size) - 1;
                    if (i12 >= 0 && i3 < size + length2) {
                        str = strArr3[i12];
                        String str4 = (String) p24.j.get(str);
                        if (str4 != null) {
                            String a = j94.a(str, str4);
                            str2 = str;
                            str = a;
                        }
                    } else {
                        size += length2;
                        i11++;
                        i6 = 8;
                    }
                } else {
                    str = null;
                    break;
                }
            }
            str2 = str;
            if (str2 == null) {
                boolean p = mfe.h(i4).p();
                int i13 = l74Var.J * 3;
                int i14 = 0;
                while (true) {
                    ArrayList arrayList2 = this.y;
                    if (i14 >= arrayList2.size()) {
                        break;
                    }
                    x74 x74Var4 = (x74) arrayList.get(i14);
                    int intValue = ((Integer) arrayList2.get(i14)).intValue() + 1;
                    if ((x74Var4.f && !x74Var4.g && (x74Var4.e || p)) || x74Var4.h) {
                        min = x74Var4.c.size();
                    } else {
                        min = Math.min(i13, x74Var4.c.size());
                    }
                    int i15 = s84Var.a;
                    if (i15 >= intValue && (i2 = i15 - intValue) < min) {
                        s84Var.e = x74Var4;
                        TLRPC.Document document2 = (TLRPC.Document) x74Var4.c.get(i2);
                        if (document2 == null) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(document2.id);
                        }
                        Long l2 = valueOf;
                        document = document2;
                        l = l2;
                    } else {
                        i14++;
                    }
                }
            }
            l = null;
            document = null;
            z = false;
        }
        if (l != null) {
            s84Var.setPadding(an.M(3.0f), an.M(3.0f), an.M(3.0f), an.M(3.0f));
            s84Var.a(null, z);
            if (s84Var.getSpan() == null || s84Var.getSpan().getDocumentId() != l.longValue()) {
                if (document != null) {
                    s84Var.b(new ao(document, (Paint.FontMetricsInt) null), j94Var.c);
                } else {
                    s84Var.b(new ao(l.longValue(), (Paint.FontMetricsInt) null), j94Var.c);
                }
            }
        } else {
            s84Var.setPadding(0, 0, 0, 0);
            s84Var.a(p24.f(str), z);
            s84Var.b(null, j94Var.c);
        }
        s84Var.setTag(str2);
        s84Var.setContentDescription(str);
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        dnb dnbVar;
        j94 j94Var = this.J;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                View view = new View(j94Var.getContext());
                                view.setLayoutParams(new bp9(-1, j94Var.f1));
                                dnbVar = view;
                            } else {
                                Context context = j94Var.getContext();
                                krd krdVar = j94Var.d2;
                                ?? frameLayout = new FrameLayout(context);
                                TextView textView = new TextView(context);
                                frameLayout.a = textView;
                                textView.setTextSize(1, 13.0f);
                                qsd.X(textView, ord.X5, krdVar);
                                int M = an.M(11.0f);
                                int i2 = ord.Ff;
                                ShapeDrawable Z = ord.Z(M, gr2.p(ord.u0(i2, krdVar), 99));
                                msd g = qsd.g(i2, 99);
                                textView.setBackground(Z);
                                qsd.j(textView, Z, g, null, krdVar);
                                textView.setTypeface(an.o());
                                textView.setPadding(an.M(6.0f), an.M(1.66f), an.M(6.0f), an.M(2.0f));
                                frameLayout.addView(textView, tzg.e(-2, -2, 17));
                                dnbVar = frameLayout;
                            }
                        } else {
                            dnbVar = new b84(j94Var, j94Var.getContext());
                        }
                    } else {
                        Context context2 = j94Var.getContext();
                        h94 h94Var = new h94(j94Var, true);
                        j94Var.a0 = h94Var;
                        cw cwVar = new cw(j94Var, context2, h94Var);
                        cwVar.setPadding(an.M(8.0f), an.M(4.0f), an.M(8.0f), 0);
                        cwVar.setClipToPadding(false);
                        cwVar.i(new rm3((byte) 1));
                        cwVar.setOnItemClickListener(new t(this, (byte) 25));
                        dnbVar = cwVar;
                    }
                } else {
                    dnbVar = new y74(j94Var, j94Var.getContext());
                }
            } else {
                dnb dnbVar2 = new dnb(j94Var.getContext(), true, false, j94Var.d2, j94Var.l2);
                dnbVar2.setOnIconClickListener(new pk3(this, (byte) 9));
                dnbVar = dnbVar2;
            }
        } else {
            dnbVar = new s84(j94Var.getContext());
        }
        return new pp9(dnbVar);
    }
}
