package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public abstract class m42 extends FrameLayout {
    public boolean H;
    public int I;
    public final l42 J;
    public final l42 K;
    public final l42 L;
    public CharSequence a;
    public int b;
    public final z6c c;
    public final y42 d;
    public un9 e;
    public int f;
    public int h;
    public boolean n;
    public boolean r;
    public final ArrayList s;
    public final ArrayList w;
    public final RectF x;
    public View y;

    public m42(y42 y42Var, z6c z6cVar, Context context) {
        super(context);
        this.s = new ArrayList();
        this.w = new ArrayList();
        this.x = new RectF();
        this.J = new l42(this, (byte) 0);
        this.K = new l42(this, (byte) 1);
        this.L = new l42(this, (byte) 2);
        this.c = z6cVar;
        this.d = y42Var;
    }

    public boolean A() {
        return true;
    }

    public abstract void M(int i, int i2);

    public boolean P(int i) {
        return false;
    }

    public boolean W(boolean z, int i, int i2, long j, boolean z2) {
        return false;
    }

    public boolean X() {
        return !(this instanceof f82);
    }

    public boolean Y() {
        return true;
    }

    public boolean Z() {
        return !(this instanceof ya2);
    }

    public final void a(un9 un9Var) {
        y42 y42Var = this.d;
        if (y42Var.K4 != null) {
            y42Var.e.b(un9Var);
        }
    }

    public boolean a0() {
        return !(this instanceof r72);
    }

    public boolean b() {
        if (getImeMode() == 0) {
            return true;
        }
        return false;
    }

    public boolean d() {
        return true;
    }

    public boolean e() {
        return true;
    }

    public void f(Canvas canvas, RectF rectF) {
        ArrayList arrayList = this.s;
        arrayList.clear();
        j(arrayList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            h(canvas, rectF, (View) arrayList.get(i), false);
        }
        arrayList.clear();
    }

    public final void g(Canvas canvas, RectF rectF) {
        int i = this.I;
        if (i >= 0) {
            this.I = i - 1;
            un0.c(canvas, rectF, (View) this.w.get(i), this.J);
            return;
        }
        View view = this.y;
        RectF rectF2 = this.x;
        rectF2.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            matrix.mapRect(rectF2);
        }
        rectF2.offset(view.getLeft(), view.getTop());
        if (!RectF.intersects(rectF2, rectF)) {
            return;
        }
        if (this.H) {
            un0.c(canvas, rectF, view, this.K);
        } else {
            drawChild(canvas, view, getDrawingTime());
        }
    }

    public int getButtonsHideOffset() {
        float f;
        if (r() != 0) {
            f = 12.0f;
        } else {
            f = 17.0f;
        }
        return cn.M(f);
    }

    public int getCurrentItemTop() {
        return 0;
    }

    public int getCustomActionBarBackground() {
        return 0;
    }

    public int getCustomBackground() {
        return 0;
    }

    public int getFirstOffset() {
        return 0;
    }

    public t42 getHeaderSpec() {
        ?? obj = new Object();
        obj.a = this.a;
        obj.f = this.b;
        obj.j = this instanceof ta2;
        obj.k = p();
        return obj;
    }

    public final CharSequence getHeaderTitle() {
        return this.a;
    }

    public int getImeMode() {
        return 0;
    }

    public RecyclerView getKeyboardList() {
        return this.e;
    }

    public int getListTopPadding() {
        return 0;
    }

    public int getOwnEmojiPadding() {
        return 0;
    }

    public View getOwnEmojiPanelView() {
        return null;
    }

    public int getOwnEmojiSearchPadding() {
        return 0;
    }

    public int getSelectedItemsCount() {
        return 0;
    }

    public int getSheetTopMoveDelta() {
        return cn.M(4.0f);
    }

    public ArrayList<h8c> getThemeDescriptions() {
        return null;
    }

    public final void h(Canvas canvas, RectF rectF, View view, boolean z) {
        if (view != null && view.getVisibility() == 0 && view.getAlpha() > 0.0f) {
            ArrayList arrayList = this.w;
            arrayList.clear();
            ViewParent parent = view.getParent();
            while ((parent instanceof View) && parent != this) {
                arrayList.add((View) parent);
                parent = parent.getParent();
            }
            if (parent != this) {
                arrayList.clear();
                return;
            }
            boolean z2 = e41.a;
            this.y = view;
            this.H = z;
            this.I = arrayList.size() - 1;
            try {
                g(canvas, rectF);
            } finally {
                this.y = null;
                arrayList.clear();
            }
        }
    }

    public void j(ArrayList arrayList) {
        un9 un9Var = this.e;
        if (un9Var != null) {
            arrayList.add(un9Var);
        }
    }

    public boolean k() {
        return this instanceof r72;
    }

    public boolean l() {
        return this instanceof r72;
    }

    public boolean m() {
        return false;
    }

    public final void o() {
        this.d.e.g();
    }

    public boolean p() {
        return false;
    }

    public boolean q() {
        return false;
    }

    public int r() {
        return 0;
    }

    public boolean s() {
        return false;
    }

    public void setBlur3Capture(un9 un9Var) {
        y42 y42Var = this.d;
        if (y42Var.K4 != null) {
            y42Var.e.b(un9Var);
        }
        this.e = un9Var;
    }

    public final void setHeaderBackIcon(int i) {
        this.b = i;
        this.d.E(true);
    }

    public final void setHeaderTitle(CharSequence charSequence) {
        this.a = charSequence;
        this.d.E(true);
    }

    public boolean v(MotionEvent motionEvent) {
        return false;
    }

    public boolean y() {
        return false;
    }

    public void C() {
    }

    public void D() {
    }

    public void F() {
    }

    public void H() {
    }

    public void K() {
    }

    public void L() {
    }

    public void N() {
    }

    public void S() {
    }

    public void U() {
    }

    public void V() {
    }

    public void i() {
    }

    public void n() {
    }

    public void t() {
    }

    public void u() {
    }

    public void x() {
    }

    public void B(boolean z) {
    }

    public void E(float f) {
    }

    public void I(boolean z) {
    }

    public void J(int i) {
    }

    public void O(int i) {
    }

    public void R(p00 p00Var) {
    }

    public void T(m42 m42Var) {
    }

    public void b0(js jsVar) {
    }

    public void c(Editable editable) {
    }

    public void z(int i) {
    }

    public void G(float f, float f2) {
    }
}
