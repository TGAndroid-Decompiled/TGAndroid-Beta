package defpackage;

import android.util.Log;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
public final class eg0 implements cz4 {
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
    public final fz4 q;
    public boolean r;
    public int s;

    public eg0(fz4 fz4Var) {
        fz4Var.H();
        ey4 ey4Var = fz4Var.w;
        if (ey4Var != null) {
            ey4Var.b.getClassLoader();
        }
        this.a = new ArrayList();
        this.o = false;
        this.s = -1;
        this.q = fz4Var;
    }

    @Override
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (fz4.K(2)) {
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

    public final void b(vz4 vz4Var) {
        this.a.add(vz4Var);
        vz4Var.d = this.b;
        vz4Var.e = this.c;
        vz4Var.f = this.d;
        vz4Var.g = this.e;
    }

    public final void c(int i) {
        vz4 vz4Var;
        if (this.g) {
            if (fz4.K(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                cy4 cy4Var = ((vz4) arrayList.get(i2)).b;
                if (cy4Var != null) {
                    cy4Var.M += i;
                    if (fz4.K(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + vz4Var.b + " to " + vz4Var.b.M);
                    }
                }
            }
        }
    }

    public final void d() {
        ArrayList arrayList = this.a;
        int size = arrayList.size() - 1;
        while (size >= 0) {
            vz4 vz4Var = (vz4) arrayList.get(size);
            if (vz4Var.c) {
                if (vz4Var.a == 8) {
                    vz4Var.c = false;
                    arrayList.remove(size - 1);
                    size--;
                } else {
                    int i = vz4Var.b.S;
                    vz4Var.a = 2;
                    vz4Var.c = false;
                    for (int i2 = size - 1; i2 >= 0; i2--) {
                        vz4 vz4Var2 = (vz4) arrayList.get(i2);
                        if (vz4Var2.c && vz4Var2.b.S == i) {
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
            if (fz4.K(2)) {
                Log.v("FragmentManager", "Commit: " + this);
                PrintWriter printWriter = new PrintWriter(new nr6());
                g("  ", printWriter, true);
                printWriter.close();
            }
            this.r = true;
            boolean z3 = this.g;
            fz4 fz4Var = this.q;
            if (z3) {
                this.s = fz4Var.k.getAndIncrement();
            } else {
                this.s = -1;
            }
            if (z2) {
                fz4Var.y(this, z);
            }
            return this.s;
        }
        qac.g("commit already called");
        return 0;
    }

    public final void f(int i, cy4 cy4Var, String str) {
        String str2 = cy4Var.f0;
        if (str2 != null) {
            uz4.c(cy4Var, str2);
        }
        Class<?> cls = cy4Var.getClass();
        int modifiers = cls.getModifiers();
        if (!cls.isAnonymousClass() && Modifier.isPublic(modifiers) && (!cls.isMemberClass() || Modifier.isStatic(modifiers))) {
            if (str != null) {
                String str3 = cy4Var.T;
                if (str3 != null && !str.equals(str3)) {
                    StringBuilder sb = new StringBuilder("Can't change tag of fragment ");
                    sb.append(cy4Var);
                    sb.append(": was ");
                    qac.g(jz6.p(cy4Var.T, " now ", str, sb));
                    return;
                }
                cy4Var.T = str;
            }
            if (i != 0) {
                if (i != -1) {
                    int i2 = cy4Var.R;
                    if (i2 != 0 && i2 != i) {
                        StringBuilder sb2 = new StringBuilder("Can't change container ID of fragment ");
                        sb2.append(cy4Var);
                        int i3 = cy4Var.R;
                        sb2.append(": was ");
                        sb2.append(i3);
                        sb2.append(" now ");
                        sb2.append(i);
                        throw new IllegalStateException(sb2.toString());
                    }
                    cy4Var.R = i;
                    cy4Var.S = i;
                } else {
                    throw new IllegalArgumentException("Can't add fragment " + cy4Var + " with tag " + str + " to container view with no id");
                }
            }
            b(new vz4(1, cy4Var));
            cy4Var.N = this.q;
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
                vz4 vz4Var = (vz4) arrayList.get(i);
                switch (vz4Var.a) {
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
                        str2 = "cmd=" + vz4Var.a;
                        break;
                }
                printWriter.print(str);
                printWriter.print("  Op #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.print(str2);
                printWriter.print(" ");
                printWriter.println(vz4Var.b);
                if (z) {
                    if (vz4Var.d != 0 || vz4Var.e != 0) {
                        printWriter.print(str);
                        printWriter.print("enterAnim=#");
                        printWriter.print(Integer.toHexString(vz4Var.d));
                        printWriter.print(" exitAnim=#");
                        printWriter.println(Integer.toHexString(vz4Var.e));
                    }
                    if (vz4Var.f != 0 || vz4Var.g != 0) {
                        printWriter.print(str);
                        printWriter.print("popEnterAnim=#");
                        printWriter.print(Integer.toHexString(vz4Var.f));
                        printWriter.print(" popExitAnim=#");
                        printWriter.println(Integer.toHexString(vz4Var.g));
                    }
                }
            }
        }
    }

    public final void h(cy4 cy4Var) {
        fz4 fz4Var = cy4Var.N;
        if (fz4Var != null && fz4Var != this.q) {
            throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + cy4Var.toString() + " is already attached to a FragmentManager.");
        }
        b(new vz4(3, cy4Var));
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
