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
public abstract class r32 extends FrameLayout {
    public boolean H;
    public int I;
    public final q32 J;
    public final q32 K;
    public final q32 L;
    public CharSequence a;
    public int b;
    public final f6c c;
    public final d42 d;
    public bn9 e;
    public int f;
    public int h;
    public boolean n;
    public boolean r;
    public final ArrayList s;
    public final ArrayList w;
    public final RectF x;
    public View y;

    public r32(d42 d42Var, f6c f6cVar, Context context) {
        super(context);
        this.s = new ArrayList();
        this.w = new ArrayList();
        this.x = new RectF();
        this.J = new q32(this, (byte) 0);
        this.K = new q32(this, (byte) 1);
        this.L = new q32(this, (byte) 2);
        this.c = f6cVar;
        this.d = d42Var;
    }

    public abstract void M(int i, int i2);

    public boolean P(int i) {
        return false;
    }

    public boolean W(boolean z, int i, int i2, long j, boolean z2) {
        return false;
    }

    public boolean X() {
        return !(this instanceof k72);
    }

    public boolean Y() {
        return true;
    }

    public boolean Z() {
        return !(this instanceof da2);
    }

    public final void a(bn9 bn9Var) {
        d42 d42Var = this.d;
        if (d42Var.K4 != null) {
            d42Var.e.b(bn9Var);
        }
    }

    public boolean a0() {
        return !(this instanceof w62);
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
            um0.c(canvas, rectF, (View) this.w.get(i), this.J);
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
            um0.c(canvas, rectF, view, this.K);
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
        return cm.M(f);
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

    public y32 getHeaderSpec() {
        ?? obj = new Object();
        obj.a = this.a;
        obj.f = this.b;
        obj.j = this instanceof y92;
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
        return cm.M(4.0f);
    }

    public ArrayList<o7c> getThemeDescriptions() {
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
            boolean z2 = g31.a;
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
        bn9 bn9Var = this.e;
        if (bn9Var != null) {
            arrayList.add(bn9Var);
        }
    }

    public boolean k() {
        return this instanceof w62;
    }

    public boolean l() {
        return this instanceof w62;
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

    public void setBlur3Capture(bn9 bn9Var) {
        d42 d42Var = this.d;
        if (d42Var.K4 != null) {
            d42Var.e.b(bn9Var);
        }
        this.e = bn9Var;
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

    public void O(int i) {
    }

    public void R(nz nzVar) {
    }

    public void T(r32 r32Var) {
    }

    public void b0(jr jrVar) {
    }

    public void c(Editable editable) {
    }

    public void y(int i) {
    }

    public void F(float f, float f2) {
    }
}
