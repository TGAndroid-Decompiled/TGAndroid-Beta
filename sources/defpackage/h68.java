package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class h68 extends FrameLayout implements tqb {
    public final TextView a;
    public qnb b;
    public final um c;
    public final i68 d;

    public h68(i68 i68Var, Context context) {
        super(context);
        int i;
        int i2;
        this.d = i68Var;
        int i3 = brb.d6;
        p68 p68Var = i68Var.q0;
        asb.h(i3, p68Var.getResourceProvider(), this);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        asb.X(textView, brb.G6, p68Var.getResourceProvider());
        boolean z = i68Var.n0;
        boolean z2 = p68Var.a;
        if (z) {
            if (z2) {
                i2 = 2131752246;
            } else {
                i2 = 2131743353;
            }
            textView.setText(nd6.M0(i2, null));
        } else {
            if (z2) {
                i = 2131752259;
            } else {
                i = 2131743356;
            }
            textView.setText(nd6.M0(i, null));
        }
        addView(textView, dve.d(-1, -2.0f, 23, 20.0f, 0.0f, 20.0f, 0.0f));
        this.c = new um(hm.L(24.0f), 13, this, false);
    }

    public final int a() {
        int i;
        pe7 pe7Var;
        oe7 d;
        int i2;
        wqb wqbVar;
        wqb wqbVar2;
        wqb wqbVar3;
        wqb wqbVar4;
        i68 i68Var = this.d;
        p68 p68Var = i68Var.q0;
        int i3 = i68Var.h;
        if (i3 < 0) {
            int i4 = brb.s8;
            if (hm.B(p68Var.getThemedColor(i4)) > 0.8f) {
                int i5 = brb.n6;
                wqbVar4 = ((e) p68Var).resourceProvider;
                return brb.v0(i5, wqbVar4);
            } else if (hm.B(p68Var.getThemedColor(i4)) < 0.2f) {
                int i6 = brb.A8;
                wqbVar3 = ((e) p68Var).resourceProvider;
                return brb.p1(0.5f, brb.v0(i6, wqbVar3));
            } else {
                int i7 = brb.d6;
                wqbVar = ((e) p68Var).resourceProvider;
                int v0 = brb.v0(i7, wqbVar);
                wqbVar2 = ((e) p68Var).resourceProvider;
                return brb.v(v0, brb.p1(0.7f, p68.z0(brb.v0(i4, wqbVar2))));
            }
        } else if (i3 < 7) {
            return p68Var.getThemedColor(brb.r8[i3]);
        } else {
            if (i68Var.n0) {
                i2 = ((e) p68Var).currentAccount;
                pe7Var = ye7.t1(i2).F3;
            } else {
                i = ((e) p68Var).currentAccount;
                pe7Var = ye7.t1(i).G3;
            }
            if (pe7Var != null && (d = pe7Var.d(i68Var.h)) != null) {
                return d.f();
            }
            return p68Var.getThemedColor(brb.r8[0]);
        }
    }

    public final void b(boolean z) {
        int i;
        i68 i68Var = this.d;
        long j = i68Var.n;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        um umVar = this.c;
        if (i2 != 0) {
            umVar.j(j, z);
            this.b = null;
            return;
        }
        umVar.g(null, z);
        if (this.b == null) {
            if (i68Var.q0.a) {
                i = 2131752245;
            } else {
                i = 2131743352;
            }
            this.b = new qnb(nd6.M0(i, null), 16.0f, null);
        }
    }

    public final void c() {
        int width;
        int width2;
        boolean z = nd6.a0;
        um umVar = this.c;
        if (z) {
            width = hm.L(21.0f);
        } else {
            width = (getWidth() - umVar.s) - hm.L(21.0f);
        }
        int height = getHeight();
        int i = umVar.s;
        int i2 = umVar.s;
        int i3 = (height - i) / 2;
        if (nd6.a0) {
            width2 = hm.L(21.0f) + i2;
        } else {
            width2 = getWidth() - hm.L(21.0f);
        }
        umVar.setBounds(width, i3, width2, (getHeight() + i2) / 2);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        c();
        Integer valueOf = Integer.valueOf(a());
        um umVar = this.c;
        umVar.k(valueOf);
        qnb qnbVar = this.b;
        if (qnbVar != null) {
            qnbVar.c((getMeasuredWidth() - this.b.j()) - hm.L(19.0f), getMeasuredHeight() / 2.0f, 1.0f, this.d.q0.getThemedColor(brb.q6), canvas);
        } else {
            umVar.draw(canvas);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(50.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        p68 p68Var = this.d.q0;
        setBackgroundColor(p68Var.getThemedColor(brb.d6));
        this.a.setTextColor(p68Var.getThemedColor(brb.G6));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
