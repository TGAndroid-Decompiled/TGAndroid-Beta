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
public final class n84 extends tn9 {
    public boolean H;
    public boolean I;
    public final n94 J;
    public final i84 c;
    public long d;
    public TLRPC.StickerSet e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public m84 y;

    public n84(n94 n94Var, Context context) {
        this.J = n94Var;
        i84 i84Var = new i84(context, n94Var.g1, new nc2(this, (byte) 25), new yx3(this, (byte) 6), n94Var.d2);
        this.c = i84Var;
        i84Var.setPadding(cn.M(10.0f), 0, cn.M(10.0f), cn.M(5.0f));
        i84Var.setClipToPadding(false);
        i84Var.j3.r = false;
        i84Var.setNestedScrollingEnabled(false);
        i84Var.setDrawSelection(false);
        i84Var.setOnTouchListener(new j84(this, (byte) 0));
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
        if (i != 0 && i != 4) {
            return false;
        }
        return true;
    }

    public final void E(String str, boolean z) {
        n94 n94Var = this.J;
        a84 a84Var = n94Var.T;
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            zn9 adapter = a84Var.getAdapter();
            y74 y74Var = n94Var.V;
            if (adapter != y74Var) {
                a84Var.setAdapter(y74Var);
                this.H = false;
            }
            this.d = 0L;
            n94Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        m84 m84Var = this.y;
        if (m84Var != null) {
            cn.r(m84Var);
        }
        if (!TextUtils.isEmpty(this.w)) {
            this.n.clear();
            this.I = false;
            n94Var.c0.d(true);
            m84 m84Var2 = new m84(this);
            this.y = m84Var2;
            if (z) {
                j = 300;
            }
            cn.h3(m84Var2, j);
        }
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        String str;
        n94 n94Var = this.J;
        String[] strArr = n94Var.a1;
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
        i57.e0(n94Var.g1).d2(true, str2, str3, new fx0((Object) this, str3, (Object) arrayList, (Object) runnable, (byte) 8), z);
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
        if (isEmpty && arrayList3.isEmpty() && arrayList2.isEmpty() && !this.H) {
            return this.J.getRecentEmoji().size() + 1;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n84.d(int):int");
    }

    @Override
    public final void f() {
        this.c.j3.O(false);
        super.f();
    }

    @Override
    public final void t(defpackage.vo9 r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n84.t(vo9, int):void");
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        me meVar;
        n94 n94Var = this.J;
        z6c z6cVar = n94Var.d2;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            me meVar2 = new me((byte) 18, n94Var.getContext(), this);
                            TextView textView = new TextView(n94Var.getContext());
                            pl4.u(16.0f, 2131747782, 1, textView, null);
                            int i2 = d7c.xf;
                            f8c.X(textView, i2, z6cVar);
                            meVar2.addView(textView, eff.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                            ImageView imageView = new ImageView(n94Var.getContext());
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232139);
                            f8c.s(imageView, i2, z6cVar, PorterDuff.Mode.MULTIPLY);
                            meVar2.addView(imageView, eff.e(48, 48, 85));
                            imageView.setOnClickListener(new h6(this, (byte) 5));
                            meVar2.setLayoutParams(new ho9(-1, -2));
                            meVar = meVar2;
                        } else {
                            View view = new View(n94Var.getContext());
                            view.setLayoutParams(new ho9(-1, cn.M(68.0f)));
                            meVar = view;
                        }
                    } else {
                        ViewGroup.LayoutParams ho9Var = new ho9(-1, cn.M(79.0f));
                        View view2 = this.c;
                        view2.setLayoutParams(ho9Var);
                        meVar = view2;
                    }
                } else {
                    meVar = new lmb(n94Var.getContext(), true, false, n94Var.d2, n94Var.l2);
                }
            } else {
                View view3 = new View(n94Var.getContext());
                view3.setLayoutParams(new ho9(-1, n94Var.f1));
                meVar = view3;
            }
        } else {
            meVar = new w84(n94Var.getContext());
        }
        return new vo9(meVar);
    }
}
