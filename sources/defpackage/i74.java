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
public final class i74 extends an9 {
    public boolean H;
    public boolean I;
    public final i84 J;
    public final d74 c;
    public long d;
    public TLRPC.StickerSet e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public h74 y;

    public i74(i84 i84Var, Context context) {
        this.J = i84Var;
        d74 d74Var = new d74(context, i84Var.g1, new ob2(this, (byte) 25), new b04(this, (byte) 3), i84Var.d2);
        this.c = d74Var;
        d74Var.setPadding(cm.M(10.0f), 0, cm.M(10.0f), cm.M(5.0f));
        d74Var.setClipToPadding(false);
        d74Var.k3.r = false;
        d74Var.setNestedScrollingEnabled(false);
        d74Var.setDrawSelection(false);
        d74Var.setOnTouchListener(new e74(this, (byte) 0));
    }

    @Override
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
        if (i != 0 && i != 4) {
            return false;
        }
        return true;
    }

    public final void E(String str, boolean z) {
        i84 i84Var = this.J;
        v64 v64Var = i84Var.T;
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            gn9 adapter = v64Var.getAdapter();
            t64 t64Var = i84Var.V;
            if (adapter != t64Var) {
                v64Var.setAdapter(t64Var);
                this.H = false;
            }
            this.d = 0L;
            i84Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        h74 h74Var = this.y;
        if (h74Var != null) {
            cm.r(h74Var);
        }
        if (!TextUtils.isEmpty(this.w)) {
            this.n.clear();
            this.I = false;
            i84Var.c0.d(true);
            h74 h74Var2 = new h74(this);
            this.y = h74Var2;
            if (z) {
                j = 300;
            }
            cm.g3(h74Var2, j);
        }
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        String str;
        i84 i84Var = this.J;
        String[] strArr = i84Var.a1;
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
        l47.d0(i84Var.g1).c2(true, str2, str3, new hw0((Object) this, str3, (Object) arrayList, (Object) runnable, (byte) 8), z);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i74.d(int):int");
    }

    @Override
    public final void f() {
        this.c.k3.O(false);
        super.f();
    }

    @Override
    public final void t(defpackage.co9 r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i74.t(co9, int):void");
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        ld ldVar;
        i84 i84Var = this.J;
        f6c f6cVar = i84Var.d2;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            ld ldVar2 = new ld((byte) 18, i84Var.getContext(), this);
                            TextView textView = new TextView(i84Var.getContext());
                            nk4.u(16.0f, 2131747823, 1, textView, null);
                            int i2 = j6c.xf;
                            m7c.X(textView, i2, f6cVar);
                            ldVar2.addView(textView, zdf.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                            ImageView imageView = new ImageView(i84Var.getContext());
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232138);
                            m7c.s(imageView, i2, f6cVar, PorterDuff.Mode.MULTIPLY);
                            ldVar2.addView(imageView, zdf.e(48, 48, 85));
                            imageView.setOnClickListener(new h6(this, (byte) 5));
                            ldVar2.setLayoutParams(new on9(-1, -2));
                            ldVar = ldVar2;
                        } else {
                            View view = new View(i84Var.getContext());
                            view.setLayoutParams(new on9(-1, cm.M(68.0f)));
                            ldVar = view;
                        }
                    } else {
                        ViewGroup.LayoutParams on9Var = new on9(-1, cm.M(79.0f));
                        View view2 = this.c;
                        view2.setLayoutParams(on9Var);
                        ldVar = view2;
                    }
                } else {
                    ldVar = new mlb(i84Var.getContext(), true, false, i84Var.d2, i84Var.l2);
                }
            } else {
                View view3 = new View(i84Var.getContext());
                view3.setLayoutParams(new on9(-1, i84Var.f1));
                ldVar = view3;
            }
        } else {
            ldVar = new r74(i84Var.getContext());
        }
        return new co9(ldVar);
    }
}
