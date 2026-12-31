package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class s34 extends qb9 {
    public boolean H;
    public int P;
    public int Q;
    public String R;
    public final w34 U;
    public final v24 c;
    public long d;
    public rzc e;
    public ArrayList f;
    public final Context h;
    public int y;
    public final SparseArray n = new SparseArray();
    public final SparseArray r = new SparseArray();
    public final SparseArray s = new SparseArray();
    public final SparseIntArray w = new SparseIntArray();
    public final SparseArray x = new SparseArray();
    public ArrayList I = new ArrayList();
    public HashMap J = new HashMap();
    public HashMap K = new HashMap();
    public HashMap L = new HashMap();
    public ArrayList M = new ArrayList();
    public ArrayList N = new ArrayList();
    public ArrayList O = new ArrayList();
    public final r34 S = new r34(this);
    public int T = -1;

    public s34(w34 w34Var, Context context) {
        this.U = w34Var;
        this.h = context;
        v24 v24Var = new v24(context, w34Var.g1, new z82(this, (byte) 26), new et3(this, (byte) 8), w34Var.d2);
        this.c = v24Var;
        v24Var.setPadding(pm.M(10.0f), 0, pm.M(10.0f), pm.M(5.0f));
        v24Var.setClipToPadding(false);
        v24Var.j3.r = false;
        v24Var.setNestedScrollingEnabled(false);
        v24Var.setDrawSelection(false);
        v24Var.setOnTouchListener(new w24(this, (byte) 2));
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        if (rc9Var.f == 7) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int i = this.y;
        if (i != 1) {
            return i + 1;
        }
        return 2;
    }

    @Override
    public final int d(int i) {
        if (this.d != 0 && i == b() - 1) {
            return 8;
        }
        if (i == this.T) {
            return 7;
        }
        if (i == 0) {
            return 4;
        }
        if (i == 1 && this.y == 1) {
            return 5;
        }
        Object obj = this.r.get(i);
        if (obj == null) {
            return 1;
        }
        if (obj instanceof TLRPC.Document) {
            return 0;
        }
        if (obj instanceof szc) {
            return 3;
        }
        return 2;
    }

    @Override
    public final void f() {
        boolean z;
        int i;
        int i2;
        boolean z2;
        boolean z3;
        int i3;
        int i4;
        w34 w34Var = this.U;
        int i5 = w34Var.g1;
        p34 p34Var = w34Var.C0;
        this.T = -1;
        SparseArray sparseArray = this.n;
        sparseArray.clear();
        SparseIntArray sparseIntArray = this.w;
        sparseIntArray.clear();
        SparseArray sparseArray2 = this.r;
        sparseArray2.clear();
        SparseArray sparseArray3 = this.x;
        sparseArray3.clear();
        this.y = 0;
        int size = this.K.size() + this.I.size();
        this.c.j3.O(false);
        int i6 = (this.d > 0L ? 1 : (this.d == 0L ? 0 : -1));
        String str = "";
        SparseArray sparseArray4 = this.s;
        if (i6 != 0) {
            ArrayList arrayList = this.f;
            int i7 = this.y;
            this.y = i7 + 1;
            sparseArray2.put(i7, "search");
            if (size > 0) {
                int i8 = this.y;
                this.y = i8 + 1;
                this.T = i8;
                sparseArray2.put(i8, "packs");
                int i9 = this.y;
                this.y = i9 + 1;
                sparseArray2.put(i9, rf6.G(this.e.count, "Stickers", new Object[0]));
                i4 = 3;
            } else {
                i4 = 1;
            }
            String str2 = (String) this.L.get(arrayList);
            if (str2 != null && !"".equals(str2)) {
                sparseArray3.put(this.y, str2);
            }
            int size2 = arrayList.size();
            int i10 = 0;
            int i11 = 0;
            while (i10 < size2) {
                int i12 = this.y + i11;
                int i13 = (i11 / p34Var.d) + i4;
                TLRPC.Document document = (TLRPC.Document) arrayList.get(i10);
                sparseArray2.put(i12, document);
                ArrayList arrayList2 = arrayList;
                int i14 = i10;
                dpd q0 = cw6.e0(i5).q0(cw6.s0(document));
                if (q0 != null) {
                    sparseArray4.put(i12, q0);
                }
                sparseIntArray.put(i12, i13);
                i11++;
                i10 = i14 + 1;
                arrayList = arrayList2;
            }
            int ceil = (int) Math.ceil(i11 / p34Var.d);
            for (int i15 = 0; i15 < ceil; i15++) {
                sparseArray.put(i4 + i15, Integer.valueOf(i11));
            }
            this.y = (ceil * p34Var.d) + this.y;
        } else {
            boolean isEmpty = this.M.isEmpty();
            ArrayList arrayList3 = this.O;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            int i16 = this.y;
            this.y = i16 + 1;
            sparseArray2.put(i16, "search");
            if (size > 0) {
                int i17 = this.y;
                this.y = i17 + 1;
                this.T = i17;
                sparseArray2.put(i17, "packs");
                i = 2;
            } else {
                i = 1;
            }
            if (!isEmpty) {
                int i18 = this.y;
                this.y = i18 + 1;
                sparseArray2.put(i18, rf6.M0(2131744292, null));
                int i19 = i + 1;
                int size3 = this.M.size();
                int i20 = 0;
                int i21 = 0;
                while (true) {
                    i2 = i5;
                    if (i21 >= size3) {
                        break;
                    }
                    ArrayList arrayList4 = (ArrayList) this.M.get(i21);
                    boolean z4 = isEmpty;
                    String str3 = (String) this.L.get(arrayList4);
                    if (str3 != null && !str.equals(str3)) {
                        sparseArray3.put(this.y + i20, str3);
                        str = str3;
                    }
                    int size4 = arrayList4.size();
                    boolean z5 = z;
                    int i22 = 0;
                    while (i22 < size4) {
                        int i23 = size4;
                        int i24 = this.y + i20;
                        int i25 = size;
                        int i26 = (i20 / p34Var.d) + i19;
                        ArrayList arrayList5 = arrayList4;
                        TLRPC.Document document2 = (TLRPC.Document) arrayList4.get(i22);
                        sparseArray2.put(i24, document2);
                        String str4 = str;
                        int i27 = i19;
                        dpd q02 = cw6.e0(i2).q0(cw6.s0(document2));
                        if (q02 != null) {
                            sparseArray4.put(i24, q02);
                        }
                        sparseIntArray.put(i24, i26);
                        i20++;
                        i22++;
                        size4 = i23;
                        size = i25;
                        arrayList4 = arrayList5;
                        i19 = i27;
                        str = str4;
                    }
                    i21++;
                    i5 = i2;
                    isEmpty = z4;
                    z = z5;
                }
                z2 = isEmpty;
                z3 = z;
                i3 = size;
                int i28 = i19;
                int ceil2 = (int) Math.ceil(i20 / p34Var.d);
                for (int i29 = 0; i29 < ceil2; i29++) {
                    sparseArray.put(i28 + i29, Integer.valueOf(i20));
                }
                this.y = (p34Var.d * ceil2) + this.y;
                i = i28 + ceil2;
            } else {
                i2 = i5;
                z2 = isEmpty;
                z3 = z;
                i3 = size;
            }
            if (z3) {
                int i30 = this.y;
                this.y = i30 + 1;
                sparseArray2.put(i30, rf6.M0(2131744293, null));
                int i31 = i + 1;
                String str5 = (String) this.L.get(this.O);
                if (str5 != null) {
                    sparseArray3.put(this.y, str5);
                }
                int size5 = this.O.size();
                int i32 = 0;
                for (int i33 = 0; i33 < size5; i33++) {
                    int i34 = this.y + i32;
                    int i35 = (i32 / p34Var.d) + i31;
                    TLRPC.Document document3 = (TLRPC.Document) this.O.get(i33);
                    sparseArray2.put(i34, document3);
                    dpd q03 = cw6.e0(i2).q0(cw6.s0(document3));
                    if (q03 != null) {
                        sparseArray4.put(i34, q03);
                    }
                    sparseIntArray.put(i34, i35);
                    i32++;
                }
                int ceil3 = (int) Math.ceil(i32 / p34Var.d);
                for (int i36 = 0; i36 < ceil3; i36++) {
                    sparseArray.put(i31 + i36, Integer.valueOf(i32));
                }
                this.y = (ceil3 * p34Var.d) + this.y;
            }
            if (z2 && !z3 && i3 == 0) {
                this.y = 1;
            }
        }
        super.f();
    }

    @Override
    public final void t(defpackage.rc9 r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s34.t(rc9, int):void");
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        w34 w34Var = this.U;
        wue wueVar = w34Var.d2;
        Context context = this.h;
        View view = null;
        switch (i) {
            case 0:
                view = new o34(context, true, wueVar, (byte) 1);
                break;
            case 1:
                view = new b44(context);
                break;
            case 2:
                view = new n6b(this.h, false, false, w34Var.d2, w34Var.l2);
                break;
            case 3:
                xa4 xa4Var = new xa4(17, w34Var.d2, this.h, false, true);
                xa4Var.setAddOnClickListener(new dg3(this, (byte) 10));
                view = xa4Var;
                break;
            case 4:
                view = new View(context);
                view.setLayoutParams(new dc9(-1, w34Var.f1));
                break;
            case 5:
                ke keVar = new ke((byte) 20, context, this);
                ImageView imageView = new ImageView(context);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(2131232800);
                int i2 = ave.xf;
                bwe.s(imageView, i2, wueVar, PorterDuff.Mode.MULTIPLY);
                imageView.setTranslationY(-pm.M(24.0f));
                keVar.addView(imageView, g2i.d(-2, -2.0f, 17, 0.0f, 42.0f, 0.0f, 28.0f));
                TextView textView = new TextView(context);
                of4.v(16.0f, 2131747685, 1, textView, null);
                bwe.X(textView, i2, wueVar);
                keVar.addView(textView, g2i.d(-2, -2.0f, 17, 0.0f, 42.0f, 0.0f, 9.0f));
                keVar.setLayoutParams(new dc9(-1, -2));
                view = keVar;
                break;
            case 7:
                dc9 dc9Var = new dc9(-1, pm.M(79.0f));
                view = this.c;
                view.setLayoutParams(dc9Var);
                break;
            case 8:
                view = new View(w34Var.getContext());
                view.setLayoutParams(new dc9(-1, pm.M(68.0f)));
                break;
        }
        return new rc9(view);
    }
}
