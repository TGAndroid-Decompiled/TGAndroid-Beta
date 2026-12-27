package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;
public final class sge extends e11 {
    public final rge R1;
    public wde S1;
    public final n4b T1;
    public final ka5 U1;
    public boolean V1;

    public sge(rge rgeVar) {
        super(1, 0, rgeVar.f, (Context) rgeVar.a, false);
        this.R1 = rgeVar;
        this.t1 = 0.3f;
        q0(ord.U6);
        an.F2(this.n1);
        this.u1 = false;
        wi0 wi0Var = new wi0(this.Y0, new ryb(this, (byte) 20));
        oo9 oo9Var = this.m1;
        int i = this.v0;
        oo9Var.setPadding(i, 0, i, an.n);
        this.m1.setClipToPadding(false);
        this.m1.z1();
        this.m1.setOnScrollListener(new ncb(this, (byte) 12));
        this.m1.addOnLayoutChangeListener(new pn1(this, (byte) 13));
        this.m1.setOnItemClickListener(new k0(this, rgeVar, (byte) 24));
        n4b n4bVar = new n4b(rgeVar.a, this.K0);
        this.T1 = n4bVar;
        n4bVar.setBackButtonImage(2131231249);
        n4bVar.setTitle(qo6.M0(2131750429, null));
        n4bVar.setActionBarMenuOnItemClick(new q49(this, (byte) 28));
        wi0Var.j((FrameLayout) this.b, this.m1, n4bVar, this.K0);
        int i2 = this.v0;
        an.A3(n4bVar, i2, 0, i2, 0);
        ka5 b = wi0Var.b(n4bVar);
        this.U1 = b;
        n4bVar.setBackground(b);
        this.Y0.i(this.b);
        this.S1.O(false);
    }

    @Override
    public final no9 C0(oo9 oo9Var) {
        wde wdeVar = new wde(oo9Var, getContext(), this.a, 0, false, new sib(this, (byte) 13), this.K0);
        this.S1 = wdeVar;
        wdeVar.r = false;
        return wdeVar;
    }

    @Override
    public final CharSequence F0() {
        return qo6.M0(2131750429, null);
    }

    @Override
    public final int J() {
        return an.n;
    }

    @Override
    public final void N0(Canvas canvas, View view) {
        U0();
        super.N0(canvas, view);
    }

    public final void U0() {
        float f;
        oo9 oo9Var = this.m1;
        if (oo9Var.getChildCount() == 0) {
            f = oo9Var.getHeight();
        } else {
            f = 0.0f;
        }
        int i = 0;
        while (true) {
            if (i >= oo9Var.getChildCount()) {
                break;
            }
            View childAt = oo9Var.getChildAt(i);
            if (RecyclerView.U(childAt) == 1) {
                f = childAt.getY() + oo9Var.getY();
                break;
            }
            i++;
        }
        float max = Math.max(0.0f, f - an.m);
        this.T1.setTranslationY(max);
        this.U1.setAlpha((int) (Utilities.l(1.0f - (max / an.M(24.0f))) * 255.0f));
    }

    @Override
    public final void W(Configuration configuration) {
        this.S1.O(false);
    }
}
