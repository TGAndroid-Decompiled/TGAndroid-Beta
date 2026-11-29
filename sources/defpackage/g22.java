package defpackage;

import android.content.Context;
import android.text.Editable;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import java.util.ArrayList;
public abstract class g22 extends FrameLayout {
    public final wqb a;
    public final o22 b;
    public u99 c;
    public u99 d;
    public int e;
    public boolean f;
    public boolean h;

    public g22(o22 o22Var, wqb wqbVar, Context context) {
        super(context);
        this.a = wqbVar;
        this.b = o22Var;
    }

    public abstract void C(int i, int i2);

    public boolean G(int i) {
        return false;
    }

    public boolean K(boolean z, int i, int i2, long j, boolean z2) {
        return false;
    }

    public boolean M() {
        return !(this instanceof t52);
    }

    public boolean N() {
        return true;
    }

    public boolean b() {
        return true;
    }

    public boolean c() {
        return true;
    }

    public boolean e() {
        return this instanceof i52;
    }

    public boolean f() {
        return this instanceof i52;
    }

    public boolean g() {
        return false;
    }

    public int getButtonsHideOffset() {
        float f;
        if (j() != 0) {
            f = 12.0f;
        } else {
            f = 17.0f;
        }
        return hm.L(f);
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

    public int getListTopPadding() {
        return 0;
    }

    public int getSelectedItemsCount() {
        return 0;
    }

    public ArrayList<csb> getThemeDescriptions() {
        return null;
    }

    public boolean h() {
        return this instanceof i52;
    }

    public boolean i() {
        return false;
    }

    public int j() {
        return 0;
    }

    public boolean k() {
        return false;
    }

    public void n(float f, float f2) {
        m(f);
    }

    public boolean o(MotionEvent motionEvent) {
        return false;
    }

    public boolean q() {
        return false;
    }

    public boolean s() {
        return true;
    }

    public void setBlur3Capture(u99 u99Var) {
        int i = o22.G4;
        this.b.X0.b(u99Var);
        this.c = u99Var;
    }

    public void A() {
    }

    public void D() {
    }

    public void I() {
    }

    public void J() {
    }

    public void d() {
    }

    public void l() {
    }

    public void p() {
    }

    public void t() {
    }

    public void u() {
    }

    public void x() {
    }

    public void y() {
    }

    public void E(int i) {
    }

    public void H(g22 g22Var) {
    }

    public void a(Editable editable) {
    }

    public void m(float f) {
    }

    public void r(int i) {
    }

    public void v(float f) {
    }

    public void w(int i) {
    }

    public void F(float f, float f2) {
    }

    public void z(int i, boolean z) {
    }
}
