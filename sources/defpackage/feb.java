package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class feb extends yx0 implements kr7 {
    public final int h1;
    public ArrayList i1;
    public final TLRPC.InputPeer j1;
    public final ub9 k1;
    public final eeb l1;
    public final TextView m1;

    public feb(Context context, final int i, boolean z, TLRPC.InputPeer inputPeer, final vhc vhcVar, final atb atbVar) {
        super(1, atbVar, context, false);
        int i2;
        G();
        fg7.s1(i).O1().T();
        this.h1 = i;
        this.i1 = fg7.s1(i).O1().T;
        this.j1 = inputPeer;
        this.b = new ceb(this, context, atbVar);
        ub9 ub9Var = new ub9(context, atbVar);
        this.k1 = ub9Var;
        int i3 = this.s0;
        ub9Var.setPadding(i3, 0, i3, 0);
        eeb eebVar = new eeb(this);
        this.l1 = eebVar;
        ub9Var.setAdapter(eebVar);
        ub9Var.setLayoutManager(new a86());
        this.b.addView(ub9Var, vxe.e(-1, -1, 119));
        ub9Var.setOnItemClickListener(new ib9() {
            @Override
            public final void c(int i4, View view) {
                if (i4 <= 1) {
                    return;
                }
                feb febVar = feb.this;
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) febVar.i1.get(i4 - 2);
                int i5 = (inputPeer2.channel_id > 0L ? 1 : (inputPeer2.channel_id == 0L ? 0 : -1));
                vhc vhcVar2 = vhcVar;
                if (i5 == 0 && inputPeer2.chat_id == 0) {
                    vhcVar2.a(inputPeer2);
                    febVar.dismiss();
                    return;
                }
                Context context2 = febVar.getContext();
                atb atbVar2 = atbVar;
                hd hdVar = new hd(3, atbVar2, context2);
                hdVar.q(200L);
                fg7.s1(i).O1().j(bh3.m(inputPeer2), new mq7(hdVar, vhcVar2, inputPeer2, (byte) 13), true, atbVar2);
                febVar.dismiss();
            }
        });
        ub9Var.setOnScrollListener(new deb(this));
        TextView textView = new TextView(getContext());
        this.m1 = textView;
        cub.X(textView, etb.G6, atbVar);
        textView.setTextSize(1, 20.0f);
        textView.setPadding(gl.M(22.0f) + this.s0, gl.M(2.0f), gl.M(22.0f) + this.s0, gl.M(14.0f));
        cub.h(etb.h5, atbVar, textView);
        textView.setTypeface(gl.o());
        if (z) {
            i2 = 2131744161;
        } else {
            i2 = 2131744162;
        }
        textView.setText(ue6.M0(i2, null));
        this.b.addView(textView, vxe.c(-2.0f, -1));
    }

    @Override
    public final boolean A() {
        if (y0() > ((int) (gl.q.y * 0.5f))) {
            return true;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.d3) {
            this.i1 = fg7.s1(this.h1).O1().T;
            this.l1.f();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        or7.f(this.h1).b(this, or7.d3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        or7.f(this.h1).n(this, or7.d3);
    }

    public final float y0() {
        int S;
        float measuredHeight = this.b.getMeasuredHeight();
        int i = 0;
        while (true) {
            ub9 ub9Var = this.k1;
            if (i < ub9Var.getChildCount()) {
                View childAt = ub9Var.getChildAt(i);
                if (childAt != null && (S = RecyclerView.S(childAt)) != -1 && S > 0) {
                    measuredHeight = Math.min(gl.S1(measuredHeight, childAt.getY(), childAt.getAlpha()), measuredHeight);
                }
                i++;
            } else {
                return measuredHeight;
            }
        }
    }
}
