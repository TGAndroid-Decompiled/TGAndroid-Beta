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
public final class m44 extends zf9 {
    public boolean E;
    public boolean F;
    public final m54 G;
    public final h44 c;
    public long d;
    public TLRPC.StickerSet e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public l44 y;

    public m44(m54 m54Var, Context context) {
        this.G = m54Var;
        h44 h44Var = new h44(context, m54Var.d1, new la2(this, (byte) 25), new ex3(this, (byte) 4), m54Var.a2);
        this.c = h44Var;
        h44Var.setPadding(bm.M(10.0f), 0, bm.M(10.0f), bm.M(5.0f));
        h44Var.setClipToPadding(false);
        h44Var.h3.r = false;
        h44Var.setNestedScrollingEnabled(false);
        h44Var.setDrawSelection(false);
        h44Var.setOnTouchListener(new i44(this, (byte) 0));
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
        if (i != 0 && i != 4) {
            return false;
        }
        return true;
    }

    public final void E(String str, boolean z) {
        m54 m54Var = this.G;
        z34 z34Var = m54Var.Q;
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            fg9 adapter = z34Var.getAdapter();
            w34 w34Var = m54Var.S;
            if (adapter != w34Var) {
                z34Var.setAdapter(w34Var);
                this.E = false;
            }
            this.d = 0L;
            m54Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        l44 l44Var = this.y;
        if (l44Var != null) {
            bm.r(l44Var);
        }
        if (!TextUtils.isEmpty(this.w)) {
            this.n.clear();
            this.F = false;
            m54Var.W.d(true);
            l44 l44Var2 = new l44(this);
            this.y = l44Var2;
            if (z) {
                j = 300;
            }
            bm.g3(l44Var2, j);
        }
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        String str;
        m54 m54Var = this.G;
        String[] strArr = m54Var.X0;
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
        my6.d0(m54Var.d1).c2(true, str2, str3, new tv0((Object) this, str3, (Object) arrayList, (Object) runnable, (byte) 8), z);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m44.d(int):int");
    }

    @Override
    public final void f() {
        this.c.h3.O(false);
        super.f();
    }

    @Override
    public final void t(defpackage.bh9 r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m44.t(bh9, int):void");
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        kd kdVar;
        m54 m54Var = this.G;
        rxb rxbVar = m54Var.a2;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            kd kdVar2 = new kd((byte) 18, m54Var.getContext(), this);
                            TextView textView = new TextView(m54Var.getContext());
                            go4.u(16.0f, 2131747859, 1, textView, null);
                            int i2 = vxb.xf;
                            xyb.X(textView, i2, rxbVar);
                            kdVar2.addView(textView, x2f.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                            ImageView imageView = new ImageView(m54Var.getContext());
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232134);
                            xyb.s(imageView, i2, rxbVar, PorterDuff.Mode.MULTIPLY);
                            kdVar2.addView(imageView, x2f.e(48, 48, 85));
                            imageView.setOnClickListener(new h6(this, (byte) 5));
                            kdVar2.setLayoutParams(new ng9(-1, -2));
                            kdVar = kdVar2;
                        } else {
                            View view = new View(m54Var.getContext());
                            view.setLayoutParams(new ng9(-1, bm.M(68.0f)));
                            kdVar = view;
                        }
                    } else {
                        ViewGroup.LayoutParams ng9Var = new ng9(-1, bm.M(79.0f));
                        View view2 = this.c;
                        view2.setLayoutParams(ng9Var);
                        kdVar = view2;
                    }
                } else {
                    kdVar = new odb(m54Var.getContext(), true, false, m54Var.a2, m54Var.j2);
                }
            } else {
                View view3 = new View(m54Var.getContext());
                view3.setLayoutParams(new ng9(-1, m54Var.c1));
                kdVar = view3;
            }
        } else {
            kdVar = new v44(m54Var.getContext());
        }
        return new bh9(kdVar);
    }
}
