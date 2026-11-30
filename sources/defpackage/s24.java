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
public final class s24 extends k99 {
    public boolean E;
    public int M;
    public int N;
    public String O;
    public final x24 R;
    public final s14 c;
    public long d;
    public TLRPC.StickerSet e;
    public ArrayList f;
    public final Context h;
    public int y;
    public final SparseArray n = new SparseArray();
    public final SparseArray r = new SparseArray();
    public final SparseArray s = new SparseArray();
    public final SparseIntArray w = new SparseIntArray();
    public final SparseArray x = new SparseArray();
    public ArrayList F = new ArrayList();
    public HashMap G = new HashMap();
    public HashMap H = new HashMap();
    public HashMap I = new HashMap();
    public ArrayList J = new ArrayList();
    public ArrayList K = new ArrayList();
    public ArrayList L = new ArrayList();
    public final r24 P = new r24(this);
    public int Q = -1;

    public s24(x24 x24Var, Context context) {
        this.R = x24Var;
        this.h = context;
        s14 s14Var = new s14(context, x24Var.d1, new t82(this, (byte) 26), new ou3(this, (byte) 6), x24Var.a2);
        this.c = s14Var;
        s14Var.setPadding(gl.M(10.0f), 0, gl.M(10.0f), gl.M(5.0f));
        s14Var.setClipToPadding(false);
        s14Var.g3.r = false;
        s14Var.setNestedScrollingEnabled(false);
        s14Var.setDrawSelection(false);
        s14Var.setOnTouchListener(new t14(this, (byte) 2));
    }

    @Override
    public final boolean D(na9 na9Var) {
        if (na9Var.f == 7) {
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
        if (i == this.Q) {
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
        if (obj instanceof TLRPC.StickerSetCovered) {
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
        x24 x24Var = this.R;
        int i5 = x24Var.d1;
        p24 p24Var = x24Var.z0;
        this.Q = -1;
        SparseArray sparseArray = this.n;
        sparseArray.clear();
        SparseIntArray sparseIntArray = this.w;
        sparseIntArray.clear();
        SparseArray sparseArray2 = this.r;
        sparseArray2.clear();
        SparseArray sparseArray3 = this.x;
        sparseArray3.clear();
        this.y = 0;
        int size = this.H.size() + this.F.size();
        this.c.g3.O(false);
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
                this.Q = i8;
                sparseArray2.put(i8, "packs");
                int i9 = this.y;
                this.y = i9 + 1;
                sparseArray2.put(i9, sc6.G(this.e.count, "Stickers", new Object[0]));
                i4 = 3;
            } else {
                i4 = 1;
            }
            String str2 = (String) this.I.get(arrayList);
            if (str2 != null && !"".equals(str2)) {
                sparseArray3.put(this.y, str2);
            }
            int size2 = arrayList.size();
            int i10 = 0;
            int i11 = 0;
            while (i10 < size2) {
                int i12 = this.y + i11;
                int i13 = (i11 / p24Var.d) + i4;
                TLRPC.Document document = (TLRPC.Document) arrayList.get(i10);
                sparseArray2.put(i12, document);
                ArrayList arrayList2 = arrayList;
                int i14 = i10;
                TLRPC.TL_messages_stickerSet p0 = ot6.d0(i5).p0(ot6.r0(document));
                if (p0 != null) {
                    sparseArray4.put(i12, p0);
                }
                sparseIntArray.put(i12, i13);
                i11++;
                i10 = i14 + 1;
                arrayList = arrayList2;
            }
            int ceil = (int) Math.ceil(i11 / p24Var.d);
            for (int i15 = 0; i15 < ceil; i15++) {
                sparseArray.put(i4 + i15, Integer.valueOf(i11));
            }
            this.y = (ceil * p24Var.d) + this.y;
        } else {
            boolean isEmpty = this.J.isEmpty();
            ArrayList arrayList3 = this.L;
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
                this.Q = i17;
                sparseArray2.put(i17, "packs");
                i = 2;
            } else {
                i = 1;
            }
            if (!isEmpty) {
                int i18 = this.y;
                this.y = i18 + 1;
                sparseArray2.put(i18, sc6.M0(2131744523, null));
                int i19 = i + 1;
                int size3 = this.J.size();
                int i20 = 0;
                int i21 = 0;
                while (true) {
                    i2 = i5;
                    if (i21 >= size3) {
                        break;
                    }
                    ArrayList arrayList4 = (ArrayList) this.J.get(i21);
                    boolean z4 = isEmpty;
                    String str3 = (String) this.I.get(arrayList4);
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
                        int i26 = (i20 / p24Var.d) + i19;
                        ArrayList arrayList5 = arrayList4;
                        TLRPC.Document document2 = (TLRPC.Document) arrayList4.get(i22);
                        sparseArray2.put(i24, document2);
                        String str4 = str;
                        int i27 = i19;
                        TLRPC.TL_messages_stickerSet p02 = ot6.d0(i2).p0(ot6.r0(document2));
                        if (p02 != null) {
                            sparseArray4.put(i24, p02);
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
                int ceil2 = (int) Math.ceil(i20 / p24Var.d);
                for (int i29 = 0; i29 < ceil2; i29++) {
                    sparseArray.put(i28 + i29, Integer.valueOf(i20));
                }
                this.y = (p24Var.d * ceil2) + this.y;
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
                sparseArray2.put(i30, sc6.M0(2131744524, null));
                int i31 = i + 1;
                String str5 = (String) this.I.get(this.L);
                if (str5 != null) {
                    sparseArray3.put(this.y, str5);
                }
                int size5 = this.L.size();
                int i32 = 0;
                for (int i33 = 0; i33 < size5; i33++) {
                    int i34 = this.y + i32;
                    int i35 = (i32 / p24Var.d) + i31;
                    TLRPC.Document document3 = (TLRPC.Document) this.L.get(i33);
                    sparseArray2.put(i34, document3);
                    TLRPC.TL_messages_stickerSet p03 = ot6.d0(i2).p0(ot6.r0(document3));
                    if (p03 != null) {
                        sparseArray4.put(i34, p03);
                    }
                    sparseIntArray.put(i34, i35);
                    i32++;
                }
                int ceil3 = (int) Math.ceil(i32 / p24Var.d);
                for (int i36 = 0; i36 < ceil3; i36++) {
                    sparseArray.put(i31 + i36, Integer.valueOf(i32));
                }
                this.y = (ceil3 * p24Var.d) + this.y;
            }
            if (z2 && !z3 && i3 == 0) {
                this.y = 1;
            }
        }
        super.f();
    }

    @Override
    public final void t(defpackage.na9 r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s24.t(na9, int):void");
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        x24 x24Var = this.R;
        kqb kqbVar = x24Var.a2;
        Context context = this.h;
        View view = null;
        switch (i) {
            case 0:
                view = new o24(context, true, kqbVar, (byte) 1);
                break;
            case 1:
                view = new c34(context);
                break;
            case 2:
                view = new j6b(this.h, false, false, x24Var.a2, x24Var.j2);
                break;
            case 3:
                q94 q94Var = new q94(17, x24Var.a2, this.h, false, true);
                q94Var.setAddOnClickListener(new vh3(this, (byte) 8));
                view = q94Var;
                break;
            case 4:
                view = new View(context);
                view.setLayoutParams(new z99(-1, x24Var.c1));
                break;
            case 5:
                yc ycVar = new yc((byte) 19, context, this);
                ImageView imageView = new ImageView(context);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(2131232787);
                int i2 = pqb.Df;
                nrb.s(imageView, i2, kqbVar, PorterDuff.Mode.MULTIPLY);
                imageView.setTranslationY(-gl.M(24.0f));
                ycVar.addView(imageView, que.d(-2, -2.0f, 17, 0.0f, 42.0f, 0.0f, 28.0f));
                TextView textView = new TextView(context);
                me4.u(16.0f, 2131747872, 1, textView, null);
                nrb.X(textView, i2, kqbVar);
                ycVar.addView(textView, que.d(-2, -2.0f, 17, 0.0f, 42.0f, 0.0f, 9.0f));
                ycVar.setLayoutParams(new z99(-1, -2));
                view = ycVar;
                break;
            case 7:
                z99 z99Var = new z99(-1, gl.M(79.0f));
                view = this.c;
                view.setLayoutParams(z99Var);
                break;
            case 8:
                view = new View(x24Var.getContext());
                view.setLayoutParams(new z99(-1, gl.M(68.0f)));
                break;
        }
        return new na9(view);
    }
}
