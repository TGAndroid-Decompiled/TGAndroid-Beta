package defpackage;

import android.content.Context;
import android.database.Observable;
import android.os.Trace;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.List;
public abstract class ie9 {
    public final je9 a = new Observable();
    public boolean b = false;

    public void B(ke9 ke9Var) {
        this.a.registerObserver(ke9Var);
    }

    public final void C(boolean z) {
        if (!this.a.a()) {
            this.b = z;
        } else {
            fpb.c("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        }
    }

    public final ef9 a(ViewGroup viewGroup, int i) {
        try {
            int i2 = f9c.a;
            Trace.beginSection("RV CreateView");
            ef9 x = x(viewGroup, i);
            if (x.a.getParent() == null) {
                x.f = i;
                Trace.endSection();
                return x;
            }
            throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
        } catch (Throwable th) {
            int i3 = f9c.a;
            Trace.endSection();
            throw th;
        }
    }

    public int b() {
        return 14;
    }

    public long c(int i) {
        return -1L;
    }

    public int d(int i) {
        return 0;
    }

    public int e() {
        return b();
    }

    public void f() {
        this.a.b();
    }

    public void g(int i) {
        this.a.d(i, 1, null);
    }

    public final void h(int i, Object obj) {
        this.a.d(i, 1, obj);
    }

    public void i(int i) {
        this.a.e(i, 1);
    }

    public void j(int i, int i2) {
        this.a.c(i, i2);
    }

    public void m(int i, int i2) {
        this.a.d(i, i2, null);
    }

    public void n(int i, int i2, Object obj) {
        this.a.d(i, i2, obj);
    }

    public void p(int i, int i2) {
        this.a.e(i, i2);
    }

    public void q(int i, int i2) {
        this.a.f(i, i2);
    }

    public void r(int i) {
        this.a.f(i, 1);
    }

    public void u(ef9 ef9Var, int i, List list) {
        t(ef9Var, i);
    }

    public ef9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        ?? linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setPadding(ul.M(16.0f), ul.M(8.0f), ul.M(16.0f), ul.M(8.0f));
        zb zbVar = new zb(context, (byte) 13);
        linearLayout.b = zbVar;
        yt7.i(zbVar);
        zbVar.setTextSize(1, 16.0f);
        int i2 = svb.G6;
        qwb.X(zbVar, i2, null);
        zbVar.setTag(Integer.valueOf(i2));
        zbVar.setMaxLines(2);
        zbVar.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(zbVar, n0f.q(-1, -2, 1.0f, 16, 0, 0, ul.M(8.0f), 0));
        TextView textView = new TextView(context);
        linearLayout.a = textView;
        textView.setTextSize(1, 14.0f);
        int i3 = svb.y6;
        qwb.X(textView, i3, null);
        textView.setTag(Integer.valueOf(i3));
        linearLayout.addView(textView, n0f.p(-2, -2, 0.0f, 16));
        linearLayout.setLayoutParams(new qe9(-1, -2));
        return new ef9(linearLayout);
    }

    public void A(ef9 ef9Var) {
    }

    public void y(ef9 ef9Var) {
    }

    public void z(ef9 ef9Var) {
    }

    public void t(ef9 ef9Var, int i) {
    }
}
