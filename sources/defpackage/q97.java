package defpackage;

import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class q97 extends View {
    public final ArrayList a;
    public final int b;
    public final ViewGroup c;
    public final o97 d;

    public q97(ViewGroup viewGroup, int i) {
        super(viewGroup.getContext());
        this.a = new ArrayList();
        this.d = new o97(this, (byte) 0);
        this.c = viewGroup;
        this.b = i;
    }

    public final void a() {
        ArrayList arrayList = this.a;
        boolean isEmpty = arrayList.isEmpty();
        o97 o97Var = this.d;
        int i = this.b;
        if (isEmpty && getVisibility() != 8) {
            dv7.f(i).e.remove(o97Var);
            dv7.f(i).d(o97Var);
        } else if (!arrayList.isEmpty() && getVisibility() != 0) {
            dv7.f(i).e.remove(o97Var);
            setVisibility(0);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((p97) arrayList.get(i)).a(canvas);
            }
        }
    }
}
