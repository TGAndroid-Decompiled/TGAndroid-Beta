package defpackage;

import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class uf7 extends View {
    public final ArrayList a;
    public final int b;
    public final ViewGroup c;
    public final nd6 d;

    public uf7(ViewGroup viewGroup, int i) {
        super(viewGroup.getContext());
        this.a = new ArrayList();
        this.d = new nd6(this, (byte) 29);
        this.c = viewGroup;
        this.b = i;
    }

    public final void a() {
        ArrayList arrayList = this.a;
        boolean isEmpty = arrayList.isEmpty();
        nd6 nd6Var = this.d;
        int i = this.b;
        if (isEmpty && getVisibility() != 8) {
            v18.f(i).e.remove(nd6Var);
            v18.f(i).d(nd6Var);
        } else if (!arrayList.isEmpty() && getVisibility() != 0) {
            v18.f(i).e.remove(nd6Var);
            setVisibility(0);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((tf7) arrayList.get(i)).a(canvas);
            }
        }
    }
}
