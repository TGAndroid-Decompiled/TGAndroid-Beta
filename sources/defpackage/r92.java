package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class r92 extends p22 {
    public final l54 J;
    public final ye9 K;
    public final byte L;
    public final is M;
    public int N;

    public r92(int i, b32 b32Var, ewb ewbVar, Context context) {
        super(b32Var, ewbVar, context);
        this.L = i;
        l54 l54Var = new l54(context, ewbVar);
        this.J = l54Var;
        l54Var.setText(jh6.M0(2131747842, null));
        l54Var.setOnTouchListener(null);
        l54Var.setTextSize(16);
        addView(l54Var, b1f.c(-2.0f, -1));
        l54Var.a(2131624089, 150, 150);
        TLRPC.Chat h0 = this.d.h0();
        if (i == 1) {
            l54Var.setText(ve2.L(7, h0));
        } else if (i == 3) {
            l54Var.setText(ve2.L(18, h0));
        } else if (i == 4) {
            l54Var.setText(ve2.L(19, h0));
        } else {
            l54Var.setText(ve2.L(22, h0));
        }
        l54Var.c();
        ye9 ye9Var = new ye9(context, ewbVar);
        this.K = ye9Var;
        ye9Var.setSectionsType(2);
        ye9Var.setVerticalScrollBarEnabled(false);
        ye9Var.setLayoutManager(new pa6());
        ye9Var.setClipToPadding(false);
        is isVar = new is(this, (byte) 4);
        this.M = isVar;
        ye9Var.setAdapter(isVar);
        ye9Var.setPadding(0, 0, 0, am.M(48.0f));
        ye9Var.setOnScrollListener(new y(this, (byte) 24));
        addView(ye9Var, b1f.c(-1.0f, -1));
        a(ye9Var);
    }

    @Override
    public final void N(int i, int i2) {
        int i3;
        b32 b32Var = this.d;
        int i4 = 0;
        int max = Math.max(0, i2 - b32Var.N0());
        if (this.N != max) {
            this.N = max;
            this.M.f();
        }
        if (b32Var.l()) {
            i3 = (int) (i2 / 3.5f);
        } else {
            i3 = (i2 / 5) << 1;
        }
        int M = i3 - am.M(52.0f);
        if (M >= 0) {
            i4 = M;
        }
        ye9 ye9Var = this.K;
        if (ye9Var.getPaddingTop() != i4) {
            ye9Var.setPadding(am.M(6.0f), i4, am.M(6.0f), am.M(48.0f));
        }
    }

    @Override
    public int getCurrentItemTop() {
        ye9 ye9Var = this.K;
        if (ye9Var.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        int i = 0;
        View childAt = ye9Var.getChildAt(0);
        ie9 ie9Var = (ie9) ye9Var.H(childAt);
        int top = childAt.getTop() - am.M(8.0f);
        if (top > 0 && ie9Var != null && ie9Var.b() == 0) {
            i = top;
        }
        if (top < 0 || ie9Var == null || ie9Var.b() != 0) {
            top = i;
        }
        l54 l54Var = this.J;
        l54Var.setTranslationY(((((getMeasuredHeight() - top) - am.M(50.0f)) - l54Var.getMeasuredHeight()) / 2) + top);
        return am.M(12.0f) + top;
    }

    @Override
    public int getFirstOffset() {
        return am.M(4.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return this.K.getPaddingTop();
    }

    @Override
    public final void j(ArrayList arrayList) {
        arrayList.add(this.J);
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }
}
