package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class c82 extends k12 {
    public final k34 n;
    public final l99 r;
    public final byte s;
    public final jr w;
    public int x;

    public c82(int i, s12 s12Var, kqb kqbVar, Context context) {
        super(s12Var, kqbVar, context);
        this.s = i;
        k34 k34Var = new k34(context, kqbVar);
        this.n = k34Var;
        k34Var.setText(sc6.M0(2131747903, null));
        k34Var.setOnTouchListener(null);
        k34Var.setTextSize(16);
        addView(k34Var, que.c(-2.0f, -1));
        k34Var.a(2131624088, 150, 150);
        TLRPC.Chat T0 = this.b.T0();
        if (i == 1) {
            k34Var.setText(fd2.L(7, T0));
        } else if (i == 3) {
            k34Var.setText(fd2.L(18, T0));
        } else if (i == 4) {
            k34Var.setText(fd2.L(19, T0));
        } else {
            k34Var.setText(fd2.L(22, T0));
        }
        k34Var.c();
        l99 l99Var = new l99(context, kqbVar);
        this.r = l99Var;
        l99Var.setSectionsType(2);
        l99Var.setVerticalScrollBarEnabled(false);
        l99Var.setLayoutManager(new a66());
        l99Var.setClipToPadding(false);
        jr jrVar = new jr(this, (byte) 4);
        this.w = jrVar;
        l99Var.setAdapter(jrVar);
        l99Var.setPadding(0, 0, 0, gl.M(48.0f));
        l99Var.setOnScrollListener(new y(this, (byte) 23));
        addView(l99Var, que.c(-1.0f, -1));
    }

    @Override
    public final void C(int r3, int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c82.C(int, int):void");
    }

    @Override
    public int getCurrentItemTop() {
        l99 l99Var = this.r;
        if (l99Var.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        int i = 0;
        View childAt = l99Var.getChildAt(0);
        v89 v89Var = (v89) l99Var.H(childAt);
        int top = childAt.getTop() - gl.M(8.0f);
        if (top > 0 && v89Var != null && v89Var.b() == 0) {
            i = top;
        }
        if (top < 0 || v89Var == null || v89Var.b() != 0) {
            top = i;
        }
        k34 k34Var = this.n;
        k34Var.setTranslationY(((((getMeasuredHeight() - top) - gl.M(50.0f)) - k34Var.getMeasuredHeight()) / 2) + top);
        return gl.M(12.0f) + top;
    }

    @Override
    public int getFirstOffset() {
        return gl.M(4.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return this.r.getPaddingTop();
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.b.b.invalidate();
    }
}
