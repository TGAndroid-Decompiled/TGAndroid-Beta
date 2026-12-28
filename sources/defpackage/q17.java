package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageButton;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
public final class q17 extends pq {
    public o27 H;
    public final long I;
    public long J;
    public final c1 K;
    public final q27 f;
    public final s07 h;
    public final Context n;
    public i27 r;
    public ArrayList s;
    public p17 w;
    public RecyclerView x;
    public boolean y;

    public q17(android.content.Context r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q17.<init>(android.content.Context):void");
    }

    public final void e() {
        if (this.H == null && this.y) {
            this.f.getClass();
            q27.b();
            ArrayList arrayList = new ArrayList(q27.c().j);
            int size = arrayList.size();
            while (true) {
                int i = size - 1;
                if (size <= 0) {
                    break;
                }
                o27 o27Var = (o27) arrayList.get(i);
                if (o27Var.d() || !o27Var.g || !o27Var.h(this.r)) {
                    arrayList.remove(i);
                }
                size = i;
            }
            Collections.sort(arrayList, u07.c);
            long uptimeMillis = SystemClock.uptimeMillis() - this.J;
            long j = this.I;
            if (uptimeMillis >= j) {
                this.J = SystemClock.uptimeMillis();
                this.s.clear();
                this.s.addAll(arrayList);
                this.w.D();
                return;
            }
            c1 c1Var = this.K;
            c1Var.removeMessages(1);
            c1Var.sendMessageAtTime(c1Var.obtainMessage(1, arrayList), this.J + j);
        }
    }

    public final void f(i27 i27Var) {
        if (i27Var != null) {
            if (!this.r.equals(i27Var)) {
                this.r = i27Var;
                if (this.y) {
                    q27 q27Var = this.f;
                    s07 s07Var = this.h;
                    q27Var.h(s07Var);
                    q27Var.a(i27Var, s07Var, 1);
                }
                e();
                return;
            }
            return;
        }
        ji6.l("selector must not be null");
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
        if (csh.h(context)) {
            i = 2131099761;
        } else {
            i = 2131099760;
        }
        decorView.setBackgroundColor(context.getColor(i));
        this.s = new ArrayList();
        ((ImageButton) findViewById(2131296567)).setOnClickListener(new g6(this, (byte) 10));
        this.w = new p17(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(2131296569);
        this.x = recyclerView;
        recyclerView.setAdapter(this.w);
        this.x.setLayoutManager(new tb6());
        int i2 = -1;
        if (!context.getResources().getBoolean(2131034115)) {
            a = -1;
        } else {
            a = bsh.a(context);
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
        this.K.removeMessages(1);
    }
}
