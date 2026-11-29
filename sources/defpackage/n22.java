package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class n22 extends View {
    public final byte a = 0;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public n22(ViewGroup viewGroup, int i) {
        super(viewGroup.getContext());
        this.c = new ArrayList();
        this.e = new z76(this, (byte) 26);
        this.d = viewGroup;
        this.b = i;
    }

    public final void a() {
        z76 z76Var = (z76) this.e;
        ArrayList arrayList = (ArrayList) this.c;
        boolean isEmpty = arrayList.isEmpty();
        int i = this.b;
        if (isEmpty && getVisibility() != 8) {
            op7.f(i).e.remove(z76Var);
            op7.f(i).d(z76Var);
        } else if (!arrayList.isEmpty() && getVisibility() != 0) {
            op7.f(i).e.remove(z76Var);
            setVisibility(0);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                f35 f35Var = (f35) this.d;
                wqb wqbVar = (wqb) obj;
                int i = this.b;
                f35Var.b(brb.p1(0.5f, brb.v0(i, wqbVar)));
                f35Var.draw(canvas);
                f35 f35Var2 = (f35) this.e;
                f35Var2.b(brb.p1(0.95f, brb.v0(i, wqbVar)));
                f35Var2.draw(canvas);
                return;
            default:
                ArrayList arrayList = (ArrayList) obj;
                if (!arrayList.isEmpty()) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        ((t57) arrayList.get(i2)).a(canvas);
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                super.onSizeChanged(i, i2, i3, i4);
                int i5 = hm.m;
                f35 f35Var = (f35) this.d;
                f35Var.c(hm.L(12.0f) + i5, 0);
                f35Var.setBounds(0, 0, i, hm.L(52.0f) + i5);
                f35 f35Var2 = (f35) this.e;
                f35Var2.c(i5 / 3, 0);
                f35Var2.setBounds(0, 0, i, i5);
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }

    public n22(int i, wqb wqbVar, Context context) {
        super(context);
        this.d = new f35(2);
        this.e = new f35(2);
        this.c = wqbVar;
        this.b = i;
    }
}
