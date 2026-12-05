package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class ha8 extends FrameLayout implements evb {
    public final TextView a;
    public asb b;
    public final cm c;
    public final ia8 d;

    public ha8(ia8 ia8Var, Context context) {
        super(context);
        int i;
        int i2;
        this.d = ia8Var;
        int i3 = lvb.d6;
        pa8 pa8Var = ia8Var.q0;
        jwb.h(i3, pa8Var.getResourceProvider(), this);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        jwb.X(textView, lvb.G6, pa8Var.getResourceProvider());
        boolean z = ia8Var.n0;
        boolean z2 = pa8Var.a;
        if (z) {
            if (z2) {
                i2 = 2131752270;
            } else {
                i2 = 2131743326;
            }
            textView.setText(ag6.M0(i2, null));
        } else {
            if (z2) {
                i = 2131752283;
            } else {
                i = 2131743329;
            }
            textView.setText(ag6.M0(i, null));
        }
        addView(textView, j0f.d(-1, -2.0f, 23, 20.0f, 0.0f, 20.0f, 0.0f));
        this.c = new cm(pl.M(24.0f), 13, this, false);
    }

    public final int a() {
        int i;
        bh7 bh7Var;
        ah7 d;
        int i2;
        hvb hvbVar;
        hvb hvbVar2;
        hvb hvbVar3;
        hvb hvbVar4;
        ia8 ia8Var = this.d;
        pa8 pa8Var = ia8Var.q0;
        int i3 = ia8Var.h;
        if (i3 < 0) {
            int i4 = lvb.s8;
            if (pl.B(pa8Var.getThemedColor(i4)) > 0.8f) {
                int i5 = lvb.n6;
                hvbVar4 = ((e) pa8Var).resourceProvider;
                return lvb.v0(i5, hvbVar4);
            } else if (pl.B(pa8Var.getThemedColor(i4)) < 0.2f) {
                int i6 = lvb.A8;
                hvbVar3 = ((e) pa8Var).resourceProvider;
                return lvb.p1(0.5f, lvb.v0(i6, hvbVar3));
            } else {
                int i7 = lvb.d6;
                hvbVar = ((e) pa8Var).resourceProvider;
                int v0 = lvb.v0(i7, hvbVar);
                hvbVar2 = ((e) pa8Var).resourceProvider;
                return lvb.v(v0, lvb.p1(0.7f, pa8.z0(lvb.v0(i4, hvbVar2))));
            }
        } else if (i3 < 7) {
            return pa8Var.getThemedColor(lvb.r8[i3]);
        } else {
            if (ia8Var.n0) {
                i2 = ((e) pa8Var).currentAccount;
                bh7Var = kh7.s1(i2).H3;
            } else {
                i = ((e) pa8Var).currentAccount;
                bh7Var = kh7.s1(i).I3;
            }
            if (bh7Var != null && (d = bh7Var.d(ia8Var.h)) != null) {
                return d.f();
            }
            return pa8Var.getThemedColor(lvb.r8[0]);
        }
    }

    public final void b(boolean z) {
        int i;
        ia8 ia8Var = this.d;
        long j = ia8Var.n;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        cm cmVar = this.c;
        if (i2 != 0) {
            cmVar.j(j, z);
            this.b = null;
            return;
        }
        cmVar.g(null, z);
        if (this.b == null) {
            if (ia8Var.q0.a) {
                i = 2131752269;
            } else {
                i = 2131743325;
            }
            this.b = new asb(ag6.M0(i, null), 16.0f, null);
        }
    }

    public final void c() {
        int width;
        int width2;
        boolean z = ag6.a0;
        cm cmVar = this.c;
        if (z) {
            width = pl.M(21.0f);
        } else {
            width = (getWidth() - cmVar.s) - pl.M(21.0f);
        }
        int height = getHeight();
        int i = cmVar.s;
        int i2 = cmVar.s;
        int i3 = (height - i) / 2;
        if (ag6.a0) {
            width2 = pl.M(21.0f) + i2;
        } else {
            width2 = getWidth() - pl.M(21.0f);
        }
        cmVar.setBounds(width, i3, width2, (getHeight() + i2) / 2);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        c();
        Integer valueOf = Integer.valueOf(a());
        cm cmVar = this.c;
        cmVar.k(valueOf);
        asb asbVar = this.b;
        if (asbVar != null) {
            asbVar.c((getMeasuredWidth() - this.b.j()) - pl.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, this.d.q0.getThemedColor(lvb.q6), canvas);
        } else {
            cmVar.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(50.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        pa8 pa8Var = this.d.q0;
        setBackgroundColor(pa8Var.getThemedColor(lvb.d6));
        this.a.setTextColor(pa8Var.getThemedColor(lvb.G6));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
