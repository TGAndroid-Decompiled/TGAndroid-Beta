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
public final class s34 extends sd9 {
    public boolean E;
    public boolean F;
    public final s44 G;
    public final n34 c;
    public long d;
    public TLRPC.StickerSet e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public r34 y;

    public s34(s44 s44Var, Context context) {
        this.G = s44Var;
        n34 n34Var = new n34(context, s44Var.d1, new ba2(this, (byte) 25), new kw3(this, (byte) 4), s44Var.a2);
        this.c = n34Var;
        n34Var.setPadding(pl.M(10.0f), 0, pl.M(10.0f), pl.M(5.0f));
        n34Var.setClipToPadding(false);
        n34Var.g3.r = false;
        n34Var.setNestedScrollingEnabled(false);
        n34Var.setDrawSelection(false);
        n34Var.setOnTouchListener(new o34(this, (byte) 0));
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
        if (i != 0 && i != 4) {
            return false;
        }
        return true;
    }

    public final void E(String str, boolean z) {
        s44 s44Var = this.G;
        f34 f34Var = s44Var.Q;
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            yd9 adapter = f34Var.getAdapter();
            c34 c34Var = s44Var.S;
            if (adapter != c34Var) {
                f34Var.setAdapter(c34Var);
                this.E = false;
            }
            this.d = 0L;
            s44Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        r34 r34Var = this.y;
        if (r34Var != null) {
            pl.r(r34Var);
        }
        if (!TextUtils.isEmpty(this.w)) {
            this.n.clear();
            this.F = false;
            s44Var.W.d(true);
            r34 r34Var2 = new r34(this);
            this.y = r34Var2;
            if (z) {
                j = 300;
            }
            pl.f3(r34Var2, j);
        }
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        String str;
        s44 s44Var = this.G;
        String[] strArr = s44Var.X0;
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
        sw6.d0(s44Var.d1).c2(true, str2, str3, new jv0((Object) this, str3, (Object) arrayList, (Object) runnable, (byte) 8), z);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s34.d(int):int");
    }

    @Override
    public final void f() {
        this.c.g3.O(false);
        super.f();
    }

    @Override
    public final void t(defpackage.ue9 r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s34.t(ue9, int):void");
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        hd hdVar;
        s44 s44Var = this.G;
        hvb hvbVar = s44Var.a2;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            hd hdVar2 = new hd((byte) 18, s44Var.getContext(), this);
                            TextView textView = new TextView(s44Var.getContext());
                            tg4.v(16.0f, 2131747891, 1, textView, null);
                            int i2 = lvb.Df;
                            jwb.X(textView, i2, hvbVar);
                            hdVar2.addView(textView, j0f.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                            ImageView imageView = new ImageView(s44Var.getContext());
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232132);
                            jwb.s(imageView, i2, hvbVar, PorterDuff.Mode.MULTIPLY);
                            hdVar2.addView(imageView, j0f.e(48, 48, 85));
                            imageView.setOnClickListener(new g6(this, (byte) 5));
                            hdVar2.setLayoutParams(new ge9(-1, -2));
                            hdVar = hdVar2;
                        } else {
                            View view = new View(s44Var.getContext());
                            view.setLayoutParams(new ge9(-1, pl.M(68.0f)));
                            hdVar = view;
                        }
                    } else {
                        ViewGroup.LayoutParams ge9Var = new ge9(-1, pl.M(79.0f));
                        View view2 = this.c;
                        view2.setLayoutParams(ge9Var);
                        hdVar = view2;
                    }
                } else {
                    hdVar = new bbb(s44Var.getContext(), true, false, s44Var.a2, s44Var.j2);
                }
            } else {
                View view3 = new View(s44Var.getContext());
                view3.setLayoutParams(new ge9(-1, s44Var.c1));
                hdVar = view3;
            }
        } else {
            hdVar = new b44(s44Var.getContext());
        }
        return new ue9(hdVar);
    }
}
