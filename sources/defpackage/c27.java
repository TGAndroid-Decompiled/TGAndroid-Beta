package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.method.LinkMovementMethod;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class c27 extends pq {
    public TextView H;
    public LinearLayout I;
    public Button J;
    public ProgressBar K;
    public ListView L;
    public a27 M;
    public final gl N;
    public boolean O;
    public long P;
    public final c1 Q;
    public final x37 f;
    public final z17 h;
    public p37 n;
    public ArrayList r;
    public TextView s;
    public TextView w;
    public RelativeLayout x;
    public TextView y;

    public c27(android.content.Context r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c27.<init>(android.content.Context):void");
    }

    @Override
    public final void dismiss() {
        try {
            getContext().unregisterReceiver(this.N);
        } catch (IllegalArgumentException unused) {
        }
        super.dismiss();
    }

    public final void e(List list) {
        this.P = SystemClock.uptimeMillis();
        this.r.clear();
        this.r.addAll(list);
        this.M.notifyDataSetChanged();
        c1 c1Var = this.Q;
        c1Var.removeMessages(3);
        c1Var.removeMessages(2);
        if (list.isEmpty()) {
            i(0);
            c1Var.sendMessageDelayed(c1Var.obtainMessage(2), 5000L);
            return;
        }
        i(1);
    }

    public final void f() {
        if (this.O) {
            this.f.getClass();
            x37.b();
            ArrayList arrayList = new ArrayList(x37.c().j);
            int size = arrayList.size();
            while (true) {
                int i = size - 1;
                if (size <= 0) {
                    break;
                }
                v37 v37Var = (v37) arrayList.get(i);
                if (v37Var.d() || !v37Var.g || !v37Var.h(this.n)) {
                    arrayList.remove(i);
                }
                size = i;
            }
            Collections.sort(arrayList, b27.b);
            if (SystemClock.uptimeMillis() - this.P >= 300) {
                e(arrayList);
                return;
            }
            c1 c1Var = this.Q;
            c1Var.removeMessages(1);
            c1Var.sendMessageAtTime(c1Var.obtainMessage(1, arrayList), this.P + 300);
        }
    }

    public final void h(p37 p37Var) {
        if (p37Var != null) {
            if (!this.n.equals(p37Var)) {
                this.n = p37Var;
                if (this.O) {
                    x37 x37Var = this.f;
                    z17 z17Var = this.h;
                    x37Var.h(z17Var);
                    x37Var.a(p37Var, z17Var, 1);
                }
                f();
                return;
            }
            return;
        }
        ej6.j("selector must not be null");
    }

    public final void i(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return;
                    }
                    setTitle(2131689649);
                    this.L.setVisibility(8);
                    this.w.setVisibility(8);
                    this.K.setVisibility(8);
                    this.I.setVisibility(0);
                    this.J.setVisibility(0);
                    this.H.setVisibility(0);
                    this.x.setVisibility(0);
                    return;
                }
                setTitle(2131689641);
                this.L.setVisibility(8);
                this.w.setVisibility(8);
                this.K.setVisibility(0);
                this.I.setVisibility(8);
                this.J.setVisibility(8);
                this.H.setVisibility(4);
                this.x.setVisibility(0);
                return;
            }
            setTitle(2131689641);
            this.L.setVisibility(0);
            this.w.setVisibility(8);
            this.K.setVisibility(8);
            this.I.setVisibility(8);
            this.J.setVisibility(8);
            this.H.setVisibility(8);
            this.x.setVisibility(8);
            return;
        }
        setTitle(2131689641);
        this.L.setVisibility(8);
        this.w.setVisibility(0);
        this.K.setVisibility(0);
        this.I.setVisibility(8);
        this.J.setVisibility(8);
        this.H.setVisibility(8);
        this.x.setVisibility(8);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.O = true;
        this.f.a(this.n, this.h, 1);
        f();
        c1 c1Var = this.Q;
        c1Var.removeMessages(2);
        c1Var.removeMessages(3);
        c1Var.removeMessages(1);
        c1Var.sendMessageDelayed(c1Var.obtainMessage(2), 5000L);
    }

    @Override
    public final void onCreate(Bundle bundle) {
        String string;
        boolean z;
        super.onCreate(bundle);
        setContentView(2131492928);
        this.r = new ArrayList();
        this.M = new a27(getContext(), this.r);
        this.s = (TextView) findViewById(2131296548);
        this.w = (TextView) findViewById(2131296547);
        this.x = (RelativeLayout) findViewById(2131296551);
        this.y = (TextView) findViewById(2131296552);
        this.H = (TextView) findViewById(2131296549);
        this.I = (LinearLayout) findViewById(2131296541);
        this.J = (Button) findViewById(2131296540);
        this.K = (ProgressBar) findViewById(2131296546);
        Context context = getContext();
        Boolean bool = zkh.a;
        boolean z2 = false;
        if (bool == null) {
            if (!zkh.c(context)) {
                PackageManager packageManager = context.getPackageManager();
                Boolean bool2 = zkh.e;
                if (bool2 == null) {
                    bool2 = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
                    zkh.e = bool2;
                }
                if (!bool2.booleanValue() && !zkh.a(context) && !zkh.d(context)) {
                    z = true;
                    bool = Boolean.valueOf(z);
                    zkh.a = bool;
                }
            }
            z = false;
            bool = Boolean.valueOf(z);
            zkh.a = bool;
        }
        if (!bool.booleanValue()) {
            Boolean bool3 = zkh.c;
            if (bool3 == null) {
                SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
                if (Build.VERSION.SDK_INT >= 30 && sensorManager != null && sensorManager.getDefaultSensor(36) != null) {
                    z2 = true;
                }
                bool3 = Boolean.valueOf(z2);
                zkh.c = bool3;
            }
            if (!bool3.booleanValue()) {
                if (!zkh.c(context) && !zkh.b(context.getResources())) {
                    if (zkh.d(context)) {
                        string = context.getString(2131689646);
                    } else {
                        PackageManager packageManager2 = context.getPackageManager();
                        Boolean bool4 = zkh.e;
                        if (bool4 == null) {
                            bool4 = Boolean.valueOf(packageManager2.hasSystemFeature("android.hardware.type.watch"));
                            zkh.e = bool4;
                        }
                        if (bool4.booleanValue()) {
                            string = context.getString(2131689648);
                        } else if (zkh.a(context)) {
                            string = context.getString(2131689643);
                        } else {
                            string = context.getString(2131689647);
                        }
                    }
                } else {
                    string = context.getString(2131689645);
                }
                this.y.setText(string);
                this.H.setMovementMethod(LinkMovementMethod.getInstance());
                this.J.setOnClickListener(new cr6(this, (byte) 2));
                ListView listView = (ListView) findViewById(2131296539);
                this.L = listView;
                listView.setAdapter((ListAdapter) this.M);
                this.L.setOnItemClickListener(this.M);
                this.L.setEmptyView(findViewById(16908292));
                getWindow().setLayout(svh.a(getContext()), -2);
                getContext().registerReceiver(this.N, new IntentFilter("android.intent.action.SCREEN_OFF"));
            }
        }
        string = context.getString(2131689644);
        this.y.setText(string);
        this.H.setMovementMethod(LinkMovementMethod.getInstance());
        this.J.setOnClickListener(new cr6(this, (byte) 2));
        ListView listView2 = (ListView) findViewById(2131296539);
        this.L = listView2;
        listView2.setAdapter((ListAdapter) this.M);
        this.L.setOnItemClickListener(this.M);
        this.L.setEmptyView(findViewById(16908292));
        getWindow().setLayout(svh.a(getContext()), -2);
        getContext().registerReceiver(this.N, new IntentFilter("android.intent.action.SCREEN_OFF"));
    }

    @Override
    public final void onDetachedFromWindow() {
        this.O = false;
        this.f.h(this.h);
        c1 c1Var = this.Q;
        c1Var.removeMessages(1);
        c1Var.removeMessages(2);
        c1Var.removeMessages(3);
        super.onDetachedFromWindow();
    }

    @Override
    public final void setTitle(CharSequence charSequence) {
        this.s.setText(charSequence);
    }

    @Override
    public final void setTitle(int i) {
        this.s.setText(i);
    }
}
