package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class t92 extends t22 {
    public final n54 J;
    public final hf9 K;
    public final byte L;
    public final is M;
    public int N;

    public t92(int i, f32 f32Var, iwb iwbVar, Context context) {
        super(f32Var, iwbVar, context);
        this.L = i;
        n54 n54Var = new n54(context, iwbVar);
        this.J = n54Var;
        n54Var.setText(kh6.M0(2131747850, null));
        n54Var.setOnTouchListener(null);
        n54Var.setTextSize(16);
        addView(n54Var, k1f.c(-2.0f, -1));
        n54Var.a(2131624089, 150, 150);
        TLRPC.Chat h0 = this.d.h0();
        if (i == 1) {
            n54Var.setText(we2.L(7, h0));
        } else if (i == 3) {
            n54Var.setText(we2.L(18, h0));
        } else if (i == 4) {
            n54Var.setText(we2.L(19, h0));
        } else {
            n54Var.setText(we2.L(22, h0));
        }
        n54Var.c();
        hf9 hf9Var = new hf9(context, iwbVar);
        this.K = hf9Var;
        hf9Var.setSectionsType(2);
        hf9Var.setVerticalScrollBarEnabled(false);
        hf9Var.setLayoutManager(new ra6());
        hf9Var.setClipToPadding(false);
        is isVar = new is(this, (byte) 4);
        this.M = isVar;
        hf9Var.setAdapter(isVar);
        hf9Var.setPadding(0, 0, 0, bm.M(48.0f));
        hf9Var.setOnScrollListener(new y(this, (byte) 24));
        addView(hf9Var, k1f.c(-1.0f, -1));
        a(hf9Var);
    }

    @Override
    public final void N(int i, int i2) {
        int i3;
        f32 f32Var = this.d;
        int i4 = 0;
        int max = Math.max(0, i2 - f32Var.N0());
        if (this.N != max) {
            this.N = max;
            this.M.f();
        }
        if (f32Var.l()) {
            i3 = (int) (i2 / 3.5f);
        } else {
            i3 = (i2 / 5) << 1;
        }
        int M = i3 - bm.M(52.0f);
        if (M >= 0) {
            i4 = M;
        }
        hf9 hf9Var = this.K;
        if (hf9Var.getPaddingTop() != i4) {
            hf9Var.setPadding(bm.M(6.0f), i4, bm.M(6.0f), bm.M(48.0f));
        }
    }

    @Override
    public int getCurrentItemTop() {
        hf9 hf9Var = this.K;
        if (hf9Var.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        int i = 0;
        View childAt = hf9Var.getChildAt(0);
        re9 re9Var = (re9) hf9Var.H(childAt);
        int top = childAt.getTop() - bm.M(8.0f);
        if (top > 0 && re9Var != null && re9Var.b() == 0) {
            i = top;
        }
        if (top < 0 || re9Var == null || re9Var.b() != 0) {
            top = i;
        }
        n54 n54Var = this.J;
        n54Var.setTranslationY(((((getMeasuredHeight() - top) - bm.M(50.0f)) - n54Var.getMeasuredHeight()) / 2) + top);
        return bm.M(12.0f) + top;
    }

    @Override
    public int getFirstOffset() {
        return bm.M(4.0f) + getListTopPadding();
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
