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
public abstract class k22 extends FrameLayout {
    public boolean E;
    public int F;
    public final j22 G;
    public final j22 H;
    public final j22 I;
    public CharSequence a;
    public int b;
    public final hvb c;
    public final w22 d;
    public td9 e;
    public int f;
    public int h;
    public boolean n;
    public boolean r;
    public final ArrayList s;
    public final ArrayList w;
    public final RectF x;
    public View y;

    public k22(w22 w22Var, hvb hvbVar, Context context) {
        super(context);
        this.s = new ArrayList();
        this.w = new ArrayList();
        this.x = new RectF();
        this.G = new j22(this, (byte) 0);
        this.H = new j22(this, (byte) 1);
        this.I = new j22(this, (byte) 2);
        this.c = hvbVar;
        this.d = w22Var;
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
        return !(this instanceof t82);
    }

    public final void a(td9 td9Var) {
        w22 w22Var = this.d;
        if (w22Var.H4 != null) {
            w22Var.e.b(td9Var);
        }
    }

    public boolean a0() {
        return !(this instanceof p52);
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
            sl0.c(canvas, rectF, (View) this.w.get(i), this.G);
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
            sl0.c(canvas, rectF, view, this.H);
        } else {
            drawChild(canvas, view, getDrawingTime());
        }
    }

    public int getButtonsHideOffset() {
        float f;
        if (q() != 0) {
            f = 12.0f;
        } else {
            f = 17.0f;
        }
        return pl.M(f);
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

    public r22 getHeaderSpec() {
        ?? obj = new Object();
        obj.a = this.a;
        obj.f = this.b;
        obj.j = this instanceof o82;
        obj.k = o();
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
        return pl.M(4.0f);
    }

    public ArrayList<lwb> getThemeDescriptions() {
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
            boolean z2 = e21.a;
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
        td9 td9Var = this.e;
        if (td9Var != null) {
            arrayList.add(td9Var);
        }
    }

    public boolean k() {
        return this instanceof p52;
    }

    public boolean l() {
        return this instanceof p52;
    }

    public boolean m() {
        return false;
    }

    public boolean o() {
        return false;
    }

    public boolean p() {
        return false;
    }

    public int q() {
        return 0;
    }

    public boolean r() {
        return false;
    }

    public void setBlur3Capture(td9 td9Var) {
        w22 w22Var = this.d;
        if (w22Var.H4 != null) {
            w22Var.e.b(td9Var);
        }
        this.e = td9Var;
    }

    public final void setHeaderBackIcon(int i) {
        this.b = i;
        this.d.E(true);
    }

    public final void setHeaderTitle(CharSequence charSequence) {
        this.a = charSequence;
        this.d.E(true);
    }

    public boolean u(MotionEvent motionEvent) {
        return false;
    }

    public boolean w() {
        return false;
    }

    public boolean y() {
        return true;
    }

    public void B() {
    }

    public void C() {
    }

    public void D(float f) {
    }

    public void E() {
    }

    public void G() {
    }

    public void H(boolean z) {
    }

    public void I(int i) {
    }

    public void K() {
    }

    public void L() {
    }

    public void O() {
    }

    public void P(int i) {
    }

    public void R(yy yyVar) {
    }

    public void S() {
    }

    public void T(k22 k22Var) {
    }

    public void U() {
    }

    public void V() {
    }

    public void b0(vq vqVar) {
    }

    public void c(Editable editable) {
    }

    public void i() {
    }

    public void n() {
    }

    public void s() {
    }

    public void t() {
    }

    public void v() {
    }

    public void x(int i) {
    }

    public void z(boolean z) {
    }

    public void F(float f, float f2) {
    }
}
