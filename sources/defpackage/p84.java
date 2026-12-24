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
public final class p84 extends to9 {
    public boolean H;
    public boolean I;
    public final p94 J;
    public final k84 c;
    public long d;
    public TLRPC.StickerSet e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public o84 y;

    public p84(p94 p94Var, Context context) {
        this.J = p94Var;
        k84 k84Var = new k84(context, p94Var.g1, new pc2(this, (byte) 25), new ay3(this, (byte) 6), p94Var.d2);
        this.c = k84Var;
        k84Var.setPadding(cn.M(10.0f), 0, cn.M(10.0f), cn.M(5.0f));
        k84Var.setClipToPadding(false);
        k84Var.j3.r = false;
        k84Var.setNestedScrollingEnabled(false);
        k84Var.setDrawSelection(false);
        k84Var.setOnTouchListener(new l84(this, (byte) 0));
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        if (i != 0 && i != 4) {
            return false;
        }
        return true;
    }

    public final void E(String str, boolean z) {
        p94 p94Var = this.J;
        c84 c84Var = p94Var.T;
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            zo9 adapter = c84Var.getAdapter();
            a84 a84Var = p94Var.V;
            if (adapter != a84Var) {
                c84Var.setAdapter(a84Var);
                this.H = false;
            }
            this.d = 0L;
            p94Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        o84 o84Var = this.y;
        if (o84Var != null) {
            cn.r(o84Var);
        }
        if (!TextUtils.isEmpty(this.w)) {
            this.n.clear();
            this.I = false;
            p94Var.c0.d(true);
            o84 o84Var2 = new o84(this);
            this.y = o84Var2;
            if (z) {
                j = 300;
            }
            cn.h3(o84Var2, j);
        }
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        String str;
        p94 p94Var = this.J;
        String[] strArr = p94Var.a1;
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
        x57.e0(p94Var.g1).d2(true, str2, str3, new gx0((Object) this, str3, (Object) arrayList, (Object) runnable, (byte) 8), z);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p84.d(int):int");
    }

    @Override
    public final void f() {
        this.c.j3.O(false);
        super.f();
    }

    @Override
    public final void t(defpackage.vp9 r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p84.t(vp9, int):void");
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        me meVar;
        p94 p94Var = this.J;
        h8c h8cVar = p94Var.d2;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            me meVar2 = new me((byte) 18, p94Var.getContext(), this);
                            TextView textView = new TextView(p94Var.getContext());
                            rl4.u(16.0f, 2131747779, 1, textView, null);
                            int i2 = l8c.xf;
                            n9c.X(textView, i2, h8cVar);
                            meVar2.addView(textView, mgf.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                            ImageView imageView = new ImageView(p94Var.getContext());
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232139);
                            n9c.s(imageView, i2, h8cVar, PorterDuff.Mode.MULTIPLY);
                            meVar2.addView(imageView, mgf.e(48, 48, 85));
                            imageView.setOnClickListener(new h6(this, (byte) 5));
                            meVar2.setLayoutParams(new hp9(-1, -2));
                            meVar = meVar2;
                        } else {
                            View view = new View(p94Var.getContext());
                            view.setLayoutParams(new hp9(-1, cn.M(68.0f)));
                            meVar = view;
                        }
                    } else {
                        ViewGroup.LayoutParams hp9Var = new hp9(-1, cn.M(79.0f));
                        View view2 = this.c;
                        view2.setLayoutParams(hp9Var);
                        meVar = view2;
                    }
                } else {
                    meVar = new knb(p94Var.getContext(), true, false, p94Var.d2, p94Var.l2);
                }
            } else {
                View view3 = new View(p94Var.getContext());
                view3.setLayoutParams(new hp9(-1, p94Var.f1));
                meVar = view3;
            }
        } else {
            meVar = new y84(p94Var.getContext());
        }
        return new vp9(meVar);
    }
}
