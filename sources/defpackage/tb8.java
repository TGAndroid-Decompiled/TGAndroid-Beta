package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class tb8 extends FrameLayout implements fwb {
    public final TextView a;
    public dtb b;
    public final om c;
    public final ub8 d;

    public tb8(ub8 ub8Var, Context context) {
        super(context);
        int i;
        int i2;
        this.d = ub8Var;
        int i3 = nwb.d6;
        bc8 bc8Var = ub8Var.q0;
        lxb.h(i3, bc8Var.getResourceProvider(), this);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        lxb.X(textView, nwb.G6, bc8Var.getResourceProvider());
        boolean z = ub8Var.n0;
        boolean z2 = bc8Var.a;
        if (z) {
            if (z2) {
                i2 = 2131752271;
            } else {
                i2 = 2131743318;
            }
            textView.setText(kh6.M0(i2, null));
        } else {
            if (z2) {
                i = 2131752284;
            } else {
                i = 2131743321;
            }
            textView.setText(kh6.M0(i, null));
        }
        addView(textView, k1f.d(-1, -2.0f, 23, 20.0f, 0.0f, 20.0f, 0.0f));
        this.c = new om(bm.M(24.0f), 13, this, false);
    }

    public final int a() {
        int i;
        oi7 oi7Var;
        ni7 d;
        int i2;
        iwb iwbVar;
        iwb iwbVar2;
        iwb iwbVar3;
        iwb iwbVar4;
        ub8 ub8Var = this.d;
        bc8 bc8Var = ub8Var.q0;
        int i3 = ub8Var.h;
        if (i3 < 0) {
            int i4 = nwb.s8;
            if (bm.B(bc8Var.getThemedColor(i4)) > 0.8f) {
                int i5 = nwb.n6;
                iwbVar4 = ((e) bc8Var).resourceProvider;
                return nwb.w0(i5, iwbVar4);
            } else if (bm.B(bc8Var.getThemedColor(i4)) < 0.2f) {
                int i6 = nwb.A8;
                iwbVar3 = ((e) bc8Var).resourceProvider;
                return nwb.r1(0.5f, nwb.w0(i6, iwbVar3));
            } else {
                int i7 = nwb.d6;
                iwbVar = ((e) bc8Var).resourceProvider;
                int w0 = nwb.w0(i7, iwbVar);
                iwbVar2 = ((e) bc8Var).resourceProvider;
                return nwb.v(w0, nwb.r1(0.7f, bc8.z0(nwb.w0(i4, iwbVar2))));
            }
        } else if (i3 < 7) {
            return bc8Var.getThemedColor(nwb.r8[i3]);
        } else {
            if (ub8Var.n0) {
                i2 = ((e) bc8Var).currentAccount;
                oi7Var = xi7.s1(i2).H3;
            } else {
                i = ((e) bc8Var).currentAccount;
                oi7Var = xi7.s1(i).I3;
            }
            if (oi7Var != null && (d = oi7Var.d(ub8Var.h)) != null) {
                return d.f();
            }
            return bc8Var.getThemedColor(nwb.r8[0]);
        }
    }

    public final void b(boolean z) {
        int i;
        ub8 ub8Var = this.d;
        long j = ub8Var.n;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        om omVar = this.c;
        if (i2 != 0) {
            omVar.j(j, z);
            this.b = null;
            return;
        }
        omVar.g(null, z);
        if (this.b == null) {
            if (ub8Var.q0.a) {
                i = 2131752270;
            } else {
                i = 2131743317;
            }
            this.b = new dtb(kh6.M0(i, null), 16.0f, null);
        }
    }

    public final void c() {
        int width;
        int width2;
        boolean z = kh6.a0;
        om omVar = this.c;
        if (z) {
            width = bm.M(21.0f);
        } else {
            width = (getWidth() - omVar.s) - bm.M(21.0f);
        }
        int height = getHeight();
        int i = omVar.s;
        int i2 = omVar.s;
        int i3 = (height - i) / 2;
        if (kh6.a0) {
            width2 = bm.M(21.0f) + i2;
        } else {
            width2 = getWidth() - bm.M(21.0f);
        }
        omVar.setBounds(width, i3, width2, (getHeight() + i2) / 2);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        c();
        Integer valueOf = Integer.valueOf(a());
        om omVar = this.c;
        omVar.k(valueOf);
        dtb dtbVar = this.b;
        if (dtbVar != null) {
            dtbVar.c((getMeasuredWidth() - this.b.j()) - bm.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, this.d.q0.getThemedColor(nwb.q6), canvas);
        } else {
            omVar.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        bc8 bc8Var = this.d.q0;
        setBackgroundColor(bc8Var.getThemedColor(nwb.d6));
        this.a.setTextColor(bc8Var.getThemedColor(nwb.G6));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
