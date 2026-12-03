package defpackage;

import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class t77 extends View {
    public final ArrayList a;
    public final int b;
    public final ViewGroup c;
    public final pc6 d;

    public t77(ViewGroup viewGroup, int i) {
        super(viewGroup.getContext());
        this.a = new ArrayList();
        this.d = new pc6(this, (byte) 25);
        this.c = viewGroup;
        this.b = i;
    }

    public final void a() {
        ArrayList arrayList = this.a;
        boolean isEmpty = arrayList.isEmpty();
        pc6 pc6Var = this.d;
        int i = this.b;
        if (isEmpty && getVisibility() != 8) {
            ds7.f(i).e.remove(pc6Var);
            ds7.f(i).d(pc6Var);
        } else if (!arrayList.isEmpty() && getVisibility() != 0) {
            ds7.f(i).e.remove(pc6Var);
            setVisibility(0);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((s77) arrayList.get(i)).a(canvas);
            }
        }
    }
}
