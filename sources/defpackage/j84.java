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
public final class j84 extends no9 {
    public boolean H;
    public boolean I;
    public final j94 J;
    public final e84 c;
    public long d;
    public TLRPC.StickerSet e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public i84 y;

    public j84(j94 j94Var, Context context) {
        this.J = j94Var;
        e84 e84Var = new e84(context, j94Var.g1, new hc2(this, (byte) 25), new ux3(this, (byte) 6), j94Var.d2);
        this.c = e84Var;
        e84Var.setPadding(an.M(10.0f), 0, an.M(10.0f), an.M(5.0f));
        e84Var.setClipToPadding(false);
        e84Var.j3.r = false;
        e84Var.setNestedScrollingEnabled(false);
        e84Var.setDrawSelection(false);
        e84Var.setOnTouchListener(new f84(this, (byte) 0));
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
        if (i != 0 && i != 4) {
            return false;
        }
        return true;
    }

    public final void E(String str, boolean z) {
        j94 j94Var = this.J;
        w74 w74Var = j94Var.T;
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            to9 adapter = w74Var.getAdapter();
            u74 u74Var = j94Var.V;
            if (adapter != u74Var) {
                w74Var.setAdapter(u74Var);
                this.H = false;
            }
            this.d = 0L;
            j94Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        i84 i84Var = this.y;
        if (i84Var != null) {
            an.r(i84Var);
        }
        if (!TextUtils.isEmpty(this.w)) {
            this.n.clear();
            this.I = false;
            j94Var.c0.d(true);
            i84 i84Var2 = new i84(this);
            this.y = i84Var2;
            if (z) {
                j = 300;
            }
            an.i3(i84Var2, j);
        }
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        String str;
        j94 j94Var = this.J;
        String[] strArr = j94Var.a1;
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
        q57.e0(j94Var.g1).d2(true, str2, str3, new bx0((Object) this, str3, (Object) arrayList, (Object) runnable, (byte) 8), z);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j84.d(int):int");
    }

    @Override
    public final void f() {
        this.c.j3.O(false);
        super.f();
    }

    @Override
    public final void t(defpackage.pp9 r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j84.t(pp9, int):void");
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        me meVar;
        j94 j94Var = this.J;
        krd krdVar = j94Var.d2;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            me meVar2 = new me((byte) 18, j94Var.getContext(), this);
                            TextView textView = new TextView(j94Var.getContext());
                            kl4.u(16.0f, 2131747782, 1, textView, null);
                            int i2 = ord.xf;
                            qsd.X(textView, i2, krdVar);
                            meVar2.addView(textView, tzg.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                            ImageView imageView = new ImageView(j94Var.getContext());
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232139);
                            qsd.s(imageView, i2, krdVar, PorterDuff.Mode.MULTIPLY);
                            meVar2.addView(imageView, tzg.e(48, 48, 85));
                            imageView.setOnClickListener(new h6(this, (byte) 5));
                            meVar2.setLayoutParams(new bp9(-1, -2));
                            meVar = meVar2;
                        } else {
                            View view = new View(j94Var.getContext());
                            view.setLayoutParams(new bp9(-1, an.M(68.0f)));
                            meVar = view;
                        }
                    } else {
                        ViewGroup.LayoutParams bp9Var = new bp9(-1, an.M(79.0f));
                        View view2 = this.c;
                        view2.setLayoutParams(bp9Var);
                        meVar = view2;
                    }
                } else {
                    meVar = new dnb(j94Var.getContext(), true, false, j94Var.d2, j94Var.l2);
                }
            } else {
                View view3 = new View(j94Var.getContext());
                view3.setLayoutParams(new bp9(-1, j94Var.f1));
                meVar = view3;
            }
        } else {
            meVar = new s84(j94Var.getContext());
        }
        return new pp9(meVar);
    }
}
