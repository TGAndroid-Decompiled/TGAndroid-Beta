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
public final class u44 extends jf9 {
    public boolean H;
    public boolean I;
    public final t54 J;
    public final p44 c;
    public long d;
    public TLRPC.StickerSet e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public t44 y;

    public u44(t54 t54Var, Context context) {
        this.J = t54Var;
        p44 p44Var = new p44(context, t54Var.g1, new fa2(this, (byte) 25), new tu3(this, (byte) 6), t54Var.d2);
        this.c = p44Var;
        p44Var.setPadding(nm.M(10.0f), 0, nm.M(10.0f), nm.M(5.0f));
        p44Var.setClipToPadding(false);
        p44Var.j3.r = false;
        p44Var.setNestedScrollingEnabled(false);
        p44Var.setDrawSelection(false);
        p44Var.setOnTouchListener(new q44(this, (byte) 0));
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
        if (i != 0 && i != 4) {
            return false;
        }
        return true;
    }

    public final void E(String str, boolean z) {
        t54 t54Var = this.J;
        h44 h44Var = t54Var.T;
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            of9 adapter = h44Var.getAdapter();
            f44 f44Var = t54Var.V;
            if (adapter != f44Var) {
                h44Var.setAdapter(f44Var);
                this.H = false;
            }
            this.d = 0L;
            t54Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        t44 t44Var = this.y;
        if (t44Var != null) {
            nm.r(t44Var);
        }
        if (!TextUtils.isEmpty(this.w)) {
            this.n.clear();
            this.I = false;
            t54Var.c0.d(true);
            t44 t44Var2 = new t44(this);
            this.y = t44Var2;
            if (z) {
                j = 300;
            }
            nm.i3(t44Var2, j);
        }
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        String str;
        t54 t54Var = this.J;
        String[] strArr = t54Var.a1;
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
        sy6.e0(t54Var.g1).d2(true, str2, str3, new bw0((Object) this, str3, (Object) arrayList, (Object) runnable, (byte) 8), z);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u44.d(int):int");
    }

    @Override
    public final void f() {
        this.c.j3.O(false);
        super.f();
    }

    @Override
    public final void t(defpackage.kg9 r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u44.t(kg9, int):void");
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        ie ieVar;
        t54 t54Var = this.J;
        wie wieVar = t54Var.d2;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            ie ieVar2 = new ie((byte) 19, t54Var.getContext(), this);
                            TextView textView = new TextView(t54Var.getContext());
                            rh4.u(16.0f, 2131747782, 1, textView, null);
                            int i2 = aje.xf;
                            cke.X(textView, i2, wieVar);
                            ieVar2.addView(textView, nqh.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                            ImageView imageView = new ImageView(t54Var.getContext());
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232139);
                            cke.s(imageView, i2, wieVar, PorterDuff.Mode.MULTIPLY);
                            ieVar2.addView(imageView, nqh.e(48, 48, 85));
                            imageView.setOnClickListener(new g6(this, (byte) 5));
                            ieVar2.setLayoutParams(new wf9(-1, -2));
                            ieVar = ieVar2;
                        } else {
                            View view = new View(t54Var.getContext());
                            view.setLayoutParams(new wf9(-1, nm.M(68.0f)));
                            ieVar = view;
                        }
                    } else {
                        ViewGroup.LayoutParams wf9Var = new wf9(-1, nm.M(79.0f));
                        View view2 = this.c;
                        view2.setLayoutParams(wf9Var);
                        ieVar = view2;
                    }
                } else {
                    ieVar = new vbb(t54Var.getContext(), true, false, t54Var.d2, t54Var.l2);
                }
            } else {
                View view3 = new View(t54Var.getContext());
                view3.setLayoutParams(new wf9(-1, t54Var.f1));
                ieVar = view3;
            }
        } else {
            ieVar = new d54(t54Var.getContext());
        }
        return new kg9(ieVar);
    }
}
