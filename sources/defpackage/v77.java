package defpackage;

import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class v77 extends View {
    public final ArrayList a;
    public final int b;
    public final ViewGroup c;
    public final rc6 d;

    public v77(ViewGroup viewGroup, int i) {
        super(viewGroup.getContext());
        this.a = new ArrayList();
        this.d = new rc6(this, (byte) 25);
        this.c = viewGroup;
        this.b = i;
    }

    public final void a() {
        ArrayList arrayList = this.a;
        boolean isEmpty = arrayList.isEmpty();
        rc6 rc6Var = this.d;
        int i = this.b;
        if (isEmpty && getVisibility() != 8) {
            es7.f(i).e.remove(rc6Var);
            es7.f(i).d(rc6Var);
        } else if (!arrayList.isEmpty() && getVisibility() != 0) {
            es7.f(i).e.remove(rc6Var);
            setVisibility(0);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((u77) arrayList.get(i)).a(canvas);
            }
        }
    }
}
