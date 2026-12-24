package defpackage;

import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class gb7 extends View {
    public final ArrayList a;
    public final int b;
    public final ViewGroup c;
    public final v86 d;

    public gb7(ViewGroup viewGroup, int i) {
        super(viewGroup.getContext());
        this.a = new ArrayList();
        this.d = new v86(this, (byte) 29);
        this.c = viewGroup;
        this.b = i;
    }

    public final void a() {
        ArrayList arrayList = this.a;
        boolean isEmpty = arrayList.isEmpty();
        v86 v86Var = this.d;
        int i = this.b;
        if (isEmpty && getVisibility() != 8) {
            xw7.f(i).e.remove(v86Var);
            xw7.f(i).d(v86Var);
        } else if (!arrayList.isEmpty() && getVisibility() != 0) {
            xw7.f(i).e.remove(v86Var);
            setVisibility(0);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((fb7) arrayList.get(i)).a(canvas);
            }
        }
    }
}
