package defpackage;

import android.util.Log;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
public final class ud0 implements gs4 {
    public final ArrayList a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public String h;
    public int i;
    public CharSequence j;
    public int k;
    public CharSequence l;
    public ArrayList m;
    public ArrayList n;
    public boolean o;
    public ArrayList p;
    public final js4 q;
    public boolean r;
    public int s;

    public ud0(js4 js4Var) {
        js4Var.H();
        ir4 ir4Var = js4Var.w;
        if (ir4Var != null) {
            ir4Var.b.getClassLoader();
        }
        this.a = new ArrayList();
        this.o = false;
        this.s = -1;
        this.q = js4Var;
    }

    @Override
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (js4.K(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (this.g) {
            this.q.d.add(this);
            return true;
        }
        return true;
    }

    public final void b(zs4 zs4Var) {
        this.a.add(zs4Var);
        zs4Var.d = this.b;
        zs4Var.e = this.c;
        zs4Var.f = this.d;
        zs4Var.g = this.e;
    }

    public final void c(int i) {
        zs4 zs4Var;
        if (this.g) {
            if (js4.K(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                gr4 gr4Var = ((zs4) arrayList.get(i2)).b;
                if (gr4Var != null) {
                    gr4Var.J += i;
                    if (js4.K(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + zs4Var.b + " to " + zs4Var.b.J);
                    }
                }
            }
        }
    }

    public final void d() {
        ArrayList arrayList = this.a;
        int size = arrayList.size() - 1;
        while (size >= 0) {
            zs4 zs4Var = (zs4) arrayList.get(size);
            if (zs4Var.c) {
                if (zs4Var.a == 8) {
                    zs4Var.c = false;
                    arrayList.remove(size - 1);
                    size--;
                } else {
                    int i = zs4Var.b.P;
                    zs4Var.a = 2;
                    zs4Var.c = false;
                    for (int i2 = size - 1; i2 >= 0; i2--) {
                        zs4 zs4Var2 = (zs4) arrayList.get(i2);
                        if (zs4Var2.c && zs4Var2.b.P == i) {
                            arrayList.remove(i2);
                            size--;
                        }
                    }
                }
            }
            size--;
        }
    }

    public final int e(boolean z, boolean z2) {
        if (!this.r) {
            if (js4.K(2)) {
                Log.v("FragmentManager", "Commit: " + this);
                PrintWriter printWriter = new PrintWriter(new nh6());
                g("  ", printWriter, true);
                printWriter.close();
            }
            this.r = true;
            boolean z3 = this.g;
            js4 js4Var = this.q;
            if (z3) {
                this.s = js4Var.k.getAndIncrement();
            } else {
                this.s = -1;
            }
            if (z2) {
                js4Var.y(this, z);
            }
            return this.s;
        }
        qmb.g("commit already called");
        return 0;
    }

    public final void f(int i, gr4 gr4Var, String str) {
        String str2 = gr4Var.c0;
        if (str2 != null) {
            ys4.c(gr4Var, str2);
        }
        Class<?> cls = gr4Var.getClass();
        int modifiers = cls.getModifiers();
        if (!cls.isAnonymousClass() && Modifier.isPublic(modifiers) && (!cls.isMemberClass() || Modifier.isStatic(modifiers))) {
            if (str != null) {
                String str3 = gr4Var.Q;
                if (str3 != null && !str.equals(str3)) {
                    StringBuilder sb = new StringBuilder("Can't change tag of fragment ");
                    sb.append(gr4Var);
                    sb.append(": was ");
                    qmb.g(sw6.p(gr4Var.Q, " now ", str, sb));
                    return;
                }
                gr4Var.Q = str;
            }
            if (i != 0) {
                if (i != -1) {
                    int i2 = gr4Var.O;
                    if (i2 != 0 && i2 != i) {
                        StringBuilder sb2 = new StringBuilder("Can't change container ID of fragment ");
                        sb2.append(gr4Var);
                        int i3 = gr4Var.O;
                        sb2.append(": was ");
                        sb2.append(i3);
                        sb2.append(" now ");
                        sb2.append(i);
                        throw new IllegalStateException(sb2.toString());
                    }
                    gr4Var.O = i;
                    gr4Var.P = i;
                } else {
                    throw new IllegalArgumentException("Can't add fragment " + gr4Var + " with tag " + str + " to container view with no id");
                }
            }
            b(new zs4(1, gr4Var));
            gr4Var.K = this.q;
            return;
        }
        String canonicalName = cls.getCanonicalName();
        throw new IllegalStateException("Fragment " + canonicalName + " must be a public static class to be  properly recreated from instance state.");
    }

    public final void g(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.h);
            printWriter.print(" mIndex=");
            printWriter.print(this.s);
            printWriter.print(" mCommitted=");
            printWriter.println(this.r);
            if (this.f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f));
            }
            if (this.b != 0 || this.c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.c));
            }
            if (this.d != 0 || this.e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.e));
            }
            if (this.i != 0 || this.j != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.i));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.j);
            }
            if (this.k != 0 || this.l != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.k));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.l);
            }
        }
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Operations:");
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                zs4 zs4Var = (zs4) arrayList.get(i);
                switch (zs4Var.a) {
                    case 0:
                        str2 = "NULL";
                        break;
                    case 1:
                        str2 = "ADD";
                        break;
                    case 2:
                        str2 = "REPLACE";
                        break;
                    case 3:
                        str2 = "REMOVE";
                        break;
                    case 4:
                        str2 = "HIDE";
                        break;
                    case 5:
                        str2 = "SHOW";
                        break;
                    case 6:
                        str2 = "DETACH";
                        break;
                    case 7:
                        str2 = "ATTACH";
                        break;
                    case 8:
                        str2 = "SET_PRIMARY_NAV";
                        break;
                    case 9:
                        str2 = "UNSET_PRIMARY_NAV";
                        break;
                    case 10:
                        str2 = "OP_SET_MAX_LIFECYCLE";
                        break;
                    default:
                        str2 = "cmd=" + zs4Var.a;
                        break;
                }
                printWriter.print(str);
                printWriter.print("  Op #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.print(str2);
                printWriter.print(" ");
                printWriter.println(zs4Var.b);
                if (z) {
                    if (zs4Var.d != 0 || zs4Var.e != 0) {
                        printWriter.print(str);
                        printWriter.print("enterAnim=#");
                        printWriter.print(Integer.toHexString(zs4Var.d));
                        printWriter.print(" exitAnim=#");
                        printWriter.println(Integer.toHexString(zs4Var.e));
                    }
                    if (zs4Var.f != 0 || zs4Var.g != 0) {
                        printWriter.print(str);
                        printWriter.print("popEnterAnim=#");
                        printWriter.print(Integer.toHexString(zs4Var.f));
                        printWriter.print(" popExitAnim=#");
                        printWriter.println(Integer.toHexString(zs4Var.g));
                    }
                }
            }
        }
    }

    public final void h(gr4 gr4Var) {
        js4 js4Var = gr4Var.K;
        if (js4Var != null && js4Var != this.q) {
            throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + gr4Var.toString() + " is already attached to a FragmentManager.");
        }
        b(new zs4(3, gr4Var));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.s >= 0) {
            sb.append(" #");
            sb.append(this.s);
        }
        if (this.h != null) {
            sb.append(" ");
            sb.append(this.h);
        }
        sb.append("}");
        return sb.toString();
    }
}
