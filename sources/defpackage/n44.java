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
public final class n44 extends ai9 {
    public boolean E;
    public boolean F;
    public final n54 G;
    public final i44 c;
    public long d;
    public TLRPC.StickerSet e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public m44 y;

    public n44(n54 n54Var, Context context) {
        this.G = n54Var;
        i44 i44Var = new i44(context, n54Var.d1, new ka2(this, (byte) 25), new dx3(this, (byte) 5), n54Var.a2);
        this.c = i44Var;
        i44Var.setPadding(bm.M(10.0f), 0, bm.M(10.0f), bm.M(5.0f));
        i44Var.setClipToPadding(false);
        i44Var.g3.r = false;
        i44Var.setNestedScrollingEnabled(false);
        i44Var.setDrawSelection(false);
        i44Var.setOnTouchListener(new j44(this, (byte) 0));
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
        if (i != 0 && i != 4) {
            return false;
        }
        return true;
    }

    public final void E(String str, boolean z) {
        n54 n54Var = this.G;
        a44 a44Var = n54Var.Q;
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            gi9 adapter = a44Var.getAdapter();
            y34 y34Var = n54Var.S;
            if (adapter != y34Var) {
                a44Var.setAdapter(y34Var);
                this.E = false;
            }
            this.d = 0L;
            n54Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        m44 m44Var = this.y;
        if (m44Var != null) {
            bm.r(m44Var);
        }
        if (!TextUtils.isEmpty(this.w)) {
            this.n.clear();
            this.F = false;
            n54Var.W.d(true);
            m44 m44Var2 = new m44(this);
            this.y = m44Var2;
            if (z) {
                j = 300;
            }
            bm.h3(m44Var2, j);
        }
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        String str;
        n54 n54Var = this.G;
        String[] strArr = n54Var.X0;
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
        uz6.e0(n54Var.d1).d2(true, str2, str3, new pv0((Object) this, str3, (Object) arrayList, (Object) runnable, (byte) 8), z);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n44.d(int):int");
    }

    @Override
    public final void f() {
        this.c.g3.O(false);
        super.f();
    }

    @Override
    public final void t(defpackage.cj9 r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n44.t(cj9, int):void");
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        kd kdVar;
        n54 n54Var = this.G;
        k0c k0cVar = n54Var.a2;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            kd kdVar2 = new kd((byte) 18, n54Var.getContext(), this);
                            TextView textView = new TextView(n54Var.getContext());
                            ho4.u(16.0f, 2131747810, 1, textView, null);
                            int i2 = p0c.xf;
                            r1c.X(textView, i2, k0cVar);
                            kdVar2.addView(textView, n6f.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                            ImageView imageView = new ImageView(n54Var.getContext());
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232138);
                            r1c.s(imageView, i2, k0cVar, PorterDuff.Mode.MULTIPLY);
                            kdVar2.addView(imageView, n6f.e(48, 48, 85));
                            imageView.setOnClickListener(new h6(this, (byte) 5));
                            kdVar2.setLayoutParams(new oi9(-1, -2));
                            kdVar = kdVar2;
                        } else {
                            View view = new View(n54Var.getContext());
                            view.setLayoutParams(new oi9(-1, bm.M(68.0f)));
                            kdVar = view;
                        }
                    } else {
                        ViewGroup.LayoutParams oi9Var = new oi9(-1, bm.M(79.0f));
                        View view2 = this.c;
                        view2.setLayoutParams(oi9Var);
                        kdVar = view2;
                    }
                } else {
                    kdVar = new pfb(n54Var.getContext(), true, false, n54Var.a2, n54Var.i2);
                }
            } else {
                View view3 = new View(n54Var.getContext());
                view3.setLayoutParams(new oi9(-1, n54Var.c1));
                kdVar = view3;
            }
        } else {
            kdVar = new w44(n54Var.getContext());
        }
        return new cj9(kdVar);
    }
}
