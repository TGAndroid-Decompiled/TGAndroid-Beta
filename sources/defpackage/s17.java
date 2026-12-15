package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageButton;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
public final class s17 extends dq {
    public p27 E;
    public final long F;
    public long G;
    public final d1 H;
    public final r27 f;
    public final t07 h;
    public final Context n;
    public j27 r;
    public ArrayList s;
    public r17 w;
    public RecyclerView x;
    public boolean y;

    public s17(android.content.Context r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s17.<init>(android.content.Context):void");
    }

    public final void e() {
        if (this.E == null && this.y) {
            this.f.getClass();
            r27.b();
            ArrayList arrayList = new ArrayList(r27.c().j);
            int size = arrayList.size();
            while (true) {
                int i = size - 1;
                if (size <= 0) {
                    break;
                }
                p27 p27Var = (p27) arrayList.get(i);
                if (p27Var.d() || !p27Var.g || !p27Var.h(this.r)) {
                    arrayList.remove(i);
                }
                size = i;
            }
            Collections.sort(arrayList, v07.c);
            long uptimeMillis = SystemClock.uptimeMillis() - this.G;
            long j = this.F;
            if (uptimeMillis >= j) {
                this.G = SystemClock.uptimeMillis();
                this.s.clear();
                this.s.addAll(arrayList);
                this.w.D();
                return;
            }
            d1 d1Var = this.H;
            d1Var.removeMessages(1);
            d1Var.sendMessageAtTime(d1Var.obtainMessage(1, arrayList), this.G + j);
        }
    }

    public final void f(j27 j27Var) {
        if (j27Var != null) {
            if (!this.r.equals(j27Var)) {
                this.r = j27Var;
                if (this.y) {
                    r27 r27Var = this.f;
                    t07 t07Var = this.h;
                    r27Var.h(t07Var);
                    r27Var.a(j27Var, t07Var, 1);
                }
                e();
                return;
            }
            return;
        }
        ji6.j("selector must not be null");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.y = true;
        this.f.a(this.r, this.h, 1);
        e();
    }

    @Override
    public final void onCreate(Bundle bundle) {
        int i;
        int a;
        super.onCreate(bundle);
        setContentView(2131492932);
        View decorView = getWindow().getDecorView();
        Context context = this.n;
        if (x4f.h(context)) {
            i = 2131099761;
        } else {
            i = 2131099760;
        }
        decorView.setBackgroundColor(context.getColor(i));
        this.s = new ArrayList();
        ((ImageButton) findViewById(2131296567)).setOnClickListener(new h6(this, (byte) 9));
        this.w = new r17(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(2131296569);
        this.x = recyclerView;
        recyclerView.setAdapter(this.w);
        this.x.setLayoutManager(new qb6());
        int i2 = -1;
        if (!context.getResources().getBoolean(2131034115)) {
            a = -1;
        } else {
            a = w4f.a(context);
        }
        if (context.getResources().getBoolean(2131034115)) {
            i2 = -2;
        }
        getWindow().setLayout(a, i2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        this.f.h(this.h);
        this.H.removeMessages(1);
    }
}
