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
public final class a24 extends qa9 {
    public boolean E;
    public boolean F;
    public final a34 G;
    public final v14 c;
    public long d;
    public TLRPC.StickerSet e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public z14 y;

    public a24(a34 a34Var, Context context) {
        this.G = a34Var;
        v14 v14Var = new v14(context, a34Var.d1, new u82(this, (byte) 25), new yu3(this, (byte) 3), a34Var.a2);
        this.c = v14Var;
        v14Var.setPadding(hl.M(10.0f), 0, hl.M(10.0f), hl.M(5.0f));
        v14Var.setClipToPadding(false);
        v14Var.g3.r = false;
        v14Var.setNestedScrollingEnabled(false);
        v14Var.setDrawSelection(false);
        v14Var.setOnTouchListener(new w14(this, (byte) 0));
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
        if (i != 0 && i != 4) {
            return false;
        }
        return true;
    }

    public final void E(String str, boolean z) {
        a34 a34Var = this.G;
        n14 n14Var = a34Var.Q;
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            xa9 adapter = n14Var.getAdapter();
            k14 k14Var = a34Var.S;
            if (adapter != k14Var) {
                n14Var.setAdapter(k14Var);
                this.E = false;
            }
            this.d = 0L;
            a34Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        z14 z14Var = this.y;
        if (z14Var != null) {
            hl.r(z14Var);
        }
        if (!TextUtils.isEmpty(this.w)) {
            this.n.clear();
            this.F = false;
            a34Var.W.d(true);
            z14 z14Var2 = new z14(this);
            this.y = z14Var2;
            if (z) {
                j = 300;
            }
            hl.e3(z14Var2, j);
        }
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        String str;
        a34 a34Var = this.G;
        String[] strArr = a34Var.X0;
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
        qu6.d0(a34Var.d1).c2(true, str2, str3, new ku0((Object) this, str3, (Object) arrayList, (Object) runnable, (byte) 8), z);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a24.d(int):int");
    }

    @Override
    public final void f() {
        this.c.g3.O(false);
        super.f();
    }

    @Override
    public final void t(defpackage.ub9 r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a24.t(ub9, int):void");
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        zc zcVar;
        a34 a34Var = this.G;
        trb trbVar = a34Var.a2;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            zc zcVar2 = new zc((byte) 18, a34Var.getContext(), this);
                            TextView textView = new TextView(a34Var.getContext());
                            se4.v(16.0f, 2131747936, 1, textView, null);
                            int i2 = xrb.Df;
                            vsb.X(textView, i2, trbVar);
                            zcVar2.addView(textView, rwe.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                            ImageView imageView = new ImageView(a34Var.getContext());
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232132);
                            vsb.s(imageView, i2, trbVar, PorterDuff.Mode.MULTIPLY);
                            zcVar2.addView(imageView, rwe.e(48, 48, 85));
                            imageView.setOnClickListener(new g6(this, (byte) 5));
                            zcVar2.setLayoutParams(new gb9(-1, -2));
                            zcVar = zcVar2;
                        } else {
                            View view = new View(a34Var.getContext());
                            view.setLayoutParams(new gb9(-1, hl.M(68.0f)));
                            zcVar = view;
                        }
                    } else {
                        ViewGroup.LayoutParams gb9Var = new gb9(-1, hl.M(79.0f));
                        View view2 = this.c;
                        view2.setLayoutParams(gb9Var);
                        zcVar = view2;
                    }
                } else {
                    zcVar = new p7b(a34Var.getContext(), true, false, a34Var.a2, a34Var.j2);
                }
            } else {
                View view3 = new View(a34Var.getContext());
                view3.setLayoutParams(new gb9(-1, a34Var.c1));
                zcVar = view3;
            }
        } else {
            zcVar = new j24(a34Var.getContext());
        }
        return new ub9(zcVar);
    }
}
