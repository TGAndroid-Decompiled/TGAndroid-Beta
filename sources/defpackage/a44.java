package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class a44 extends gf9 {
    public boolean E;
    public boolean F;
    public final a54 G;
    public final v34 c;
    public long d;
    public TLRPC.StickerSet e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public z34 y;

    public a44(a54 a54Var, Context context) {
        this.G = a54Var;
        v34 v34Var = new v34(context, a54Var.d1, new ka2(this, (byte) 25), new nw3(this, (byte) 5), a54Var.a2);
        this.c = v34Var;
        v34Var.setPadding(bm.M(10.0f), 0, bm.M(10.0f), bm.M(5.0f));
        v34Var.setClipToPadding(false);
        v34Var.h3.r = false;
        v34Var.setNestedScrollingEnabled(false);
        v34Var.setDrawSelection(false);
        v34Var.setOnTouchListener(new w34(this, (byte) 0));
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
        if (i != 0 && i != 4) {
            return false;
        }
        return true;
    }

    public final void E(String str, boolean z) {
        a54 a54Var = this.G;
        n34 n34Var = a54Var.Q;
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            mf9 adapter = n34Var.getAdapter();
            k34 k34Var = a54Var.S;
            if (adapter != k34Var) {
                n34Var.setAdapter(k34Var);
                this.E = false;
            }
            this.d = 0L;
            a54Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        z34 z34Var = this.y;
        if (z34Var != null) {
            bm.r(z34Var);
        }
        if (!TextUtils.isEmpty(this.w)) {
            this.n.clear();
            this.F = false;
            a54Var.W.d(true);
            z34 z34Var2 = new z34(this);
            this.y = z34Var2;
            if (z) {
                j = 300;
            }
            bm.g3(z34Var2, j);
        }
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        String str;
        a54 a54Var = this.G;
        String[] strArr = a54Var.X0;
        if (strArr != null && strArr.length != 0) {
            str = strArr[0];
        } else {
            str = "";
        }
        String str2 = str;
        String str3 = this.w;
        if (str3 == null) {
            return;
        }
        dy6.d0(a54Var.d1).c2(true, str2, str3, new tv0((Object) this, str3, (Object) arrayList, (Object) runnable, (byte) 8), z);
    }

    @Override
    public final int b() {
        if (this.d != 0) {
            return this.f.size() + 4;
        }
        ArrayList arrayList = this.h;
        boolean isEmpty = arrayList.isEmpty();
        ArrayList arrayList2 = this.s;
        ArrayList arrayList3 = this.r;
        if (isEmpty && arrayList3.isEmpty() && arrayList2.isEmpty() && !this.E) {
            return this.G.getRecentEmoji().size() + 1;
        }
        int i = 2;
        if (arrayList.isEmpty() && arrayList3.isEmpty() && arrayList2.isEmpty()) {
            return 2;
        }
        if (!arrayList2.isEmpty()) {
            i = 3;
        } else if (arrayList.isEmpty()) {
            i = 1;
        }
        int size = arrayList.size() + i;
        if (!arrayList3.isEmpty()) {
            return arrayList3.size() + size + 1;
        }
        return size;
    }

    @Override
    public final int d(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a44.d(int):int");
    }

    @Override
    public final void f() {
        this.c.h3.O(false);
        super.f();
    }

    @Override
    public final void t(defpackage.ig9 r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a44.t(ig9, int):void");
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        kd kdVar;
        a54 a54Var = this.G;
        iwb iwbVar = a54Var.a2;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            kd kdVar2 = new kd((byte) 18, a54Var.getContext(), this);
                            TextView textView = new TextView(a54Var.getContext());
                            bh4.u(16.0f, 2131747883, 1, textView, null);
                            int i2 = nwb.Df;
                            lxb.X(textView, i2, iwbVar);
                            kdVar2.addView(textView, k1f.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                            ImageView imageView = new ImageView(a54Var.getContext());
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232134);
                            lxb.s(imageView, i2, iwbVar, PorterDuff.Mode.MULTIPLY);
                            kdVar2.addView(imageView, k1f.e(48, 48, 85));
                            imageView.setOnClickListener(new h6(this, (byte) 5));
                            kdVar2.setLayoutParams(new uf9(-1, -2));
                            kdVar = kdVar2;
                        } else {
                            View view = new View(a54Var.getContext());
                            view.setLayoutParams(new uf9(-1, bm.M(68.0f)));
                            kdVar = view;
                        }
                    } else {
                        ViewGroup.LayoutParams uf9Var = new uf9(-1, bm.M(79.0f));
                        View view2 = this.c;
                        view2.setLayoutParams(uf9Var);
                        kdVar = view2;
                    }
                } else {
                    kdVar = new fcb(a54Var.getContext(), true, false, a54Var.a2, a54Var.j2);
                }
            } else {
                View view3 = new View(a54Var.getContext());
                view3.setLayoutParams(new uf9(-1, a54Var.c1));
                kdVar = view3;
            }
        } else {
            kdVar = new j44(a54Var.getContext());
        }
        return new ig9(kdVar);
    }
}
