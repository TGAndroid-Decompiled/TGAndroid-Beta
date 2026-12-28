package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;
public final class e7f extends d01 {
    public final d7f R1;
    public o4f S1;
    public final mta T1;
    public final i65 U1;
    public boolean V1;

    public e7f(d7f d7fVar) {
        super(1, 0, d7fVar.f, (Context) d7fVar.a, false);
        this.R1 = d7fVar;
        this.t1 = 0.3f;
        q0(aje.U6);
        nm.F2(this.n1);
        this.u1 = false;
        di0 di0Var = new di0(this.Y0, new uce(this, (byte) 18));
        kf9 kf9Var = this.m1;
        int i = this.v0;
        kf9Var.setPadding(i, 0, i, nm.n);
        this.m1.setClipToPadding(false);
        this.m1.z1();
        this.m1.setOnScrollListener(new hsa(this, (byte) 18));
        this.m1.addOnLayoutChangeListener(new em1(this, (byte) 13));
        this.m1.setOnItemClickListener(new k0(this, d7fVar, (byte) 24));
        mta mtaVar = new mta(d7fVar.a, this.K0);
        this.T1 = mtaVar;
        mtaVar.setBackButtonImage(2131231249);
        mtaVar.setTitle(ki6.M0(2131750429, null));
        mtaVar.setActionBarMenuOnItemClick(new y4f(this, (byte) 2));
        di0Var.j((FrameLayout) this.b, this.m1, mtaVar, this.K0);
        int i2 = this.v0;
        nm.A3(mtaVar, i2, 0, i2, 0);
        i65 b = di0Var.b(mtaVar);
        this.U1 = b;
        mtaVar.setBackground(b);
        this.Y0.i(this.b);
        this.S1.O(false);
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        o4f o4fVar = new o4f(kf9Var, getContext(), this.a, 0, false, new o7b(this, (byte) 13), this.K0);
        this.S1 = o4fVar;
        o4fVar.r = false;
        return o4fVar;
    }

    @Override
    public final CharSequence F0() {
        return ki6.M0(2131750429, null);
    }

    @Override
    public final int K() {
        return nm.n;
    }

    @Override
    public final void N0(Canvas canvas, View view) {
        U0();
        super.N0(canvas, view);
    }

    public final void U0() {
        float f;
        kf9 kf9Var = this.m1;
        if (kf9Var.getChildCount() == 0) {
            f = kf9Var.getHeight();
        } else {
            f = 0.0f;
        }
        int i = 0;
        while (true) {
            if (i >= kf9Var.getChildCount()) {
                break;
            }
            View childAt = kf9Var.getChildAt(i);
            if (RecyclerView.U(childAt) == 1) {
                f = childAt.getY() + kf9Var.getY();
                break;
            }
            i++;
        }
        float max = Math.max(0.0f, f - nm.m);
        this.T1.setTranslationY(max);
        this.U1.setAlpha((int) (Utilities.l(1.0f - (max / nm.M(24.0f))) * 255.0f));
    }

    @Override
    public final void W(Configuration configuration) {
        this.S1.O(false);
    }
}
