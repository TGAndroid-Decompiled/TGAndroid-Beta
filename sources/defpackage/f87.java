package defpackage;

import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class f87 extends View {
    public final ArrayList a;
    public final int b;
    public final ViewGroup c;
    public final ka6 d;

    public f87(ViewGroup viewGroup, int i) {
        super(viewGroup.getContext());
        this.a = new ArrayList();
        this.d = new ka6(this, (byte) 26);
        this.c = viewGroup;
        this.b = i;
    }

    public final void a() {
        ArrayList arrayList = this.a;
        boolean isEmpty = arrayList.isEmpty();
        ka6 ka6Var = this.d;
        int i = this.b;
        if (isEmpty && getVisibility() != 8) {
            rt7.f(i).e.remove(ka6Var);
            rt7.f(i).d(ka6Var);
        } else if (!arrayList.isEmpty() && getVisibility() != 0) {
            rt7.f(i).e.remove(ka6Var);
            setVisibility(0);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((e87) arrayList.get(i)).a(canvas);
            }
        }
    }
}
