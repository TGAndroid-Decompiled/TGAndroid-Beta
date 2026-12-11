package defpackage;

import android.content.Context;
import android.database.Observable;
import android.os.Trace;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.List;
public abstract class df9 {
    public final ef9 a = new Observable();
    public boolean b = false;

    public void B(ff9 ff9Var) {
        this.a.registerObserver(ff9Var);
    }

    public final void C(boolean z) {
        if (!this.a.a()) {
            this.b = z;
        } else {
            xpb.d("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        }
    }

    public final zf9 a(ViewGroup viewGroup, int i) {
        try {
            int i2 = t9c.a;
            Trace.beginSection("RV CreateView");
            zf9 x = x(viewGroup, i);
            if (x.a.getParent() == null) {
                x.f = i;
                Trace.endSection();
                return x;
            }
            throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
        } catch (Throwable th) {
            int i3 = t9c.a;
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

    public void u(zf9 zf9Var, int i, List list) {
        t(zf9Var, i);
    }

    public zf9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        ?? linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setPadding(am.M(16.0f), am.M(8.0f), am.M(16.0f), am.M(8.0f));
        zb zbVar = new zb(context, (byte) 13);
        linearLayout.b = zbVar;
        ru7.i(zbVar);
        zbVar.setTextSize(1, 16.0f);
        int i2 = jwb.G6;
        hxb.X(zbVar, i2, null);
        zbVar.setTag(Integer.valueOf(i2));
        zbVar.setMaxLines(2);
        zbVar.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(zbVar, b1f.q(-1, -2, 1.0f, 16, 0, 0, am.M(8.0f), 0));
        TextView textView = new TextView(context);
        linearLayout.a = textView;
        textView.setTextSize(1, 14.0f);
        int i3 = jwb.y6;
        hxb.X(textView, i3, null);
        textView.setTag(Integer.valueOf(i3));
        linearLayout.addView(textView, b1f.p(-2, -2, 0.0f, 16));
        linearLayout.setLayoutParams(new lf9(-1, -2));
        return new zf9(linearLayout);
    }

    public void A(zf9 zf9Var) {
    }

    public void y(zf9 zf9Var) {
    }

    public void z(zf9 zf9Var) {
    }

    public void t(zf9 zf9Var, int i) {
    }
}
