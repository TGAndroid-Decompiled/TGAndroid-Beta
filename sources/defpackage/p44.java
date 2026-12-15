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
public final class p44 extends dg9 {
    public boolean E;
    public boolean F;
    public final p54 G;
    public final k44 c;
    public long d;
    public TLRPC.StickerSet e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public o44 y;

    public p44(p54 p54Var, Context context) {
        this.G = p54Var;
        k44 k44Var = new k44(context, p54Var.d1, new la2(this, (byte) 25), new hx3(this, (byte) 4), p54Var.a2);
        this.c = k44Var;
        k44Var.setPadding(bm.M(10.0f), 0, bm.M(10.0f), bm.M(5.0f));
        k44Var.setClipToPadding(false);
        k44Var.h3.r = false;
        k44Var.setNestedScrollingEnabled(false);
        k44Var.setDrawSelection(false);
        k44Var.setOnTouchListener(new l44(this, (byte) 0));
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
        if (i != 0 && i != 4) {
            return false;
        }
        return true;
    }

    public final void E(String str, boolean z) {
        p54 p54Var = this.G;
        c44 c44Var = p54Var.Q;
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            jg9 adapter = c44Var.getAdapter();
            z34 z34Var = p54Var.S;
            if (adapter != z34Var) {
                c44Var.setAdapter(z34Var);
                this.E = false;
            }
            this.d = 0L;
            p54Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        o44 o44Var = this.y;
        if (o44Var != null) {
            bm.r(o44Var);
        }
        if (!TextUtils.isEmpty(this.w)) {
            this.n.clear();
            this.F = false;
            p54Var.W.d(true);
            o44 o44Var2 = new o44(this);
            this.y = o44Var2;
            if (z) {
                j = 300;
            }
            bm.g3(o44Var2, j);
        }
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        String str;
        p54 p54Var = this.G;
        String[] strArr = p54Var.X0;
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
        qy6.d0(p54Var.d1).c2(true, str2, str3, new tv0((Object) this, str3, (Object) arrayList, (Object) runnable, (byte) 8), z);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p44.d(int):int");
    }

    @Override
    public final void f() {
        this.c.h3.O(false);
        super.f();
    }

    @Override
    public final void t(defpackage.fh9 r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p44.t(fh9, int):void");
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        kd kdVar;
        p54 p54Var = this.G;
        ayb aybVar = p54Var.a2;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            kd kdVar2 = new kd((byte) 18, p54Var.getContext(), this);
                            TextView textView = new TextView(p54Var.getContext());
                            jo4.u(16.0f, 2131747859, 1, textView, null);
                            int i2 = eyb.xf;
                            gzb.X(textView, i2, aybVar);
                            kdVar2.addView(textView, j3f.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                            ImageView imageView = new ImageView(p54Var.getContext());
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232134);
                            gzb.s(imageView, i2, aybVar, PorterDuff.Mode.MULTIPLY);
                            kdVar2.addView(imageView, j3f.e(48, 48, 85));
                            imageView.setOnClickListener(new h6(this, (byte) 5));
                            kdVar2.setLayoutParams(new rg9(-1, -2));
                            kdVar = kdVar2;
                        } else {
                            View view = new View(p54Var.getContext());
                            view.setLayoutParams(new rg9(-1, bm.M(68.0f)));
                            kdVar = view;
                        }
                    } else {
                        ViewGroup.LayoutParams rg9Var = new rg9(-1, bm.M(79.0f));
                        View view2 = this.c;
                        view2.setLayoutParams(rg9Var);
                        kdVar = view2;
                    }
                } else {
                    kdVar = new sdb(p54Var.getContext(), true, false, p54Var.a2, p54Var.j2);
                }
            } else {
                View view3 = new View(p54Var.getContext());
                view3.setLayoutParams(new rg9(-1, p54Var.c1));
                kdVar = view3;
            }
        } else {
            kdVar = new y44(p54Var.getContext());
        }
        return new fh9(kdVar);
    }
}
