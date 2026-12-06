package defpackage;

import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class l87 extends View {
    public final ArrayList a;
    public final int b;
    public final ViewGroup c;
    public final pa6 d;

    public l87(ViewGroup viewGroup, int i) {
        super(viewGroup.getContext());
        this.a = new ArrayList();
        this.d = new pa6(this, (byte) 26);
        this.c = viewGroup;
        this.b = i;
    }

    public final void a() {
        ArrayList arrayList = this.a;
        boolean isEmpty = arrayList.isEmpty();
        pa6 pa6Var = this.d;
        int i = this.b;
        if (isEmpty && getVisibility() != 8) {
            yt7.f(i).e.remove(pa6Var);
            yt7.f(i).d(pa6Var);
        } else if (!arrayList.isEmpty() && getVisibility() != 0) {
            yt7.f(i).e.remove(pa6Var);
            setVisibility(0);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((k87) arrayList.get(i)).a(canvas);
            }
        }
    }
}
