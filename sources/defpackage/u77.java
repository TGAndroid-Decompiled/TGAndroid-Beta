package defpackage;

import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class u77 extends View {
    public final ArrayList a;
    public final int b;
    public final ViewGroup c;
    public final qc6 d;

    public u77(ViewGroup viewGroup, int i) {
        super(viewGroup.getContext());
        this.a = new ArrayList();
        this.d = new qc6(this, (byte) 25);
        this.c = viewGroup;
        this.b = i;
    }

    public final void a() {
        ArrayList arrayList = this.a;
        boolean isEmpty = arrayList.isEmpty();
        qc6 qc6Var = this.d;
        int i = this.b;
        if (isEmpty && getVisibility() != 8) {
            es7.f(i).e.remove(qc6Var);
            es7.f(i).d(qc6Var);
        } else if (!arrayList.isEmpty() && getVisibility() != 0) {
            es7.f(i).e.remove(qc6Var);
            setVisibility(0);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((t77) arrayList.get(i)).a(canvas);
            }
        }
    }
}
