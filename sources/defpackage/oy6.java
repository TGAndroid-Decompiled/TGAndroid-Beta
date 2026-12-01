package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageButton;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
public final class oy6 extends cp {
    public mz6 E;
    public final long F;
    public long G;
    public final d1 H;
    public final oz6 f;
    public final px6 h;
    public final Context n;
    public gz6 r;
    public ArrayList s;
    public ny6 w;
    public RecyclerView x;
    public boolean y;

    public oy6(android.content.Context r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oy6.<init>(android.content.Context):void");
    }

    public final void e() {
        if (this.E == null && this.y) {
            this.f.getClass();
            oz6.b();
            ArrayList arrayList = new ArrayList(oz6.c().j);
            int size = arrayList.size();
            while (true) {
                int i = size - 1;
                if (size <= 0) {
                    break;
                }
                mz6 mz6Var = (mz6) arrayList.get(i);
                if (mz6Var.d() || !mz6Var.g || !mz6Var.h(this.r)) {
                    arrayList.remove(i);
                }
                size = i;
            }
            Collections.sort(arrayList, rx6.c);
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

    public final void f(gz6 gz6Var) {
        if (gz6Var != null) {
            if (!this.r.equals(gz6Var)) {
                this.r = gz6Var;
                if (this.y) {
                    oz6 oz6Var = this.f;
                    px6 px6Var = this.h;
                    oz6Var.h(px6Var);
                    oz6Var.a(gz6Var, px6Var, 1);
                }
                e();
                return;
            }
            return;
        }
        te6.j("selector must not be null");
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
        if (hze.h(context)) {
            i = 2131099761;
        } else {
            i = 2131099760;
        }
        decorView.setBackgroundColor(context.getColor(i));
        this.s = new ArrayList();
        ((ImageButton) findViewById(2131296567)).setOnClickListener(new g6(this, (byte) 9));
        this.w = new ny6(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(2131296569);
        this.x = recyclerView;
        recyclerView.setAdapter(this.w);
        this.x.setLayoutManager(new a86());
        int i2 = -1;
        if (!context.getResources().getBoolean(2131034115)) {
            a = -1;
        } else {
            a = gze.a(context);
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
