package defpackage;

import android.content.Context;
import android.text.Editable;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import java.util.ArrayList;
public abstract class k12 extends FrameLayout {
    public final trb a;
    public final s12 b;
    public ra9 c;
    public ra9 d;
    public int e;
    public boolean f;
    public boolean h;

    public k12(s12 s12Var, trb trbVar, Context context) {
        super(context);
        this.a = trbVar;
        this.b = s12Var;
    }

    public abstract void C(int i, int i2);

    public boolean G(int i) {
        return false;
    }

    public boolean L(boolean z, int i, int i2, long j, boolean z2) {
        return false;
    }

    public boolean M() {
        return !(this instanceof x42);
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
        return this instanceof m42;
    }

    public boolean f() {
        return this instanceof m42;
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
        return hl.M(f);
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

    public ArrayList<xsb> getThemeDescriptions() {
        return null;
    }

    public boolean h() {
        return this instanceof m42;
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

    public void setBlur3Capture(ra9 ra9Var) {
        int i = s12.G4;
        this.b.X0.b(ra9Var);
        this.c = ra9Var;
    }

    public void A() {
    }

    public void D() {
    }

    public void E(int i) {
    }

    public void H(k12 k12Var) {
    }

    public void I() {
    }

    public void J() {
    }

    public void a(Editable editable) {
    }

    public void d() {
    }

    public void l() {
    }

    public void m(float f) {
    }

    public void p() {
    }

    public void r(int i) {
    }

    public void t() {
    }

    public void u() {
    }

    public void v(float f) {
    }

    public void w(int i) {
    }

    public void x() {
    }

    public void y() {
    }

    public void F(float f, float f2) {
    }

    public void z(int i, boolean z) {
    }
}
