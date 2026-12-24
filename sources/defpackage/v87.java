package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageButton;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
public final class v87 extends er {
    public t97 H;
    public final long I;
    public long J;
    public final c1 K;
    public final v97 f;
    public final w77 h;
    public final Context n;
    public n97 r;
    public ArrayList s;
    public u87 w;
    public RecyclerView x;
    public boolean y;

    public v87(android.content.Context r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v87.<init>(android.content.Context):void");
    }

    public final void e() {
        if (this.H == null && this.y) {
            this.f.getClass();
            v97.b();
            ArrayList arrayList = new ArrayList(v97.c().j);
            int size = arrayList.size();
            while (true) {
                int i = size - 1;
                if (size <= 0) {
                    break;
                }
                t97 t97Var = (t97) arrayList.get(i);
                if (t97Var.d() || !t97Var.g || !t97Var.h(this.r)) {
                    arrayList.remove(i);
                }
                size = i;
            }
            Collections.sort(arrayList, y77.c);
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

    public final void f(n97 n97Var) {
        if (n97Var != null) {
            if (!this.r.equals(n97Var)) {
                this.r = n97Var;
                if (this.y) {
                    v97 v97Var = this.f;
                    w77 w77Var = this.h;
                    v97Var.h(w77Var);
                    v97Var.a(n97Var, w77Var, 1);
                }
                e();
                return;
            }
            return;
        }
        wo6.j("selector must not be null");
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
        if (aif.h(context)) {
            i = 2131099761;
        } else {
            i = 2131099760;
        }
        decorView.setBackgroundColor(context.getColor(i));
        this.s = new ArrayList();
        ((ImageButton) findViewById(2131296567)).setOnClickListener(new h6(this, (byte) 9));
        this.w = new u87(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(2131296569);
        this.x = recyclerView;
        recyclerView.setAdapter(this.w);
        this.x.setLayoutManager(new di6());
        int i2 = -1;
        if (!context.getResources().getBoolean(2131034115)) {
            a = -1;
        } else {
            a = zhf.a(context);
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
