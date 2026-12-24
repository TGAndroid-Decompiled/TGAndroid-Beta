package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class pob extends to9 {
    public int H;
    public ImageView P;
    public TextView Q;
    public int R;
    public int S;
    public int T;
    public boolean U;
    public String V;
    public final h8c X;
    public final Context d;
    public final xqc e;
    public final TLRPC.StickerSetCovered[] f;
    public final LongSparseArray h;
    public final LongSparseArray n;
    public final int c = hwc.w0;
    public final SparseArray r = new SparseArray();
    public final SparseArray s = new SparseArray();
    public final SparseArray w = new SparseArray();
    public final SparseIntArray x = new SparseIntArray();
    public final SparseArray y = new SparseArray();
    public final ArrayList I = new ArrayList();
    public final ArrayList J = new ArrayList();
    public final HashMap K = new HashMap();
    public final HashMap L = new HashMap();
    public final HashMap M = new HashMap();
    public final ArrayList N = new ArrayList();
    public final SparseArray O = new SparseArray();
    public final oob W = new oob(this);

    public pob(Context context, xqc xqcVar, TLRPC.StickerSetCovered[] stickerSetCoveredArr, LongSparseArray longSparseArray, LongSparseArray longSparseArray2, h8c h8cVar) {
        this.d = context;
        this.e = xqcVar;
        this.f = stickerSetCoveredArr;
        this.h = longSparseArray;
        this.n = longSparseArray2;
        this.X = h8cVar;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        return false;
    }

    public final void E(defpackage.wg4 r13, int r14, boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pob.E(wg4, int, boolean):void");
    }

    public final void F(org.telegram.tgnet.TLRPC.StickerSetCovered r8, defpackage.wg4 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pob.F(org.telegram.tgnet.TLRPC$StickerSetCovered, wg4):void");
    }

    @Override
    public final int b() {
        return Math.max(1, this.H + 1);
    }

    @Override
    public final int d(int i) {
        if (i == 0 && this.H == 0) {
            return 5;
        }
        if (i == b() - 1) {
            return 4;
        }
        Object obj = this.s.get(i);
        if (obj == null) {
            return 1;
        }
        if (obj instanceof TLRPC.Document) {
            return 0;
        }
        if (obj instanceof TLRPC.StickerSetCovered) {
            return 3;
        }
        return 2;
    }

    @Override
    public final void f() {
        xqc xqcVar;
        int i;
        SparseArray sparseArray;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        ArrayList<TLRPC.Document> arrayList3;
        ArrayList arrayList4;
        TLRPC.StickerSetCovered stickerSetCovered;
        SparseArray sparseArray2 = this.r;
        sparseArray2.clear();
        SparseIntArray sparseIntArray = this.x;
        sparseIntArray.clear();
        SparseArray sparseArray3 = this.s;
        sparseArray3.clear();
        SparseArray sparseArray4 = this.O;
        sparseArray4.clear();
        SparseArray sparseArray5 = this.y;
        sparseArray5.clear();
        this.H = 0;
        ArrayList arrayList5 = this.I;
        int size = arrayList5.size();
        ArrayList arrayList6 = this.J;
        int size2 = arrayList6.size();
        ArrayList arrayList7 = this.N;
        int i3 = !arrayList7.isEmpty();
        int i4 = 0;
        int i5 = 0;
        while (i4 < size + size2 + i3) {
            SparseArray sparseArray6 = this.w;
            xqc xqcVar2 = this.e;
            if (i4 < size2) {
                xqcVar = xqcVar2;
                ?? r6 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i4);
                i = size;
                arrayList3 = r6.documents;
                sparseArray = sparseArray5;
                arrayList = arrayList6;
                arrayList2 = arrayList7;
                i2 = i3;
                stickerSetCovered = r6;
            } else {
                xqcVar = xqcVar2;
                i = size;
                int i6 = i4 - size2;
                if (i6 < i3) {
                    int size3 = arrayList7.size();
                    String str = "";
                    arrayList = arrayList6;
                    i2 = i3;
                    int i7 = 0;
                    int i8 = 0;
                    while (i7 < size3) {
                        int i9 = size3;
                        ArrayList arrayList8 = (ArrayList) arrayList7.get(i7);
                        int i10 = i7;
                        String str2 = (String) this.M.get(arrayList8);
                        if (str2 != null && !str.equals(str2)) {
                            sparseArray5.put(this.H + i8, str2);
                            str = str2;
                        }
                        int size4 = arrayList8.size();
                        SparseArray sparseArray7 = sparseArray5;
                        int i11 = 0;
                        while (i11 < size4) {
                            String str3 = str;
                            int i12 = this.H + i8;
                            int i13 = size4;
                            int a = (i8 / xqcVar.a()) + i5;
                            int i14 = i11;
                            TLRPC.Document document = (TLRPC.Document) arrayList8.get(i11);
                            sparseArray3.put(i12, document);
                            ArrayList arrayList9 = arrayList7;
                            int i15 = i8;
                            TLRPC.TL_messages_stickerSet q0 = x57.e0(this.c).q0(x57.s0(document));
                            if (q0 != null) {
                                sparseArray6.put(i12, q0);
                            }
                            sparseIntArray.put(i12, a);
                            i8 = i15 + 1;
                            i11 = i14 + 1;
                            str = str3;
                            size4 = i13;
                            arrayList7 = arrayList9;
                        }
                        i7 = i10 + 1;
                        size3 = i9;
                        sparseArray5 = sparseArray7;
                    }
                    sparseArray = sparseArray5;
                    arrayList2 = arrayList7;
                    int ceil = (int) Math.ceil(i8 / xqcVar.a());
                    for (int i16 = 0; i16 < ceil; i16++) {
                        sparseArray2.put(i5 + i16, Integer.valueOf(i8));
                    }
                    this.H = (xqcVar.a() * ceil) + this.H;
                    i5 += ceil;
                    arrayList4 = arrayList5;
                    i4++;
                    size = i;
                    arrayList6 = arrayList;
                    i3 = i2;
                    sparseArray5 = sparseArray;
                    arrayList5 = arrayList4;
                    arrayList7 = arrayList2;
                } else {
                    sparseArray = sparseArray5;
                    arrayList = arrayList6;
                    arrayList2 = arrayList7;
                    i2 = i3;
                    TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) arrayList5.get(i6 - i2);
                    arrayList3 = stickerSetCovered2.covers;
                    stickerSetCovered = stickerSetCovered2;
                }
            }
            if (!arrayList3.isEmpty()) {
                int ceil2 = (int) Math.ceil(arrayList3.size() / xqcVar.a());
                sparseArray3.put(this.H, stickerSetCovered);
                if (i4 >= size2 && (stickerSetCovered instanceof TLRPC.StickerSetCovered)) {
                    sparseArray4.put(this.H, stickerSetCovered);
                }
                sparseIntArray.put(this.H, i5);
                int size5 = arrayList3.size();
                int i17 = 0;
                while (i17 < size5) {
                    int i18 = i17 + 1;
                    int i19 = ceil2;
                    int i20 = this.H + i18;
                    int a2 = i17 / xqcVar.a();
                    ArrayList arrayList10 = arrayList5;
                    sparseArray3.put(i20, arrayList3.get(i17));
                    sparseArray6.put(i20, stickerSetCovered);
                    sparseIntArray.put(i20, a2 + i5 + 1);
                    if (i4 >= size2 && (stickerSetCovered instanceof TLRPC.StickerSetCovered)) {
                        sparseArray4.put(i20, stickerSetCovered);
                    }
                    i17 = i18;
                    ceil2 = i19;
                    arrayList5 = arrayList10;
                }
                int i21 = ceil2;
                arrayList4 = arrayList5;
                int i22 = i21 + 1;
                for (int i23 = 0; i23 < i22; i23++) {
                    sparseArray2.put(i5 + i23, stickerSetCovered);
                }
                this.H = (xqcVar.a() * i21) + 1 + this.H;
                i5 += i22;
                i4++;
                size = i;
                arrayList6 = arrayList;
                i3 = i2;
                sparseArray5 = sparseArray;
                arrayList5 = arrayList4;
                arrayList7 = arrayList2;
            }
            arrayList4 = arrayList5;
            i4++;
            size = i;
            arrayList6 = arrayList;
            i3 = i2;
            sparseArray5 = sparseArray;
            arrayList5 = arrayList4;
            arrayList7 = arrayList2;
        }
        super.f();
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        int i2;
        int i3 = vp9Var.f;
        View view = vp9Var.a;
        SparseArray sparseArray = this.s;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 == 3) {
                        E((wg4) view, i, false);
                        return;
                    }
                    return;
                }
                knb knbVar = (knb) view;
                Object obj = sparseArray.get(i);
                if (obj instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                    if (!TextUtils.isEmpty(this.V) && this.K.containsKey(tL_messages_stickerSet)) {
                        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                        if (stickerSet != null) {
                            knbVar.a(0, stickerSet.title);
                        }
                        knbVar.c(this.V.length(), tL_messages_stickerSet.set.short_name);
                        return;
                    }
                    Integer num = (Integer) this.L.get(tL_messages_stickerSet);
                    TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet.set;
                    if (stickerSet2 != null && num != null) {
                        String str = stickerSet2.title;
                        int intValue = num.intValue();
                        if (!TextUtils.isEmpty(this.V)) {
                            i2 = this.V.length();
                        } else {
                            i2 = 0;
                        }
                        knbVar.b(str, 0, null, intValue, i2);
                    }
                    knbVar.c(0, null);
                    return;
                }
                return;
            }
            ((u94) view).setHeight(0);
            return;
        }
        ((mmb) view).d((TLRPC.Document) sparseArray.get(i), null, this.w.get(i), (String) this.y.get(i), false, false);
    }

    @Override
    public final void w(vp9 vp9Var, int i, List list) {
        if (list.contains(0) && vp9Var.f == 3) {
            E((wg4) vp9Var.a, i, true);
        } else {
            t(vp9Var, i);
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        h8c h8cVar = this.X;
        Context context = this.d;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            view = null;
                            if (i == 5) {
                                LinearLayout linearLayout = new LinearLayout(context);
                                linearLayout.setOrientation(1);
                                linearLayout.setGravity(17);
                                ImageView imageView = new ImageView(context);
                                this.P = imageView;
                                imageView.setScaleType(ImageView.ScaleType.CENTER);
                                this.P.setImageResource(2131232800);
                                ImageView imageView2 = this.P;
                                int i2 = l8c.xf;
                                n9c.s(imageView2, i2, h8cVar, PorterDuff.Mode.MULTIPLY);
                                linearLayout.addView(this.P, mgf.o(-2, -2));
                                linearLayout.addView(new Space(context), mgf.o(-1, 15));
                                TextView textView = new TextView(context);
                                this.Q = textView;
                                textView.setText(xo6.M0(2131747715, null));
                                this.Q.setTextSize(1, 16.0f);
                                n9c.X(this.Q, i2, h8cVar);
                                linearLayout.addView(this.Q, mgf.o(-2, -2));
                                linearLayout.setMinimumHeight(cn.M(112.0f));
                                linearLayout.setLayoutParams(mgf.c(-1.0f, -1));
                                view = linearLayout;
                            }
                        } else {
                            view = new View(context);
                        }
                    } else {
                        wg4 wg4Var = new wg4(17, this.X, this.d, true, true);
                        wg4Var.setAddOnClickListener(new rxa(this, (byte) 18));
                        view = wg4Var;
                    }
                } else {
                    view = new knb(this.d, false, true, this.X, false);
                }
            } else {
                view = new u94(context);
            }
        } else {
            g94 g94Var = new g94(context, false, h8cVar, (byte) 2);
            g94Var.getImageView().l0(3);
            view = g94Var;
        }
        return new vp9(view);
    }
}
