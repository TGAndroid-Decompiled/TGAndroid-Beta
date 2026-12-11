package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class kb8 extends FrameLayout implements bwb {
    public final TextView a;
    public ysb b;
    public final nm c;
    public final lb8 d;

    public kb8(lb8 lb8Var, Context context) {
        super(context);
        int i;
        int i2;
        this.d = lb8Var;
        int i3 = jwb.d6;
        sb8 sb8Var = lb8Var.q0;
        hxb.h(i3, sb8Var.getResourceProvider(), this);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        hxb.X(textView, jwb.G6, sb8Var.getResourceProvider());
        boolean z = lb8Var.n0;
        boolean z2 = sb8Var.a;
        if (z) {
            if (z2) {
                i2 = 2131752272;
            } else {
                i2 = 2131743304;
            }
            textView.setText(jh6.M0(i2, null));
        } else {
            if (z2) {
                i = 2131752285;
            } else {
                i = 2131743307;
            }
            textView.setText(jh6.M0(i, null));
        }
        addView(textView, b1f.d(-1, -2.0f, 23, 20.0f, 0.0f, 20.0f, 0.0f));
        this.c = new nm(am.M(24.0f), 13, this, false);
    }

    public final int a() {
        int i;
        bi7 bi7Var;
        ai7 d;
        int i2;
        ewb ewbVar;
        ewb ewbVar2;
        ewb ewbVar3;
        ewb ewbVar4;
        lb8 lb8Var = this.d;
        sb8 sb8Var = lb8Var.q0;
        int i3 = lb8Var.h;
        if (i3 < 0) {
            int i4 = jwb.s8;
            if (am.B(sb8Var.getThemedColor(i4)) > 0.8f) {
                int i5 = jwb.n6;
                ewbVar4 = ((e) sb8Var).resourceProvider;
                return jwb.w0(i5, ewbVar4);
            } else if (am.B(sb8Var.getThemedColor(i4)) < 0.2f) {
                int i6 = jwb.A8;
                ewbVar3 = ((e) sb8Var).resourceProvider;
                return jwb.r1(0.5f, jwb.w0(i6, ewbVar3));
            } else {
                int i7 = jwb.d6;
                ewbVar = ((e) sb8Var).resourceProvider;
                int w0 = jwb.w0(i7, ewbVar);
                ewbVar2 = ((e) sb8Var).resourceProvider;
                return jwb.v(w0, jwb.r1(0.7f, sb8.A0(jwb.w0(i4, ewbVar2))));
            }
        } else if (i3 < 7) {
            return sb8Var.getThemedColor(jwb.r8[i3]);
        } else {
            if (lb8Var.n0) {
                i2 = ((e) sb8Var).currentAccount;
                bi7Var = li7.s1(i2).H3;
            } else {
                i = ((e) sb8Var).currentAccount;
                bi7Var = li7.s1(i).I3;
            }
            if (bi7Var != null && (d = bi7Var.d(lb8Var.h)) != null) {
                return d.f();
            }
            return sb8Var.getThemedColor(jwb.r8[0]);
        }
    }

    public final void b(boolean z) {
        int i;
        lb8 lb8Var = this.d;
        long j = lb8Var.n;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        nm nmVar = this.c;
        if (i2 != 0) {
            nmVar.j(j, z);
            this.b = null;
            return;
        }
        nmVar.g(null, z);
        if (this.b == null) {
            if (lb8Var.q0.a) {
                i = 2131752271;
            } else {
                i = 2131743303;
            }
            this.b = new ysb(jh6.M0(i, null), 16.0f, null);
        }
    }

    public final void c() {
        int width;
        int width2;
        boolean z = jh6.a0;
        nm nmVar = this.c;
        if (z) {
            width = am.M(21.0f);
        } else {
            width = (getWidth() - nmVar.s) - am.M(21.0f);
        }
        int height = getHeight();
        int i = nmVar.s;
        int i2 = nmVar.s;
        int i3 = (height - i) / 2;
        if (jh6.a0) {
            width2 = am.M(21.0f) + i2;
        } else {
            width2 = getWidth() - am.M(21.0f);
        }
        nmVar.setBounds(width, i3, width2, (getHeight() + i2) / 2);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        c();
        Integer valueOf = Integer.valueOf(a());
        nm nmVar = this.c;
        nmVar.k(valueOf);
        ysb ysbVar = this.b;
        if (ysbVar != null) {
            ysbVar.c((getMeasuredWidth() - this.b.j()) - am.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, this.d.q0.getThemedColor(jwb.q6), canvas);
        } else {
            nmVar.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(50.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        sb8 sb8Var = this.d.q0;
        setBackgroundColor(sb8Var.getThemedColor(jwb.d6));
        this.a.setTextColor(sb8Var.getThemedColor(jwb.G6));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
