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
public abstract class i22 extends FrameLayout {
    public boolean E;
    public int F;
    public final h22 G;
    public final h22 H;
    public final h22 I;
    public CharSequence a;
    public int b;
    public final k0c c;
    public final u22 d;
    public bi9 e;
    public int f;
    public int h;
    public boolean n;
    public boolean r;
    public final ArrayList s;
    public final ArrayList w;
    public final RectF x;
    public View y;

    public i22(u22 u22Var, k0c k0cVar, Context context) {
        super(context);
        this.s = new ArrayList();
        this.w = new ArrayList();
        this.x = new RectF();
        this.G = new h22(this, (byte) 0);
        this.H = new h22(this, (byte) 1);
        this.I = new h22(this, (byte) 2);
        this.c = k0cVar;
        this.d = u22Var;
    }

    public boolean A() {
        return true;
    }

    public abstract void N(int i, int i2);

    public boolean Q(int i) {
        return false;
    }

    public boolean W(boolean z, int i, int i2, long j, boolean z2) {
        return false;
    }

    public boolean X() {
        return !(this instanceof c62);
    }

    public boolean Y() {
        return true;
    }

    public boolean Z() {
        return !(this instanceof v82);
    }

    public final void a(bi9 bi9Var) {
        u22 u22Var = this.d;
        if (u22Var.H4 != null) {
            u22Var.e.b(bi9Var);
        }
    }

    public boolean a0() {
        return !(this instanceof o52);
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
        int i = this.F;
        if (i >= 0) {
            this.F = i - 1;
            dm0.c(canvas, rectF, (View) this.w.get(i), this.G);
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
        if (this.E) {
            dm0.c(canvas, rectF, view, this.H);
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
        return bm.M(f);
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

    public p22 getHeaderSpec() {
        ?? obj = new Object();
        obj.a = this.a;
        obj.f = this.b;
        obj.j = this instanceof q82;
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
        return bm.M(4.0f);
    }

    public ArrayList<t1c> getThemeDescriptions() {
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
            boolean z2 = l21.a;
            this.y = view;
            this.E = z;
            this.F = arrayList.size() - 1;
            try {
                g(canvas, rectF);
            } finally {
                this.y = null;
                arrayList.clear();
            }
        }
    }

    public void j(ArrayList arrayList) {
        bi9 bi9Var = this.e;
        if (bi9Var != null) {
            arrayList.add(bi9Var);
        }
    }

    public boolean k() {
        return this instanceof o52;
    }

    public boolean l() {
        return this instanceof o52;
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

    public void setBlur3Capture(bi9 bi9Var) {
        u22 u22Var = this.d;
        if (u22Var.H4 != null) {
            u22Var.e.b(bi9Var);
        }
        this.e = bi9Var;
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

    public boolean x() {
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

    public void M() {
    }

    public void O() {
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

    public void w() {
    }

    public void B(boolean z) {
    }

    public void E(float f) {
    }

    public void I(boolean z) {
    }

    public void J(int i) {
    }

    public void P(int i) {
    }

    public void R(iz izVar) {
    }

    public void T(i22 i22Var) {
    }

    public void b0(ir irVar) {
    }

    public void c(Editable editable) {
    }

    public void z(int i) {
    }

    public void G(float f, float f2) {
    }
}
