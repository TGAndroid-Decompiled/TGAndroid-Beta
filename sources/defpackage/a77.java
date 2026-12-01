package defpackage;

import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class a77 extends View {
    public final ArrayList a;
    public final int b;
    public final ViewGroup c;
    public final f96 d;

    public a77(ViewGroup viewGroup, int i) {
        super(viewGroup.getContext());
        this.a = new ArrayList();
        this.d = new f96(this, (byte) 26);
        this.c = viewGroup;
        this.b = i;
    }

    public final void a() {
        ArrayList arrayList = this.a;
        boolean isEmpty = arrayList.isEmpty();
        f96 f96Var = this.d;
        int i = this.b;
        if (isEmpty && getVisibility() != 8) {
            or7.f(i).e.remove(f96Var);
            or7.f(i).d(f96Var);
        } else if (!arrayList.isEmpty() && getVisibility() != 0) {
            or7.f(i).e.remove(f96Var);
            setVisibility(0);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((z67) arrayList.get(i)).a(canvas);
            }
        }
    }
}
