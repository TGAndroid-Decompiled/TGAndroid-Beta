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
public final class o44 extends cg9 {
    public boolean E;
    public boolean F;
    public final o54 G;
    public final j44 c;
    public long d;
    public TLRPC.StickerSet e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public n44 y;

    public o44(o54 o54Var, Context context) {
        this.G = o54Var;
        j44 j44Var = new j44(context, o54Var.d1, new la2(this, (byte) 25), new gx3(this, (byte) 4), o54Var.a2);
        this.c = j44Var;
        j44Var.setPadding(bm.M(10.0f), 0, bm.M(10.0f), bm.M(5.0f));
        j44Var.setClipToPadding(false);
        j44Var.h3.r = false;
        j44Var.setNestedScrollingEnabled(false);
        j44Var.setDrawSelection(false);
        j44Var.setOnTouchListener(new k44(this, (byte) 0));
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
        if (i != 0 && i != 4) {
            return false;
        }
        return true;
    }

    public final void E(String str, boolean z) {
        o54 o54Var = this.G;
        b44 b44Var = o54Var.Q;
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            ig9 adapter = b44Var.getAdapter();
            y34 y34Var = o54Var.S;
            if (adapter != y34Var) {
                b44Var.setAdapter(y34Var);
                this.E = false;
            }
            this.d = 0L;
            o54Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        n44 n44Var = this.y;
        if (n44Var != null) {
            bm.r(n44Var);
        }
        if (!TextUtils.isEmpty(this.w)) {
            this.n.clear();
            this.F = false;
            o54Var.W.d(true);
            n44 n44Var2 = new n44(this);
            this.y = n44Var2;
            if (z) {
                j = 300;
            }
            bm.g3(n44Var2, j);
        }
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        String str;
        o54 o54Var = this.G;
        String[] strArr = o54Var.X0;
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
        py6.d0(o54Var.d1).c2(true, str2, str3, new tv0((Object) this, str3, (Object) arrayList, (Object) runnable, (byte) 8), z);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o44.d(int):int");
    }

    @Override
    public final void f() {
        this.c.h3.O(false);
        super.f();
    }

    @Override
    public final void t(defpackage.eh9 r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o44.t(eh9, int):void");
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        kd kdVar;
        o54 o54Var = this.G;
        yxb yxbVar = o54Var.a2;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            kd kdVar2 = new kd((byte) 18, o54Var.getContext(), this);
                            TextView textView = new TextView(o54Var.getContext());
                            io4.u(16.0f, 2131747859, 1, textView, null);
                            int i2 = cyb.xf;
                            ezb.X(textView, i2, yxbVar);
                            kdVar2.addView(textView, h3f.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                            ImageView imageView = new ImageView(o54Var.getContext());
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232134);
                            ezb.s(imageView, i2, yxbVar, PorterDuff.Mode.MULTIPLY);
                            kdVar2.addView(imageView, h3f.e(48, 48, 85));
                            imageView.setOnClickListener(new h6(this, (byte) 5));
                            kdVar2.setLayoutParams(new qg9(-1, -2));
                            kdVar = kdVar2;
                        } else {
                            View view = new View(o54Var.getContext());
                            view.setLayoutParams(new qg9(-1, bm.M(68.0f)));
                            kdVar = view;
                        }
                    } else {
                        ViewGroup.LayoutParams qg9Var = new qg9(-1, bm.M(79.0f));
                        View view2 = this.c;
                        view2.setLayoutParams(qg9Var);
                        kdVar = view2;
                    }
                } else {
                    kdVar = new rdb(o54Var.getContext(), true, false, o54Var.a2, o54Var.j2);
                }
            } else {
                View view3 = new View(o54Var.getContext());
                view3.setLayoutParams(new qg9(-1, o54Var.c1));
                kdVar = view3;
            }
        } else {
            kdVar = new x44(o54Var.getContext());
        }
        return new eh9(kdVar);
    }
}
