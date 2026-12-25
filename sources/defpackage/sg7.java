package defpackage;

import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class sg7 extends View {
    public final ArrayList a;
    public final int b;
    public final ViewGroup c;
    public final r17 d;

    public sg7(ViewGroup viewGroup, int i) {
        super(viewGroup.getContext());
        this.a = new ArrayList();
        this.d = new r17(this, (byte) 7);
        this.c = viewGroup;
        this.b = i;
    }

    public final void a() {
        ArrayList arrayList = this.a;
        boolean isEmpty = arrayList.isEmpty();
        r17 r17Var = this.d;
        int i = this.b;
        if (isEmpty && getVisibility() != 8) {
            v28.f(i).e.remove(r17Var);
            v28.f(i).d(r17Var);
        } else if (!arrayList.isEmpty() && getVisibility() != 0) {
            v28.f(i).e.remove(r17Var);
            setVisibility(0);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((rg7) arrayList.get(i)).a(canvas);
            }
        }
    }
}
