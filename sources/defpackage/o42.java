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
public abstract class o42 extends FrameLayout {
    public boolean H;
    public int I;
    public final n42 J;
    public final n42 K;
    public final n42 L;
    public CharSequence a;
    public int b;
    public final h8c c;
    public final a52 d;
    public uo9 e;
    public int f;
    public int h;
    public boolean n;
    public boolean r;
    public final ArrayList s;
    public final ArrayList w;
    public final RectF x;
    public View y;

    public o42(a52 a52Var, h8c h8cVar, Context context) {
        super(context);
        this.s = new ArrayList();
        this.w = new ArrayList();
        this.x = new RectF();
        this.J = new n42(this, (byte) 0);
        this.K = new n42(this, (byte) 1);
        this.L = new n42(this, (byte) 2);
        this.c = h8cVar;
        this.d = a52Var;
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
        return !(this instanceof h82);
    }

    public boolean Y() {
        return true;
    }

    public boolean Z() {
        return !(this instanceof ab2);
    }

    public final void a(uo9 uo9Var) {
        a52 a52Var = this.d;
        if (a52Var.K4 != null) {
            a52Var.e.b(uo9Var);
        }
    }

    public boolean a0() {
        return !(this instanceof t72);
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
            vn0.c(canvas, rectF, (View) this.w.get(i), this.J);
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
            vn0.c(canvas, rectF, view, this.K);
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

    public v42 getHeaderSpec() {
        ?? obj = new Object();
        obj.a = this.a;
        obj.f = this.b;
        obj.j = this instanceof va2;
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

    public ArrayList<p9c> getThemeDescriptions() {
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
            boolean z2 = g41.a;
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
        uo9 uo9Var = this.e;
        if (uo9Var != null) {
            arrayList.add(uo9Var);
        }
    }

    public boolean k() {
        return this instanceof t72;
    }

    public boolean l() {
        return this instanceof t72;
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

    public void setBlur3Capture(uo9 uo9Var) {
        a52 a52Var = this.d;
        if (a52Var.K4 != null) {
            a52Var.e.b(uo9Var);
        }
        this.e = uo9Var;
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

    public void T(o42 o42Var) {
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
