package defpackage;

import android.content.Context;
import android.database.Observable;
import android.os.Trace;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.List;
public abstract class aa9 {
    public final ba9 a = new Observable();
    public boolean b = false;

    public void B(ca9 ca9Var) {
        this.a.registerObserver(ca9Var);
    }

    public final void C(boolean z) {
        if (!this.a.a()) {
            this.b = z;
        } else {
            okb.g("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        }
    }

    public final xa9 a(ViewGroup viewGroup, int i) {
        try {
            int i2 = o4c.a;
            Trace.beginSection("RV CreateView");
            xa9 x = x(viewGroup, i);
            if (x.a.getParent() == null) {
                x.f = i;
                Trace.endSection();
                return x;
            }
            throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
        } catch (Throwable th) {
            int i3 = o4c.a;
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

    public void l(int i, int i2) {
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

    public void s(int i) {
        this.a.f(i, 1);
    }

    public void w(xa9 xa9Var, int i, List list) {
        t(xa9Var, i);
    }

    public xa9 x(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        ?? linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setPadding(hm.L(16.0f), hm.L(8.0f), hm.L(16.0f), hm.L(8.0f));
        xb xbVar = new xb(context, (byte) 13);
        linearLayout.b = xbVar;
        op7.i(xbVar);
        xbVar.setTextSize(1, 16.0f);
        int i2 = brb.G6;
        asb.X(xbVar, i2, null);
        xbVar.setTag(Integer.valueOf(i2));
        xbVar.setMaxLines(2);
        xbVar.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(xbVar, dve.q(-1, -2, 1.0f, 16, 0, 0, hm.L(8.0f), 0));
        TextView textView = new TextView(context);
        linearLayout.a = textView;
        textView.setTextSize(1, 14.0f);
        int i3 = brb.y6;
        asb.X(textView, i3, null);
        textView.setTag(Integer.valueOf(i3));
        linearLayout.addView(textView, dve.p(-2, -2, 0.0f, 16));
        linearLayout.setLayoutParams(new ja9(-1, -2));
        return new xa9(linearLayout);
    }

    public void A(xa9 xa9Var) {
    }

    public void y(xa9 xa9Var) {
    }

    public void z(xa9 xa9Var) {
    }

    public void t(xa9 xa9Var, int i) {
    }
}
