package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageButton;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
public final class e17 extends cq {
    public b27 E;
    public final long F;
    public long G;
    public final d1 H;
    public final d27 f;
    public final e07 h;
    public final Context n;
    public v17 r;
    public ArrayList s;
    public d17 w;
    public RecyclerView x;
    public boolean y;

    public e17(android.content.Context r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e17.<init>(android.content.Context):void");
    }

    public final void e() {
        if (this.E == null && this.y) {
            this.f.getClass();
            d27.b();
            ArrayList arrayList = new ArrayList(d27.c().j);
            int size = arrayList.size();
            while (true) {
                int i = size - 1;
                if (size <= 0) {
                    break;
                }
                b27 b27Var = (b27) arrayList.get(i);
                if (b27Var.d() || !b27Var.g || !b27Var.h(this.r)) {
                    arrayList.remove(i);
                }
                size = i;
            }
            Collections.sort(arrayList, g07.c);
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

    public final void f(v17 v17Var) {
        if (v17Var != null) {
            if (!this.r.equals(v17Var)) {
                this.r = v17Var;
                if (this.y) {
                    d27 d27Var = this.f;
                    e07 e07Var = this.h;
                    d27Var.h(e07Var);
                    d27Var.a(v17Var, e07Var, 1);
                }
                e();
                return;
            }
            return;
        }
        jh6.j("selector must not be null");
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
        if (y2f.h(context)) {
            i = 2131099761;
        } else {
            i = 2131099760;
        }
        decorView.setBackgroundColor(context.getColor(i));
        this.s = new ArrayList();
        ((ImageButton) findViewById(2131296567)).setOnClickListener(new h6(this, (byte) 9));
        this.w = new d17(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(2131296569);
        this.x = recyclerView;
        recyclerView.setAdapter(this.w);
        this.x.setLayoutManager(new ra6());
        int i2 = -1;
        if (!context.getResources().getBoolean(2131034115)) {
            a = -1;
        } else {
            a = x2f.a(context);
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
