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
public final class r34 extends lc9 {
    public boolean E;
    public boolean F;
    public final r44 G;
    public final m34 c;
    public long d;
    public TLRPC.StickerSet e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public q34 y;

    public r34(r44 r44Var, Context context) {
        this.G = r44Var;
        m34 m34Var = new m34(context, r44Var.d1, new ba2(this, (byte) 25), new iw3(this, (byte) 4), r44Var.a2);
        this.c = m34Var;
        m34Var.setPadding(ol.M(10.0f), 0, ol.M(10.0f), ol.M(5.0f));
        m34Var.setClipToPadding(false);
        m34Var.g3.r = false;
        m34Var.setNestedScrollingEnabled(false);
        m34Var.setDrawSelection(false);
        m34Var.setOnTouchListener(new n34(this, (byte) 0));
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        if (i != 0 && i != 4) {
            return false;
        }
        return true;
    }

    public final void E(String str, boolean z) {
        r44 r44Var = this.G;
        e34 e34Var = r44Var.Q;
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            sc9 adapter = e34Var.getAdapter();
            b34 b34Var = r44Var.S;
            if (adapter != b34Var) {
                e34Var.setAdapter(b34Var);
                this.E = false;
            }
            this.d = 0L;
            r44Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        q34 q34Var = this.y;
        if (q34Var != null) {
            ol.r(q34Var);
        }
        if (!TextUtils.isEmpty(this.w)) {
            this.n.clear();
            this.F = false;
            r44Var.W.d(true);
            q34 q34Var2 = new q34(this);
            this.y = q34Var2;
            if (z) {
                j = 300;
            }
            ol.e3(q34Var2, j);
        }
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        String str;
        r44 r44Var = this.G;
        String[] strArr = r44Var.X0;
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
        hw6.d0(r44Var.d1).c2(true, str2, str3, new iv0((Object) this, str3, (Object) arrayList, (Object) runnable, (byte) 8), z);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r34.d(int):int");
    }

    @Override
    public final void f() {
        this.c.g3.O(false);
        super.f();
    }

    @Override
    public final void t(defpackage.pd9 r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r34.t(pd9, int):void");
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        gd gdVar;
        r44 r44Var = this.G;
        stb stbVar = r44Var.a2;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            gd gdVar2 = new gd((byte) 18, r44Var.getContext(), this);
                            TextView textView = new TextView(r44Var.getContext());
                            jg4.u(16.0f, 2131747931, 1, textView, null);
                            int i2 = xtb.Df;
                            vub.X(textView, i2, stbVar);
                            gdVar2.addView(textView, tye.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                            ImageView imageView = new ImageView(r44Var.getContext());
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232132);
                            vub.s(imageView, i2, stbVar, PorterDuff.Mode.MULTIPLY);
                            gdVar2.addView(imageView, tye.e(48, 48, 85));
                            imageView.setOnClickListener(new g6(this, (byte) 5));
                            gdVar2.setLayoutParams(new bd9(-1, -2));
                            gdVar = gdVar2;
                        } else {
                            View view = new View(r44Var.getContext());
                            view.setLayoutParams(new bd9(-1, ol.M(68.0f)));
                            gdVar = view;
                        }
                    } else {
                        ViewGroup.LayoutParams bd9Var = new bd9(-1, ol.M(79.0f));
                        View view2 = this.c;
                        view2.setLayoutParams(bd9Var);
                        gdVar = view2;
                    }
                } else {
                    gdVar = new o9b(r44Var.getContext(), true, false, r44Var.a2, r44Var.j2);
                }
            } else {
                View view3 = new View(r44Var.getContext());
                view3.setLayoutParams(new bd9(-1, r44Var.c1));
                gdVar = view3;
            }
        } else {
            gdVar = new a44(r44Var.getContext());
        }
        return new pd9(gdVar);
    }
}
