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
public final class v44 extends bh9 {
    public boolean H;
    public boolean I;
    public final u54 J;
    public final q44 c;
    public long d;
    public TLRPC.StickerSet e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public u44 y;

    public v44(u54 u54Var, Context context) {
        this.J = u54Var;
        q44 q44Var = new q44(context, u54Var.g1, new ga2(this, (byte) 25), new uu3(this, (byte) 6), u54Var.d2);
        this.c = q44Var;
        q44Var.setPadding(nm.M(10.0f), 0, nm.M(10.0f), nm.M(5.0f));
        q44Var.setClipToPadding(false);
        q44Var.j3.r = false;
        q44Var.setNestedScrollingEnabled(false);
        q44Var.setDrawSelection(false);
        q44Var.setOnTouchListener(new r44(this, (byte) 0));
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
        if (i != 0 && i != 4) {
            return false;
        }
        return true;
    }

    public final void E(String str, boolean z) {
        u54 u54Var = this.J;
        i44 i44Var = u54Var.T;
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            gh9 adapter = i44Var.getAdapter();
            g44 g44Var = u54Var.V;
            if (adapter != g44Var) {
                i44Var.setAdapter(g44Var);
                this.H = false;
            }
            this.d = 0L;
            u54Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        u44 u44Var = this.y;
        if (u44Var != null) {
            nm.r(u44Var);
        }
        if (!TextUtils.isEmpty(this.w)) {
            this.n.clear();
            this.I = false;
            u54Var.c0.d(true);
            u44 u44Var2 = new u44(this);
            this.y = u44Var2;
            if (z) {
                j = 300;
            }
            nm.i3(u44Var2, j);
        }
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        String str;
        u54 u54Var = this.J;
        String[] strArr = u54Var.a1;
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
        zz6.e0(u54Var.g1).d2(true, str2, str3, new bw0((Object) this, str3, (Object) arrayList, (Object) runnable, (byte) 8), z);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v44.d(int):int");
    }

    @Override
    public final void f() {
        this.c.j3.O(false);
        super.f();
    }

    @Override
    public final void t(defpackage.ci9 r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v44.t(ci9, int):void");
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        ie ieVar;
        u54 u54Var = this.J;
        ule uleVar = u54Var.d2;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            ie ieVar2 = new ie((byte) 19, u54Var.getContext(), this);
                            TextView textView = new TextView(u54Var.getContext());
                            sh4.u(16.0f, 2131747749, 1, textView, null);
                            int i2 = yle.xf;
                            ane.X(textView, i2, uleVar);
                            ieVar2.addView(textView, euh.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                            ImageView imageView = new ImageView(u54Var.getContext());
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232139);
                            ane.s(imageView, i2, uleVar, PorterDuff.Mode.MULTIPLY);
                            ieVar2.addView(imageView, euh.e(48, 48, 85));
                            imageView.setOnClickListener(new g6(this, (byte) 5));
                            ieVar2.setLayoutParams(new oh9(-1, -2));
                            ieVar = ieVar2;
                        } else {
                            View view = new View(u54Var.getContext());
                            view.setLayoutParams(new oh9(-1, nm.M(68.0f)));
                            ieVar = view;
                        }
                    } else {
                        ViewGroup.LayoutParams oh9Var = new oh9(-1, nm.M(79.0f));
                        View view2 = this.c;
                        view2.setLayoutParams(oh9Var);
                        ieVar = view2;
                    }
                } else {
                    ieVar = new odb(u54Var.getContext(), true, false, u54Var.d2, u54Var.l2);
                }
            } else {
                View view3 = new View(u54Var.getContext());
                view3.setLayoutParams(new oh9(-1, u54Var.f1));
                ieVar = view3;
            }
        } else {
            ieVar = new e54(u54Var.getContext());
        }
        return new ci9(ieVar);
    }
}
