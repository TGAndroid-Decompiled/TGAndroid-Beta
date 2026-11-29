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
public final class t24 extends t99 {
    public boolean E;
    public boolean F;
    public final t34 G;
    public final o24 c;
    public long d;
    public TLRPC.StickerSet e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public s24 y;

    public t24(t34 t34Var, Context context) {
        this.G = t34Var;
        o24 o24Var = new o24(context, t34Var.d1, new q92(this, (byte) 25), new ks3(this, (byte) 6), t34Var.a2);
        this.c = o24Var;
        o24Var.setPadding(hm.L(10.0f), 0, hm.L(10.0f), hm.L(5.0f));
        o24Var.setClipToPadding(false);
        o24Var.g3.r = false;
        o24Var.setNestedScrollingEnabled(false);
        o24Var.setDrawSelection(false);
        o24Var.setOnTouchListener(new p24(this, (byte) 0));
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        if (i != 0 && i != 4) {
            return false;
        }
        return true;
    }

    public final void E(String str, boolean z) {
        t34 t34Var = this.G;
        g24 g24Var = t34Var.Q;
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            aa9 adapter = g24Var.getAdapter();
            d24 d24Var = t34Var.S;
            if (adapter != d24Var) {
                g24Var.setAdapter(d24Var);
                this.E = false;
            }
            this.d = 0L;
            t34Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        s24 s24Var = this.y;
        if (s24Var != null) {
            hm.r(s24Var);
        }
        if (!TextUtils.isEmpty(this.w)) {
            this.n.clear();
            this.F = false;
            t34Var.W.d(true);
            s24 s24Var2 = new s24(this);
            this.y = s24Var2;
            if (z) {
                j = 300;
            }
            hm.d3(s24Var2, j);
        }
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        String str;
        t34 t34Var = this.G;
        String[] strArr = t34Var.X0;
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
        iu6.d0(t34Var.d1).c2(true, str2, str3, new kv0((Object) this, str3, (Object) arrayList, (Object) runnable, (byte) 8), z);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t24.d(int):int");
    }

    @Override
    public final void f() {
        this.c.g3.O(false);
        super.f();
    }

    @Override
    public final void t(defpackage.xa9 r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t24.t(xa9, int):void");
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        zd zdVar;
        t34 t34Var = this.G;
        wqb wqbVar = t34Var.a2;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            zd zdVar2 = new zd((byte) 18, t34Var.getContext(), this);
                            TextView textView = new TextView(t34Var.getContext());
                            te4.u(16.0f, 2131747912, 1, textView, null);
                            int i2 = brb.Df;
                            asb.X(textView, i2, wqbVar);
                            zdVar2.addView(textView, dve.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                            ImageView imageView = new ImageView(t34Var.getContext());
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232130);
                            asb.s(imageView, i2, wqbVar, PorterDuff.Mode.MULTIPLY);
                            zdVar2.addView(imageView, dve.e(48, 48, 85));
                            imageView.setOnClickListener(new g6(this, (byte) 5));
                            zdVar2.setLayoutParams(new ja9(-1, -2));
                            zdVar = zdVar2;
                        } else {
                            View view = new View(t34Var.getContext());
                            view.setLayoutParams(new ja9(-1, hm.L(68.0f)));
                            zdVar = view;
                        }
                    } else {
                        ViewGroup.LayoutParams ja9Var = new ja9(-1, hm.L(79.0f));
                        View view2 = this.c;
                        view2.setLayoutParams(ja9Var);
                        zdVar = view2;
                    }
                } else {
                    zdVar = new q6b(t34Var.getContext(), true, false, t34Var.a2, t34Var.j2);
                }
            } else {
                View view3 = new View(t34Var.getContext());
                view3.setLayoutParams(new ja9(-1, t34Var.c1));
                zdVar = view3;
            }
        } else {
            zdVar = new c34(t34Var.getContext());
        }
        return new xa9(zdVar);
    }
}
