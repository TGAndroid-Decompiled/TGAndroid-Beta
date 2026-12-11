package defpackage;

import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class d97 extends View {
    public final ArrayList a;
    public final int b;
    public final ViewGroup c;
    public final s76 d;

    public d97(ViewGroup viewGroup, int i) {
        super(viewGroup.getContext());
        this.a = new ArrayList();
        this.d = new s76(this, (byte) 28);
        this.c = viewGroup;
        this.b = i;
    }

    public final void a() {
        ArrayList arrayList = this.a;
        boolean isEmpty = arrayList.isEmpty();
        s76 s76Var = this.d;
        int i = this.b;
        if (isEmpty && getVisibility() != 8) {
            ru7.f(i).e.remove(s76Var);
            ru7.f(i).d(s76Var);
        } else if (!arrayList.isEmpty() && getVisibility() != 0) {
            ru7.f(i).e.remove(s76Var);
            setVisibility(0);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((c97) arrayList.get(i)).a(canvas);
            }
        }
    }
}
