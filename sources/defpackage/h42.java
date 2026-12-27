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
public abstract class h42 extends FrameLayout {
    public boolean H;
    public int I;
    public final g42 J;
    public final g42 K;
    public final g42 L;
    public CharSequence a;
    public int b;
    public final krd c;
    public final t42 d;
    public oo9 e;
    public int f;
    public int h;
    public boolean n;
    public boolean r;
    public final ArrayList s;
    public final ArrayList w;
    public final RectF x;
    public View y;

    public h42(t42 t42Var, krd krdVar, Context context) {
        super(context);
        this.s = new ArrayList();
        this.w = new ArrayList();
        this.x = new RectF();
        this.J = new g42(this, (byte) 0);
        this.K = new g42(this, (byte) 1);
        this.L = new g42(this, (byte) 2);
        this.c = krdVar;
        this.d = t42Var;
    }

    public abstract void L(int i, int i2);

    public boolean O(int i) {
        return false;
    }

    public boolean W(boolean z, int i, int i2, long j, boolean z2) {
        return false;
    }

    public boolean X() {
        return !(this instanceof a82);
    }

    public boolean Y() {
        return true;
    }

    public boolean Z() {
        return !(this instanceof ta2);
    }

    public final void a(oo9 oo9Var) {
        t42 t42Var = this.d;
        if (t42Var.K4 != null) {
            t42Var.e.b(oo9Var);
        }
    }

    public boolean a0() {
        return !(this instanceof m72);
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
            rn0.c(canvas, rectF, (View) this.w.get(i), this.J);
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
            rn0.c(canvas, rectF, view, this.K);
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
        return an.M(f);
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

    public o42 getHeaderSpec() {
        ?? obj = new Object();
        obj.a = this.a;
        obj.f = this.b;
        obj.j = this instanceof oa2;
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
        return an.M(4.0f);
    }

    public ArrayList<ssd> getThemeDescriptions() {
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
            boolean z2 = a41.a;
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
        oo9 oo9Var = this.e;
        if (oo9Var != null) {
            arrayList.add(oo9Var);
        }
    }

    public boolean k() {
        return this instanceof m72;
    }

    public boolean l() {
        return this instanceof m72;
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

    public void setBlur3Capture(oo9 oo9Var) {
        t42 t42Var = this.d;
        if (t42Var.K4 != null) {
            t42Var.e.b(oo9Var);
        }
        this.e = oo9Var;
    }

    public final void setHeaderBackIcon(int i) {
        this.b = i;
        this.d.D(true);
    }

    public final void setHeaderTitle(CharSequence charSequence) {
        this.a = charSequence;
        this.d.D(true);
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

    public void B() {
    }

    public void C() {
    }

    public void E() {
    }

    public void G() {
    }

    public void J() {
    }

    public void K() {
    }

    public void M() {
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

    public void A(boolean z) {
    }

    public void D(float f) {
    }

    public void H(boolean z) {
    }

    public void I(int i) {
    }

    public void N(int i) {
    }

    public void R(n00 n00Var) {
    }

    public void T(h42 h42Var) {
    }

    public void b0(hs hsVar) {
    }

    public void c(Editable editable) {
    }

    public void y(int i) {
    }

    public void F(float f, float f2) {
    }
}
