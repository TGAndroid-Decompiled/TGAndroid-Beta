package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageButton;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
public final class az6 extends rq {
    public xz6 H;
    public final long I;
    public long J;
    public final c1 K;
    public final zz6 f;
    public final cy6 h;
    public final Context n;
    public rz6 r;
    public ArrayList s;
    public zy6 w;
    public RecyclerView x;
    public boolean y;

    public az6(android.content.Context r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az6.<init>(android.content.Context):void");
    }

    public final void e() {
        if (this.H == null && this.y) {
            this.f.getClass();
            zz6.b();
            ArrayList arrayList = new ArrayList(zz6.c().j);
            int size = arrayList.size();
            while (true) {
                int i = size - 1;
                if (size <= 0) {
                    break;
                }
                xz6 xz6Var = (xz6) arrayList.get(i);
                if (xz6Var.d() || !xz6Var.g || !xz6Var.h(this.r)) {
                    arrayList.remove(i);
                }
                size = i;
            }
            Collections.sort(arrayList, ey6.c);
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

    public final void f(rz6 rz6Var) {
        if (rz6Var != null) {
            if (!this.r.equals(rz6Var)) {
                this.r = rz6Var;
                if (this.y) {
                    zz6 zz6Var = this.f;
                    cy6 cy6Var = this.h;
                    zz6Var.h(cy6Var);
                    zz6Var.a(rz6Var, cy6Var, 1);
                }
                e();
                return;
            }
            return;
        }
        qf6.j("selector must not be null");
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
        if (v3i.h(context)) {
            i = 2131099761;
        } else {
            i = 2131099760;
        }
        decorView.setBackgroundColor(context.getColor(i));
        this.s = new ArrayList();
        ((ImageButton) findViewById(2131296567)).setOnClickListener(new i6(this, (byte) 10));
        this.w = new zy6(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(2131296569);
        this.x = recyclerView;
        recyclerView.setAdapter(this.w);
        this.x.setLayoutManager(new l86());
        int i2 = -1;
        if (!context.getResources().getBoolean(2131034115)) {
            a = -1;
        } else {
            a = u3i.a(context);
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
