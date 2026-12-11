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
public abstract class p22 extends FrameLayout {
    public boolean E;
    public int F;
    public final o22 G;
    public final o22 H;
    public final o22 I;
    public CharSequence a;
    public int b;
    public final ewb c;
    public final b32 d;
    public ye9 e;
    public int f;
    public int h;
    public boolean n;
    public boolean r;
    public final ArrayList s;
    public final ArrayList w;
    public final RectF x;
    public View y;

    public p22(b32 b32Var, ewb ewbVar, Context context) {
        super(context);
        this.s = new ArrayList();
        this.w = new ArrayList();
        this.x = new RectF();
        this.G = new o22(this, (byte) 0);
        this.H = new o22(this, (byte) 1);
        this.I = new o22(this, (byte) 2);
        this.c = ewbVar;
        this.d = b32Var;
    }

    public abstract void N(int i, int i2);

    public boolean Q(int i) {
        return false;
    }

    public boolean W(boolean z, int i, int i2, long j, boolean z2) {
        return false;
    }

    public boolean X() {
        return !(this instanceof i62);
    }

    public boolean Y() {
        return true;
    }

    public boolean Z() {
        return !(this instanceof a92);
    }

    public final void a(ye9 ye9Var) {
        b32 b32Var = this.d;
        if (b32Var.H4 != null) {
            b32Var.e.b(ye9Var);
        }
    }

    public boolean a0() {
        return !(this instanceof u52);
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
            em0.c(canvas, rectF, (View) this.w.get(i), this.G);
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
            em0.c(canvas, rectF, view, this.H);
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
        return am.M(f);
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

    public w22 getHeaderSpec() {
        ?? obj = new Object();
        obj.a = this.a;
        obj.f = this.b;
        obj.j = this instanceof v82;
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
        return am.M(4.0f);
    }

    public ArrayList<jxb> getThemeDescriptions() {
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
            boolean z2 = o21.a;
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
        ye9 ye9Var = this.e;
        if (ye9Var != null) {
            arrayList.add(ye9Var);
        }
    }

    public boolean k() {
        return this instanceof u52;
    }

    public boolean l() {
        return this instanceof u52;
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

    public int r() {
        return 0;
    }

    public boolean s() {
        return false;
    }

    public void setBlur3Capture(ye9 ye9Var) {
        b32 b32Var = this.d;
        if (b32Var.H4 != null) {
            b32Var.e.b(ye9Var);
        }
        this.e = ye9Var;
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

    public boolean z() {
        return true;
    }

    public void A(boolean z) {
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

    public void J(int i) {
    }

    public void K() {
    }

    public void L() {
    }

    public void O() {
    }

    public void P(int i) {
    }

    public void R(hz hzVar) {
    }

    public void S() {
    }

    public void T(p22 p22Var) {
    }

    public void U() {
    }

    public void V() {
    }

    public void b0(hr hrVar) {
    }

    public void c(Editable editable) {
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

    public void y(int i) {
    }

    public void F(float f, float f2) {
    }
}
