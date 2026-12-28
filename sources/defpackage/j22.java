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
public abstract class j22 extends FrameLayout {
    public boolean H;
    public int I;
    public final i22 J;
    public final i22 K;
    public final i22 L;
    public CharSequence a;
    public int b;
    public final wie c;
    public final v22 d;
    public kf9 e;
    public int f;
    public int h;
    public boolean n;
    public boolean r;
    public final ArrayList s;
    public final ArrayList w;
    public final RectF x;
    public View y;

    public j22(v22 v22Var, wie wieVar, Context context) {
        super(context);
        this.s = new ArrayList();
        this.w = new ArrayList();
        this.x = new RectF();
        this.J = new i22(this, (byte) 0);
        this.K = new i22(this, (byte) 1);
        this.L = new i22(this, (byte) 2);
        this.c = wieVar;
        this.d = v22Var;
    }

    public abstract void M(int i, int i2);

    public boolean P(int i) {
        return false;
    }

    public boolean W(boolean z, int i, int i2, long j, boolean z2) {
        return false;
    }

    public boolean X() {
        return !(this instanceof a62);
    }

    public boolean Y() {
        return true;
    }

    public boolean Z() {
        return !(this instanceof t82);
    }

    public final void a(kf9 kf9Var) {
        v22 v22Var = this.d;
        if (v22Var.K4 != null) {
            v22Var.e.b(kf9Var);
        }
    }

    public boolean b() {
        if (getImeMode() == 0) {
            return true;
        }
        return false;
    }

    public boolean b0() {
        return !(this instanceof m52);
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
            vm0.c(canvas, rectF, (View) this.w.get(i), this.J);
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
            vm0.c(canvas, rectF, view, this.K);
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
        return nm.M(f);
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

    public q22 getHeaderSpec() {
        ?? obj = new Object();
        obj.a = this.a;
        obj.f = this.b;
        obj.j = this instanceof o82;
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
        return nm.M(4.0f);
    }

    public ArrayList<eke> getThemeDescriptions() {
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
            boolean z2 = y21.a;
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
        kf9 kf9Var = this.e;
        if (kf9Var != null) {
            arrayList.add(kf9Var);
        }
    }

    public boolean k() {
        return this instanceof m52;
    }

    public boolean l() {
        return this instanceof m52;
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

    public void setBlur3Capture(kf9 kf9Var) {
        v22 v22Var = this.d;
        if (v22Var.K4 != null) {
            v22Var.e.b(kf9Var);
        }
        this.e = kf9Var;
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

    public void w() {
    }

    public void A(boolean z) {
    }

    public void D(float f) {
    }

    public void I(boolean z) {
    }

    public void J(int i) {
    }

    public void O(int i) {
    }

    public void Q(yz yzVar) {
    }

    public void T(j22 j22Var) {
    }

    public void c(Editable editable) {
    }

    public void c0(ur urVar) {
    }

    public void y(int i) {
    }

    public void F(float f, float f2) {
    }
}
